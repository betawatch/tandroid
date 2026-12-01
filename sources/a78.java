// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class a78 implements j78 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ p b;

    public a78(p pVar, Runnable runnable) {
        this.b = pVar;
        this.a = runnable;
    }

    @Override // j78
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        String str3;
        p pVar = this.b;
        pVar.z0 = tL_paymentSavedCredentialsCard;
        pVar.x0 = str;
        pVar.V0 = z;
        pVar.y0 = str2;
        pVar.K0 = tL_inputPaymentCredentialsGooglePay;
        iqb[] iqbVarArr = pVar.Z;
        iqb iqbVar = iqbVarArr[0];
        if (iqbVar != null) {
            iqbVar.setVisibility(0);
            iqb iqbVar2 = iqbVarArr[0];
            String str4 = pVar.y0;
            if (str4 == null || str4.length() <= 1) {
                str3 = pVar.y0;
            } else {
                str3 = pVar.y0.substring(0, 1).toUpperCase() + pVar.y0.substring(1);
            }
            iqbVar2.b(R.drawable.msg_payment_card, str3, ue6.M0(2131747131, null), true);
            iqb iqbVar3 = iqbVarArr[1];
            if (iqbVar3 != null) {
                iqbVar3.setVisibility(0);
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override // j78
    public final void b() {
    }

    @Override // j78
    public final void a(TL_account.Password password) {
    }

    @Override // j78
    public final void d(TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo) {
    }
}
