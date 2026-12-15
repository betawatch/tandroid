// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class f07 {
    public final zc3 c;
    public final yqb d;
    public final gx3 e;
    public long f;
    public int g;
    public boolean h;
    public d07 i;
    public final d07[] j;
    public final d07[] k;
    public d07 l;
    public d07 m;
    public int n;
    public Object o;
    public long p;
    public final e2c a = new e2c();
    public final g2c b = new g2c();
    public ArrayList q = new ArrayList();

    public f07(zc3 zc3Var, yqb yqbVar, gx3 gx3Var, int i) {
        this.c = zc3Var;
        this.d = yqbVar;
        this.e = gx3Var;
        this.j = new d07[i];
        this.k = new d07[i];
    }

    public static boolean m(d07[] d07VarArr, long[] jArr, d07 d07Var, long j) {
        for (int i = 0; i < d07VarArr.length; i++) {
            d07 d07Var2 = d07VarArr[i];
            if (d07Var2 != null) {
                d07 d07Var3 = d07Var;
                do {
                    d07Var3 = d07Var3.m;
                    if (d07Var3 == null) {
                        if (d07Var2 == d07Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (d07Var3 != d07Var2);
                return true;
            }
        }
        return false;
    }

    public static z57 t(h2c h2cVar, Object obj, long j, long j2, g2c g2cVar, e2c e2cVar) {
        h2cVar.g(obj, e2cVar);
        h2cVar.n(e2cVar.c, g2cVar);
        h2cVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                e2cVar.f(0);
            }
            e2cVar.g(0);
        }
        h2cVar.g(obj, e2cVar);
        int c = e2cVar.c(j);
        return c == -1 ? new z57(obj, j2, e2cVar.b(j)) : new z57(obj, c, e2cVar.e(c), j2, -1);
    }

    public final d07 a() {
        d07 d07Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            d07[] d07VarArr = this.j;
            if (i2 >= d07VarArr.length) {
                break;
            }
            if (this.i.equals(d07VarArr[i2])) {
                d07VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            d07[] d07VarArr2 = this.k;
            int length = d07VarArr2.length;
            d07Var = this.i;
            if (i >= length) {
                break;
            }
            if (d07Var.equals(d07VarArr2[i])) {
                d07VarArr2[i] = this.i.m;
            }
            i++;
        }
        d07Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            d07 d07Var2 = this.i;
            this.o = d07Var2.b;
            this.p = d07Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        d07 d07Var = this.i;
        d07Var.getClass();
        this.o = d07Var.b;
        this.p = d07Var.g.a.d;
        while (d07Var != null) {
            d07Var.i();
            d07Var = d07Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final d07 c() {
        d07 d07Var = this.i;
        while (d07Var != null) {
            for (d07 d07Var2 : this.k) {
                if (d07Var == d07Var2) {
                    return d07Var;
                }
            }
            d07Var = d07Var.m;
        }
        return d07Var;
    }

    public final d07 d() {
        d07 d07Var = this.i;
        while (d07Var != null) {
            for (d07 d07Var2 : this.j) {
                if (d07Var == d07Var2) {
                    return d07Var;
                }
            }
            d07Var = d07Var.m;
        }
        return d07Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e07 e(h2c h2cVar, d07 d07Var, long j) {
        h2c h2cVar2;
        ha haVar;
        e07 e07Var;
        z57 z57Var;
        h2c h2cVar3;
        Object obj;
        e2c e2cVar;
        long j2;
        long j3;
        g2c g2cVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        e07 e07Var2 = d07Var.g;
        long j7 = (d07Var.p + e07Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!e07Var2.g) {
            z57 z57Var2 = e07Var2.a;
            Object obj2 = z57Var2.a;
            int i = z57Var2.e;
            e2c e2cVar2 = this.a;
            h2cVar.g(obj2, e2cVar2);
            if (!z57Var2.c()) {
                if (i != -1) {
                    e2cVar2.f(i);
                }
                int e = e2cVar2.e(i);
                e2cVar2.g(i);
                ha haVar2 = ha.c;
                if (e != haVar2.a(i).a) {
                    return i(h2cVar, z57Var2.a, z57Var2.e, e, e07Var2.e, z57Var2.d);
                }
                h2cVar.g(obj2, e2cVar2);
                e2cVar2.d(i);
                haVar2.a(i).getClass();
                return j(h2cVar, z57Var2.a, 0L, -9223372036854775807L, e07Var2.e, z57Var2.d);
            }
            int i2 = z57Var2.b;
            ha haVar3 = ha.c;
            int i3 = haVar3.a(i2).a;
            if (i3 != -1) {
                int a = haVar3.a(i2).a(z57Var2.c);
                if (a < i3) {
                    return i(h2cVar, z57Var2.a, i2, a, e07Var2.d, z57Var2.d);
                }
                long j10 = e07Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = e2cVar2.c;
                    long j11 = e2cVar2.d;
                    g2c g2cVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        h2cVar.n(i4, g2cVar2);
                        if (g2cVar2.h && !g2cVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    h2cVar2 = h2cVar;
                    haVar = haVar3;
                    long j12 = j9;
                    Pair j13 = h2cVar2.j(g2cVar2, e2cVar2, e2cVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    h2cVar2 = h2cVar;
                    haVar = haVar3;
                }
                int i5 = z57Var2.b;
                h2cVar2.g(obj2, e2cVar2);
                e2cVar2.d(i5);
                haVar.a(i5).getClass();
                return j(h2cVar2, z57Var2.a, Math.max(0L, j10), j9, e07Var2.d, z57Var2.d);
            }
            return null;
        }
        e07 e07Var3 = d07Var.g;
        z57 z57Var3 = e07Var3.a;
        long j14 = e07Var3.d;
        int b = h2cVar.b(z57Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        e2c e2cVar3 = this.a;
        g2c g2cVar3 = this.b;
        int d = h2cVar.d(b, e2cVar3, g2cVar3, i6, z);
        if (d != -1) {
            int i7 = h2cVar.f(d, e2cVar3, true).c;
            Object obj3 = e2cVar3.b;
            obj3.getClass();
            long j15 = z57Var3.d;
            e07Var = null;
            if (h2cVar.m(i7, g2cVar3, 0L).m == d) {
                int i8 = e2cVar3.c;
                if (e2cVar3.d == -9223372036854775807L) {
                    h2cVar.n(i8, g2cVar3);
                    if (g2cVar3.h && !g2cVar3.j) {
                        j5 = Math.max(0L, j7);
                        z57Var = z57Var3;
                        long j16 = j5;
                        j6 = h2cVar.j(g2cVar3, e2cVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            d07 d07Var2 = d07Var.m;
                            if (d07Var2 == null || !d07Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = d07Var2.g.a.d;
                            }
                            h2cVar3 = h2cVar;
                            j3 = j16;
                            g2cVar = g2cVar3;
                            e2cVar = e2cVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                z57Var = z57Var3;
                long j162 = j5;
                j6 = h2cVar.j(g2cVar3, e2cVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                z57Var = z57Var3;
                h2cVar3 = h2cVar;
                obj = obj3;
                e2cVar = e2cVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                g2cVar = g2cVar3;
                j4 = 0;
            }
            z57 t = t(h2cVar3, obj, j4, j2, g2cVar, e2cVar);
            long j17 = j4;
            e2c e2cVar4 = e2cVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                h2cVar3.g(z57Var.a, e2cVar4).getClass();
                if (ha.c.a > 0) {
                    e2cVar4.g(0);
                }
            }
            return h(h2cVar3, t, j8, j17, j3);
        }
        e07Var = null;
        return e07Var;
    }

    public final d07 f() {
        d07[] d07VarArr = this.j;
        if (d07VarArr.length == 0) {
            return null;
        }
        d07 d07Var = d07VarArr[0];
        for (d07 d07Var2 = this.i; d07Var2 != null; d07Var2 = d07Var2.m) {
            int length = d07VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (d07Var2 == d07VarArr[i]) {
                    d07Var = d07Var2;
                    break;
                }
                i++;
            }
        }
        return d07Var;
    }

    public final long g(h2c h2cVar, z57 z57Var) {
        Object obj = z57Var.a;
        e2c e2cVar = this.a;
        h2cVar.g(obj, e2cVar);
        if (z57Var.c()) {
            return e2cVar.a(z57Var.b, z57Var.c);
        }
        int i = z57Var.e;
        if (i == -1) {
            return e2cVar.d;
        }
        e2cVar.d(i);
        return 0L;
    }

    public final e07 h(h2c h2cVar, z57 z57Var, long j, long j2, long j3) {
        h2cVar.g(z57Var.a, this.a);
        boolean c = z57Var.c();
        Object obj = z57Var.a;
        return c ? i(h2cVar, obj, z57Var.b, z57Var.c, j, z57Var.d) : j(h2cVar, obj, j2, j3, j, z57Var.d);
    }

    public final e07 i(h2c h2cVar, Object obj, int i, int i2, long j, long j2) {
        z57 z57Var = new z57(obj, i, i2, j2, -1);
        e2c e2cVar = this.a;
        long a = h2cVar.g(obj, e2cVar).a(i, i2);
        if (i2 == e2cVar.e(i)) {
            ha haVar = ha.c;
        }
        e2cVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new e07(z57Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final e07 j(h2c h2cVar, Object obj, long j, long j2, long j3, long j4) {
        e2c e2cVar = this.a;
        h2cVar.g(obj, e2cVar);
        int b = e2cVar.b(j);
        if (b != -1) {
            e2cVar.g(b);
            e2cVar.g(b);
        }
        z57 z57Var = new z57(obj, j4, b);
        boolean z = !z57Var.c() && b == -1;
        boolean o = o(h2cVar, z57Var);
        boolean n = n(h2cVar, z57Var, z);
        long g = g(h2cVar, z57Var);
        return new e07(z57Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final d07 k(int i) {
        return this.k[i];
    }

    public final e07 l(h2c h2cVar, e07 e07Var) {
        z57 z57Var = e07Var.a;
        int i = z57Var.e;
        boolean z = !z57Var.c() && i == -1;
        boolean o = o(h2cVar, z57Var);
        boolean n = n(h2cVar, z57Var, z);
        long g = g(h2cVar, z57Var);
        Object obj = z57Var.a;
        e2c e2cVar = this.a;
        h2cVar.g(obj, e2cVar);
        if (z57Var.c()) {
            e2cVar.g(z57Var.b);
        } else if (i != -1) {
            e2cVar.g(i);
        }
        return new e07(z57Var, e07Var.b, e07Var.c, e07Var.d, g, false, z, o, n);
    }

    public final boolean n(h2c h2cVar, z57 z57Var, boolean z) {
        int b = h2cVar.b(z57Var.a);
        e2c e2cVar = this.a;
        int i = h2cVar.f(b, e2cVar, false).c;
        g2c g2cVar = this.b;
        return !h2cVar.m(i, g2cVar, 0L).h && h2cVar.d(b, e2cVar, g2cVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(h2c h2cVar, z57 z57Var) {
        boolean z = !z57Var.c() && z57Var.e == -1;
        Object obj = z57Var.a;
        if (z) {
            if (h2cVar.m(h2cVar.g(obj, this.a).c, this.b, 0L).n == h2cVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        d07 d07Var = this.m;
        if (d07Var == null || d07Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                d07 d07Var2 = (d07) this.q.get(i);
                if (!d07Var2.h()) {
                    this.m = d07Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        d07 d07Var;
        vu5 p = yu5.p();
        for (d07 d07Var2 = this.i; d07Var2 != null; d07Var2 = d07Var2.m) {
            p.c(d07Var2.g.a);
        }
        d07[] d07VarArr = this.j;
        this.d.e(new tn6((Object) this, (Object) p, (Object) ((d07VarArr.length == 0 || (d07Var = d07VarArr[0]) == null) ? null : d07Var.g.a), (byte) 10));
    }

    public final void r(long j) {
        d07 d07Var = this.l;
        if (d07Var != null) {
            k7f.p(d07Var.m == null);
            if (d07Var.e) {
                d07Var.a.w(j - d07Var.p);
            }
        }
    }

    public final int s(d07 d07Var) {
        d07[] d07VarArr;
        d07[] d07VarArr2;
        d07Var.getClass();
        if (d07Var == this.l) {
            return 0;
        }
        this.l = d07Var;
        int i = 0;
        while (true) {
            d07Var = d07Var.m;
            if (d07Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                d07VarArr = this.j;
                int length = d07VarArr.length;
                d07VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (d07Var == d07VarArr[i2]) {
                    d07 d07Var2 = this.i;
                    d07VarArr[i2] = d07Var2;
                    d07VarArr2[i2] = d07Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < d07VarArr2.length; i3++) {
                if (d07Var == d07VarArr2[i3]) {
                    d07VarArr2[i3] = d07VarArr[i3];
                    i |= 2;
                }
            }
            d07Var.i();
            this.n--;
        }
        d07 d07Var3 = this.l;
        d07Var3.getClass();
        if (d07Var3.m != null) {
            d07Var3.b();
            d07Var3.m = null;
            d07Var3.c();
        }
        q();
        return i;
    }

    public final z57 u(ho8 ho8Var, h2c h2cVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        e2c e2cVar = this.a;
        int i = h2cVar.g(obj, e2cVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = h2cVar.b(obj2)) == -1 || h2cVar.f(b, e2cVar, false).c != i) {
            d07 d07Var = this.i;
            while (true) {
                if (d07Var == null) {
                    d07 d07Var2 = this.i;
                    while (true) {
                        if (d07Var2 != null) {
                            int b2 = h2cVar.b(d07Var2.b);
                            if (b2 != -1 && h2cVar.f(b2, e2cVar, false).c == i) {
                                v = d07Var2.g.a.d;
                                break;
                            }
                            d07Var2 = d07Var2.m;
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
                    if (d07Var.b.equals(obj)) {
                        v = d07Var.g.a.d;
                        break;
                    }
                    d07Var = d07Var.m;
                }
            }
        } else {
            v = this.p;
        }
        g2c g2cVar = this.b;
        if (!z && !z2) {
            z57 z57Var = ho8Var.b;
            long j2 = v;
            z57 t = t(h2cVar, obj, j, j2, g2cVar, e2cVar);
            if (z57Var.c() && z57Var.equals(t)) {
                return z57Var;
            }
            h2cVar.g(obj, e2cVar);
            return new z57(obj, j2, e2cVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        h2cVar.g(obj3, e2cVar);
        h2cVar.n(e2cVar.c, g2cVar);
        int b3 = h2cVar.b(obj);
        boolean z4 = false;
        while (b3 >= g2cVar.m) {
            h2cVar.f(b3, e2cVar, true);
            boolean z5 = ha.c.a <= 0 ? z3 : true;
            z4 |= z5;
            g2c g2cVar2 = g2cVar;
            if (e2cVar.c(e2cVar.d) != -1) {
                obj3 = e2cVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || e2cVar.d != 0)) {
                g2cVar = g2cVar2;
                break;
            }
            b3--;
            z3 = false;
            g2cVar = g2cVar2;
        }
        z57 t2 = t(h2cVar, obj3, j, j3, g2cVar, e2cVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            h2cVar.g(obj4, e2cVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new z57(obj4, t2.d, e2cVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            d07 d07Var = (d07) this.q.get(i);
            if (d07Var.b.equals(obj)) {
                return d07Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(h2c h2cVar) {
        h2c h2cVar2;
        d07 d07Var;
        d07 d07Var2 = this.i;
        if (d07Var2 == null) {
            return 0;
        }
        int b = h2cVar.b(d07Var2.b);
        while (true) {
            h2cVar2 = h2cVar;
            b = h2cVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                d07Var = d07Var2.m;
                if (d07Var == null || d07Var2.g.g) {
                    break;
                }
                d07Var2 = d07Var;
            }
            if (b == -1 || d07Var == null || h2cVar2.b(d07Var.b) != b) {
                break;
            }
            d07Var2 = d07Var;
            h2cVar = h2cVar2;
        }
        int s = s(d07Var2);
        d07Var2.g = l(h2cVar2, d07Var2.g);
        return s;
    }

    public final int x(h2c h2cVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        e07 b;
        d07 d07Var = null;
        for (d07 d07Var2 = this.i; d07Var2 != null; d07Var2 = d07Var2.m) {
            e07 e07Var = d07Var2.g;
            z57 z57Var = e07Var.a;
            if (d07Var != null) {
                e07 e = e(h2cVar, d07Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = e07Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = e07Var.b;
                    i = 0;
                    if (z57Var.equals(e.a)) {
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
                return s(d07Var);
            }
            b = l(h2cVar, e07Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = e07Var.d;
            long j8 = e07Var.e;
            e07 a = b.a(j7);
            d07Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + d07Var2.p;
                int i2 = (a.f || !m(this.j, jArr, d07Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, d07Var2, j10);
                int s = s(d07Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && z57Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            d07Var = d07Var2;
        }
        return 0;
    }
}
