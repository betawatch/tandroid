package org.telegram.ui;

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
class PaymentFormActivity$TelegramWebviewProxy {
    public final /* synthetic */ p a;

    public PaymentFormActivity$TelegramWebviewProxy(p pVar) {
        this.a = pVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        cn.g3(new h(this, str, str2, (byte) 1));
    }
}
