package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        bm.f3(new xw0(this, str, str2, (byte) 0));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        bm.f3(new sg7((Object) this, (Object) str, (Object) bArr, (Object) str2, (Object) str3, (byte) 10));
    }
}
