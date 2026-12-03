package org.telegram.ui;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
class PaymentFormActivity$TelegramWebviewProxy {
    public final /* synthetic */ p a;

    public PaymentFormActivity$TelegramWebviewProxy(p pVar) {
        this.a = pVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        ol.d3(new h(this, str, str2, (byte) 1));
    }
}
