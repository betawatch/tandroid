package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public ow0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                ue4.b("webviewproxy.postEvent: no container");
            } else {
                ol.d3(new rv0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
