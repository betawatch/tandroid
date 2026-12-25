// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq1 implements js7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;

    public /* synthetic */ bq1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override // js7
    public final void a(int i) {
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                if (wx1Var.getParentActivity() != null && wx1Var.fragmentView != null && i > 0) {
                    b61.b0(wx1Var).m(a61.r, i, 0, 0, wx1Var.Ma).j();
                    break;
                }
                break;
            case 1:
                wx1 wx1Var2 = this.b;
                if (i != 0) {
                    wx1Var2.l(i, 0, false, 0, true, 0);
                    break;
                } else {
                    wx1Var2.I6 = false;
                    wx1Var2.ea();
                    break;
                }
            default:
                if (i != 0) {
                    wx1Var.finishFragment();
                    break;
                } else {
                    wx1Var.Od(true);
                    break;
                }
        }
    }
}
