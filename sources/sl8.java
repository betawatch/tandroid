// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sl8 extends wxb {
    public static final Object j = new Object();
    public final bx6 e;
    public final boolean f;
    public final boolean g;
    public final vw6 h;
    public final long i;

    public sl8(tl8 tl8Var) {
        this.e = tl8Var.u();
        this.f = tl8Var.c0();
        this.g = tl8Var.u0();
        this.h = tl8Var.P0() ? vw6.f : null;
        this.i = gic.T(tl8Var.z());
    }

    @Override // wxb
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // wxb
    public final txb f(int i, txb txbVar, boolean z) {
        ea eaVar = ea.c;
        Object obj = j;
        txbVar.h(obj, obj, 0, this.i, 0L, false);
        return txbVar;
    }

    @Override // wxb
    public final int h() {
        return 1;
    }

    @Override // wxb
    public final Object l(int i) {
        return j;
    }

    @Override // wxb
    public final vxb m(int i, vxb vxbVar, long j2) {
        vxbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        vxbVar.j = false;
        return vxbVar;
    }

    @Override // wxb
    public final int o() {
        return 1;
    }
}
