package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public hx0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                ug4.b("webviewproxy.postEvent: no container");
            } else {
                nm.h3(new kw0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
