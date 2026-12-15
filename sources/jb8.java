// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jb8 implements sb8 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ p b;

    public jb8(p pVar, Runnable runnable) {
        this.b = pVar;
        this.a = runnable;
    }

    @Override // sb8
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        String str3;
        p pVar = this.b;
        pVar.z0 = tL_paymentSavedCredentialsCard;
        pVar.x0 = str;
        pVar.V0 = z;
        pVar.y0 = str2;
        pVar.K0 = tL_inputPaymentCredentialsGooglePay;
        lvb[] lvbVarArr = pVar.Z;
        lvb lvbVar = lvbVarArr[0];
        if (lvbVar != null) {
            lvbVar.setVisibility(0);
            lvb lvbVar2 = lvbVarArr[0];
            String str4 = pVar.y0;
            if (str4 == null || str4.length() <= 1) {
                str3 = pVar.y0;
            } else {
                str3 = pVar.y0.substring(0, 1).toUpperCase() + pVar.y0.substring(1);
            }
            lvbVar2.b(R.drawable.msg_payment_card, str3, ki6.M0(2131747056, null), true);
            lvb lvbVar3 = lvbVarArr[1];
            if (lvbVar3 != null) {
                lvbVar3.setVisibility(0);
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override // sb8
    public final void a(TL_account.Password password) {
    }

    @Override // sb8
    public final void b() {
    }

    @Override // sb8
    public final void d(TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo) {
    }
}
