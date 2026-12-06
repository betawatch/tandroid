// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mv1 extends p11 {
    public final /* synthetic */ qd2 d;
    public final /* synthetic */ qv1 e;

    public mv1(qv1 qv1Var, qd2 qd2Var) {
        this.e = qv1Var;
        this.d = qd2Var;
    }

    @Override // p11
    public final void c(boolean z) {
        if (z) {
            return;
        }
        ul.f3(new hq1(this.e.a, (byte) 8), 250L);
    }

    @Override // p11
    public final void d() {
        gw1 gw1Var = this.e.a;
        qd2 qd2Var = this.d;
        gw1Var.uc = qd2Var.getMessageObject().f1();
        gw1Var.vc = 2;
        gw1Var.wc = null;
        qd2Var.invalidate();
    }
}
