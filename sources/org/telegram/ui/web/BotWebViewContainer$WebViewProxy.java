package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class BotWebViewContainer$WebViewProxy {
    public hx0 a;
    public final dx0 b;

    public BotWebViewContainer$WebViewProxy(dx0 dx0Var, hx0 hx0Var) {
        this.b = dx0Var;
        this.a = hx0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        nm.h3(new kw0(this, str, str2, (byte) 1));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        nm.h3(new yh7((Object) this, (Object) str, (Object) bArr, (Object) str2, (Object) str3, (byte) 10));
    }
}
