package com.vedant.catalog.controller;

import com.vedant.catalog.entity.Car;
import com.vedant.catalog.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class CarController {

    @Autowired
    private CarRepository carRepository;

    @GetMapping({"/", "/health"})
    public Map<String, String> health() {
        return Map.of(
            "service", "catalog-service",
            "status", "UP"
        );
    }

    @GetMapping("/api/cars")
    public List<Car> getAllCars(@RequestParam(required = false) String brand) {
        if (brand != null && !brand.isBlank()) {
            return carRepository.findByBrandIgnoreCase(brand);
        }
        return carRepository.findAll();
    }

    @GetMapping("/api/cars/{id}")
    public ResponseEntity<Car> getCarById(@PathVariable Long id) {
        return carRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/api/cars")
    public Car addCar(@RequestBody Car car) {
        return carRepository.save(car);
    }
}
