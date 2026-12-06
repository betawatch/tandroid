// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oj0 implements c6a {
    public final qj0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public oj0(qj0 qj0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = qj0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // c6a
    public final boolean c() {
        return true;
    }

    @Override // c6a
    public final boolean d() {
        return false;
    }

    @Override // c6a
    public final b6a f(long j) {
        e6a e6aVar = new e6a(j, pj0.a(this.a.c(j), 0L, this.c, this.d, this.e, this.f));
        return new b6a(e6aVar, e6aVar);
    }

    @Override // c6a
    public final long h() {
        return this.b;
    }
}
