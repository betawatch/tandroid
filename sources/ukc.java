// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ukc implements x5a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public ukc(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = p2f.a(j3 - j2, j);
    }

    @Override // x5a
    public final long a() {
        return this.e;
    }

    @Override // x5a
    public final long b() {
        return this.d;
    }

    @Override // s5a
    public final boolean c() {
        return true;
    }

    @Override // s5a
    public final boolean d() {
        return false;
    }

    @Override // s5a
    public final r5a e(long j) {
        long[] jArr = this.a;
        int f = wjc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        u5a u5aVar = new u5a(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new r5a(u5aVar, u5aVar);
        }
        int i = f + 1;
        return new r5a(u5aVar, new u5a(jArr[i], jArr2[i]));
    }

    @Override // x5a
    public final long f(long j) {
        return this.a[wjc.f(this.b, j, true)];
    }

    @Override // x5a
    public final int g() {
        return this.f;
    }

    @Override // s5a
    public final long h() {
        return this.c;
    }
}
