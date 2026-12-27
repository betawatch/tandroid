// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class f77 {
    public final ff3 c;
    public final a1c d;
    public final ux3 e;
    public long f;
    public int g;
    public boolean h;
    public d77 i;
    public final d77[] j;
    public final d77[] k;
    public d77 l;
    public d77 m;
    public int n;
    public Object o;
    public long p;
    public final xvd a = new xvd();
    public final zvd b = new zvd();
    public ArrayList q = new ArrayList();

    public f77(ff3 ff3Var, a1c a1cVar, ux3 ux3Var, int i) {
        this.c = ff3Var;
        this.d = a1cVar;
        this.e = ux3Var;
        this.j = new d77[i];
        this.k = new d77[i];
    }

    public static boolean m(d77[] d77VarArr, long[] jArr, d77 d77Var, long j) {
        for (int i = 0; i < d77VarArr.length; i++) {
            d77 d77Var2 = d77VarArr[i];
            if (d77Var2 != null) {
                d77 d77Var3 = d77Var;
                do {
                    d77Var3 = d77Var3.m;
                    if (d77Var3 == null) {
                        if (d77Var2 == d77Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (d77Var3 != d77Var2);
                return true;
            }
        }
        return false;
    }

    public static xc7 t(awd awdVar, Object obj, long j, long j2, zvd zvdVar, xvd xvdVar) {
        awdVar.g(obj, xvdVar);
        awdVar.n(xvdVar.c, zvdVar);
        awdVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                xvdVar.f(0);
            }
            xvdVar.g(0);
        }
        awdVar.g(obj, xvdVar);
        int c = xvdVar.c(j);
        return c == -1 ? new xc7(obj, j2, xvdVar.b(j)) : new xc7(obj, c, xvdVar.e(c), j2, -1);
    }

    public final d77 a() {
        d77 d77Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            d77[] d77VarArr = this.j;
            if (i2 >= d77VarArr.length) {
                break;
            }
            if (this.i.equals(d77VarArr[i2])) {
                d77VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            d77[] d77VarArr2 = this.k;
            int length = d77VarArr2.length;
            d77Var = this.i;
            if (i >= length) {
                break;
            }
            if (d77Var.equals(d77VarArr2[i])) {
                d77VarArr2[i] = this.i.m;
            }
            i++;
        }
        d77Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            d77 d77Var2 = this.i;
            this.o = d77Var2.b;
            this.p = d77Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        d77 d77Var = this.i;
        d77Var.getClass();
        this.o = d77Var.b;
        this.p = d77Var.g.a.d;
        while (d77Var != null) {
            d77Var.i();
            d77Var = d77Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final d77 c() {
        d77 d77Var = this.i;
        while (d77Var != null) {
            for (d77 d77Var2 : this.k) {
                if (d77Var == d77Var2) {
                    return d77Var;
                }
            }
            d77Var = d77Var.m;
        }
        return d77Var;
    }

    public final d77 d() {
        d77 d77Var = this.i;
        while (d77Var != null) {
            for (d77 d77Var2 : this.j) {
                if (d77Var == d77Var2) {
                    return d77Var;
                }
            }
            d77Var = d77Var.m;
        }
        return d77Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e77 e(awd awdVar, d77 d77Var, long j) {
        awd awdVar2;
        ha haVar;
        e77 e77Var;
        xc7 xc7Var;
        awd awdVar3;
        Object obj;
        xvd xvdVar;
        long j2;
        long j3;
        zvd zvdVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        e77 e77Var2 = d77Var.g;
        long j7 = (d77Var.p + e77Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!e77Var2.g) {
            xc7 xc7Var2 = e77Var2.a;
            Object obj2 = xc7Var2.a;
            int i = xc7Var2.e;
            xvd xvdVar2 = this.a;
            awdVar.g(obj2, xvdVar2);
            if (!xc7Var2.c()) {
                if (i != -1) {
                    xvdVar2.f(i);
                }
                int e = xvdVar2.e(i);
                xvdVar2.g(i);
                ha haVar2 = ha.c;
                if (e != haVar2.a(i).a) {
                    return i(awdVar, xc7Var2.a, xc7Var2.e, e, e77Var2.e, xc7Var2.d);
                }
                awdVar.g(obj2, xvdVar2);
                xvdVar2.d(i);
                haVar2.a(i).getClass();
                return j(awdVar, xc7Var2.a, 0L, -9223372036854775807L, e77Var2.e, xc7Var2.d);
            }
            int i2 = xc7Var2.b;
            ha haVar3 = ha.c;
            int i3 = haVar3.a(i2).a;
            if (i3 != -1) {
                int a = haVar3.a(i2).a(xc7Var2.c);
                if (a < i3) {
                    return i(awdVar, xc7Var2.a, i2, a, e77Var2.d, xc7Var2.d);
                }
                long j10 = e77Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = xvdVar2.c;
                    long j11 = xvdVar2.d;
                    zvd zvdVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        awdVar.n(i4, zvdVar2);
                        if (zvdVar2.h && !zvdVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    awdVar2 = awdVar;
                    haVar = haVar3;
                    long j12 = j9;
                    Pair j13 = awdVar2.j(zvdVar2, xvdVar2, xvdVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    awdVar2 = awdVar;
                    haVar = haVar3;
                }
                int i5 = xc7Var2.b;
                awdVar2.g(obj2, xvdVar2);
                xvdVar2.d(i5);
                haVar.a(i5).getClass();
                return j(awdVar2, xc7Var2.a, Math.max(0L, j10), j9, e77Var2.d, xc7Var2.d);
            }
            return null;
        }
        e77 e77Var3 = d77Var.g;
        xc7 xc7Var3 = e77Var3.a;
        long j14 = e77Var3.d;
        int b = awdVar.b(xc7Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        xvd xvdVar3 = this.a;
        zvd zvdVar3 = this.b;
        int d = awdVar.d(b, xvdVar3, zvdVar3, i6, z);
        if (d != -1) {
            int i7 = awdVar.f(d, xvdVar3, true).c;
            Object obj3 = xvdVar3.b;
            obj3.getClass();
            long j15 = xc7Var3.d;
            e77Var = null;
            if (awdVar.m(i7, zvdVar3, 0L).m == d) {
                int i8 = xvdVar3.c;
                if (xvdVar3.d == -9223372036854775807L) {
                    awdVar.n(i8, zvdVar3);
                    if (zvdVar3.h && !zvdVar3.j) {
                        j5 = Math.max(0L, j7);
                        xc7Var = xc7Var3;
                        long j16 = j5;
                        j6 = awdVar.j(zvdVar3, xvdVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            d77 d77Var2 = d77Var.m;
                            if (d77Var2 == null || !d77Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = d77Var2.g.a.d;
                            }
                            awdVar3 = awdVar;
                            j3 = j16;
                            zvdVar = zvdVar3;
                            xvdVar = xvdVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                xc7Var = xc7Var3;
                long j162 = j5;
                j6 = awdVar.j(zvdVar3, xvdVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                xc7Var = xc7Var3;
                awdVar3 = awdVar;
                obj = obj3;
                xvdVar = xvdVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                zvdVar = zvdVar3;
                j4 = 0;
            }
            xc7 t = t(awdVar3, obj, j4, j2, zvdVar, xvdVar);
            long j17 = j4;
            xvd xvdVar4 = xvdVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                awdVar3.g(xc7Var.a, xvdVar4).getClass();
                if (ha.c.a > 0) {
                    xvdVar4.g(0);
                }
            }
            return h(awdVar3, t, j8, j17, j3);
        }
        e77Var = null;
        return e77Var;
    }

    public final d77 f() {
        d77[] d77VarArr = this.j;
        if (d77VarArr.length == 0) {
            return null;
        }
        d77 d77Var = d77VarArr[0];
        for (d77 d77Var2 = this.i; d77Var2 != null; d77Var2 = d77Var2.m) {
            int length = d77VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (d77Var2 == d77VarArr[i]) {
                    d77Var = d77Var2;
                    break;
                }
                i++;
            }
        }
        return d77Var;
    }

    public final long g(awd awdVar, xc7 xc7Var) {
        Object obj = xc7Var.a;
        xvd xvdVar = this.a;
        awdVar.g(obj, xvdVar);
        if (xc7Var.c()) {
            return xvdVar.a(xc7Var.b, xc7Var.c);
        }
        int i = xc7Var.e;
        if (i == -1) {
            return xvdVar.d;
        }
        xvdVar.d(i);
        return 0L;
    }

    public final e77 h(awd awdVar, xc7 xc7Var, long j, long j2, long j3) {
        awdVar.g(xc7Var.a, this.a);
        boolean c = xc7Var.c();
        Object obj = xc7Var.a;
        return c ? i(awdVar, obj, xc7Var.b, xc7Var.c, j, xc7Var.d) : j(awdVar, obj, j2, j3, j, xc7Var.d);
    }

    public final e77 i(awd awdVar, Object obj, int i, int i2, long j, long j2) {
        xc7 xc7Var = new xc7(obj, i, i2, j2, -1);
        xvd xvdVar = this.a;
        long a = awdVar.g(obj, xvdVar).a(i, i2);
        if (i2 == xvdVar.e(i)) {
            ha haVar = ha.c;
        }
        xvdVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new e77(xc7Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final e77 j(awd awdVar, Object obj, long j, long j2, long j3, long j4) {
        xvd xvdVar = this.a;
        awdVar.g(obj, xvdVar);
        int b = xvdVar.b(j);
        if (b != -1) {
            xvdVar.g(b);
            xvdVar.g(b);
        }
        xc7 xc7Var = new xc7(obj, j4, b);
        boolean z = !xc7Var.c() && b == -1;
        boolean o = o(awdVar, xc7Var);
        boolean n = n(awdVar, xc7Var, z);
        long g = g(awdVar, xc7Var);
        return new e77(xc7Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final d77 k(int i) {
        return this.k[i];
    }

    public final e77 l(awd awdVar, e77 e77Var) {
        xc7 xc7Var = e77Var.a;
        int i = xc7Var.e;
        boolean z = !xc7Var.c() && i == -1;
        boolean o = o(awdVar, xc7Var);
        boolean n = n(awdVar, xc7Var, z);
        long g = g(awdVar, xc7Var);
        Object obj = xc7Var.a;
        xvd xvdVar = this.a;
        awdVar.g(obj, xvdVar);
        if (xc7Var.c()) {
            xvdVar.g(xc7Var.b);
        } else if (i != -1) {
            xvdVar.g(i);
        }
        return new e77(xc7Var, e77Var.b, e77Var.c, e77Var.d, g, false, z, o, n);
    }

    public final boolean n(awd awdVar, xc7 xc7Var, boolean z) {
        int b = awdVar.b(xc7Var.a);
        xvd xvdVar = this.a;
        int i = awdVar.f(b, xvdVar, false).c;
        zvd zvdVar = this.b;
        return !awdVar.m(i, zvdVar, 0L).h && awdVar.d(b, xvdVar, zvdVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(awd awdVar, xc7 xc7Var) {
        boolean z = !xc7Var.c() && xc7Var.e == -1;
        Object obj = xc7Var.a;
        if (z) {
            if (awdVar.m(awdVar.g(obj, this.a).c, this.b, 0L).n == awdVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        d77 d77Var = this.m;
        if (d77Var == null || d77Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                d77 d77Var2 = (d77) this.q.get(i);
                if (!d77Var2.h()) {
                    this.m = d77Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        d77 d77Var;
        r06 p = t06.p();
        for (d77 d77Var2 = this.i; d77Var2 != null; d77Var2 = d77Var2.m) {
            p.c(d77Var2.g.a);
        }
        d77[] d77VarArr = this.j;
        this.d.f(new rt6((Object) this, (Object) p, (Object) ((d77VarArr.length == 0 || (d77Var = d77VarArr[0]) == null) ? null : d77Var.g.a), (byte) 14));
    }

    public final void r(long j) {
        d77 d77Var = this.l;
        if (d77Var != null) {
            i4h.q(d77Var.m == null);
            if (d77Var.e) {
                d77Var.a.v(j - d77Var.p);
            }
        }
    }

    public final int s(d77 d77Var) {
        d77[] d77VarArr;
        d77[] d77VarArr2;
        d77Var.getClass();
        if (d77Var == this.l) {
            return 0;
        }
        this.l = d77Var;
        int i = 0;
        while (true) {
            d77Var = d77Var.m;
            if (d77Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                d77VarArr = this.j;
                int length = d77VarArr.length;
                d77VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (d77Var == d77VarArr[i2]) {
                    d77 d77Var2 = this.i;
                    d77VarArr[i2] = d77Var2;
                    d77VarArr2[i2] = d77Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < d77VarArr2.length; i3++) {
                if (d77Var == d77VarArr2[i3]) {
                    d77VarArr2[i3] = d77VarArr[i3];
                    i |= 2;
                }
            }
            d77Var.i();
            this.n--;
        }
        d77 d77Var3 = this.l;
        d77Var3.getClass();
        if (d77Var3.m != null) {
            d77Var3.b();
            d77Var3.m = null;
            d77Var3.c();
        }
        q();
        return i;
    }

    public final xc7 u(iw8 iw8Var, awd awdVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        xvd xvdVar = this.a;
        int i = awdVar.g(obj, xvdVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = awdVar.b(obj2)) == -1 || awdVar.f(b, xvdVar, false).c != i) {
            d77 d77Var = this.i;
            while (true) {
                if (d77Var == null) {
                    d77 d77Var2 = this.i;
                    while (true) {
                        if (d77Var2 != null) {
                            int b2 = awdVar.b(d77Var2.b);
                            if (b2 != -1 && awdVar.f(b2, xvdVar, false).c == i) {
                                v = d77Var2.g.a.d;
                                break;
                            }
                            d77Var2 = d77Var2.m;
                        } else {
                            v = v(obj);
                            if (v == -1) {
                                v = this.f;
                                this.f = 1 + v;
                                if (this.i == null) {
                                    this.o = obj;
                                    this.p = v;
                                }
                            }
                        }
                    }
                } else {
                    if (d77Var.b.equals(obj)) {
                        v = d77Var.g.a.d;
                        break;
                    }
                    d77Var = d77Var.m;
                }
            }
        } else {
            v = this.p;
        }
        zvd zvdVar = this.b;
        if (!z && !z2) {
            xc7 xc7Var = iw8Var.b;
            long j2 = v;
            xc7 t = t(awdVar, obj, j, j2, zvdVar, xvdVar);
            if (xc7Var.c() && xc7Var.equals(t)) {
                return xc7Var;
            }
            awdVar.g(obj, xvdVar);
            return new xc7(obj, j2, xvdVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        awdVar.g(obj3, xvdVar);
        awdVar.n(xvdVar.c, zvdVar);
        int b3 = awdVar.b(obj);
        boolean z4 = false;
        while (b3 >= zvdVar.m) {
            awdVar.f(b3, xvdVar, true);
            boolean z5 = ha.c.a <= 0 ? z3 : true;
            z4 |= z5;
            zvd zvdVar2 = zvdVar;
            if (xvdVar.c(xvdVar.d) != -1) {
                obj3 = xvdVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || xvdVar.d != 0)) {
                zvdVar = zvdVar2;
                break;
            }
            b3--;
            z3 = false;
            zvdVar = zvdVar2;
        }
        xc7 t2 = t(awdVar, obj3, j, j3, zvdVar, xvdVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            awdVar.g(obj4, xvdVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new xc7(obj4, t2.d, xvdVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            d77 d77Var = (d77) this.q.get(i);
            if (d77Var.b.equals(obj)) {
                return d77Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(awd awdVar) {
        awd awdVar2;
        d77 d77Var;
        d77 d77Var2 = this.i;
        if (d77Var2 == null) {
            return 0;
        }
        int b = awdVar.b(d77Var2.b);
        while (true) {
            awdVar2 = awdVar;
            b = awdVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                d77Var = d77Var2.m;
                if (d77Var == null || d77Var2.g.g) {
                    break;
                }
                d77Var2 = d77Var;
            }
            if (b == -1 || d77Var == null || awdVar2.b(d77Var.b) != b) {
                break;
            }
            d77Var2 = d77Var;
            awdVar = awdVar2;
        }
        int s = s(d77Var2);
        d77Var2.g = l(awdVar2, d77Var2.g);
        return s;
    }

    public final int x(awd awdVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        e77 b;
        d77 d77Var = null;
        for (d77 d77Var2 = this.i; d77Var2 != null; d77Var2 = d77Var2.m) {
            e77 e77Var = d77Var2.g;
            xc7 xc7Var = e77Var.a;
            if (d77Var != null) {
                e77 e = e(awdVar, d77Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = e77Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = e77Var.b;
                    i = 0;
                    if (xc7Var.equals(e.a)) {
                        if (j5 == j3) {
                            b = e;
                        } else if (j4 != -9223372036854775807L) {
                            long j6 = e.c;
                            if (j6 != -9223372036854775807L) {
                                if (Math.abs((j3 - j6) - (j5 - j4)) < 5000000) {
                                    b = e.b(j5, j4);
                                }
                            }
                        }
                    }
                }
                return s(d77Var);
            }
            b = l(awdVar, e77Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = e77Var.d;
            long j8 = e77Var.e;
            e77 a = b.a(j7);
            d77Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + d77Var2.p;
                int i2 = (a.f || !m(this.j, jArr, d77Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, d77Var2, j10);
                int s = s(d77Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && xc7Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            d77Var = d77Var2;
        }
        return 0;
    }
}
