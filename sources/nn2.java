// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nn2 implements k6b {
    public final /* synthetic */ ln2 a;
    public final /* synthetic */ pn2 b;

    public nn2(pn2 pn2Var, ln2 ln2Var) {
        this.b = pn2Var;
        this.a = ln2Var;
    }

    @Override // k6b
    public final void j(int i) {
        pn2 pn2Var = this.b;
        pn2Var.s1 = i;
        pn2Var.A0(true);
    }

    @Override // k6b
    public final void o() {
        int measuredHeight = this.b.m1.getMeasuredHeight();
        ln2 ln2Var = this.a;
        ln2Var.z(0 - ln2Var.getScrollX(), measuredHeight - ln2Var.getScrollY(), false);
    }
}
