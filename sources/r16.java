// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class r16 implements aha {
    public final re a;
    public final re b;
    public long c;

    public r16(long j, long[] jArr, long[] jArr2) {
        re reVar;
        re reVar2;
        i4h.f(jArr.length == jArr2.length);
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

    @Override // aha
    public final boolean c() {
        return this.b.b > 0;
    }

    @Override // aha
    public final boolean d() {
        return false;
    }

    @Override // aha
    public final zga e(long j) {
        re reVar = this.b;
        if (reVar.b == 0) {
            cha chaVar = cha.c;
            return new zga(chaVar, chaVar);
        }
        int c = ghe.c(reVar, j);
        long n0 = reVar.n0(c);
        re reVar2 = this.a;
        cha chaVar2 = new cha(n0, reVar2.n0(c));
        if (n0 == j || c == reVar.b - 1) {
            return new zga(chaVar2, chaVar2);
        }
        int i = c + 1;
        return new zga(chaVar2, new cha(reVar.n0(i), reVar2.n0(i)));
    }

    @Override // aha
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
