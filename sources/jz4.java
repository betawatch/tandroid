// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qz4 b;

    public /* synthetic */ jz4(qz4 qz4Var, byte b) {
        this.a = b;
        this.b = qz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qz4 qz4Var = this.b;
        switch (b) {
            case 0:
                o9d o9dVar = qz4Var.m1;
                ob2 ob2Var = qz4Var.l1;
                if (ob2Var != null) {
                    ob2Var.d();
                }
                oz4 oz4Var = qz4Var.x1;
                if (oz4Var != null) {
                    oz4Var.setTranslationY(-o9dVar.d());
                }
                un unVar = qz4Var.r1;
                if (unVar != null) {
                    unVar.setTranslationY(-o9dVar.d());
                }
                qz4Var.y0();
                break;
            case 1:
                qz4Var.x1.performClick();
                break;
            case 2:
                qz4Var.n1.p1();
                break;
            default:
                qz4Var.dismiss();
                break;
        }
    }
}
