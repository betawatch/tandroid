// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_payments_validateRequestedInfo;
import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class li8 implements ui8 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ p b;

    public li8(p pVar, Runnable runnable) {
        this.b = pVar;
        this.a = runnable;
    }

    @Override // ui8
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        String str3;
        p pVar = this.b;
        pVar.C0 = tL_paymentSavedCredentialsCard;
        pVar.A0 = str;
        pVar.Y0 = z;
        pVar.B0 = str2;
        pVar.N0 = tL_inputPaymentCredentialsGooglePay;
        h4c[] h4cVarArr = pVar.c0;
        h4c h4cVar = h4cVarArr[0];
        if (h4cVar != null) {
            h4cVar.setVisibility(0);
            h4c h4cVar2 = h4cVarArr[0];
            String str4 = pVar.B0;
            if (str4 == null || str4.length() <= 1) {
                str3 = pVar.B0;
            } else {
                str3 = pVar.B0.substring(0, 1).toUpperCase() + pVar.B0.substring(1);
            }
            h4cVar2.b(R.drawable.msg_payment_card, str3, uo6.M0(2131746979, null), true);
            h4c h4cVar3 = h4cVarArr[1];
            if (h4cVar3 != null) {
                h4cVar3.setVisibility(0);
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override // ui8
    public final void b() {
    }

    @Override // ui8
    public final void a(TL_account.Password password) {
    }

    @Override // ui8
    public final void d(TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo) {
    }
}
