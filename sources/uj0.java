// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class uj0 implements a8a {
    public final wj0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public uj0(wj0 wj0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = wj0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // a8a
    public final boolean d() {
        return true;
    }

    @Override // a8a
    public final boolean e() {
        return false;
    }

    @Override // a8a
    public final z7a f(long j) {
        c8a c8aVar = new c8a(j, vj0.a(this.a.d(j), 0L, this.c, this.d, this.e, this.f));
        return new z7a(c8aVar, c8aVar);
    }

    @Override // a8a
    public final long h() {
        return this.b;
    }
}
