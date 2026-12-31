package org.telegram.ui;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
class ArticleViewer$BlockEmbedCell$TelegramWebviewProxy {
    public final /* synthetic */ h a;

    public ArticleViewer$BlockEmbedCell$TelegramWebviewProxy(h hVar) {
        this.a = hVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        pm.h3(new f(this, str, str2, (byte) 0));
    }
}
