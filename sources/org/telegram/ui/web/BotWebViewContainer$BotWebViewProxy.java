package org.telegram.ui.web;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class BotWebViewContainer$BotWebViewProxy {
    public rv0 a;

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        try {
            if (this.a == null) {
                ed4.b("webviewproxy.postEvent: no container");
            } else {
                hl.d3(new tu0(this, str, str2, (byte) 0));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
