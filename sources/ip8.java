// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ip8 extends j2c {
    public static final Object j = new Object();
    public final lz6 e;
    public final boolean f;
    public final boolean g;
    public final fz6 h;
    public final long i;

    public ip8(jp8 jp8Var) {
        this.e = jp8Var.u();
        this.f = jp8Var.c0();
        this.g = jp8Var.u0();
        this.h = jp8Var.P0() ? fz6.f : null;
        this.i = pmc.T(jp8Var.z());
    }

    @Override // j2c
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // j2c
    public final g2c f(int i, g2c g2cVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        g2cVar.h(obj, obj, 0, this.i, 0L, false);
        return g2cVar;
    }

    @Override // j2c
    public final int h() {
        return 1;
    }

    @Override // j2c
    public final Object l(int i) {
        return j;
    }

    @Override // j2c
    public final i2c m(int i, i2c i2cVar, long j2) {
        i2cVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        i2cVar.j = false;
        return i2cVar;
    }

    @Override // j2c
    public final int o() {
        return 1;
    }
}
