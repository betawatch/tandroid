// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c88 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ a88(c88 c88Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = c88Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c88 c88Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                m88 m88Var = c88Var.e;
                if (tLObject instanceof Vector) {
                    m88Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        m88Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    c88Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ck.u0(m88Var.getParentActivity(), jh6.M0(2131743394, null), true);
                    } else {
                        m88Var.Q1(jh6.M0(R.string.AppName, null), tL_error.text);
                    }
                    m88Var.R1(true, false);
                    break;
                }
            case 1:
                c88 c88Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    c88Var2.e.K = password;
                    TwoStepVerificationActivity.g0(password);
                    c88Var2.b();
                    break;
                }
                break;
            default:
                c88 c88Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    c88Var3.e.K = password2;
                    TwoStepVerificationActivity.g0(password2);
                    Utilities.e.b(new fi7(c88Var3, c88Var3.b, c88Var3.d, (byte) 26));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ a88(c88 c88Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = c88Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
