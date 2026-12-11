// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class eo8 extends j0c {
    public static final Object j = new Object();
    public final my6 e;
    public final boolean f;
    public final boolean g;
    public final gy6 h;
    public final long i;

    public eo8(fo8 fo8Var) {
        this.e = fo8Var.u();
        this.f = fo8Var.c0();
        this.g = fo8Var.u0();
        this.h = fo8Var.P0() ? gy6.f : null;
        this.i = nkc.T(fo8Var.z());
    }

    @Override // j0c
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // j0c
    public final g0c f(int i, g0c g0cVar, boolean z) {
        ga gaVar = ga.c;
        Object obj = j;
        g0cVar.h(obj, obj, 0, this.i, 0L, false);
        return g0cVar;
    }

    @Override // j0c
    public final int h() {
        return 1;
    }

    @Override // j0c
    public final Object l(int i) {
        return j;
    }

    @Override // j0c
    public final i0c m(int i, i0c i0cVar, long j2) {
        i0cVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        i0cVar.j = false;
        return i0cVar;
    }

    @Override // j0c
    public final int o() {
        return 1;
    }
}
