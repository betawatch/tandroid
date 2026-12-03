// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class gt5 implements p4a {
    public final long a;
    public final long b;
    public final int c;
    public final ft5 d;

    public gt5(long j, long j2, long j3) {
        this.d = new ft5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = z0f.a(j3 - j2, j);
    }

    @Override // p4a
    public final long a() {
        return this.b;
    }

    @Override // p4a
    public final long b() {
        return this.a;
    }

    @Override // k4a
    public final boolean c() {
        return this.d.c();
    }

    @Override // k4a
    public final boolean d() {
        return false;
    }

    @Override // k4a
    public final j4a e(long j) {
        return this.d.e(j);
    }

    @Override // p4a
    public final long f(long j) {
        ft5 ft5Var = this.d;
        ld ldVar = ft5Var.b;
        if (ldVar.b == 0) {
            return -9223372036854775807L;
        }
        return ldVar.i0(hic.c(ft5Var.a, j));
    }

    @Override // p4a
    public final int g() {
        return this.c;
    }

    @Override // k4a
    public final long h() {
        return this.d.c;
    }
}
