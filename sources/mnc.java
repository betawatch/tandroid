// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mnc implements c8a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public mnc(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = m5f.a(j3 - j2, j);
    }

    @Override // c8a
    public final long a() {
        return this.e;
    }

    @Override // c8a
    public final long b() {
        return this.d;
    }

    @Override // c8a
    public final long c(long j) {
        return this.a[nmc.f(this.b, j, true)];
    }

    @Override // x7a
    public final boolean d() {
        return true;
    }

    @Override // x7a
    public final boolean e() {
        return false;
    }

    @Override // x7a
    public final w7a f(long j) {
        long[] jArr = this.a;
        int f = nmc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        z7a z7aVar = new z7a(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new w7a(z7aVar, z7aVar);
        }
        int i = f + 1;
        return new w7a(z7aVar, new z7a(jArr[i], jArr2[i]));
    }

    @Override // c8a
    public final int g() {
        return this.f;
    }

    @Override // x7a
    public final long h() {
        return this.c;
    }
}
