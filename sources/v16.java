// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class v16 implements iga {
    public final re a;
    public final re b;
    public long c;

    public v16(long j, long[] jArr, long[] jArr2) {
        re reVar;
        re reVar2;
        tjf.f(jArr.length == jArr2.length);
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

    @Override // iga
    public final boolean c() {
        return this.b.b > 0;
    }

    @Override // iga
    public final boolean e() {
        return false;
    }

    @Override // iga
    public final hga f(long j) {
        re reVar = this.b;
        if (reVar.b == 0) {
            kga kgaVar = kga.c;
            return new hga(kgaVar, kgaVar);
        }
        int c = swc.c(reVar, j);
        long n0 = reVar.n0(c);
        re reVar2 = this.a;
        kga kgaVar2 = new kga(n0, reVar2.n0(c));
        if (n0 == j || c == reVar.b - 1) {
            return new hga(kgaVar2, kgaVar2);
        }
        int i = c + 1;
        return new hga(kgaVar2, new kga(reVar.n0(i), reVar2.n0(i)));
    }

    @Override // iga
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
