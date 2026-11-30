// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ci2 {
    public final uc0 a;
    public final o4c b;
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

    public ci2(int i, uc0 uc0Var, o4c o4cVar, boolean z) {
        int i2 = uc0Var.d;
        this.a = uc0Var;
        this.f = z;
        int a = uc0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        yye.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = uc0Var.b * 1000000;
        long j2 = uc0Var.c;
        String str = xec.a;
        this.e = xec.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = o4cVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final m1a a(int i) {
        return new m1a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final j1a b(long j) {
        if (this.l == 0) {
            m1a m1aVar = new m1a(0L, this.m);
            return new j1a(m1aVar, m1aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = xec.e(this.o, i, true, true);
        if (this.o[e] == i) {
            m1a a = a(e);
            return new j1a(a, a);
        }
        m1a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new j1a(a2, a(i2)) : new j1a(a2, a2);
    }
}
