// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y15 b;

    public /* synthetic */ r15(y15 y15Var, byte b) {
        this.a = b;
        this.b = y15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y15 y15Var = this.b;
        switch (b) {
            case 0:
                mdd mddVar = y15Var.m1;
                ac2 ac2Var = y15Var.l1;
                if (ac2Var != null) {
                    ac2Var.d();
                }
                w15 w15Var = y15Var.x1;
                if (w15Var != null) {
                    w15Var.setTranslationY(-mddVar.d());
                }
                jo joVar = y15Var.r1;
                if (joVar != null) {
                    joVar.setTranslationY(-mddVar.d());
                }
                y15Var.y0();
                break;
            case 1:
                y15Var.x1.performClick();
                break;
            case 2:
                y15Var.n1.o1();
                break;
            default:
                y15Var.dismiss();
                break;
        }
    }
}
