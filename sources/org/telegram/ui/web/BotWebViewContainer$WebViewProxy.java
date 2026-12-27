package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class BotWebViewContainer$WebViewProxy {
    public hy0 a;
    public final cy0 b;

    public BotWebViewContainer$WebViewProxy(cy0 cy0Var, hy0 hy0Var) {
        this.b = cy0Var;
        this.a = hy0Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if (this.a == null) {
            return;
        }
        an.h3(new fy0(this, str, str2, (byte) 0));
    }

    @JavascriptInterface
    public void resolveShare(String str, byte[] bArr, String str2, String str3) {
        an.h3(new jn7((Object) this, (Object) str, (Object) bArr, (Object) str2, (Object) str3, (byte) 10));
    }
}
