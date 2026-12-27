// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fn2 implements d6b {
    public final /* synthetic */ dn2 a;
    public final /* synthetic */ hn2 b;

    public fn2(hn2 hn2Var, dn2 dn2Var) {
        this.b = hn2Var;
        this.a = dn2Var;
    }

    @Override // d6b
    public final void m(int i) {
        hn2 hn2Var = this.b;
        hn2Var.s1 = i;
        hn2Var.A0(true);
    }

    @Override // d6b
    public final void p() {
        int measuredHeight = this.b.m1.getMeasuredHeight();
        dn2 dn2Var = this.a;
        dn2Var.z(0 - dn2Var.getScrollX(), measuredHeight - dn2Var.getScrollY(), false);
    }
}
