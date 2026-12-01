package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public cw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                zd4.b("webviewproxy.postEvent: no container");
            } else {
                gl.d3(new fv0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
