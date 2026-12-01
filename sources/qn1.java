// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn1 implements pi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ qn1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // pi7
    public final void a(int i) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                if (ov1Var.getParentActivity() != null && ov1Var.fragmentView != null && i > 0) {
                    p31.b0(ov1Var).m(o31.r, i, 0, 0, ov1Var.Da).j();
                    break;
                }
                break;
            case 1:
                ov1 ov1Var2 = this.b;
                if (i != 0) {
                    ov1Var2.J(i, 0, 0, 0, false, true);
                    break;
                } else {
                    ov1Var2.E6 = false;
                    ov1Var2.V9();
                    break;
                }
            default:
                if (i != 0) {
                    ov1Var.finishFragment();
                    break;
                } else {
                    ov1Var.xd(true);
                    break;
                }
        }
    }
}
