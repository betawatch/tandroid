// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q58 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ o58(q58 q58Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = q58Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                q58 q58Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                b68 b68Var = q58Var.e;
                if (tLObject instanceof Vector) {
                    b68Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        b68Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    q58Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        rj.u0(b68Var.getParentActivity(), qf6.M0(2131743459, null), true);
                    } else {
                        b68Var.P1(qf6.M0(R.string.AppName, null), tL_error.text);
                    }
                    b68Var.Q1(true, false);
                    break;
                }
            case 1:
                q58 q58Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    q58Var2.e.K = password;
                    TwoStepVerificationActivity.f0(password);
                    q58Var2.b();
                    break;
                }
                break;
            default:
                q58 q58Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    q58Var3.e.K = password2;
                    TwoStepVerificationActivity.f0(password2);
                    Utilities.e.b(new vh7(q58Var3, q58Var3.b, q58Var3.d, (byte) 24));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ o58(q58 q58Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = q58Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
