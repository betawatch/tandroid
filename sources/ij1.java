// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj1 b;

    public /* synthetic */ ij1(rj1 rj1Var, byte b) {
        this.a = b;
        this.b = rj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rj1 rj1Var = this.b;
        switch (b) {
            case 0:
                rj1Var.m0(true);
                break;
            case 1:
                rj1Var.l0 = true;
                rj1Var.n0();
                break;
            case 2:
                rj1Var.E = null;
                rj1Var.F = null;
                rj1Var.n0 = null;
                rj1Var.o0 = null;
                rj1Var.q0 = null;
                rj1Var.p0 = null;
                rj1Var.r0 = 0.0d;
                rj1Var.j0(false, true);
                rj1Var.f.n(null, null, rj1Var.w, null);
                rj1Var.n.setAnimation(rj1Var.L);
                rj1Var.L.I(0);
                break;
            default:
                rj1Var.l0 = true;
                if (rj1Var.y.length() > 0) {
                    rj1Var.e0(rj1Var.y.getText().toString());
                }
                rj1Var.n0();
                break;
        }
    }
}
