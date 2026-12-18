package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public nx0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                pj4.b("webviewproxy.postEvent: no container");
            } else {
                cm.f3(new e47(this, str, str2, (byte) 29));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
