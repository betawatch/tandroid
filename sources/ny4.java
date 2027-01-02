// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy4 b;

    public /* synthetic */ ny4(uy4 uy4Var, byte b) {
        this.a = b;
        this.b = uy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uy4 uy4Var = this.b;
        switch (b) {
            case 0:
                vbg vbgVar = uy4Var.q1;
                r92 r92Var = uy4Var.p1;
                if (r92Var != null) {
                    r92Var.d();
                }
                sy4 sy4Var = uy4Var.B1;
                if (sy4Var != null) {
                    sy4Var.setTranslationY(-vbgVar.d());
                }
                xo xoVar = uy4Var.v1;
                if (xoVar != null) {
                    xoVar.setTranslationY(-vbgVar.d());
                }
                uy4Var.z0();
                break;
            case 1:
                uy4Var.B1.performClick();
                break;
            case 2:
                uy4Var.r1.w1();
                break;
            default:
                uy4Var.dismiss();
                break;
        }
    }
}
