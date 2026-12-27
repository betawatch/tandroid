// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh8 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ fh8(hh8 hh8Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = hh8Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hh8 hh8Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                rh8 rh8Var = hh8Var.e;
                if (tLObject instanceof Vector) {
                    rh8Var.H = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        rh8Var.H.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    hh8Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dl.u0(rh8Var.getParentActivity(), qo6.M0(2131743269, null), true);
                    } else {
                        rh8Var.X1(qo6.M0(R.string.AppName, null), tL_error.text);
                    }
                    rh8Var.Y1(true, false);
                    break;
                }
            case 1:
                hh8 hh8Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    hh8Var2.e.N = password;
                    TwoStepVerificationActivity.n0(password);
                    hh8Var2.b();
                    break;
                }
                break;
            default:
                hh8 hh8Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    hh8Var3.e.N = password2;
                    TwoStepVerificationActivity.n0(password2);
                    Utilities.e.b(new m98((Object) hh8Var3, (Object) hh8Var3.b, (Object) hh8Var3.d, (byte) 4));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fh8(hh8 hh8Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = hh8Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
