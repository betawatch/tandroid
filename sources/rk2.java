// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rk2 implements mua {
    public final /* synthetic */ pk2 a;
    public final /* synthetic */ tk2 b;

    public rk2(tk2 tk2Var, pk2 pk2Var) {
        this.b = tk2Var;
        this.a = pk2Var;
    }

    @Override // mua
    public final void j(int i) {
        tk2 tk2Var = this.b;
        tk2Var.p1 = i;
        tk2Var.z0(true);
    }

    @Override // mua
    public final void n() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        pk2 pk2Var = this.a;
        pk2Var.z(0 - pk2Var.getScrollX(), measuredHeight - pk2Var.getScrollY(), false);
    }
}
