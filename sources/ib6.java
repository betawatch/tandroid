// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ib6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pb6 b;

    public /* synthetic */ ib6(pb6 pb6Var, byte b) {
        this.a = b;
        this.b = pb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pb6 pb6Var = this.b;
        switch (b) {
            case 0:
                v11.u(pb6Var.getParentActivity(), kh6.M0(2131745820, null));
                break;
            case 1:
                pb6Var.r.d.requestFocus();
                bm.H3(pb6Var.r.d);
                break;
            default:
                pb6Var.r.d.clearFocus();
                bm.w1(pb6Var.r.d);
                break;
        }
    }
}
