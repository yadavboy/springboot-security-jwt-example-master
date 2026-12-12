package com.javatechie.jwt.api;

import com.javatechie.jwt.api.entity.User;
import com.javatechie.jwt.api.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@SpringBootApplication
public class SpringSecurityJwtExampleApplication {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public SpringSecurityJwtExampleApplication(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void initUsers() {

        List<User> users = List.of(new User(101, "javatechie", passwordEncoder.encode("password"), "javatechie@gmail.com"),

                new User(102, "user1", passwordEncoder.encode("pwd1"), "user1@gmail.com"),

                new User(103, "user2", passwordEncoder.encode("pwd2"), "user2@gmail.com"),

                new User(104, "user3", passwordEncoder.encode("pwd3"), "user3@gmail.com"));

        repository.saveAll(users);
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringSecurityJwtExampleApplication.class, args);
    }
}