// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ms5 implements y3a {
    public final long a;
    public final long b;
    public final int c;
    public final ls5 d;

    public ms5(long j, long j2, long j3) {
        this.d = new ls5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = a0f.a(j3 - j2, j);
    }

    @Override // y3a
    public final long a() {
        return this.b;
    }

    @Override // y3a
    public final long b() {
        return this.a;
    }

    @Override // t3a
    public final boolean c() {
        return this.d.c();
    }

    @Override // t3a
    public final boolean d() {
        return false;
    }

    @Override // t3a
    public final s3a e(long j) {
        return this.d.e(j);
    }

    @Override // y3a
    public final long f(long j) {
        ls5 ls5Var = this.d;
        dd ddVar = ls5Var.b;
        if (ddVar.b == 0) {
            return -9223372036854775807L;
        }
        return ddVar.h0(jhc.c(ls5Var.a, j));
    }

    @Override // y3a
    public final int g() {
        return this.c;
    }

    @Override // t3a
    public final long h() {
        return this.d.c;
    }
}
