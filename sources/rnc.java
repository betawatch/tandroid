// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rnc implements f8a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public rnc(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = q5f.a(j3 - j2, j);
    }

    @Override // f8a
    public final long a() {
        return this.e;
    }

    @Override // f8a
    public final long b() {
        return this.d;
    }

    @Override // f8a
    public final long c(long j) {
        return this.a[smc.f(this.b, j, true)];
    }

    @Override // a8a
    public final boolean d() {
        return true;
    }

    @Override // a8a
    public final boolean e() {
        return false;
    }

    @Override // a8a
    public final z7a f(long j) {
        long[] jArr = this.a;
        int f = smc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        c8a c8aVar = new c8a(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new z7a(c8aVar, c8aVar);
        }
        int i = f + 1;
        return new z7a(c8aVar, new c8a(jArr[i], jArr2[i]));
    }

    @Override // f8a
    public final int g() {
        return this.f;
    }

    @Override // a8a
    public final long h() {
        return this.c;
    }
}
