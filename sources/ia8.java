// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ia8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa8 b;

    public /* synthetic */ ia8(sa8 sa8Var, byte b) {
        this.a = b;
        this.b = sa8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sa8 sa8Var = this.b;
        switch (b) {
            case 0:
                ya8 ya8Var = sa8Var.x;
                ta8 ta8Var = ya8Var.G1;
                if (ta8Var != null) {
                    ohb ohbVar = ((fhb) ta8Var).d;
                    ohbVar.Z0 = false;
                    ohbVar.U();
                }
                ya8Var.c1(false);
                ya8Var.X2 = true;
                ya8Var.A0.E(true);
                break;
            case 1:
                ya8 ya8Var2 = sa8Var.x;
                ya8Var2.J3 = true;
                ya8Var2.setActive(false);
                break;
            case 2:
                ya8 ya8Var3 = sa8Var.x;
                ya8Var3.J3 = true;
                ya8Var3.setActive(false);
                break;
            default:
                ((fhb) sa8Var.x.G1).g(false);
                break;
        }
    }
}
