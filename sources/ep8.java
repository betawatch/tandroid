// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ep8 extends a2c {
    public static final Object j = new Object();
    public final hz6 e;
    public final boolean f;
    public final boolean g;
    public final bz6 h;
    public final long i;

    public ep8(fp8 fp8Var) {
        this.e = fp8Var.u();
        this.f = fp8Var.c0();
        this.g = fp8Var.u0();
        this.h = fp8Var.P0() ? bz6.f : null;
        this.i = gmc.T(fp8Var.z());
    }

    @Override // a2c
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // a2c
    public final x1c f(int i, x1c x1cVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        x1cVar.h(obj, obj, 0, this.i, 0L, false);
        return x1cVar;
    }

    @Override // a2c
    public final int h() {
        return 1;
    }

    @Override // a2c
    public final Object l(int i) {
        return j;
    }

    @Override // a2c
    public final z1c m(int i, z1c z1cVar, long j2) {
        z1cVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        z1cVar.j = false;
        return z1cVar;
    }

    @Override // a2c
    public final int o() {
        return 1;
    }
}
