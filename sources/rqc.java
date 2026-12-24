// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class rqc implements aaa {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public rqc(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = t8f.a(j3 - j2, j);
    }

    @Override // aaa
    public final long a(long j) {
        return this.a[spc.f(this.b, j, true)];
    }

    @Override // aaa
    public final long b() {
        return this.e;
    }

    @Override // aaa
    public final long c() {
        return this.d;
    }

    @Override // v9a
    public final boolean d() {
        return true;
    }

    @Override // v9a
    public final boolean e() {
        return false;
    }

    @Override // v9a
    public final u9a f(long j) {
        long[] jArr = this.a;
        int f = spc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        x9a x9aVar = new x9a(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new u9a(x9aVar, x9aVar);
        }
        int i = f + 1;
        return new u9a(x9aVar, new x9a(jArr[i], jArr2[i]));
    }

    @Override // aaa
    public final int g() {
        return this.f;
    }

    @Override // v9a
    public final long h() {
        return this.c;
    }
}
