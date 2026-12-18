// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bi8 implements ji8 {
    public final /* synthetic */ p a;

    public bi8(p pVar) {
        this.a = pVar;
    }

    @Override // ji8
    public final void a(TL_account.Password password) {
        this.a.e0 = password;
    }

    @Override // ji8
    public final void b() {
        this.a.j0 = null;
    }

    @Override // ji8
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        p pVar = this.a;
        ji8 ji8Var = pVar.X;
        if (ji8Var != null) {
            ji8Var.c(str, str2, z, tL_inputPaymentCredentialsGooglePay, tL_paymentSavedCredentialsCard);
        }
        if (pVar.W0) {
            pVar.removeSelfFromStack();
        }
        return pVar.X != null;
    }

    @Override // ji8
    public final void d(TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo) {
    }
}
