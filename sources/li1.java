// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui1 b;

    public /* synthetic */ li1(ui1 ui1Var, byte b) {
        this.a = b;
        this.b = ui1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ui1 ui1Var = this.b;
        switch (b) {
            case 0:
                ui1Var.m0(true);
                break;
            case 1:
                ui1Var.l0 = true;
                ui1Var.n0();
                break;
            case 2:
                ui1Var.E = null;
                ui1Var.F = null;
                ui1Var.n0 = null;
                ui1Var.o0 = null;
                ui1Var.q0 = null;
                ui1Var.p0 = null;
                ui1Var.r0 = 0.0d;
                ui1Var.j0(false, true);
                ui1Var.f.n(null, null, ui1Var.w, null);
                ui1Var.n.setAnimation(ui1Var.L);
                ui1Var.L.H(0);
                break;
            default:
                ui1Var.l0 = true;
                if (ui1Var.y.length() > 0) {
                    ui1Var.e0(ui1Var.y.getText().toString());
                }
                ui1Var.n0();
                break;
        }
    }
}
