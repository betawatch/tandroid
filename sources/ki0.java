// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ki0 implements r2a {
    public final mi0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public ki0(mi0 mi0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = mi0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // r2a
    public final boolean c() {
        return true;
    }

    @Override // r2a
    public final boolean d() {
        return false;
    }

    @Override // r2a
    public final q2a e(long j) {
        t2a t2aVar = new t2a(j, li0.a(this.a.c(j), 0L, this.c, this.d, this.e, this.f));
        return new q2a(t2aVar, t2aVar);
    }

    @Override // r2a
    public final long h() {
        return this.b;
    }
}
