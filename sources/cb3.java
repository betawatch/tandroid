// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cb3 extends nud {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final va3 l;
    public final x57 m;
    public final r57 n;

    public cb3(long j, long j2, long j3, int i, long j4, long j5, long j6, va3 va3Var, x57 x57Var, r57 r57Var) {
        v2h.q(va3Var.d == (r57Var != null));
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = va3Var;
        this.m = x57Var;
        this.n = r57Var;
    }

    @Override // nud
    public final int b(Object obj) {
        int intValue;
        if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.h) >= 0 && intValue < h()) {
            return intValue;
        }
        return -1;
    }

    @Override // nud
    public final kud f(int i, kud kudVar, boolean z) {
        String str;
        Integer num;
        v2h.j(i, h());
        va3 va3Var = this.l;
        if (z) {
            str = va3Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = va3Var.d(i);
        long X = ufe.X(va3Var.b(i).b - va3Var.b(0).b) - this.i;
        ha haVar = ha.c;
        kudVar.h(str, num, 0, d, X, false);
        return kudVar;
    }

    @Override // nud
    public final int h() {
        return this.l.l.size();
    }

    @Override // nud
    public final Object l(int i) {
        v2h.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override // nud
    public final mud m(int i, mud mudVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        fb3 b;
        v2h.j(i, 1);
        va3 va3Var = this.l;
        boolean z3 = va3Var.d;
        long j4 = this.k;
        if (z3 && va3Var.e != -9223372036854775807L && va3Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    mudVar.b(mud.p, this.m, va3Var, this.e, this.f, this.g, true, (va3Var.d || va3Var.e == j2 || va3Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
                    return mudVar;
                }
            }
            long j6 = this.i + j4;
            long d = va3Var.d(0);
            int i2 = 0;
            while (i2 < va3Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = va3Var.d(i2);
            }
            mm8 b2 = va3Var.b(i2);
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
            if (i3 != -1 && (b = ((hs9) ((ia) b2.c.get(i3)).c.get(0)).b()) != null && b.Z1(d) != j3) {
                j4 = (b.f(b.B0(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        mudVar.b(mud.p, this.m, va3Var, this.e, this.f, this.g, true, (va3Var.d || va3Var.e == j2 || va3Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
        return mudVar;
    }
}
