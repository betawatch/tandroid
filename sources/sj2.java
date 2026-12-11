// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sj2 {
    public final ce0 a;
    public final dac b;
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

    public sj2(int i, ce0 ce0Var, dac dacVar, boolean z) {
        int i2 = ce0Var.d;
        this.a = ce0Var;
        this.f = z;
        int a = ce0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        g5f.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = ce0Var.b * 1000000;
        long j2 = ce0Var.c;
        String str = nkc.a;
        this.e = nkc.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = dacVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final s6a a(int i) {
        return new s6a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final p6a b(long j) {
        if (this.l == 0) {
            s6a s6aVar = new s6a(0L, this.m);
            return new p6a(s6aVar, s6aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = nkc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            s6a a = a(e);
            return new p6a(a, a);
        }
        s6a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new p6a(a2, a(i2)) : new p6a(a2, a2);
    }
}
