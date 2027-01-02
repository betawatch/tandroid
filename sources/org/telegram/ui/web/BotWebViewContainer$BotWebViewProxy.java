package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public sw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                xc4.b("webviewproxy.postEvent: no container");
            } else {
                pm.h3(new vv0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
