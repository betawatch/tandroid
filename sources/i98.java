// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k98 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ i98(k98 k98Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = k98Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                k98 k98Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                u98 u98Var = k98Var.e;
                if (tLObject instanceof Vector) {
                    u98Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        u98Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    k98Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dk.u0(u98Var.getParentActivity(), ki6.M0(2131743378, null), true);
                    } else {
                        u98Var.Q1(ki6.M0(R.string.AppName, null), tL_error.text);
                    }
                    u98Var.R1(true, false);
                    break;
                }
            case 1:
                k98 k98Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    k98Var2.e.K = password;
                    TwoStepVerificationActivity.g0(password);
                    k98Var2.b();
                    break;
                }
                break;
            default:
                k98 k98Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    k98Var3.e.K = password2;
                    TwoStepVerificationActivity.g0(password2);
                    Utilities.e.b(new ij7(k98Var3, k98Var3.b, k98Var3.d, (byte) 28));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ i98(k98 k98Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = k98Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
