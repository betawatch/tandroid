// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jj0 implements k4a {
    public final lj0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public jj0(lj0 lj0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = lj0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // k4a
    public final boolean c() {
        return true;
    }

    @Override // k4a
    public final boolean d() {
        return false;
    }

    @Override // k4a
    public final j4a e(long j) {
        m4a m4aVar = new m4a(j, kj0.a(this.a.d(j), 0L, this.c, this.d, this.e, this.f));
        return new j4a(m4aVar, m4aVar);
    }

    @Override // k4a
    public final long h() {
        return this.b;
    }
}
