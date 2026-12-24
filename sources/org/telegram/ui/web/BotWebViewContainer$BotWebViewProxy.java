package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public vw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                zf4.b("webviewproxy.postEvent: no container");
            } else {
                bm.g3(new lz6(this, str, str2, (byte) 29));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
