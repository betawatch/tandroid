// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ai8 implements ji8 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ p b;

    public ai8(p pVar, Runnable runnable) {
        this.b = pVar;
        this.a = runnable;
    }

    @Override // ji8
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        String str3;
        p pVar = this.b;
        pVar.C0 = tL_paymentSavedCredentialsCard;
        pVar.A0 = str;
        pVar.Y0 = z;
        pVar.B0 = str2;
        pVar.N0 = tL_inputPaymentCredentialsGooglePay;
        m3c[] m3cVarArr = pVar.c0;
        m3c m3cVar = m3cVarArr[0];
        if (m3cVar != null) {
            m3cVar.setVisibility(0);
            m3c m3cVar2 = m3cVarArr[0];
            String str4 = pVar.B0;
            if (str4 == null || str4.length() <= 1) {
                str3 = pVar.B0;
            } else {
                str3 = pVar.B0.substring(0, 1).toUpperCase() + pVar.B0.substring(1);
            }
            m3cVar2.b(R.drawable.msg_payment_card, str3, on6.M0(2131747020, null), true);
            m3c m3cVar3 = m3cVarArr[1];
            if (m3cVar3 != null) {
                m3cVar3.setVisibility(0);
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override // ji8
    public final void b() {
    }

    @Override // ji8
    public final void a(TL_account.Password password) {
    }

    @Override // ji8
    public final void d(TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo) {
    }
}
