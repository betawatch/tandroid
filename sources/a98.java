// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class a98 implements o98 {
    public final /* synthetic */ p a;

    public a98(p pVar) {
        this.a = pVar;
    }

    @Override // o98
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        return false;
    }

    @Override // o98
    public final void d(TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo) {
        p pVar = this.a;
        pVar.J0 = tL_payments_validateRequestedInfo;
        pVar.H0(tL_payments_validateRequestedInfo.info);
    }

    @Override // o98
    public final void a(TL_account.Password password) {
    }

    @Override // o98
    public final void b() {
    }
}
