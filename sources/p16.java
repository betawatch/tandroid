// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p16 implements bga {
    public final re a;
    public final re b;
    public long c;

    public p16(long j, long[] jArr, long[] jArr2) {
        re reVar;
        re reVar2;
        v2h.f(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            reVar = new re(length, (byte) 7);
            this.a = reVar;
            reVar2 = new re(length, (byte) 7);
            this.b = reVar2;
        } else {
            int i = length + 1;
            reVar = new re(i, (byte) 7);
            this.a = reVar;
            reVar2 = new re(i, (byte) 7);
            this.b = reVar2;
            reVar.c0(0L);
            reVar2.c0(0L);
        }
        reVar.d0(jArr);
        reVar2.d0(jArr2);
        this.c = j;
    }

    @Override // bga
    public final boolean c() {
        return this.b.b > 0;
    }

    @Override // bga
    public final boolean d() {
        return false;
    }

    @Override // bga
    public final aga e(long j) {
        re reVar = this.b;
        if (reVar.b == 0) {
            dga dgaVar = dga.c;
            return new aga(dgaVar, dgaVar);
        }
        int c = ufe.c(reVar, j);
        long n0 = reVar.n0(c);
        re reVar2 = this.a;
        dga dgaVar2 = new dga(n0, reVar2.n0(c));
        if (n0 == j || c == reVar.b - 1) {
            return new aga(dgaVar2, dgaVar2);
        }
        int i = c + 1;
        return new aga(dgaVar2, new dga(reVar.n0(i), reVar2.n0(i)));
    }

    @Override // bga
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        re reVar = this.b;
        int i = reVar.b;
        re reVar2 = this.a;
        if (i == 0 && j > 0) {
            reVar2.c0(0L);
            reVar.c0(0L);
        }
        reVar2.c0(j2);
        reVar.c0(j);
    }
}
