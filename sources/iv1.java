// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class iv1 extends k11 {
    public final /* synthetic */ md2 d;
    public final /* synthetic */ mv1 e;

    public iv1(mv1 mv1Var, md2 md2Var) {
        this.e = mv1Var;
        this.d = md2Var;
    }

    @Override // k11
    public final void c(boolean z) {
        if (z) {
            return;
        }
        pl.f3(new bq1(this.e.a, (byte) 7), 250L);
    }

    @Override // k11
    public final void d() {
        cw1 cw1Var = this.e.a;
        md2 md2Var = this.d;
        cw1Var.pc = md2Var.getMessageObject().f1();
        cw1Var.qc = 2;
        cw1Var.rc = null;
        md2Var.invalidate();
    }
}
