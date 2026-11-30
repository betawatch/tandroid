// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class cy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy8 b;

    public /* synthetic */ cy8(iy8 iy8Var, byte b) {
        this.a = b;
        this.b = iy8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iy8 iy8Var = this.b;
        switch (b) {
            case 0:
                iy8Var.e0 = true;
                break;
            case 1:
                iy8Var.v();
                break;
            default:
                if (!iy8Var.k0) {
                    av6 av6Var = iy8Var.J;
                    av6Var.getClass();
                    av6Var.f(iy8Var);
                    break;
                }
                break;
        }
    }
}
