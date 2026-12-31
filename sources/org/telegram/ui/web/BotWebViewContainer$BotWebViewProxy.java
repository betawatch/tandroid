package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public ww0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                qe4.b("webviewproxy.postEvent: no container");
            } else {
                pm.h3(new zv0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
