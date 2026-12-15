package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public zw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                bg4.b("webviewproxy.postEvent: no container");
            } else {
                bm.f3(new iy6(this, str, str2, (byte) 29));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
