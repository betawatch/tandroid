// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ij0 implements j4a {
    public final kj0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public ij0(kj0 kj0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = kj0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // j4a
    public final boolean c() {
        return true;
    }

    @Override // j4a
    public final boolean d() {
        return false;
    }

    @Override // j4a
    public final i4a e(long j) {
        l4a l4aVar = new l4a(j, jj0.a(this.a.d(j), 0L, this.c, this.d, this.e, this.f));
        return new i4a(l4aVar, l4aVar);
    }

    @Override // j4a
    public final long h() {
        return this.b;
    }
}
