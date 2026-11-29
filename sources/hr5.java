// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hr5 implements x1a {
    public final long a;
    public final long b;
    public final int c;
    public final gr5 d;

    public hr5(long j, long j2, long j3) {
        this.d = new gr5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = mxe.a(j3 - j2, j);
    }

    @Override // x1a
    public final long a() {
        return this.b;
    }

    @Override // x1a
    public final long b() {
        return this.a;
    }

    @Override // s1a
    public final boolean c() {
        return this.d.c();
    }

    @Override // s1a
    public final boolean d() {
        return false;
    }

    @Override // s1a
    public final r1a e(long j) {
        return this.d.e(j);
    }

    @Override // x1a
    public final long f(long j) {
        gr5 gr5Var = this.d;
        ee eeVar = gr5Var.b;
        if (eeVar.b == 0) {
            return -9223372036854775807L;
        }
        return eeVar.h0(ifc.c(gr5Var.a, j));
    }

    @Override // x1a
    public final int g() {
        return this.c;
    }

    @Override // s1a
    public final long h() {
        return this.d.c;
    }
}
