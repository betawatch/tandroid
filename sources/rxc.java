// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rxc implements nga {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public rxc(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = jhf.a(j3 - j2, j);
    }

    @Override // nga
    public final long a() {
        return this.e;
    }

    @Override // nga
    public final long b() {
        return this.d;
    }

    @Override // iga
    public final boolean c() {
        return true;
    }

    @Override // nga
    public final long d(long j) {
        return this.a[swc.f(this.b, j, true)];
    }

    @Override // iga
    public final boolean e() {
        return false;
    }

    @Override // iga
    public final hga f(long j) {
        long[] jArr = this.a;
        int f = swc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        kga kgaVar = new kga(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new hga(kgaVar, kgaVar);
        }
        int i = f + 1;
        return new hga(kgaVar, new kga(jArr[i], jArr2[i]));
    }

    @Override // nga
    public final int g() {
        return this.f;
    }

    @Override // iga
    public final long h() {
        return this.c;
    }
}
