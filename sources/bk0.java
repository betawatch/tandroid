// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bk0 implements qy9 {
    public final dk0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public bk0(dk0 dk0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = dk0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // qy9
    public final boolean d() {
        return true;
    }

    @Override // qy9
    public final boolean e() {
        return false;
    }

    @Override // qy9
    public final py9 f(long j) {
        sy9 sy9Var = new sy9(j, ck0.a(this.a.g(j), 0L, this.c, this.d, this.e, this.f));
        return new py9(sy9Var, sy9Var);
    }

    @Override // qy9
    public final long h() {
        return this.b;
    }
}
