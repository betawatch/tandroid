// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz4 b;

    public /* synthetic */ sz4(zz4 zz4Var, byte b) {
        this.a = b;
        this.b = zz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zz4 zz4Var = this.b;
        switch (b) {
            case 0:
                cbd cbdVar = zz4Var.m1;
                ob2 ob2Var = zz4Var.l1;
                if (ob2Var != null) {
                    ob2Var.d();
                }
                xz4 xz4Var = zz4Var.x1;
                if (xz4Var != null) {
                    xz4Var.setTranslationY(-cbdVar.d());
                }
                vn vnVar = zz4Var.r1;
                if (vnVar != null) {
                    vnVar.setTranslationY(-cbdVar.d());
                }
                zz4Var.y0();
                break;
            case 1:
                zz4Var.x1.performClick();
                break;
            case 2:
                zz4Var.n1.o1();
                break;
            default:
                zz4Var.dismiss();
                break;
        }
    }
}
