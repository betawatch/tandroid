package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public pw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                ve4.b("webviewproxy.postEvent: no container");
            } else {
                pl.e3(new sv0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
