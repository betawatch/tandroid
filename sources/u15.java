// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b25 b;

    public /* synthetic */ u15(b25 b25Var, byte b) {
        this.a = b;
        this.b = b25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b25 b25Var = this.b;
        switch (b) {
            case 0:
                xdd xddVar = b25Var.m1;
                ac2 ac2Var = b25Var.l1;
                if (ac2Var != null) {
                    ac2Var.d();
                }
                z15 z15Var = b25Var.x1;
                if (z15Var != null) {
                    z15Var.setTranslationY(-xddVar.d());
                }
                jo joVar = b25Var.r1;
                if (joVar != null) {
                    joVar.setTranslationY(-xddVar.d());
                }
                b25Var.y0();
                break;
            case 1:
                b25Var.x1.performClick();
                break;
            case 2:
                b25Var.n1.o1();
                break;
            default:
                b25Var.dismiss();
                break;
        }
    }
}
