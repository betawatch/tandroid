// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_payments_validateRequestedInfo;
import org.telegram.ui.p;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rc8 implements hd8 {
    public final /* synthetic */ p a;

    public rc8(p pVar) {
        this.a = pVar;
    }

    @Override // hd8
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        return false;
    }

    @Override // hd8
    public final void d(TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo) {
        p pVar = this.a;
        pVar.J0 = tLMethod_payments_validateRequestedInfo;
        pVar.I0(tLMethod_payments_validateRequestedInfo.info);
    }

    @Override // hd8
    public final void b() {
    }

    @Override // hd8
    public final void a(TL_account.Password password) {
    }
}
