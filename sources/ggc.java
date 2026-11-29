// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ggc implements x1a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public ggc(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = mxe.a(j3 - j2, j);
    }

    @Override // x1a
    public final long a() {
        return this.e;
    }

    @Override // x1a
    public final long b() {
        return this.d;
    }

    @Override // s1a
    public final boolean c() {
        return true;
    }

    @Override // s1a
    public final boolean d() {
        return false;
    }

    @Override // s1a
    public final r1a e(long j) {
        long[] jArr = this.a;
        int f = ifc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        u1a u1aVar = new u1a(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new r1a(u1aVar, u1aVar);
        }
        int i = f + 1;
        return new r1a(u1aVar, new u1a(jArr[i], jArr2[i]));
    }

    @Override // x1a
    public final long f(long j) {
        return this.a[ifc.f(this.b, j, true)];
    }

    @Override // x1a
    public final int g() {
        return this.f;
    }

    @Override // s1a
    public final long h() {
        return this.c;
    }
}
