// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hic implements y3a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public hic(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = a0f.a(j3 - j2, j);
    }

    @Override // y3a
    public final long a() {
        return this.e;
    }

    @Override // y3a
    public final long b() {
        return this.d;
    }

    @Override // t3a
    public final boolean c() {
        return true;
    }

    @Override // t3a
    public final boolean d() {
        return false;
    }

    @Override // t3a
    public final s3a e(long j) {
        long[] jArr = this.a;
        int f = jhc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        v3a v3aVar = new v3a(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new s3a(v3aVar, v3aVar);
        }
        int i = f + 1;
        return new s3a(v3aVar, new v3a(jArr[i], jArr2[i]));
    }

    @Override // y3a
    public final long f(long j) {
        return this.a[jhc.f(this.b, j, true)];
    }

    @Override // y3a
    public final int g() {
        return this.f;
    }

    @Override // t3a
    public final long h() {
        return this.c;
    }
}
