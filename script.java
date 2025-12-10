document.addEventListener('DOMContentLoaded', () => {
    
    // 1. Mobile Menu Toggle
    const menuToggle = document.querySelector('.menu-toggle');
    const navLinks = document.querySelector('.nav-links');

    if(menuToggle) {
        menuToggle.addEventListener('click', () => {
            navLinks.style.display = (navLinks.style.display === 'flex') ? 'none' : 'flex';
            navLinks.style.flexDirection = 'column';
            navLinks.style.position = 'absolute';
            navLinks.style.top = '70px';
            navLinks.style.left = '0';
            navLinks.style.width = '100%';
            navLinks.style.background = '#050505';
            navLinks.style.padding = '20px';
            navLinks.style.borderBottom = '1px solid rgba(255,255,255,0.1)';
        });
    }

    // 2. WhatsApp Form Logic
    const form = document.getElementById('whatsapp-form');
    
    if(form) {
        form.addEventListener('submit', function(e) {
            e.preventDefault(); // Stop normal form submission

            // Get Values
            const name = document.getElementById('wa-name').value;
            const brand = document.getElementById('wa-brand').value;
            const service = document.getElementById('wa-service').value;
            const message = document.getElementById('wa-message').value;

            // ENTER YOUR PHONE NUMBER HERE (e.g., 923001234567)
            const phoneNumber = "923000000000"; 

            // Construct the message
            const whatsappMessage = `*New Project Inquiry* %0A%0A` + 
                                    `*Name:* ${name} %0A` +
                                    `*Brand:* ${brand} %0A` +
                                    `*Interested In:* ${service} %0A` +
                                    `*Details:* ${message}`;

            // Open WhatsApp
            const url = `https://wa.me/${phoneNumber}?text=${whatsappMessage}`;
            window.open(url, '_blank');
        });
    }
});