// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db8 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ bb8(db8 db8Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = db8Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                db8 db8Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                mb8 mb8Var = db8Var.e;
                if (tLObject instanceof Vector) {
                    mb8Var.H = new r5d();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        mb8Var.H.values.add((xpc) vector.objects.get(i));
                    }
                    db8Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        qk.u0(mb8Var.getParentActivity(), fj6.M0(2131743235, null), true);
                    } else {
                        mb8Var.X1(fj6.M0(R.string.AppName, null), tL_error.text);
                    }
                    mb8Var.Y1(true, false);
                    break;
                }
            case 1:
                db8 db8Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    j6d j6dVar = (j6d) tLObject2;
                    db8Var2.e.N = j6dVar;
                    TwoStepVerificationActivity.n0(j6dVar);
                    db8Var2.b();
                    break;
                }
                break;
            default:
                db8 db8Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    j6d j6dVar2 = (j6d) tLObject3;
                    db8Var3.e.N = j6dVar2;
                    TwoStepVerificationActivity.n0(j6dVar2);
                    Utilities.e.b(new s28((Object) db8Var3, (Object) db8Var3.b, (Object) db8Var3.d, (byte) 6));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ bb8(db8 db8Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = db8Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
