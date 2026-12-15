// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ sa8(p pVar, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = pVar;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.f0 = false;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    pVar.b0 = password;
                    byte b2 = 1;
                    if (!TwoStepVerificationActivity.c0(password, false)) {
                        dk.u0(pVar.getParentActivity(), hi6.M0(2131743378, null), true);
                        break;
                    } else {
                        TLRPC.PaymentForm paymentForm = pVar.D0;
                        if (paymentForm != null && pVar.b0.has_password) {
                            paymentForm.password_missing = false;
                            paymentForm.can_save_credentials = true;
                            pVar.R0();
                        }
                        TwoStepVerificationActivity.g0(pVar.b0);
                        p pVar2 = pVar.g0;
                        if (pVar2 != null) {
                            pVar2.J0(pVar.b0);
                        }
                        if (!pVar.b0.has_password && pVar.e0 == null) {
                            na8 na8Var = new na8(pVar, b2);
                            pVar.e0 = na8Var;
                            bm.g3(na8Var, 5000L);
                            break;
                        }
                    }
                }
                break;
            case 1:
                pVar.x0(tLObject, tL_error);
                break;
            default:
                pVar.A0(tLObject, tL_error);
                break;
        }
    }
}
