// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qv1 extends u11 {
    public final /* synthetic */ vd2 d;
    public final /* synthetic */ uv1 e;

    public qv1(uv1 uv1Var, vd2 vd2Var) {
        this.e = uv1Var;
        this.d = vd2Var;
    }

    @Override // u11
    public final void c(boolean z) {
        if (z) {
            return;
        }
        bm.g3(new mq1(this.e.a, (byte) 8), 250L);
    }

    @Override // u11
    public final void d() {
        kw1 kw1Var = this.e.a;
        vd2 vd2Var = this.d;
        kw1Var.uc = vd2Var.getMessageObject().f1();
        kw1Var.vc = 2;
        kw1Var.wc = null;
        vd2Var.invalidate();
    }
}
