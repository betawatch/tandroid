package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class BotWebViewContainer$WebViewProxy {
    public zw0 a;
    public final uw0 b;

    public BotWebViewContainer$WebViewProxy(uw0 uw0Var, zw0 zw0Var) {
        this.b = uw0Var;
        this.a = zw0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        am.f3(new xw0(this, str, str2, (byte) 0));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        am.f3(new vf7((Object) this, (Object) str, (Object) bArr, (Object) str2, (Object) str3, (byte) 10));
    }
}
