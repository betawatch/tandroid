// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_payments_validateRequestedInfo;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oj8 implements wj8 {
    public final /* synthetic */ p a;

    public oj8(p pVar) {
        this.a = pVar;
    }

    @Override // wj8
    public final void a(TL_account.Password password) {
        this.a.e0 = password;
    }

    @Override // wj8
    public final void b() {
        this.a.j0 = null;
    }

    @Override // wj8
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        p pVar = this.a;
        wj8 wj8Var = pVar.X;
        if (wj8Var != null) {
            wj8Var.c(str, str2, z, tL_inputPaymentCredentialsGooglePay, tL_paymentSavedCredentialsCard);
        }
        if (pVar.W0) {
            pVar.removeSelfFromStack();
        }
        return pVar.X != null;
    }

    @Override // wj8
    public final void d(TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo) {
    }
}
