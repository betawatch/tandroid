// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo1 implements vm7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ oo1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // vm7
    public final void a(int i) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                if (yv1Var.getParentActivity() != null && yv1Var.fragmentView != null && i > 0) {
                    v41.b0(yv1Var).m(u41.r, i, 0, 0, yv1Var.Na).j();
                    break;
                }
                break;
            case 1:
                yv1 yv1Var2 = this.b;
                if (i != 0) {
                    yv1Var2.l(i, 0, false, 0, true, 0);
                    break;
                } else {
                    yv1Var2.J6 = false;
                    yv1Var2.ha();
                    break;
                }
            default:
                if (i != 0) {
                    yv1Var.finishFragment();
                    break;
                } else {
                    yv1Var.Ud(true);
                    break;
                }
        }
    }
}
