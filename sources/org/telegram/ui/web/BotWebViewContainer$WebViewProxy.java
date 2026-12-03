package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public class BotWebViewContainer$WebViewProxy {
    public pw0 a;
    public final lw0 b;

    public BotWebViewContainer$WebViewProxy(lw0 lw0Var, pw0 pw0Var) {
        this.b = lw0Var;
        this.a = pw0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        pl.e3(new sv0(this, str, str2, (byte) 1));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        pl.e3(new pe7((Object) this, (Object) str, (Object) bArr, (Object) str2, (Object) str3, (byte) 10));
    }
}
