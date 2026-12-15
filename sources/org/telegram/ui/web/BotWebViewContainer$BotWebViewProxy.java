package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public zw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                cg4.b("webviewproxy.postEvent: no container");
            } else {
                bm.f3(new ly6(this, str, str2, (byte) 29));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
