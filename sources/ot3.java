// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ot3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut3 b;

    public /* synthetic */ ot3(ut3 ut3Var, byte b) {
        this.a = b;
        this.b = ut3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ut3 ut3Var = this.b;
        switch (b) {
            case 0:
                ut3Var.b();
                break;
            case 1:
                ut3Var.e = false;
                rt3 rt3Var = ut3Var.s;
                if (rt3Var != null) {
                    rt3Var.a(true);
                    ut3Var.s = null;
                }
                tt3 tt3Var = ut3Var.n;
                if (tt3Var != null) {
                    tt3Var.a();
                }
                ut3Var.c = false;
                ut3Var.d();
                break;
            default:
                if (ut3Var.c && ut3Var.r != null) {
                    ut3Var.n.b(R.raw.error, 3500, ki6.N0("VideoConvertFail"));
                    ut3Var.c = false;
                    ut3Var.d();
                    break;
                }
                break;
        }
    }
}
