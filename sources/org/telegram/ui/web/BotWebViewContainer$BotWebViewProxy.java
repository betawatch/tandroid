package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public zw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                lf4.b("webviewproxy.postEvent: no container");
            } else {
                am.f3(new kx6(this, str, str2, (byte) 29));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
