// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nt5 implements s5a {
    public final md a;
    public final md b;
    public long c;

    public nt5(long j, long[] jArr, long[] jArr2) {
        md mdVar;
        md mdVar2;
        q4f.f(jArr.length == jArr2.length);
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

    @Override // s5a
    public final boolean c() {
        return this.b.b > 0;
    }

    @Override // s5a
    public final boolean d() {
        return false;
    }

    @Override // s5a
    public final r5a e(long j) {
        md mdVar = this.b;
        if (mdVar.b == 0) {
            u5a u5aVar = u5a.c;
            return new r5a(u5aVar, u5aVar);
        }
        int c = wjc.c(mdVar, j);
        long i0 = mdVar.i0(c);
        md mdVar2 = this.a;
        u5a u5aVar2 = new u5a(i0, mdVar2.i0(c));
        if (i0 == j || c == mdVar.b - 1) {
            return new r5a(u5aVar2, u5aVar2);
        }
        int i = c + 1;
        return new r5a(u5aVar2, new u5a(mdVar.i0(i), mdVar2.i0(i)));
    }

    @Override // s5a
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
