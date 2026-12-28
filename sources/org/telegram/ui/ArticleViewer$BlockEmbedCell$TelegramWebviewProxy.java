package org.telegram.ui;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
class ArticleViewer$BlockEmbedCell$TelegramWebviewProxy {
    public final /* synthetic */ h a;

    public ArticleViewer$BlockEmbedCell$TelegramWebviewProxy(h hVar) {
        this.a = hVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        nm.h3(new f(this, str, str2, (byte) 0));
    }
}
