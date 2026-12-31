// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class di2 {
    public final oe0 a;
    public final m8f b;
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

    public di2(int i, oe0 oe0Var, m8f m8fVar, boolean z) {
        int i2 = oe0Var.d;
        this.a = oe0Var;
        this.f = z;
        int a = oe0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        a7i.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = oe0Var.b * 1000000;
        long j2 = oe0Var.c;
        String str = pjf.a;
        this.e = pjf.g0(i2, j, j2, RoundingMode.DOWN);
        this.b = m8fVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final c3a a(int i) {
        return new c3a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final z2a b(long j) {
        if (this.l == 0) {
            c3a c3aVar = new c3a(0L, this.m);
            return new z2a(c3aVar, c3aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = pjf.e(this.o, i, true, true);
        if (this.o[e] == i) {
            c3a a = a(e);
            return new z2a(a, a);
        }
        c3a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new z2a(a2, a(i2)) : new z2a(a2, a2);
    }
}
