// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ ti8(p pVar, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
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
                pVar.i0 = false;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    pVar.e0 = password;
                    byte b2 = 1;
                    if (!TwoStepVerificationActivity.j0(password, false)) {
                        dl.u0(pVar.getParentActivity(), qo6.M0(2131743269, null), true);
                        break;
                    } else {
                        TLRPC.PaymentForm paymentForm = pVar.G0;
                        if (paymentForm != null && pVar.e0.has_password) {
                            paymentForm.password_missing = false;
                            paymentForm.can_save_credentials = true;
                            pVar.Y0();
                        }
                        TwoStepVerificationActivity.n0(pVar.e0);
                        p pVar2 = pVar.j0;
                        if (pVar2 != null) {
                            pVar2.Q0(pVar.e0);
                        }
                        if (!pVar.e0.has_password && pVar.h0 == null) {
                            oi8 oi8Var = new oi8(pVar, b2);
                            pVar.h0 = oi8Var;
                            an.i3(oi8Var, 5000L);
                            break;
                        }
                    }
                }
                break;
            default:
                pVar.E0(tLObject, tL_error);
                break;
        }
    }
}
