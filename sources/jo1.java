// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo1 implements zj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ jo1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // zj7
    public final void a(int i) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                if (gw1Var.getParentActivity() != null && gw1Var.fragmentView != null && i > 0) {
                    h41.b0(gw1Var).m(g41.r, i, 0, 0, gw1Var.Da).j();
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
                    gw1Var2.W9();
                    break;
                }
            default:
                if (i != 0) {
                    gw1Var.finishFragment();
                    break;
                } else {
                    gw1Var.Bd(true);
                    break;
                }
        }
    }
}
