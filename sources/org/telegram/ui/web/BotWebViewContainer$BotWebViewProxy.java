package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public cw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                ae4.b("webviewproxy.postEvent: no container");
            } else {
                gl.d3(new fv0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
