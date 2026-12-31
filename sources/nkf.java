// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nkf implements f3a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public nkf(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = o4i.a(j3 - j2, j);
    }

    @Override // f3a
    public final long a(long j) {
        return this.a[pjf.f(this.b, j, true)];
    }

    @Override // f3a
    public final long b() {
        return this.e;
    }

    @Override // f3a
    public final long c() {
        return this.d;
    }

    @Override // a3a
    public final boolean d() {
        return true;
    }

    @Override // a3a
    public final boolean e() {
        return false;
    }

    @Override // a3a
    public final z2a f(long j) {
        long[] jArr = this.a;
        int f = pjf.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        c3a c3aVar = new c3a(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new z2a(c3aVar, c3aVar);
        }
        int i = f + 1;
        return new z2a(c3aVar, new c3a(jArr[i], jArr2[i]));
    }

    @Override // f3a
    public final int g() {
        return this.f;
    }

    @Override // a3a
    public final long h() {
        return this.c;
    }
}
