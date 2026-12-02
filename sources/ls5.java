// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ls5 implements z3a {
    public final long a;
    public final long b;
    public final int c;
    public final ks5 d;

    public ls5(long j, long j2, long j3) {
        this.d = new ks5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = b0f.a(j3 - j2, j);
    }

    @Override // z3a
    public final long a() {
        return this.b;
    }

    @Override // z3a
    public final long b() {
        return this.a;
    }

    @Override // u3a
    public final boolean c() {
        return this.d.c();
    }

    @Override // u3a
    public final boolean d() {
        return false;
    }

    @Override // u3a
    public final t3a e(long j) {
        return this.d.e(j);
    }

    @Override // z3a
    public final long f(long j) {
        ks5 ks5Var = this.d;
        dd ddVar = ks5Var.b;
        if (ddVar.b == 0) {
            return -9223372036854775807L;
        }
        return ddVar.h0(mhc.c(ks5Var.a, j));
    }

    @Override // z3a
    public final int g() {
        return this.c;
    }

    @Override // u3a
    public final long h() {
        return this.d.c;
    }
}
