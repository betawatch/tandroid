package org.telegram.ui;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
class PaymentFormActivity$TelegramWebviewProxy {
    public final /* synthetic */ m a;

    public PaymentFormActivity$TelegramWebviewProxy(m mVar) {
        this.a = mVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        pm.h3(new f(this, str, str2, (byte) 1));
    }
}
