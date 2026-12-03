// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class gt5 implements k4a {
    public final md a;
    public final md b;
    public long c;

    public gt5(long j, long[] jArr, long[] jArr2) {
        md mdVar;
        md mdVar2;
        v2f.f(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            mdVar = new md(length, (byte) 9);
            this.a = mdVar;
            mdVar2 = new md(length, (byte) 9);
            this.b = mdVar2;
        } else {
            int i = length + 1;
            mdVar = new md(i, (byte) 9);
            this.a = mdVar;
            mdVar2 = new md(i, (byte) 9);
            this.b = mdVar2;
            mdVar.Y(0L);
            mdVar2.Y(0L);
        }
        mdVar.Z(jArr);
        mdVar2.Z(jArr2);
        this.c = j;
    }

    @Override // k4a
    public final boolean c() {
        return this.b.b > 0;
    }

    @Override // k4a
    public final boolean d() {
        return false;
    }

    @Override // k4a
    public final j4a e(long j) {
        md mdVar = this.b;
        if (mdVar.b == 0) {
            m4a m4aVar = m4a.c;
            return new j4a(m4aVar, m4aVar);
        }
        int c = hic.c(mdVar, j);
        long i0 = mdVar.i0(c);
        md mdVar2 = this.a;
        m4a m4aVar2 = new m4a(i0, mdVar2.i0(c));
        if (i0 == j || c == mdVar.b - 1) {
            return new j4a(m4aVar2, m4aVar2);
        }
        int i = c + 1;
        return new j4a(m4aVar2, new m4a(mdVar.i0(i), mdVar2.i0(i)));
    }

    @Override // k4a
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        md mdVar = this.b;
        int i = mdVar.b;
        md mdVar2 = this.a;
        if (i == 0 && j > 0) {
            mdVar2.Y(0L);
            mdVar.Y(0L);
        }
        mdVar2.Y(j2);
        mdVar.Y(j);
    }
}
