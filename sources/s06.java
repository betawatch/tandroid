// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class s06 implements sfa {
    public final rd a;
    public final rd b;
    public long c;

    public s06(long j, long[] jArr, long[] jArr2) {
        rd rdVar;
        rd rdVar2;
        nif.f(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            rdVar = new rd(length, (byte) 7);
            this.a = rdVar;
            rdVar2 = new rd(length, (byte) 7);
            this.b = rdVar2;
        } else {
            int i = length + 1;
            rdVar = new rd(i, (byte) 7);
            this.a = rdVar;
            rdVar2 = new rd(i, (byte) 7);
            this.b = rdVar2;
            rdVar.c0(0L);
            rdVar2.c0(0L);
        }
        rdVar.d0(jArr);
        rdVar2.d0(jArr2);
        this.c = j;
    }

    @Override // sfa
    public final boolean c() {
        return this.b.b > 0;
    }

    @Override // sfa
    public final boolean e() {
        return false;
    }

    @Override // sfa
    public final rfa f(long j) {
        rd rdVar = this.b;
        if (rdVar.b == 0) {
            ufa ufaVar = ufa.c;
            return new rfa(ufaVar, ufaVar);
        }
        int c = ovc.c(rdVar, j);
        long n0 = rdVar.n0(c);
        rd rdVar2 = this.a;
        ufa ufaVar2 = new ufa(n0, rdVar2.n0(c));
        if (n0 == j || c == rdVar.b - 1) {
            return new rfa(ufaVar2, ufaVar2);
        }
        int i = c + 1;
        return new rfa(ufaVar2, new ufa(rdVar.n0(i), rdVar2.n0(i)));
    }

    @Override // sfa
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        rd rdVar = this.b;
        int i = rdVar.b;
        rd rdVar2 = this.a;
        if (i == 0 && j > 0) {
            rdVar2.c0(0L);
            rdVar.c0(0L);
        }
        rdVar2.c0(j2);
        rdVar.c0(j);
    }
}
