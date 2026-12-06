// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ut5 implements c6a {
    public final rd a;
    public final rd b;
    public long c;

    public ut5(long j, long[] jArr, long[] jArr2) {
        rd rdVar;
        rd rdVar2;
        u4f.f(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            rdVar = new rd(length, (byte) 9);
            this.a = rdVar;
            rdVar2 = new rd(length, (byte) 9);
            this.b = rdVar2;
        } else {
            int i = length + 1;
            rdVar = new rd(i, (byte) 9);
            this.a = rdVar;
            rdVar2 = new rd(i, (byte) 9);
            this.b = rdVar2;
            rdVar.X(0L);
            rdVar2.X(0L);
        }
        rdVar.Y(jArr);
        rdVar2.Y(jArr2);
        this.c = j;
    }

    @Override // c6a
    public final boolean c() {
        return this.b.b > 0;
    }

    @Override // c6a
    public final boolean d() {
        return false;
    }

    @Override // c6a
    public final b6a f(long j) {
        rd rdVar = this.b;
        if (rdVar.b == 0) {
            e6a e6aVar = e6a.c;
            return new b6a(e6aVar, e6aVar);
        }
        int c = dkc.c(rdVar, j);
        long i0 = rdVar.i0(c);
        rd rdVar2 = this.a;
        e6a e6aVar2 = new e6a(i0, rdVar2.i0(c));
        if (i0 == j || c == rdVar.b - 1) {
            return new b6a(e6aVar2, e6aVar2);
        }
        int i = c + 1;
        return new b6a(e6aVar2, new e6a(rdVar.i0(i), rdVar2.i0(i)));
    }

    @Override // c6a
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        rd rdVar = this.b;
        int i = rdVar.b;
        rd rdVar2 = this.a;
        if (i == 0 && j > 0) {
            rdVar2.X(0L);
            rdVar.X(0L);
        }
        rdVar2.X(j2);
        rdVar.X(j);
    }
}
