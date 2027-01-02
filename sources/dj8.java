// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dj8 extends dze {
    public static final Object j = new Object();
    public final pu6 e;
    public final boolean f;
    public final boolean g;
    public final ju6 h;
    public final long i;

    public dj8(ej8 ej8Var) {
        this.e = ej8Var.u();
        this.f = ej8Var.c0();
        this.g = ej8Var.u0();
        this.h = ej8Var.P0() ? ju6.f : null;
        this.i = ojf.X(ej8Var.z());
    }

    @Override // dze
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // dze
    public final aze f(int i, aze azeVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        azeVar.h(obj, obj, 0, this.i, 0L, false);
        return azeVar;
    }

    @Override // dze
    public final int h() {
        return 1;
    }

    @Override // dze
    public final Object l(int i) {
        return j;
    }

    @Override // dze
    public final cze m(int i, cze czeVar, long j2) {
        czeVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        czeVar.j = false;
        return czeVar;
    }

    @Override // dze
    public final int o() {
        return 1;
    }
}
