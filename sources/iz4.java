// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz4 b;

    public /* synthetic */ iz4(pz4 pz4Var, byte b) {
        this.a = b;
        this.b = pz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pz4 pz4Var = this.b;
        switch (b) {
            case 0:
                n9d n9dVar = pz4Var.m1;
                ob2 ob2Var = pz4Var.l1;
                if (ob2Var != null) {
                    ob2Var.d();
                }
                nz4 nz4Var = pz4Var.x1;
                if (nz4Var != null) {
                    nz4Var.setTranslationY(-n9dVar.d());
                }
                un unVar = pz4Var.r1;
                if (unVar != null) {
                    unVar.setTranslationY(-n9dVar.d());
                }
                pz4Var.y0();
                break;
            case 1:
                pz4Var.x1.performClick();
                break;
            case 2:
                pz4Var.n1.p1();
                break;
            default:
                pz4Var.dismiss();
                break;
        }
    }
}
