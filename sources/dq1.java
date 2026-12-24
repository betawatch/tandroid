// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq1 implements xs7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;

    public /* synthetic */ dq1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override // xs7
    public final void a(int i) {
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                if (yx1Var.getParentActivity() != null && yx1Var.fragmentView != null && i > 0) {
                    d61.b0(yx1Var).m(c61.r, i, 0, 0, yx1Var.Ma).j();
                    break;
                }
                break;
            case 1:
                yx1 yx1Var2 = this.b;
                if (i != 0) {
                    yx1Var2.l(i, 0, false, 0, true, 0);
                    break;
                } else {
                    yx1Var2.I6 = false;
                    yx1Var2.da();
                    break;
                }
            default:
                if (i != 0) {
                    yx1Var.finishFragment();
                    break;
                } else {
                    yx1Var.Nd(true);
                    break;
                }
        }
    }
}
