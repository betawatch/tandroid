// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j15 b;

    public /* synthetic */ c15(j15 j15Var, byte b) {
        this.a = b;
        this.b = j15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j15 j15Var = this.b;
        switch (b) {
            case 0:
                bcd bcdVar = j15Var.m1;
                yb2 yb2Var = j15Var.l1;
                if (yb2Var != null) {
                    yb2Var.d();
                }
                h15 h15Var = j15Var.x1;
                if (h15Var != null) {
                    h15Var.setTranslationY(-bcdVar.d());
                }
                io ioVar = j15Var.r1;
                if (ioVar != null) {
                    ioVar.setTranslationY(-bcdVar.d());
                }
                j15Var.y0();
                break;
            case 1:
                j15Var.x1.performClick();
                break;
            case 2:
                j15Var.n1.o1();
                break;
            default:
                j15Var.dismiss();
                break;
        }
    }
}
