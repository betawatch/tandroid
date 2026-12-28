// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g83 extends cne {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final z73 l;
    public final nz6 m;
    public final hz6 n;

    public g83(long j, long j2, long j3, int i, long j4, long j5, long j6, z73 z73Var, nz6 nz6Var, hz6 hz6Var) {
        evh.q(z73Var.d == (hz6Var != null));
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z73Var;
        this.m = nz6Var;
        this.n = hz6Var;
    }

    @Override // cne
    public final int b(Object obj) {
        int intValue;
        if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.h) >= 0 && intValue < h()) {
            return intValue;
        }
        return -1;
    }

    @Override // cne
    public final zme f(int i, zme zmeVar, boolean z) {
        String str;
        Integer num;
        evh.j(i, h());
        z73 z73Var = this.l;
        if (z) {
            str = z73Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = z73Var.d(i);
        long X = t7f.X(z73Var.b(i).b - z73Var.b(0).b) - this.i;
        fa faVar = fa.c;
        zmeVar.h(str, num, 0, d, X, false);
        return zmeVar;
    }

    @Override // cne
    public final int h() {
        return this.l.l.size();
    }

    @Override // cne
    public final Object l(int i) {
        evh.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override // cne
    public final bne m(int i, bne bneVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        j83 c;
        evh.j(i, 1);
        z73 z73Var = this.l;
        boolean z3 = z73Var.d;
        long j4 = this.k;
        if (z3 && z73Var.e != -9223372036854775807L && z73Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    bneVar.b(bne.p, this.m, z73Var, this.e, this.f, this.g, true, (z73Var.d || z73Var.e == j2 || z73Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
                    return bneVar;
                }
            }
            long j6 = this.i + j4;
            long d = z73Var.d(0);
            int i2 = 0;
            while (i2 < z73Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = z73Var.d(i2);
            }
            if8 b = z73Var.b(i2);
            List list = b.c;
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
                if (((ga) list.get(i3)).b == 2) {
                    break;
                }
                i3++;
                j5 = j3;
            }
            if (i3 != -1 && (c = ((bk9) ((ga) b.c.get(i3)).c.get(0)).c()) != null && c.M0(d) != j3) {
                j4 = (c.b(c.p0(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        bneVar.b(bne.p, this.m, z73Var, this.e, this.f, this.g, true, (z73Var.d || z73Var.e == j2 || z73Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
        return bneVar;
    }
}
