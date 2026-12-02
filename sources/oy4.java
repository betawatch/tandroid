// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy4 b;

    public /* synthetic */ oy4(vy4 vy4Var, byte b) {
        this.a = b;
        this.b = vy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vy4 vy4Var = this.b;
        switch (b) {
            case 0:
                p8d p8dVar = vy4Var.m1;
                bb2 bb2Var = vy4Var.l1;
                if (bb2Var != null) {
                    bb2Var.d();
                }
                ty4 ty4Var = vy4Var.x1;
                if (ty4Var != null) {
                    ty4Var.setTranslationY(-p8dVar.d());
                }
                hn hnVar = vy4Var.r1;
                if (hnVar != null) {
                    hnVar.setTranslationY(-p8dVar.d());
                }
                vy4Var.y0();
                break;
            case 1:
                vy4Var.x1.performClick();
                break;
            case 2:
                vy4Var.n1.p1();
                break;
            default:
                vy4Var.dismiss();
                break;
        }
    }
}
