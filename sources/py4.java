// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class py4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wy4 b;

    public /* synthetic */ py4(wy4 wy4Var, byte b) {
        this.a = b;
        this.b = wy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wy4 wy4Var = this.b;
        switch (b) {
            case 0:
                o8d o8dVar = wy4Var.m1;
                bb2 bb2Var = wy4Var.l1;
                if (bb2Var != null) {
                    bb2Var.d();
                }
                uy4 uy4Var = wy4Var.x1;
                if (uy4Var != null) {
                    uy4Var.setTranslationY(-o8dVar.d());
                }
                hn hnVar = wy4Var.r1;
                if (hnVar != null) {
                    hnVar.setTranslationY(-o8dVar.d());
                }
                wy4Var.y0();
                break;
            case 1:
                wy4Var.x1.performClick();
                break;
            case 2:
                wy4Var.n1.p1();
                break;
            default:
                wy4Var.dismiss();
                break;
        }
    }
}
