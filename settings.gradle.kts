<!DOCTYPE html>
<html><head><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Your Key</title></head>
<body style="background:#0f0e1a;color:#fff;font-family:sans-serif;text-align:center;padding:60px 20px">
<h2>Your VmaxPlayer Key</h2>
<p id="k" style="font-size:30px;color:#2dd4bf;font-weight:bold"></p>
<button onclick="navigator.clipboard.writeText(document.getElementById('k').textContent)"
 style="padding:12px 28px;border:0;border-radius:12px;background:#2dd4bf;font-size:16px">Copy Key</button>
<p style="color:#9aa0b4">Paste it in the app within 10 minutes. Valid for 1 hour.</p>
<script>
var t = Math.floor(Date.now() / 60000);
var c = ((t * 7919 + 12345) % 1679616).toString(36);
document.getElementById('k').textContent = t.toString(36) + '-' + c;
</script></body></html>
