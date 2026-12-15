// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class onc implements d8a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public onc(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = o5f.a(j3 - j2, j);
    }

    @Override // d8a
    public final long a() {
        return this.e;
    }

    @Override // d8a
    public final long b() {
        return this.d;
    }

    @Override // d8a
    public final long c(long j) {
        return this.a[pmc.f(this.b, j, true)];
    }

    @Override // y7a
    public final boolean d() {
        return true;
    }

    @Override // y7a
    public final boolean e() {
        return false;
    }

    @Override // y7a
    public final x7a f(long j) {
        long[] jArr = this.a;
        int f = pmc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        a8a a8aVar = new a8a(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new x7a(a8aVar, a8aVar);
        }
        int i = f + 1;
        return new x7a(a8aVar, new a8a(jArr[i], jArr2[i]));
    }

    @Override // d8a
    public final int g() {
        return this.f;
    }

    @Override // y7a
    public final long h() {
        return this.c;
    }
}
