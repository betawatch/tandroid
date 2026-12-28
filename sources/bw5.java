// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bw5 implements f7a {
    public final ne a;
    public final ne b;
    public long c;

    public bw5(long j, long[] jArr, long[] jArr2) {
        ne neVar;
        ne neVar2;
        evh.f(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            neVar = new ne(length, (byte) 8);
            this.a = neVar;
            neVar2 = new ne(length, (byte) 8);
            this.b = neVar2;
        } else {
            int i = length + 1;
            neVar = new ne(i, (byte) 8);
            this.a = neVar;
            neVar2 = new ne(i, (byte) 8);
            this.b = neVar2;
            neVar.l(0L);
            neVar2.l(0L);
        }
        neVar.n(jArr);
        neVar2.n(jArr2);
        this.c = j;
    }

    @Override // f7a
    public final boolean d() {
        return this.b.b > 0;
    }

    @Override // f7a
    public final boolean e() {
        return false;
    }

    @Override // f7a
    public final e7a f(long j) {
        ne neVar = this.b;
        if (neVar.b == 0) {
            h7a h7aVar = h7a.c;
            return new e7a(h7aVar, h7aVar);
        }
        int c = t7f.c(neVar, j);
        long H = neVar.H(c);
        ne neVar2 = this.a;
        h7a h7aVar2 = new h7a(H, neVar2.H(c));
        if (H == j || c == neVar.b - 1) {
            return new e7a(h7aVar2, h7aVar2);
        }
        int i = c + 1;
        return new e7a(h7aVar2, new h7a(neVar.H(i), neVar2.H(i)));
    }

    @Override // f7a
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        ne neVar = this.b;
        int i = neVar.b;
        ne neVar2 = this.a;
        if (i == 0 && j > 0) {
            neVar2.l(0L);
            neVar.l(0L);
        }
        neVar2.l(j2);
        neVar.l(j);
    }
}
