// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh8 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ kh8(mh8 mh8Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = mh8Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                mh8 mh8Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                wh8 wh8Var = mh8Var.e;
                if (tLObject instanceof Vector) {
                    wh8Var.H = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        wh8Var.H.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    mh8Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        el.u0(wh8Var.getParentActivity(), xo6.M0(2131743266, null), true);
                    } else {
                        wh8Var.X1(xo6.M0(R.string.AppName, null), tL_error.text);
                    }
                    wh8Var.Y1(true, false);
                    break;
                }
            case 1:
                mh8 mh8Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    mh8Var2.e.N = password;
                    TwoStepVerificationActivity.m0(password);
                    mh8Var2.b();
                    break;
                }
                break;
            default:
                mh8 mh8Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    mh8Var3.e.N = password2;
                    TwoStepVerificationActivity.m0(password2);
                    Utilities.e.b(new r98((Object) mh8Var3, (Object) mh8Var3.b, (Object) mh8Var3.d, (byte) 4));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ kh8(mh8 mh8Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = mh8Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
