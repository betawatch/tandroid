// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m88 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ k88(m88 m88Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = m88Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                m88 m88Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                w88 w88Var = m88Var.e;
                if (tLObject instanceof Vector) {
                    w88Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        w88Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    m88Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dk.u0(w88Var.getParentActivity(), kh6.M0(2131743408, null), true);
                    } else {
                        w88Var.P1(kh6.M0(R.string.AppName, null), tL_error.text);
                    }
                    w88Var.Q1(true, false);
                    break;
                }
            case 1:
                m88 m88Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    m88Var2.e.K = password;
                    TwoStepVerificationActivity.f0(password);
                    m88Var2.b();
                    break;
                }
                break;
            default:
                m88 m88Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    m88Var3.e.K = password2;
                    TwoStepVerificationActivity.f0(password2);
                    Utilities.e.b(new sj7(m88Var3, m88Var3.b, m88Var3.d, (byte) 24));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ k88(m88 m88Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = m88Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
