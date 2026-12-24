// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class go1 implements xm7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ go1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // xm7
    public final void a(int i) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                if (zv1Var.getParentActivity() != null && zv1Var.fragmentView != null && i > 0) {
                    j41.b0(zv1Var).m(i41.r, i, 0, 0, zv1Var.Ia).j();
                    break;
                }
                break;
            case 1:
                zv1 zv1Var2 = this.b;
                if (i != 0) {
                    zv1Var2.k(i, 0, false, 0, true, 0);
                    break;
                } else {
                    zv1Var2.F6 = false;
                    zv1Var2.V9();
                    break;
                }
            default:
                if (i != 0) {
                    zv1Var.finishFragment();
                    break;
                } else {
                    zv1Var.Ed(true);
                    break;
                }
        }
    }
}
