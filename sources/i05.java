// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q05 b;

    public /* synthetic */ i05(q05 q05Var, byte b) {
        this.a = b;
        this.b = q05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q05 q05Var = this.b;
        switch (b) {
            case 0:
                ybg ybgVar = q05Var.q1;
                ma2 ma2Var = q05Var.p1;
                if (ma2Var != null) {
                    ma2Var.d();
                }
                o05 o05Var = q05Var.B1;
                if (o05Var != null) {
                    o05Var.setTranslationY(-ybgVar.d());
                }
                xo xoVar = q05Var.v1;
                if (xoVar != null) {
                    xoVar.setTranslationY(-ybgVar.d());
                }
                q05Var.y0();
                break;
            case 1:
                q05Var.B1.performClick();
                break;
            case 2:
                q05Var.r1.w1();
                break;
            default:
                q05Var.dismiss();
                break;
        }
    }
}
