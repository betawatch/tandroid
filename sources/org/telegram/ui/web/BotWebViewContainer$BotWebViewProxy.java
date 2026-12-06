package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public uw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                if4.b("webviewproxy.postEvent: no container");
            } else {
                ul.e3(new xv0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
