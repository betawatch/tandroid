// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cl0 implements aha {
    public final el0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public cl0(el0 el0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = el0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // aha
    public final boolean c() {
        return true;
    }

    @Override // aha
    public final boolean d() {
        return false;
    }

    @Override // aha
    public final zga e(long j) {
        cha chaVar = new cha(j, dl0.a(this.a.c(j), 0L, this.c, this.d, this.e, this.f));
        return new zga(chaVar, chaVar);
    }

    @Override // aha
    public final long h() {
        return this.b;
    }
}
