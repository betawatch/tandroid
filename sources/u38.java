// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w38 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ u38(w38 w38Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = w38Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                w38 w38Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                g48 g48Var = w38Var.e;
                if (tLObject instanceof Vector) {
                    g48Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        g48Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    w38Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        jj.u0(g48Var.getParentActivity(), xd6.M0(2131743467, null), true);
                    } else {
                        g48Var.O1(xd6.M0(R.string.AppName, null), tL_error.text);
                    }
                    g48Var.P1(true, false);
                    break;
                }
            case 1:
                w38 w38Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    w38Var2.e.K = password;
                    TwoStepVerificationActivity.e0(password);
                    w38Var2.b();
                    break;
                }
                break;
            default:
                w38 w38Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    w38Var3.e.K = password2;
                    TwoStepVerificationActivity.e0(password2);
                    Utilities.e.c(new qf7((Object) w38Var3, (Object) w38Var3.b, (Object) w38Var3.d, (byte) 24));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ u38(w38 w38Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = w38Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
