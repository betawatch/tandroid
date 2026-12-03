package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public pw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                ve4.b("webviewproxy.postEvent: no container");
            } else {
                pl.e3(new sv0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
