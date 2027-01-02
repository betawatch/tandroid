package org.telegram.ui;

import org.json.JSONObject;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f(Object obj, String str, String str2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        String str2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                h hVar = ((ArticleViewer$BlockEmbedCell$TelegramWebviewProxy) obj).a;
                if ("resize_frame".equals(str2)) {
                    try {
                        hVar.r = Utilities.A(y8i.c(str).getString("height")).intValue();
                        hVar.requestLayout();
                        break;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
            default:
                m mVar = ((PaymentFormActivity$TelegramWebviewProxy) obj).a;
                if (mVar.getParentActivity() != null && str2.equals("payment_form_submit")) {
                    try {
                        JSONObject c = y8i.c(str);
                        mVar.A0 = c.getJSONObject("credentials").toString();
                        mVar.B0 = c.getString("title");
                    } catch (Throwable th) {
                        mVar.A0 = str;
                        xc4.g(th, true);
                    }
                    mVar.p0();
                    break;
                }
                break;
        }
    }
}
