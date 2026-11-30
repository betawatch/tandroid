// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class s63 extends xvb {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final l63 l;
    public final lv6 m;
    public final fv6 n;

    public s63(long j, long j2, long j3, int i, long j4, long j5, long j6, l63 l63Var, lv6 lv6Var, fv6 fv6Var) {
        u0f.p(l63Var.d == (fv6Var != null));
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = l63Var;
        this.m = lv6Var;
        this.n = fv6Var;
    }

    @Override // xvb
    public final int b(Object obj) {
        int intValue;
        if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.h) >= 0 && intValue < h()) {
            return intValue;
        }
        return -1;
    }

    @Override // xvb
    public final uvb f(int i, uvb uvbVar, boolean z) {
        String str;
        Integer num;
        u0f.j(i, h());
        l63 l63Var = this.l;
        if (z) {
            str = l63Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = l63Var.d(i);
        long T = egc.T(l63Var.b(i).b - l63Var.b(0).b) - this.i;
        ea eaVar = ea.c;
        uvbVar.h(str, num, 0, d, T, false);
        return uvbVar;
    }

    @Override // xvb
    public final int h() {
        return this.l.l.size();
    }

    @Override // xvb
    public final Object l(int i) {
        u0f.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override // xvb
    public final wvb m(int i, wvb wvbVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        v63 b;
        u0f.j(i, 1);
        l63 l63Var = this.l;
        boolean z3 = l63Var.d;
        long j4 = this.k;
        if (z3 && l63Var.e != -9223372036854775807L && l63Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    wvbVar.b(wvb.p, this.m, l63Var, this.e, this.f, this.g, true, (l63Var.d || l63Var.e == j2 || l63Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
                    return wvbVar;
                }
            }
            long j6 = this.i + j4;
            long d = l63Var.d(0);
            int i2 = 0;
            while (i2 < l63Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = l63Var.d(i2);
            }
            aa8 b2 = l63Var.b(i2);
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
                if (((fa) list.get(i3)).b == 2) {
                    break;
                }
                i3++;
                j5 = j3;
            }
            if (i3 != -1 && (b = ((lf9) ((fa) b2.c.get(i3)).c.get(0)).b()) != null && b.W(d) != j3) {
                j4 = (b.f(b.G(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        wvbVar.b(wvb.p, this.m, l63Var, this.e, this.f, this.g, true, (l63Var.d || l63Var.e == j2 || l63Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
        return wvbVar;
    }
}
