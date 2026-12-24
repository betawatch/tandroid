// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_payments_validateRequestedInfo;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hj8 implements wj8 {
    public final /* synthetic */ p a;

    public hj8(p pVar) {
        this.a = pVar;
    }

    @Override // wj8
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        return false;
    }

    @Override // wj8
    public final void d(TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo) {
        p pVar = this.a;
        pVar.M0 = tLMethod_payments_validateRequestedInfo;
        pVar.P0(tLMethod_payments_validateRequestedInfo.info);
    }

    @Override // wj8
    public final void b() {
    }

    @Override // wj8
    public final void a(TL_account.Password password) {
    }
}
