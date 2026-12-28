// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l98 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ j98(l98 l98Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = l98Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                l98 l98Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                u98 u98Var = l98Var.e;
                if (tLObject instanceof Vector) {
                    u98Var.H = new x2d();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        u98Var.H.values.add((fnc) vector.objects.get(i));
                    }
                    l98Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        qk.u0(u98Var.getParentActivity(), ki6.M0(2131743269, null), true);
                    } else {
                        u98Var.X1(ki6.M0(R.string.AppName, null), tL_error.text);
                    }
                    u98Var.Y1(true, false);
                    break;
                }
            case 1:
                l98 l98Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    p3d p3dVar = (p3d) tLObject2;
                    l98Var2.e.N = p3dVar;
                    TwoStepVerificationActivity.n0(p3dVar);
                    l98Var2.b();
                    break;
                }
                break;
            default:
                l98 l98Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    p3d p3dVar2 = (p3d) tLObject3;
                    l98Var3.e.N = p3dVar2;
                    TwoStepVerificationActivity.n0(p3dVar2);
                    Utilities.e.b(new o28((Object) l98Var3, (Object) l98Var3.b, (Object) l98Var3.d, (byte) 3));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ j98(l98 l98Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = l98Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
