// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class n83 extends j0c {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final g83 l;
    public final my6 m;
    public final gy6 n;

    public n83(long j, long j2, long j3, int i, long j4, long j5, long j6, g83 g83Var, my6 my6Var, gy6 gy6Var) {
        g5f.p(g83Var.d == (gy6Var != null));
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = g83Var;
        this.m = my6Var;
        this.n = gy6Var;
    }

    @Override // j0c
    public final int b(Object obj) {
        int intValue;
        if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.h) >= 0 && intValue < h()) {
            return intValue;
        }
        return -1;
    }

    @Override // j0c
    public final g0c f(int i, g0c g0cVar, boolean z) {
        String str;
        Integer num;
        g5f.j(i, h());
        g83 g83Var = this.l;
        if (z) {
            str = g83Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = g83Var.d(i);
        long T = nkc.T(g83Var.b(i).b - g83Var.b(0).b) - this.i;
        ga gaVar = ga.c;
        g0cVar.h(str, num, 0, d, T, false);
        return g0cVar;
    }

    @Override // j0c
    public final int h() {
        return this.l.l.size();
    }

    @Override // j0c
    public final Object l(int i) {
        g5f.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override // j0c
    public final i0c m(int i, i0c i0cVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        q83 b;
        g5f.j(i, 1);
        g83 g83Var = this.l;
        boolean z3 = g83Var.d;
        long j4 = this.k;
        if (z3 && g83Var.e != -9223372036854775807L && g83Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    i0cVar.b(i0c.p, this.m, g83Var, this.e, this.f, this.g, true, (g83Var.d || g83Var.e == j2 || g83Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
                    return i0cVar;
                }
            }
            long j6 = this.i + j4;
            long d = g83Var.d(0);
            int i2 = 0;
            while (i2 < g83Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = g83Var.d(i2);
            }
            ge8 b2 = g83Var.b(i2);
            List list = b2.c;
            z = true;
            int size = list.size();
            j2 = -9223372036854775807L;
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    j3 = j5;
                    i3 = -1;
                    break;
                }
                j3 = j5;
                if (((ha) list.get(i3)).b == 2) {
                    break;
                }
                i3++;
                j5 = j3;
            }
            if (i3 != -1 && (b = ((rj9) ((ha) b2.c.get(i3)).c.get(0)).b()) != null && b.S(d) != j3) {
                j4 = (b.e(b.D(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        i0cVar.b(i0c.p, this.m, g83Var, this.e, this.f, this.g, true, (g83Var.d || g83Var.e == j2 || g83Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
        return i0cVar;
    }
}
