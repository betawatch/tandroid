// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fk0 implements sfa {
    public final hk0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public fk0(hk0 hk0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = hk0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // sfa
    public final boolean c() {
        return true;
    }

    @Override // sfa
    public final boolean e() {
        return false;
    }

    @Override // sfa
    public final rfa f(long j) {
        ufa ufaVar = new ufa(j, gk0.a(this.a.c(j), 0L, this.c, this.d, this.e, this.f));
        return new rfa(ufaVar, ufaVar);
    }

    @Override // sfa
    public final long h() {
        return this.b;
    }
}
