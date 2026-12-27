// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class en2 implements e5b {
    public final /* synthetic */ cn2 a;
    public final /* synthetic */ gn2 b;

    public en2(gn2 gn2Var, cn2 cn2Var) {
        this.b = gn2Var;
        this.a = cn2Var;
    }

    @Override // e5b
    public final void m(int i) {
        gn2 gn2Var = this.b;
        gn2Var.s1 = i;
        gn2Var.A0(true);
    }

    @Override // e5b
    public final void p() {
        int measuredHeight = this.b.m1.getMeasuredHeight();
        cn2 cn2Var = this.a;
        cn2Var.z(0 - cn2Var.getScrollX(), measuredHeight - cn2Var.getScrollY(), false);
    }
}
