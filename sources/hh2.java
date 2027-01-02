// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hh2 {
    public final ne0 a;
    public final p8f b;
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

    public hh2(int i, ne0 ne0Var, p8f p8fVar, boolean z) {
        int i2 = ne0Var.d;
        this.a = ne0Var;
        this.f = z;
        int a = ne0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        d7i.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = ne0Var.b * 1000000;
        long j2 = ne0Var.c;
        String str = ojf.a;
        this.e = ojf.g0(i2, j, j2, RoundingMode.DOWN);
        this.b = p8fVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final sy9 a(int i) {
        return new sy9((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final py9 b(long j) {
        if (this.l == 0) {
            sy9 sy9Var = new sy9(0L, this.m);
            return new py9(sy9Var, sy9Var);
        }
        int i = (int) (j / (this.e / this.g));
        int e = ojf.e(this.o, i, true, true);
        if (this.o[e] == i) {
            sy9 a = a(e);
            return new py9(a, a);
        }
        sy9 a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new py9(a2, a(i2)) : new py9(a2, a2);
    }
}
