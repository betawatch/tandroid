// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ox8 extends wcc {
    public static final Object j = new Object();
    public final s67 e;
    public final boolean f;
    public final boolean g;
    public final m67 h;
    public final long i;

    public ox8(px8 px8Var) {
        this.e = px8Var.u();
        this.f = px8Var.c0();
        this.g = px8Var.u0();
        this.h = px8Var.P0() ? m67.f : null;
        this.i = ayc.X(px8Var.z());
    }

    @Override // wcc
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // wcc
    public final tcc f(int i, tcc tccVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        tccVar.h(obj, obj, 0, this.i, 0L, false);
        return tccVar;
    }

    @Override // wcc
    public final int h() {
        return 1;
    }

    @Override // wcc
    public final Object l(int i) {
        return j;
    }

    @Override // wcc
    public final vcc m(int i, vcc vccVar, long j2) {
        vccVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        vccVar.j = false;
        return vccVar;
    }

    @Override // wcc
    public final int o() {
        return 1;
    }
}
