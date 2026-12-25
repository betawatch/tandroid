// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ln2 implements l5b {
    public final /* synthetic */ jn2 a;
    public final /* synthetic */ nn2 b;

    public ln2(nn2 nn2Var, jn2 jn2Var) {
        this.b = nn2Var;
        this.a = jn2Var;
    }

    @Override // l5b
    public final void j(int i) {
        nn2 nn2Var = this.b;
        nn2Var.s1 = i;
        nn2Var.A0(true);
    }

    @Override // l5b
    public final void o() {
        int measuredHeight = this.b.m1.getMeasuredHeight();
        jn2 jn2Var = this.a;
        jn2Var.z(0 - jn2Var.getScrollX(), measuredHeight - jn2Var.getScrollY(), false);
    }
}
