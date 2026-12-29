// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dw5 implements b9a {
    public final ne a;
    public final ne b;
    public long c;

    public dw5(long j, long[] jArr, long[] jArr2) {
        ne neVar;
        ne neVar2;
        wyh.f(jArr.length == jArr2.length);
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

    @Override // b9a
    public final boolean d() {
        return this.b.b > 0;
    }

    @Override // b9a
    public final boolean e() {
        return false;
    }

    @Override // b9a
    public final a9a f(long j) {
        ne neVar = this.b;
        if (neVar.b == 0) {
            d9a d9aVar = d9a.c;
            return new a9a(d9aVar, d9aVar);
        }
        int c = lbf.c(neVar, j);
        long H = neVar.H(c);
        ne neVar2 = this.a;
        d9a d9aVar2 = new d9a(H, neVar2.H(c));
        if (H == j || c == neVar.b - 1) {
            return new a9a(d9aVar2, d9aVar2);
        }
        int i = c + 1;
        return new a9a(d9aVar2, new d9a(neVar.H(i), neVar2.H(i)));
    }

    @Override // b9a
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
