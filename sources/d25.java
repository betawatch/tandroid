// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k25 b;

    public /* synthetic */ d25(k25 k25Var, byte b) {
        this.a = b;
        this.b = k25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k25 k25Var = this.b;
        switch (b) {
            case 0:
                jhd jhdVar = k25Var.m1;
                zb2 zb2Var = k25Var.l1;
                if (zb2Var != null) {
                    zb2Var.d();
                }
                i25 i25Var = k25Var.x1;
                if (i25Var != null) {
                    i25Var.setTranslationY(-jhdVar.d());
                }
                jo joVar = k25Var.r1;
                if (joVar != null) {
                    joVar.setTranslationY(-jhdVar.d());
                }
                k25Var.z0();
                break;
            case 1:
                k25Var.x1.performClick();
                break;
            case 2:
                k25Var.n1.p1();
                break;
            default:
                k25Var.dismiss();
                break;
        }
    }
}
