// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e98 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ c98(e98 e98Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = e98Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                e98 e98Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                o98 o98Var = e98Var.e;
                if (tLObject instanceof Vector) {
                    o98Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        o98Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    e98Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dk.u0(o98Var.getParentActivity(), fi6.M0(2131743378, null), true);
                    } else {
                        o98Var.Q1(fi6.M0(R.string.AppName, null), tL_error.text);
                    }
                    o98Var.R1(true, false);
                    break;
                }
            case 1:
                e98 e98Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    e98Var2.e.K = password;
                    TwoStepVerificationActivity.g0(password);
                    e98Var2.b();
                    break;
                }
                break;
            default:
                e98 e98Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    e98Var3.e.K = password2;
                    TwoStepVerificationActivity.g0(password2);
                    Utilities.e.b(new cj7(e98Var3, e98Var3.b, e98Var3.d, (byte) 28));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ c98(e98 e98Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = e98Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
