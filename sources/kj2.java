// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class kj2 {
    public final sd0 a;
    public final v7c b;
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

    public kj2(int i, sd0 sd0Var, v7c v7cVar, boolean z) {
        int i2 = sd0Var.d;
        this.a = sd0Var;
        this.f = z;
        int a = sd0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        v2f.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = sd0Var.b * 1000000;
        long j2 = sd0Var.c;
        String str = hic.a;
        this.e = hic.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = v7cVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final m4a a(int i) {
        return new m4a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final j4a b(long j) {
        if (this.l == 0) {
            m4a m4aVar = new m4a(0L, this.m);
            return new j4a(m4aVar, m4aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = hic.e(this.o, i, true, true);
        if (this.o[e] == i) {
            m4a a = a(e);
            return new j4a(a, a);
        }
        m4a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new j4a(a2, a(i2)) : new j4a(a2, a2);
    }
}
