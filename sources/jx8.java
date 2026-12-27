// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jx8 extends awd {
    public static final Object j = new Object();
    public final l67 e;
    public final boolean f;
    public final boolean g;
    public final f67 h;
    public final long i;

    public jx8(kx8 kx8Var) {
        this.e = kx8Var.u();
        this.f = kx8Var.c0();
        this.g = kx8Var.u0();
        this.h = kx8Var.P0() ? f67.f : null;
        this.i = ghe.X(kx8Var.z());
    }

    @Override // awd
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // awd
    public final xvd f(int i, xvd xvdVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        xvdVar.h(obj, obj, 0, this.i, 0L, false);
        return xvdVar;
    }

    @Override // awd
    public final int h() {
        return 1;
    }

    @Override // awd
    public final Object l(int i) {
        return j;
    }

    @Override // awd
    public final zvd m(int i, zvd zvdVar, long j2) {
        zvdVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        zvdVar.j = false;
        return zvdVar;
    }

    @Override // awd
    public final int o() {
        return 1;
    }
}
