// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do1 implements tj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ do1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // tj7
    public final void a(int i) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                if (bw1Var.getParentActivity() != null && bw1Var.fragmentView != null && i > 0) {
                    c41.b0(bw1Var).m(b41.r, i, 0, 0, bw1Var.Da).j();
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
                    bw1Var.Ad(true);
                    break;
                }
        }
    }
}
