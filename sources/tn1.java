// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn1 implements pi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;

    public /* synthetic */ tn1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override // pi7
    public final void a(int i) {
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                if (wu1Var.getParentActivity() != null && wu1Var.fragmentView != null && i > 0) {
                    j41.b0(wu1Var).m(i41.r, i, 0, 0, wu1Var.Na).j();
                    break;
                }
                break;
            case 1:
                wu1 wu1Var2 = this.b;
                if (i != 0) {
                    wu1Var2.k(i, 0, false, 0, true, 0);
                    break;
                } else {
                    wu1Var2.J6 = false;
                    wu1Var2.ha();
                    break;
                }
            default:
                if (i != 0) {
                    wu1Var.finishFragment();
                    break;
                } else {
                    wu1Var.Ud(true);
                    break;
                }
        }
    }
}
