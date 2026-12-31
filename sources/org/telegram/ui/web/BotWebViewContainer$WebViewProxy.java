package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class BotWebViewContainer$WebViewProxy {
    public ww0 a;
    public final sw0 b;

    public BotWebViewContainer$WebViewProxy(sw0 sw0Var, ww0 ww0Var) {
        this.b = sw0Var;
        this.a = ww0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        pm.h3(new zv0(this, str, str2, (byte) 1));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        pm.h3(new vd7((Object) this, (Object) str, (Object) bArr, (Object) str2, (Object) str3, (byte) 10));
    }
}
