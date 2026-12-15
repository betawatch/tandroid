// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ek2 {
    public final de0 a;
    public final fcc b;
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

    public ek2(int i, de0 de0Var, fcc fccVar, boolean z) {
        int i2 = de0Var.d;
        this.a = de0Var;
        this.f = z;
        int a = de0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        m7f.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = de0Var.b * 1000000;
        long j2 = de0Var.c;
        String str = pmc.a;
        this.e = pmc.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = fccVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final a8a a(int i) {
        return new a8a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final x7a b(long j) {
        if (this.l == 0) {
            a8a a8aVar = new a8a(0L, this.m);
            return new x7a(a8aVar, a8aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = pmc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            a8a a = a(e);
            return new x7a(a, a);
        }
        a8a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new x7a(a2, a(i2)) : new x7a(a2, a2);
    }
}
