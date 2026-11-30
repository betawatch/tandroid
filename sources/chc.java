// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class chc implements w2a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public chc(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = xye.a(j3 - j2, j);
    }

    @Override // w2a
    public final long a() {
        return this.e;
    }

    @Override // w2a
    public final long b() {
        return this.d;
    }

    @Override // r2a
    public final boolean c() {
        return true;
    }

    @Override // r2a
    public final boolean d() {
        return false;
    }

    @Override // r2a
    public final q2a e(long j) {
        long[] jArr = this.a;
        int f = egc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        t2a t2aVar = new t2a(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new q2a(t2aVar, t2aVar);
        }
        int i = f + 1;
        return new q2a(t2aVar, new t2a(jArr[i], jArr2[i]));
    }

    @Override // w2a
    public final long f(long j) {
        return this.a[egc.f(this.b, j, true)];
    }

    @Override // w2a
    public final int g() {
        return this.f;
    }

    @Override // r2a
    public final long h() {
        return this.c;
    }
}
