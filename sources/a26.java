// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class a26 implements nha {
    public final long a;
    public final long b;
    public final int c;
    public final z16 d;

    public a26(long j, long j2, long j3) {
        this.d = new z16(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = qif.a(j3 - j2, j);
    }

    @Override // nha
    public final long a() {
        return this.b;
    }

    @Override // nha
    public final long b() {
        return this.a;
    }

    @Override // iha
    public final boolean c() {
        return this.d.c();
    }

    @Override // nha
    public final long d(long j) {
        z16 z16Var = this.d;
        re reVar = z16Var.b;
        if (reVar.b == 0) {
            return -9223372036854775807L;
        }
        return reVar.n0(ayc.c(z16Var.a, j));
    }

    @Override // iha
    public final boolean e() {
        return false;
    }

    @Override // iha
    public final hha f(long j) {
        return this.d.f(j);
    }

    @Override // nha
    public final int g() {
        return this.c;
    }

    @Override // iha
    public final long h() {
        return this.d.c;
    }
}
