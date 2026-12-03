// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hv1 extends j11 {
    public final /* synthetic */ ld2 d;
    public final /* synthetic */ lv1 e;

    public hv1(lv1 lv1Var, ld2 ld2Var) {
        this.e = lv1Var;
        this.d = ld2Var;
    }

    @Override // j11
    public final void c(boolean z) {
        if (z) {
            return;
        }
        ol.e3(new aq1(this.e.a, (byte) 7), 250L);
    }

    @Override // j11
    public final void d() {
        bw1 bw1Var = this.e.a;
        ld2 ld2Var = this.d;
        bw1Var.pc = ld2Var.getMessageObject().e1();
        bw1Var.qc = 2;
        bw1Var.rc = null;
        ld2Var.invalidate();
    }
}
