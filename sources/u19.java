// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z19 b;

    public /* synthetic */ u19(z19 z19Var, byte b) {
        this.a = b;
        this.b = z19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z19 z19Var = this.b;
        switch (b) {
            case 0:
                if (z19Var.h == null && z19Var.d != null && !z19Var.isFinished && z19Var.getParentActivity() != null) {
                    z19Var.e0(z19Var.d.H0(), 0.0f, true);
                    z19Var.h.setVisibility(4);
                    wy3 wy3Var = z19Var.y;
                    if (wy3Var != null) {
                        wy3Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                wy3 wy3Var2 = z19Var.y;
                if (wy3Var2 != null) {
                    wy3Var2.invalidate();
                }
                z19Var.l0();
                break;
            default:
                z19Var.j0();
                break;
        }
    }
}
