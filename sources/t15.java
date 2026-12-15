// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a25 b;

    public /* synthetic */ t15(a25 a25Var, byte b) {
        this.a = b;
        this.b = a25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a25 a25Var = this.b;
        switch (b) {
            case 0:
                vdd vddVar = a25Var.m1;
                ac2 ac2Var = a25Var.l1;
                if (ac2Var != null) {
                    ac2Var.d();
                }
                y15 y15Var = a25Var.x1;
                if (y15Var != null) {
                    y15Var.setTranslationY(-vddVar.d());
                }
                jo joVar = a25Var.r1;
                if (joVar != null) {
                    joVar.setTranslationY(-vddVar.d());
                }
                a25Var.y0();
                break;
            case 1:
                a25Var.x1.performClick();
                break;
            case 2:
                a25Var.n1.o1();
                break;
            default:
                a25Var.dismiss();
                break;
        }
    }
}
