// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class p78 implements y78 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ p b;

    public p78(p pVar, Runnable runnable) {
        this.b = pVar;
        this.a = runnable;
    }

    @Override // y78
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        String str3;
        p pVar = this.b;
        pVar.z0 = tL_paymentSavedCredentialsCard;
        pVar.x0 = str;
        pVar.V0 = z;
        pVar.y0 = str2;
        pVar.K0 = tL_inputPaymentCredentialsGooglePay;
        arb[] arbVarArr = pVar.Z;
        arb arbVar = arbVarArr[0];
        if (arbVar != null) {
            arbVar.setVisibility(0);
            arb arbVar2 = arbVarArr[0];
            String str4 = pVar.y0;
            if (str4 == null || str4.length() <= 1) {
                str3 = pVar.y0;
            } else {
                str3 = pVar.y0.substring(0, 1).toUpperCase() + pVar.y0.substring(1);
            }
            arbVar2.b(R.drawable.msg_payment_card, str3, of6.M0(2131747128, null), true);
            arb arbVar3 = arbVarArr[1];
            if (arbVar3 != null) {
                arbVar3.setVisibility(0);
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override // y78
    public final void a(TL_account.Password password) {
    }

    @Override // y78
    public final void b() {
    }

    @Override // y78
    public final void d(TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo) {
    }
}
