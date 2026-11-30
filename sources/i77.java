// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x77 b;

    public /* synthetic */ i77(x77 x77Var, byte b) {
        this.a = b;
        this.b = x77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        x77 x77Var = this.b;
        switch (b) {
            case 0:
                x77Var.l();
                break;
            case 1:
                x77Var.getClass();
                yra.f(false);
                yra yraVar = x77Var.i0;
                if (yraVar != null) {
                    yraVar.b(x77Var.F);
                }
                gl.d3(new i77(x77Var, b2));
                break;
            case 2:
                yra.f(false);
                yra yraVar2 = x77Var.i0;
                if (yraVar2 != null) {
                    yraVar2.b(x77Var.F);
                }
                gl.d3(new i77(x77Var, (byte) 3));
                break;
            default:
                x77Var.k();
                break;
        }
    }
}
