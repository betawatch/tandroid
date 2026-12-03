// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class do1 implements ij7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ do1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // ij7
    public final void a(int i) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                if (bw1Var.getParentActivity() != null && bw1Var.fragmentView != null && i > 0) {
                    b41.b0(bw1Var).m(a41.r, i, 0, 0, bw1Var.Da).j();
                    break;
                }
                break;
            case 1:
                bw1 bw1Var2 = this.b;
                if (i != 0) {
                    bw1Var2.k(i, 0, false, 0, true, 0);
                    break;
                } else {
                    bw1Var2.E6 = false;
                    bw1Var2.W9();
                    break;
                }
            default:
                if (i != 0) {
                    bw1Var.finishFragment();
                    break;
                } else {
                    bw1Var.zd(true);
                    break;
                }
        }
    }
}
