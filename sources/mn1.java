// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn1 implements ag7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ mn1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // ag7
    public final void a(int i) {
        byte b = this.a;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                if (ku1Var.getParentActivity() != null && ku1Var.fragmentView != null && i > 0) {
                    d41.b0(ku1Var).m(c41.r, i, 0, 0, ku1Var.Na).j();
                    break;
                }
                break;
            case 1:
                ku1 ku1Var2 = this.b;
                if (i != 0) {
                    ku1Var2.m(i, 0, false, 0, true, 0);
                    break;
                } else {
                    ku1Var2.J6 = false;
                    ku1Var2.ha();
                    break;
                }
            default:
                if (i != 0) {
                    ku1Var.finishFragment();
                    break;
                } else {
                    ku1Var.Ud(true);
                    break;
                }
        }
    }
}
