// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                tbd tbdVar = j15Var.m1;
                wb2 wb2Var = j15Var.l1;
                if (wb2Var != null) {
                    wb2Var.d();
                }
                h15 h15Var = j15Var.x1;
                if (h15Var != null) {
                    h15Var.setTranslationY(-tbdVar.d());
                }
                io ioVar = j15Var.r1;
                if (ioVar != null) {
                    ioVar.setTranslationY(-tbdVar.d());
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
