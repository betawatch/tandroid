// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n53 extends dze {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final g53 l;
    public final pu6 m;
    public final ju6 n;

    public n53(long j, long j2, long j3, int i, long j4, long j5, long j6, g53 g53Var, pu6 pu6Var, ju6 ju6Var) {
        d7i.q(g53Var.d == (ju6Var != null));
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = g53Var;
        this.m = pu6Var;
        this.n = ju6Var;
    }

    @Override // dze
    public final int b(Object obj) {
        int intValue;
        if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.h) >= 0 && intValue < h()) {
            return intValue;
        }
        return -1;
    }

    @Override // dze
    public final aze f(int i, aze azeVar, boolean z) {
        String str;
        Integer num;
        d7i.j(i, h());
        g53 g53Var = this.l;
        if (z) {
            str = g53Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = g53Var.d(i);
        long X = ojf.X(g53Var.b(i).b - g53Var.b(0).b) - this.i;
        ha haVar = ha.c;
        azeVar.h(str, num, 0, d, X, false);
        return azeVar;
    }

    @Override // dze
    public final int h() {
        return this.l.l.size();
    }

    @Override // dze
    public final Object l(int i) {
        d7i.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override // dze
    public final cze m(int i, cze czeVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        r53 b;
        d7i.j(i, 1);
        g53 g53Var = this.l;
        boolean z3 = g53Var.d;
        long j4 = this.k;
        if (z3 && g53Var.e != -9223372036854775807L && g53Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    czeVar.b(cze.p, this.m, g53Var, this.e, this.f, this.g, true, (g53Var.d || g53Var.e == j2 || g53Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
                    return czeVar;
                }
            }
            long j6 = this.i + j4;
            long d = g53Var.d(0);
            int i2 = 0;
            while (i2 < g53Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = g53Var.d(i2);
            }
            m98 b2 = g53Var.b(i2);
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
                if (((ia) list.get(i3)).b == 2) {
                    break;
                }
                i3++;
                j5 = j3;
            }
            if (i3 != -1 && (b = ((pc9) ((ia) b2.c.get(i3)).c.get(0)).b()) != null && b.h0(d) != j3) {
                j4 = (b.c(b.T(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        czeVar.b(cze.p, this.m, g53Var, this.e, this.f, this.g, true, (g53Var.d || g53Var.e == j2 || g53Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
        return czeVar;
    }
}
