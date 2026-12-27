// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tge implements gga {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public tge(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = k0h.a(j3 - j2, j);
    }

    @Override // gga
    public final long a() {
        return this.e;
    }

    @Override // gga
    public final long b() {
        return this.d;
    }

    @Override // bga
    public final boolean c() {
        return true;
    }

    @Override // bga
    public final boolean d() {
        return false;
    }

    @Override // bga
    public final aga e(long j) {
        long[] jArr = this.a;
        int f = ufe.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        dga dgaVar = new dga(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new aga(dgaVar, dgaVar);
        }
        int i = f + 1;
        return new aga(dgaVar, new dga(jArr[i], jArr2[i]));
    }

    @Override // gga
    public final long f(long j) {
        return this.a[ufe.f(this.b, j, true)];
    }

    @Override // gga
    public final int g() {
        return this.f;
    }

    @Override // bga
    public final long h() {
        return this.c;
    }
}
