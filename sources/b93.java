// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class b93 extends a2c {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final u83 l;
    public final hz6 m;
    public final bz6 n;

    public b93(long j, long j2, long j3, int i, long j4, long j5, long j6, u83 u83Var, hz6 hz6Var, bz6 bz6Var) {
        a7f.p(u83Var.d == (bz6Var != null));
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = u83Var;
        this.m = hz6Var;
        this.n = bz6Var;
    }

    @Override // a2c
    public final int b(Object obj) {
        int intValue;
        if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.h) >= 0 && intValue < h()) {
            return intValue;
        }
        return -1;
    }

    @Override // a2c
    public final x1c f(int i, x1c x1cVar, boolean z) {
        String str;
        Integer num;
        a7f.j(i, h());
        u83 u83Var = this.l;
        if (z) {
            str = u83Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = u83Var.d(i);
        long T = gmc.T(u83Var.b(i).b - u83Var.b(0).b) - this.i;
        ha haVar = ha.c;
        x1cVar.h(str, num, 0, d, T, false);
        return x1cVar;
    }

    @Override // a2c
    public final int h() {
        return this.l.l.size();
    }

    @Override // a2c
    public final Object l(int i) {
        a7f.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override // a2c
    public final z1c m(int i, z1c z1cVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        e93 b;
        a7f.j(i, 1);
        u83 u83Var = this.l;
        boolean z3 = u83Var.d;
        long j4 = this.k;
        if (z3 && u83Var.e != -9223372036854775807L && u83Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    z1cVar.b(z1c.p, this.m, u83Var, this.e, this.f, this.g, true, (u83Var.d || u83Var.e == j2 || u83Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
                    return z1cVar;
                }
            }
            long j6 = this.i + j4;
            long d = u83Var.d(0);
            int i2 = 0;
            while (i2 < u83Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = u83Var.d(i2);
            }
            if8 b2 = u83Var.b(i2);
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
            if (i3 != -1 && (b = ((sk9) ((ia) b2.c.get(i3)).c.get(0)).b()) != null && b.Z1(d) != j3) {
                j4 = (b.c(b.A0(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        z1cVar.b(z1c.p, this.m, u83Var, this.e, this.f, this.g, true, (u83Var.d || u83Var.e == j2 || u83Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
        return z1cVar;
    }
}
