// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class im2 {
    public final of0 a;
    public final llc b;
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

    public im2(int i, of0 of0Var, llc llcVar, boolean z) {
        int i2 = of0Var.d;
        this.a = of0Var;
        this.f = z;
        int a = of0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        tjf.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = of0Var.b * 1000000;
        long j2 = of0Var.c;
        String str = swc.a;
        this.e = swc.g0(i2, j, j2, RoundingMode.DOWN);
        this.b = llcVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final kga a(int i) {
        return new kga((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final hga b(long j) {
        if (this.l == 0) {
            kga kgaVar = new kga(0L, this.m);
            return new hga(kgaVar, kgaVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = swc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            kga a = a(e);
            return new hga(a, a);
        }
        kga a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new hga(a2, a(i2)) : new hga(a2, a2);
    }
}
