// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class uj0 implements y7a {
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

    @Override // y7a
    public final boolean d() {
        return true;
    }

    @Override // y7a
    public final boolean e() {
        return false;
    }

    @Override // y7a
    public final x7a f(long j) {
        a8a a8aVar = new a8a(j, vj0.a(this.a.d(j), 0L, this.c, this.d, this.e, this.f));
        return new x7a(a8aVar, a8aVar);
    }

    @Override // y7a
    public final long h() {
        return this.b;
    }
}
