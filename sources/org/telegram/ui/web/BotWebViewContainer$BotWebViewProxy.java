package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public zw0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                mf4.b("webviewproxy.postEvent: no container");
            } else {
                bm.f3(new cw0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
