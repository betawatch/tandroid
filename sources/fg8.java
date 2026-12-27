// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg8 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ fg8(hg8 hg8Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = hg8Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hg8 hg8Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                rg8 rg8Var = hg8Var.e;
                if (tLObject instanceof Vector) {
                    rg8Var.H = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        rg8Var.H.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    hg8Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dl.u0(rg8Var.getParentActivity(), oo6.M0(2131743269, null), true);
                    } else {
                        rg8Var.X1(oo6.M0(R.string.AppName, null), tL_error.text);
                    }
                    rg8Var.Y1(true, false);
                    break;
                }
            case 1:
                hg8 hg8Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    hg8Var2.e.N = password;
                    TwoStepVerificationActivity.n0(password);
                    hg8Var2.b();
                    break;
                }
                break;
            default:
                hg8 hg8Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    hg8Var3.e.N = password2;
                    TwoStepVerificationActivity.n0(password2);
                    Utilities.e.b(new h98((Object) hg8Var3, (Object) hg8Var3.b, (Object) hg8Var3.d, (byte) 3));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fg8(hg8 hg8Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = hg8Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
