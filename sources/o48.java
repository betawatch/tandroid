// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o48 implements x48 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ p b;

    public o48(p pVar, Runnable runnable) {
        this.b = pVar;
        this.a = runnable;
    }

    @Override // x48
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        String str3;
        p pVar = this.b;
        pVar.z0 = tL_paymentSavedCredentialsCard;
        pVar.x0 = str;
        pVar.V0 = z;
        pVar.y0 = str2;
        pVar.K0 = tL_inputPaymentCredentialsGooglePay;
        snb[] snbVarArr = pVar.Z;
        snb snbVar = snbVarArr[0];
        if (snbVar != null) {
            snbVar.setVisibility(0);
            snb snbVar2 = snbVarArr[0];
            String str4 = pVar.y0;
            if (str4 == null || str4.length() <= 1) {
                str3 = pVar.y0;
            } else {
                str3 = pVar.y0.substring(0, 1).toUpperCase() + pVar.y0.substring(1);
            }
            snbVar2.b(R.drawable.msg_payment_card, str3, sc6.M0(2131747133, null), true);
            snb snbVar3 = snbVarArr[1];
            if (snbVar3 != null) {
                snbVar3.setVisibility(0);
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override // x48
    public final void b() {
    }

    @Override // x48
    public final void a(TL_account.Password password) {
    }

    @Override // x48
    public final void d(TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo) {
    }
}
