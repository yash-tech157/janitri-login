package com.janitripage;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;

    @FindBy(id = "userId") // Adjust locator if needed
    WebElement userIdInput;

    @FindBy(id = "password")
    WebElement passwordInput;

    @FindBy(tagName = "button")
    WebElement loginButton;

    @FindBy(css = ".eye-icon") // Adjust based on actual eye icon selector
    WebElement passwordToggleIcon;

    @FindBy(css = ".error-message") // Update based on actual error class
    WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterUserId(String userId) {
        userIdInput.sendKeys(userId);
    }

    public void enterPassword(String password) {
        passwordInput.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public boolean isLoginButtonEnabled() {
        return loginButton.isEnabled();
    }

    public void togglePasswordVisibility() {
        passwordToggleIcon.click();
    }

    public boolean isPasswordMasked() {
        return passwordInput.getAttribute("type").equals("password");
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }

    public boolean isPageLoaded() {
        return userIdInput.isDisplayed()
                && passwordInput.isDisplayed()
                && loginButton.isDisplayed()
                && passwordToggleIcon.isDisplayed();
    }
}
