// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uj1 b;

    public /* synthetic */ lj1(uj1 uj1Var, byte b) {
        this.a = b;
        this.b = uj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uj1 uj1Var = this.b;
        switch (b) {
            case 0:
                uj1Var.y = null;
                uj1Var.H = null;
                uj1Var.p0 = null;
                uj1Var.q0 = null;
                uj1Var.s0 = null;
                uj1Var.r0 = null;
                uj1Var.t0 = 0.0d;
                uj1Var.q0(false, true);
                uj1Var.e.m(null, null, uj1Var.s, null);
                uj1Var.h.setAnimation(uj1Var.N);
                uj1Var.N.I(0);
                break;
            case 1:
                uj1Var.n0 = true;
                uj1Var.u0();
                break;
            case 2:
                uj1Var.t0(false);
                w7f w7fVar = uj1Var.x0;
                if (w7fVar != null) {
                    w7fVar.a(uj1Var, Long.valueOf(uj1Var.m0));
                    break;
                }
                break;
            case 3:
                uj1Var.t0(false);
                w7f w7fVar2 = uj1Var.x0;
                if (w7fVar2 != null) {
                    w7fVar2.a(uj1Var, Long.valueOf(uj1Var.m0));
                    break;
                }
                break;
            case 4:
                uj1Var.t0(true);
                break;
            default:
                uj1Var.n0 = true;
                if (uj1Var.x.length() > 0) {
                    uj1Var.k0(uj1Var.x.getText().toString());
                }
                uj1Var.u0();
                break;
        }
    }
}
