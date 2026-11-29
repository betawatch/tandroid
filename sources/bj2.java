// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bj2 {
    public final ud0 a;
    public final y4c b;
    public final int c;
    public final int d;
    public final long e;
    public final boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public long m;
    public long[] n;
    public int[] o;

    public bj2(int i, ud0 ud0Var, y4c y4cVar, boolean z) {
        int i2 = ud0Var.d;
        this.a = ud0Var;
        this.f = z;
        int a = ud0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        kze.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = ud0Var.b * 1000000;
        long j2 = ud0Var.c;
        String str = ifc.a;
        this.e = ifc.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = y4cVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final u1a a(int i) {
        return new u1a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final r1a b(long j) {
        if (this.l == 0) {
            u1a u1aVar = new u1a(0L, this.m);
            return new r1a(u1aVar, u1aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = ifc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            u1a a = a(e);
            return new r1a(a, a);
        }
        u1a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new r1a(a2, a(i2)) : new r1a(a2, a2);
    }
}
