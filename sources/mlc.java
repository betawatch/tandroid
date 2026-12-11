// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mlc implements v6a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public mlc(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = f3f.a(j3 - j2, j);
    }

    @Override // v6a
    public final long a() {
        return this.e;
    }

    @Override // v6a
    public final long b() {
        return this.d;
    }

    @Override // q6a
    public final boolean c() {
        return true;
    }

    @Override // q6a
    public final boolean d() {
        return false;
    }

    @Override // v6a
    public final long e(long j) {
        return this.a[nkc.f(this.b, j, true)];
    }

    @Override // q6a
    public final p6a f(long j) {
        long[] jArr = this.a;
        int f = nkc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        s6a s6aVar = new s6a(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new p6a(s6aVar, s6aVar);
        }
        int i = f + 1;
        return new p6a(s6aVar, new s6a(jArr[i], jArr2[i]));
    }

    @Override // v6a
    public final int g() {
        return this.f;
    }

    @Override // q6a
    public final long h() {
        return this.c;
    }
}
