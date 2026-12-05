package com.thanhnguyen.eurekaserver;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(properties = {
        "spring.cloud.config.fail-fast=false",
        "spring.cloud.config.retry.enabled=false"
})
@ActiveProfiles("test")
class EurekaServerApplicationTests {

    @Test
    void contextLoads() {}
}