package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public my0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                tk4.b("webviewproxy.postEvent: no container");
            } else {
                cn.g3(new o57(this, str, str2, (byte) 29));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
