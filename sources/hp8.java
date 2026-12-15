// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hp8 extends h2c {
    public static final Object j = new Object();
    public final kz6 e;
    public final boolean f;
    public final boolean g;
    public final ez6 h;
    public final long i;

    public hp8(ip8 ip8Var) {
        this.e = ip8Var.u();
        this.f = ip8Var.c0();
        this.g = ip8Var.u0();
        this.h = ip8Var.P0() ? ez6.f : null;
        this.i = nmc.T(ip8Var.z());
    }

    @Override // h2c
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // h2c
    public final e2c f(int i, e2c e2cVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        e2cVar.h(obj, obj, 0, this.i, 0L, false);
        return e2cVar;
    }

    @Override // h2c
    public final int h() {
        return 1;
    }

    @Override // h2c
    public final Object l(int i) {
        return j;
    }

    @Override // h2c
    public final g2c m(int i, g2c g2cVar, long j2) {
        g2cVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        g2cVar.j = false;
        return g2cVar;
    }

    @Override // h2c
    public final int o() {
        return 1;
    }
}
