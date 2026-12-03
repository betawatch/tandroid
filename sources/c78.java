// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ c78(p pVar, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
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
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        qj.u0(pVar.getParentActivity(), pf6.M0(2131743461, null), true);
                        break;
                    } else {
                        TLRPC.PaymentForm paymentForm = pVar.D0;
                        if (paymentForm != null && pVar.b0.has_password) {
                            paymentForm.password_missing = false;
                            paymentForm.can_save_credentials = true;
                            pVar.Q0();
                        }
                        TwoStepVerificationActivity.f0(pVar.b0);
                        p pVar2 = pVar.g0;
                        if (pVar2 != null) {
                            pVar2.I0(pVar.b0);
                        }
                        if (!pVar.b0.has_password && pVar.e0 == null) {
                            x68 x68Var = new x68(pVar, b2);
                            pVar.e0 = x68Var;
                            ol.e3(x68Var, 5000L);
                            break;
                        }
                    }
                }
                break;
            case 1:
                pVar.w0(tLObject, tL_error);
                break;
            default:
                pVar.z0(tLObject, tL_error);
                break;
        }
    }
}
