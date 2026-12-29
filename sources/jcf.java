// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jcf implements g9a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public jcf(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = hwh.a(j3 - j2, j);
    }

    @Override // g9a
    public final long a() {
        return this.e;
    }

    @Override // g9a
    public final long b(long j) {
        return this.a[lbf.f(this.b, j, true)];
    }

    @Override // g9a
    public final long c() {
        return this.d;
    }

    @Override // b9a
    public final boolean d() {
        return true;
    }

    @Override // b9a
    public final boolean e() {
        return false;
    }

    @Override // b9a
    public final a9a f(long j) {
        long[] jArr = this.a;
        int f = lbf.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        d9a d9aVar = new d9a(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new a9a(d9aVar, d9aVar);
        }
        int i = f + 1;
        return new a9a(d9aVar, new d9a(jArr[i], jArr2[i]));
    }

    @Override // g9a
    public final int g() {
        return this.f;
    }

    @Override // b9a
    public final long h() {
        return this.c;
    }
}
