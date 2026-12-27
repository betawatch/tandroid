// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jw8 extends nud {
    public static final Object j = new Object();
    public final x57 e;
    public final boolean f;
    public final boolean g;
    public final r57 h;
    public final long i;

    public jw8(kw8 kw8Var) {
        this.e = kw8Var.u();
        this.f = kw8Var.c0();
        this.g = kw8Var.u0();
        this.h = kw8Var.P0() ? r57.f : null;
        this.i = ufe.X(kw8Var.z());
    }

    @Override // nud
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // nud
    public final kud f(int i, kud kudVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        kudVar.h(obj, obj, 0, this.i, 0L, false);
        return kudVar;
    }

    @Override // nud
    public final int h() {
        return 1;
    }

    @Override // nud
    public final Object l(int i) {
        return j;
    }

    @Override // nud
    public final mud m(int i, mud mudVar, long j2) {
        mudVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        mudVar.j = false;
        return mudVar;
    }

    @Override // nud
    public final int o() {
        return 1;
    }
}
