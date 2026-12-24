// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tj0 implements v9a {
    public final vj0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public tj0(vj0 vj0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = vj0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // v9a
    public final boolean d() {
        return true;
    }

    @Override // v9a
    public final boolean e() {
        return false;
    }

    @Override // v9a
    public final u9a f(long j) {
        x9a x9aVar = new x9a(j, uj0.a(this.a.c(j), 0L, this.c, this.d, this.e, this.f));
        return new u9a(x9aVar, x9aVar);
    }

    @Override // v9a
    public final long h() {
        return this.b;
    }
}
