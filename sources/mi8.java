// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_payments_validateRequestedInfo;
import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mi8 implements ui8 {
    public final /* synthetic */ p a;

    public mi8(p pVar) {
        this.a = pVar;
    }

    @Override // ui8
    public final void a(TL_account.Password password) {
        this.a.e0 = password;
    }

    @Override // ui8
    public final void b() {
        this.a.j0 = null;
    }

    @Override // ui8
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        p pVar = this.a;
        ui8 ui8Var = pVar.X;
        if (ui8Var != null) {
            ui8Var.c(str, str2, z, tL_inputPaymentCredentialsGooglePay, tL_paymentSavedCredentialsCard);
        }
        if (pVar.W0) {
            pVar.removeSelfFromStack();
        }
        return pVar.X != null;
    }

    @Override // ui8
    public final void d(TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo) {
    }
}
