// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class oo8 extends o0c {
    public static final Object j = new Object();
    public final yy6 e;
    public final boolean f;
    public final boolean g;
    public final sy6 h;
    public final long i;

    public oo8(po8 po8Var) {
        this.e = po8Var.u();
        this.f = po8Var.c0();
        this.g = po8Var.u0();
        this.h = po8Var.P0() ? sy6.f : null;
        this.i = wkc.T(po8Var.z());
    }

    @Override // o0c
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // o0c
    public final l0c f(int i, l0c l0cVar, boolean z) {
        ga gaVar = ga.c;
        Object obj = j;
        l0cVar.h(obj, obj, 0, this.i, 0L, false);
        return l0cVar;
    }

    @Override // o0c
    public final int h() {
        return 1;
    }

    @Override // o0c
    public final Object l(int i) {
        return j;
    }

    @Override // o0c
    public final n0c m(int i, n0c n0cVar, long j2) {
        n0cVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        n0cVar.j = false;
        return n0cVar;
    }

    @Override // o0c
    public final int o() {
        return 1;
    }
}
