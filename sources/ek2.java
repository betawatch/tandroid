// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ek2 implements tpa {
    public final /* synthetic */ ck2 a;
    public final /* synthetic */ gk2 b;

    public ek2(gk2 gk2Var, ck2 ck2Var) {
        this.b = gk2Var;
        this.a = ck2Var;
    }

    @Override // tpa
    public final void l(int i) {
        gk2 gk2Var = this.b;
        gk2Var.t1 = i;
        gk2Var.F0(true);
    }

    @Override // tpa
    public final void n() {
        int measuredHeight = this.b.n1.getMeasuredHeight();
        ck2 ck2Var = this.a;
        ck2Var.z(0 - ck2Var.getScrollX(), measuredHeight - ck2Var.getScrollY(), false);
    }
}
