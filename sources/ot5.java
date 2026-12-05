// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ot5 implements x5a {
    public final long a;
    public final long b;
    public final int c;
    public final nt5 d;

    public ot5(long j, long j2, long j3) {
        this.d = new nt5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = p2f.a(j3 - j2, j);
    }

    @Override // x5a
    public final long a() {
        return this.b;
    }

    @Override // x5a
    public final long b() {
        return this.a;
    }

    @Override // s5a
    public final boolean c() {
        return this.d.c();
    }

    @Override // s5a
    public final boolean d() {
        return false;
    }

    @Override // s5a
    public final r5a e(long j) {
        return this.d.e(j);
    }

    @Override // x5a
    public final long f(long j) {
        nt5 nt5Var = this.d;
        md mdVar = nt5Var.b;
        if (mdVar.b == 0) {
            return -9223372036854775807L;
        }
        return mdVar.i0(wjc.c(nt5Var.a, j));
    }

    @Override // x5a
    public final int g() {
        return this.c;
    }

    @Override // s5a
    public final long h() {
        return this.d.c;
    }
}
