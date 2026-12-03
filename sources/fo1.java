// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo1 implements ij7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;

    public /* synthetic */ fo1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override // ij7
    public final void a(int i) {
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                if (cw1Var.getParentActivity() != null && cw1Var.fragmentView != null && i > 0) {
                    c41.b0(cw1Var).m(b41.r, i, 0, 0, cw1Var.Da).j();
                    break;
                }
                break;
            case 1:
                cw1 cw1Var2 = this.b;
                if (i != 0) {
                    cw1Var2.k(i, 0, false, 0, true, 0);
                    break;
                } else {
                    cw1Var2.E6 = false;
                    cw1Var2.W9();
                    break;
                }
            default:
                if (i != 0) {
                    cw1Var.finishFragment();
                    break;
                } else {
                    cw1Var.zd(true);
                    break;
                }
        }
    }
}
