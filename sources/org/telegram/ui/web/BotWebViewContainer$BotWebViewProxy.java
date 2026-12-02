package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
