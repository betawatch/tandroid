package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public class BotWebViewContainer$WebViewProxy {
    public ow0 a;
    public final kw0 b;

    public BotWebViewContainer$WebViewProxy(kw0 kw0Var, ow0 ow0Var) {
        this.b = kw0Var;
        this.a = ow0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        ol.d3(new rv0(this, str, str2, (byte) 1));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        ol.d3(new pe7((Object) this, (Object) str, (Object) bArr, (Object) str2, (Object) str3, (byte) 10));
    }
}
