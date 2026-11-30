// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class iu1 extends m01 {
    public final /* synthetic */ fc2 d;
    public final /* synthetic */ mu1 e;

    public iu1(mu1 mu1Var, fc2 fc2Var) {
        this.e = mu1Var;
        this.d = fc2Var;
    }

    @Override // m01
    public final void c(boolean z) {
        if (z) {
            return;
        }
        hl.e3(new bp1(this.e.a, (byte) 7), 250L);
    }

    @Override // m01
    public final void d() {
        cv1 cv1Var = this.e.a;
        fc2 fc2Var = this.d;
        cv1Var.pc = fc2Var.getMessageObject().e1();
        cv1Var.qc = 2;
        cv1Var.rc = null;
        fc2Var.invalidate();
    }
}
