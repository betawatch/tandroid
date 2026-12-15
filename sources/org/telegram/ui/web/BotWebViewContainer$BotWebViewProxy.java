package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public zw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                cg4.b("webviewproxy.postEvent: no container");
            } else {
                bm.f3(new jy6(this, str, str2, (byte) 29));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
