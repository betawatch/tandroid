// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ mh8(p pVar, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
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
                    if (!TwoStepVerificationActivity.i0(password, false)) {
                        ek.u0(pVar.getParentActivity(), on6.M0(2131743342, null), true);
                        break;
                    } else {
                        TLRPC.PaymentForm paymentForm = pVar.G0;
                        if (paymentForm != null && pVar.e0.has_password) {
                            paymentForm.password_missing = false;
                            paymentForm.can_save_credentials = true;
                            pVar.Y0();
                        }
                        TwoStepVerificationActivity.m0(pVar.e0);
                        p pVar2 = pVar.j0;
                        if (pVar2 != null) {
                            pVar2.Q0(pVar.e0);
                        }
                        if (!pVar.e0.has_password && pVar.h0 == null) {
                            hh8 hh8Var = new hh8(pVar, b2);
                            pVar.h0 = hh8Var;
                            cm.g3(hh8Var, 5000L);
                            break;
                        }
                    }
                }
                break;
            case 1:
                pVar.E0(tLObject, tL_error);
                break;
            default:
                pVar.H0(tLObject, tL_error);
                break;
        }
    }
}
