// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo1 implements fl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;

    public /* synthetic */ oo1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override // fl7
    public final void a(int i) {
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                if (kw1Var.getParentActivity() != null && kw1Var.fragmentView != null && i > 0) {
                    m41.b0(kw1Var).m(l41.r, i, 0, 0, kw1Var.Da).j();
                    break;
                }
                break;
            case 1:
                kw1 kw1Var2 = this.b;
                if (i != 0) {
                    kw1Var2.k(i, 0, false, 0, true, 0);
                    break;
                } else {
                    kw1Var2.E6 = false;
                    kw1Var2.W9();
                    break;
                }
            default:
                if (i != 0) {
                    kw1Var.finishFragment();
                    break;
                } else {
                    kw1Var.Bd(true);
                    break;
                }
        }
    }
}
