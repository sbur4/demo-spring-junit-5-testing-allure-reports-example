package org.example;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("TestMethodOrderExample Tests")
@TestMethodOrder(MethodOrderer.MethodName.class)
class TestMethodOrderExample {

    @Test
    @Description("This test verifies testB executed")
    void testB() {
        System.out.println("testB executed");
        int result = 1;

        // Allure step
        Allure.step("Verify addition result is correct", () -> {
            assertTrue(result > 0, "Result should be positive");
        });
    }

    @Test
    @Description("This test verifies testA executed")
    void testA() {
        System.out.println("testA executed");
    }

    @Test
    @Description("This test verifies testC executed")
    void testC() {
        System.out.println("testC executed");
    }
}
