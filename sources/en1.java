// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en1 implements lg7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ en1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override // lg7
    public final void a(int i) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                if (cv1Var.getParentActivity() != null && cv1Var.fragmentView != null && i > 0) {
                    e31.b0(cv1Var).m(d31.r, i, 0, 0, cv1Var.Ca).j();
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
                    cv1Var2.W9();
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
