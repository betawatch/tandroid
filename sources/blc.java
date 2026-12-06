// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class blc implements h6a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public blc(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = t2f.a(j3 - j2, j);
    }

    @Override // h6a
    public final long a() {
        return this.e;
    }

    @Override // h6a
    public final long b() {
        return this.d;
    }

    @Override // c6a
    public final boolean c() {
        return true;
    }

    @Override // c6a
    public final boolean d() {
        return false;
    }

    @Override // h6a
    public final long e(long j) {
        return this.a[dkc.f(this.b, j, true)];
    }

    @Override // c6a
    public final b6a f(long j) {
        long[] jArr = this.a;
        int f = dkc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        e6a e6aVar = new e6a(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new b6a(e6aVar, e6aVar);
        }
        int i = f + 1;
        return new b6a(e6aVar, new e6a(jArr[i], jArr2[i]));
    }

    @Override // h6a
    public final int g() {
        return this.f;
    }

    @Override // c6a
    public final long h() {
        return this.c;
    }
}
