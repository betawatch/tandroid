// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co1 implements hh7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ co1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // hh7
    public final void a(int i) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                if (zv1Var.getParentActivity() != null && zv1Var.fragmentView != null && i > 0) {
                    d41.b0(zv1Var).m(c41.r, i, 0, 0, zv1Var.Ca).j();
                    break;
                }
                break;
            case 1:
                zv1 zv1Var2 = this.b;
                if (i != 0) {
                    zv1Var2.J(i, 0, 0, 0, false, true);
                    break;
                } else {
                    zv1Var2.E6 = false;
                    zv1Var2.X9();
                    break;
                }
            default:
                if (i != 0) {
                    zv1Var.finishFragment();
                    break;
                } else {
                    zv1Var.Ad(true);
                    break;
                }
        }
    }
}
