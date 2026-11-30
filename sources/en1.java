// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en1 implements oh7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ en1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override // oh7
    public final void a(int i) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                if (cv1Var.getParentActivity() != null && cv1Var.fragmentView != null && i > 0) {
                    e31.b0(cv1Var).m(d31.r, i, 0, 0, cv1Var.Da).j();
                    break;
                }
                break;
            case 1:
                cv1 cv1Var2 = this.b;
                if (i != 0) {
                    cv1Var2.I(i, 0, 0, 0, false, true);
                    break;
                } else {
                    cv1Var2.E6 = false;
                    cv1Var2.V9();
                    break;
                }
            default:
                if (i != 0) {
                    cv1Var.finishFragment();
                    break;
                } else {
                    cv1Var.yd(true);
                    break;
                }
        }
    }
}
