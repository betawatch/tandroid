// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hn8 extends uzb {
    public static final Object j = new Object();
    public final tx6 e;
    public final boolean f;
    public final boolean g;
    public final nx6 h;
    public final long i;

    public hn8(in8 in8Var) {
        this.e = in8Var.u();
        this.f = in8Var.c0();
        this.g = in8Var.u0();
        this.h = in8Var.P0() ? nx6.f : null;
        this.i = dkc.T(in8Var.z());
    }

    @Override // uzb
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // uzb
    public final rzb f(int i, rzb rzbVar, boolean z) {
        ga gaVar = ga.c;
        Object obj = j;
        rzbVar.h(obj, obj, 0, this.i, 0L, false);
        return rzbVar;
    }

    @Override // uzb
    public final int h() {
        return 1;
    }

    @Override // uzb
    public final Object l(int i) {
        return j;
    }

    @Override // uzb
    public final tzb m(int i, tzb tzbVar, long j2) {
        tzbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        tzbVar.j = false;
        return tzbVar;
    }

    @Override // uzb
    public final int o() {
        return 1;
    }
}
