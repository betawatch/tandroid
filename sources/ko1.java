// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko1 implements vl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ ko1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // vl7
    public final void a(int i) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                if (gw1Var.getParentActivity() != null && gw1Var.fragmentView != null && i > 0) {
                    m41.b0(gw1Var).m(l41.r, i, 0, 0, gw1Var.Ga).j();
                    break;
                }
                break;
            case 1:
                gw1 gw1Var2 = this.b;
                if (i != 0) {
                    gw1Var2.k(i, 0, false, 0, true, 0);
                    break;
                } else {
                    gw1Var2.E6 = false;
                    gw1Var2.T9();
                    break;
                }
            default:
                if (i != 0) {
                    gw1Var.finishFragment();
                    break;
                } else {
                    gw1Var.Ad(true);
                    break;
                }
        }
    }
}
