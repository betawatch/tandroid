// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cl0 implements bga {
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

    @Override // bga
    public final boolean c() {
        return true;
    }

    @Override // bga
    public final boolean d() {
        return false;
    }

    @Override // bga
    public final aga e(long j) {
        dga dgaVar = new dga(j, dl0.a(this.a.c(j), 0L, this.c, this.d, this.e, this.f));
        return new aga(dgaVar, dgaVar);
    }

    @Override // bga
    public final long h() {
        return this.b;
    }
}
