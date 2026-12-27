package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public hy0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                lk4.b("webviewproxy.postEvent: no container");
            } else {
                an.h3(new t47(this, str, str2, (byte) 29));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
