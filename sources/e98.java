// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o98 b;

    public /* synthetic */ e98(o98 o98Var, byte b) {
        this.a = b;
        this.b = o98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                t98 t98Var = o98Var.x;
                p98 p98Var = t98Var.G1;
                if (p98Var != null) {
                    jgb jgbVar = ((agb) p98Var).d;
                    jgbVar.Z0 = false;
                    jgbVar.U();
                }
                t98Var.c1(false);
                t98Var.X2 = true;
                t98Var.A0.E(true);
                break;
            case 1:
                t98 t98Var2 = o98Var.x;
                t98Var2.J3 = true;
                t98Var2.setActive(false);
                break;
            case 2:
                t98 t98Var3 = o98Var.x;
                t98Var3.J3 = true;
                t98Var3.setActive(false);
                break;
            default:
                ((agb) o98Var.x.G1).g(false);
                break;
        }
    }
}
