// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz4 b;

    public /* synthetic */ kz4(rz4 rz4Var, byte b) {
        this.a = b;
        this.b = rz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                n9d n9dVar = rz4Var.m1;
                pb2 pb2Var = rz4Var.l1;
                if (pb2Var != null) {
                    pb2Var.d();
                }
                pz4 pz4Var = rz4Var.x1;
                if (pz4Var != null) {
                    pz4Var.setTranslationY(-n9dVar.d());
                }
                vn vnVar = rz4Var.r1;
                if (vnVar != null) {
                    vnVar.setTranslationY(-n9dVar.d());
                }
                rz4Var.y0();
                break;
            case 1:
                rz4Var.x1.performClick();
                break;
            case 2:
                rz4Var.n1.o1();
                break;
            default:
                rz4Var.dismiss();
                break;
        }
    }
}
