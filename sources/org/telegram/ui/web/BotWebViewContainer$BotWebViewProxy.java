package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public cw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                zd4.b("webviewproxy.postEvent: no container");
            } else {
                gl.d3(new fv0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
