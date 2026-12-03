// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class tl8 extends wxb {
    public static final Object j = new Object();
    public final dx6 e;
    public final boolean f;
    public final boolean g;
    public final xw6 h;
    public final long i;

    public tl8(ul8 ul8Var) {
        this.e = ul8Var.u();
        this.f = ul8Var.c0();
        this.g = ul8Var.u0();
        this.h = ul8Var.P0() ? xw6.f : null;
        this.i = hic.T(ul8Var.z());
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
