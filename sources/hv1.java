// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hv1 extends k11 {
    public final /* synthetic */ ld2 d;
    public final /* synthetic */ lv1 e;

    public hv1(lv1 lv1Var, ld2 ld2Var) {
        this.e = lv1Var;
        this.d = ld2Var;
    }

    @Override // k11
    public final void c(boolean z) {
        if (z) {
            return;
        }
        pl.f3(new bq1(this.e.a, (byte) 8), 250L);
    }

    @Override // k11
    public final void d() {
        bw1 bw1Var = this.e.a;
        ld2 ld2Var = this.d;
        bw1Var.uc = ld2Var.getMessageObject().f1();
        bw1Var.vc = 2;
        bw1Var.wc = null;
        ld2Var.invalidate();
    }
}
