// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class oj2 {
    public final te0 a;
    public final axe b;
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

    public oj2(int i, te0 te0Var, axe axeVar, boolean z) {
        int i2 = te0Var.d;
        this.a = te0Var;
        this.f = z;
        int a = te0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        evh.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = te0Var.b * 1000000;
        long j2 = te0Var.c;
        String str = t7f.a;
        this.e = t7f.g0(i2, j, j2, RoundingMode.DOWN);
        this.b = axeVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final h7a a(int i) {
        return new h7a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final e7a b(long j) {
        if (this.l == 0) {
            h7a h7aVar = new h7a(0L, this.m);
            return new e7a(h7aVar, h7aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = t7f.e(this.o, i, true, true);
        if (this.o[e] == i) {
            h7a a = a(e);
            return new e7a(a, a);
        }
        h7a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new e7a(a2, a(i2)) : new e7a(a2, a2);
    }
}
