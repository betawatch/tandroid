// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class kic implements z3a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public kic(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = b0f.a(j3 - j2, j);
    }

    @Override // z3a
    public final long a() {
        return this.e;
    }

    @Override // z3a
    public final long b() {
        return this.d;
    }

    @Override // u3a
    public final boolean c() {
        return true;
    }

    @Override // u3a
    public final boolean d() {
        return false;
    }

    @Override // u3a
    public final t3a e(long j) {
        long[] jArr = this.a;
        int f = mhc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        w3a w3aVar = new w3a(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new t3a(w3aVar, w3aVar);
        }
        int i = f + 1;
        return new t3a(w3aVar, new w3a(jArr[i], jArr2[i]));
    }

    @Override // z3a
    public final long f(long j) {
        return this.a[mhc.f(this.b, j, true)];
    }

    @Override // z3a
    public final int g() {
        return this.f;
    }

    @Override // u3a
    public final long h() {
        return this.c;
    }
}
