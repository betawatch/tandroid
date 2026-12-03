package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public ow0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                ve4.b("webviewproxy.postEvent: no container");
            } else {
                ol.d3(new rv0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
