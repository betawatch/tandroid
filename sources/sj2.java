// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sj2 {
    public final ce0 a;
    public final jac b;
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

    public sj2(int i, ce0 ce0Var, jac jacVar, boolean z) {
        int i2 = ce0Var.d;
        this.a = ce0Var;
        this.f = z;
        int a = ce0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        p5f.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = ce0Var.b * 1000000;
        long j2 = ce0Var.c;
        String str = wkc.a;
        this.e = wkc.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = jacVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final y6a a(int i) {
        return new y6a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final v6a b(long j) {
        if (this.l == 0) {
            y6a y6aVar = new y6a(0L, this.m);
            return new v6a(y6aVar, y6aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = wkc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            y6a a = a(e);
            return new v6a(a, a);
        }
        y6a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new v6a(a2, a(i2)) : new v6a(a2, a2);
    }
}
