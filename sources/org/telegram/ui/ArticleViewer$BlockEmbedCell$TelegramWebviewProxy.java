package org.telegram.ui;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
