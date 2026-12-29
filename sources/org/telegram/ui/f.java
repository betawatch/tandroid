package org.telegram.ui;

import org.json.JSONObject;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                        hVar.r = Utilities.A(j0i.c(str).getString("height")).intValue();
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
                        JSONObject c = j0i.c(str);
                        mVar.A0 = c.getJSONObject("credentials").toString();
                        mVar.B0 = c.getString("title");
                    } catch (Throwable th) {
                        mVar.A0 = str;
                        ug4.g(th, true);
                    }
                    mVar.q0();
                    break;
                }
                break;
        }
    }
}
