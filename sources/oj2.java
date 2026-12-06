// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oj2 {
    public final xd0 a;
    public final p9c b;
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

    public oj2(int i, xd0 xd0Var, p9c p9cVar, boolean z) {
        int i2 = xd0Var.d;
        this.a = xd0Var;
        this.f = z;
        int a = xd0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        u4f.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = xd0Var.b * 1000000;
        long j2 = xd0Var.c;
        String str = dkc.a;
        this.e = dkc.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = p9cVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final e6a a(int i) {
        return new e6a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final b6a b(long j) {
        if (this.l == 0) {
            e6a e6aVar = new e6a(0L, this.m);
            return new b6a(e6aVar, e6aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = dkc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            e6a a = a(e);
            return new b6a(a, a);
        }
        e6a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new b6a(a2, a(i2)) : new b6a(a2, a2);
    }
}
