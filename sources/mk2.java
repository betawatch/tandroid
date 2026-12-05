// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mk2 implements dua {
    public final /* synthetic */ kk2 a;
    public final /* synthetic */ ok2 b;

    public mk2(ok2 ok2Var, kk2 kk2Var) {
        this.b = ok2Var;
        this.a = kk2Var;
    }

    @Override // dua
    public final void l(int i) {
        ok2 ok2Var = this.b;
        ok2Var.p1 = i;
        ok2Var.z0(true);
    }

    @Override // dua
    public final void p() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        kk2 kk2Var = this.a;
        kk2Var.z(0 - kk2Var.getScrollX(), measuredHeight - kk2Var.getScrollY(), false);
    }
}
