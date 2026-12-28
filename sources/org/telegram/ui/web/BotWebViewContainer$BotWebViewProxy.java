package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public hx0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                tg4.b("webviewproxy.postEvent: no container");
            } else {
                nm.h3(new jy6(this, str, str2, (byte) 29));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
