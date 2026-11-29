package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public qw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                fd4.b("webviewproxy.postEvent: no container");
            } else {
                hm.c3(new tv0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
