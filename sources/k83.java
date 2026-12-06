// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class k83 extends uzb {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final d83 l;
    public final tx6 m;
    public final nx6 n;

    public k83(long j, long j2, long j3, int i, long j4, long j5, long j6, d83 d83Var, tx6 tx6Var, nx6 nx6Var) {
        u4f.p(d83Var.d == (nx6Var != null));
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = d83Var;
        this.m = tx6Var;
        this.n = nx6Var;
    }

    @Override // uzb
    public final int b(Object obj) {
        int intValue;
        if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.h) >= 0 && intValue < h()) {
            return intValue;
        }
        return -1;
    }

    @Override // uzb
    public final rzb f(int i, rzb rzbVar, boolean z) {
        String str;
        Integer num;
        u4f.j(i, h());
        d83 d83Var = this.l;
        if (z) {
            str = d83Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = d83Var.d(i);
        long T = dkc.T(d83Var.b(i).b - d83Var.b(0).b) - this.i;
        ga gaVar = ga.c;
        rzbVar.h(str, num, 0, d, T, false);
        return rzbVar;
    }

    @Override // uzb
    public final int h() {
        return this.l.l.size();
    }

    @Override // uzb
    public final Object l(int i) {
        u4f.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override // uzb
    public final tzb m(int i, tzb tzbVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        n83 b;
        u4f.j(i, 1);
        d83 d83Var = this.l;
        boolean z3 = d83Var.d;
        long j4 = this.k;
        if (z3 && d83Var.e != -9223372036854775807L && d83Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    tzbVar.b(tzb.p, this.m, d83Var, this.e, this.f, this.g, true, (d83Var.d || d83Var.e == j2 || d83Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
                    return tzbVar;
                }
            }
            long j6 = this.i + j4;
            long d = d83Var.d(0);
            int i2 = 0;
            while (i2 < d83Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = d83Var.d(i2);
            }
            kd8 b2 = d83Var.b(i2);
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
            if (i3 != -1 && (b = ((wi9) ((ha) b2.c.get(i3)).c.get(0)).b()) != null && b.V(d) != j3) {
                j4 = (b.e(b.D(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        tzbVar.b(tzb.p, this.m, d83Var, this.e, this.f, this.g, true, (d83Var.d || d83Var.e == j2 || d83Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
        return tzbVar;
    }
}
