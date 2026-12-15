// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mv1 extends u11 {
    public final /* synthetic */ yd2 d;
    public final /* synthetic */ qv1 e;

    public mv1(qv1 qv1Var, yd2 yd2Var) {
        this.e = qv1Var;
        this.d = yd2Var;
    }

    @Override // u11
    public final void c(boolean z) {
        if (z) {
            return;
        }
        bm.g3(new iq1(this.e.a, (byte) 8), 250L);
    }

    @Override // u11
    public final void d() {
        gw1 gw1Var = this.e.a;
        yd2 yd2Var = this.d;
        gw1Var.xc = yd2Var.getMessageObject().f1();
        gw1Var.yc = 2;
        gw1Var.zc = null;
        yd2Var.invalidate();
    }
}
