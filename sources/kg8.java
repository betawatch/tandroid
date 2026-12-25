// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg8 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ kg8(mg8 mg8Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = mg8Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                mg8 mg8Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                wg8 wg8Var = mg8Var.e;
                if (tLObject instanceof Vector) {
                    wg8Var.H = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        wg8Var.H.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    mg8Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        el.u0(wg8Var.getParentActivity(), uo6.M0(2131743269, null), true);
                    } else {
                        wg8Var.X1(uo6.M0(R.string.AppName, null), tL_error.text);
                    }
                    wg8Var.Y1(true, false);
                    break;
                }
            case 1:
                mg8 mg8Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    mg8Var2.e.N = password;
                    TwoStepVerificationActivity.m0(password);
                    mg8Var2.b();
                    break;
                }
                break;
            default:
                mg8 mg8Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    mg8Var3.e.N = password2;
                    TwoStepVerificationActivity.m0(password2);
                    Utilities.e.b(new m98((Object) mg8Var3, (Object) mg8Var3.b, (Object) mg8Var3.d, (byte) 3));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ kg8(mg8 mg8Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = mg8Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
