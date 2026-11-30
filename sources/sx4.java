// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zx4 b;

    public /* synthetic */ sx4(zx4 zx4Var, byte b) {
        this.a = b;
        this.b = zx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zx4 zx4Var = this.b;
        switch (b) {
            case 0:
                k7d k7dVar = zx4Var.q1;
                ha2 ha2Var = zx4Var.p1;
                if (ha2Var != null) {
                    ha2Var.d();
                }
                xx4 xx4Var = zx4Var.B1;
                if (xx4Var != null) {
                    xx4Var.setTranslationY(-k7dVar.d());
                }
                in inVar = zx4Var.v1;
                if (inVar != null) {
                    inVar.setTranslationY(-k7dVar.d());
                }
                zx4Var.E0();
                break;
            case 1:
                zx4Var.B1.performClick();
                break;
            case 2:
                zx4Var.r1.p1();
                break;
            default:
                zx4Var.dismiss();
                break;
        }
    }
}
