// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo1 implements sk7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;

    public /* synthetic */ lo1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override // sk7
    public final void a(int i) {
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                if (hw1Var.getParentActivity() != null && hw1Var.fragmentView != null && i > 0) {
                    m41.b0(hw1Var).m(l41.r, i, 0, 0, hw1Var.Ha).j();
                    break;
                }
                break;
            case 1:
                hw1 hw1Var2 = this.b;
                if (i != 0) {
                    hw1Var2.k(i, 0, false, 0, true, 0);
                    break;
                } else {
                    hw1Var2.E6 = false;
                    hw1Var2.X9();
                    break;
                }
            default:
                if (i != 0) {
                    hw1Var.finishFragment();
                    break;
                } else {
                    hw1Var.Cd(true);
                    break;
                }
        }
    }
}
