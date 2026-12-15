// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class g07 {
    public final zc3 c;
    public final crb d;
    public final hx3 e;
    public long f;
    public int g;
    public boolean h;
    public e07 i;
    public final e07[] j;
    public final e07[] k;
    public e07 l;
    public e07 m;
    public int n;
    public Object o;
    public long p;
    public final g2c a = new g2c();
    public final i2c b = new i2c();
    public ArrayList q = new ArrayList();

    public g07(zc3 zc3Var, crb crbVar, hx3 hx3Var, int i) {
        this.c = zc3Var;
        this.d = crbVar;
        this.e = hx3Var;
        this.j = new e07[i];
        this.k = new e07[i];
    }

    public static boolean m(e07[] e07VarArr, long[] jArr, e07 e07Var, long j) {
        for (int i = 0; i < e07VarArr.length; i++) {
            e07 e07Var2 = e07VarArr[i];
            if (e07Var2 != null) {
                e07 e07Var3 = e07Var;
                do {
                    e07Var3 = e07Var3.m;
                    if (e07Var3 == null) {
                        if (e07Var2 == e07Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (e07Var3 != e07Var2);
                return true;
            }
        }
        return false;
    }

    public static a67 t(j2c j2cVar, Object obj, long j, long j2, i2c i2cVar, g2c g2cVar) {
        j2cVar.g(obj, g2cVar);
        j2cVar.n(g2cVar.c, i2cVar);
        j2cVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                g2cVar.f(0);
            }
            g2cVar.g(0);
        }
        j2cVar.g(obj, g2cVar);
        int c = g2cVar.c(j);
        return c == -1 ? new a67(obj, j2, g2cVar.b(j)) : new a67(obj, c, g2cVar.e(c), j2, -1);
    }

    public final e07 a() {
        e07 e07Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            e07[] e07VarArr = this.j;
            if (i2 >= e07VarArr.length) {
                break;
            }
            if (this.i.equals(e07VarArr[i2])) {
                e07VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            e07[] e07VarArr2 = this.k;
            int length = e07VarArr2.length;
            e07Var = this.i;
            if (i >= length) {
                break;
            }
            if (e07Var.equals(e07VarArr2[i])) {
                e07VarArr2[i] = this.i.m;
            }
            i++;
        }
        e07Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            e07 e07Var2 = this.i;
            this.o = e07Var2.b;
            this.p = e07Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        e07 e07Var = this.i;
        e07Var.getClass();
        this.o = e07Var.b;
        this.p = e07Var.g.a.d;
        while (e07Var != null) {
            e07Var.i();
            e07Var = e07Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final e07 c() {
        e07 e07Var = this.i;
        while (e07Var != null) {
            for (e07 e07Var2 : this.k) {
                if (e07Var == e07Var2) {
                    return e07Var;
                }
            }
            e07Var = e07Var.m;
        }
        return e07Var;
    }

    public final e07 d() {
        e07 e07Var = this.i;
        while (e07Var != null) {
            for (e07 e07Var2 : this.j) {
                if (e07Var == e07Var2) {
                    return e07Var;
                }
            }
            e07Var = e07Var.m;
        }
        return e07Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final f07 e(j2c j2cVar, e07 e07Var, long j) {
        j2c j2cVar2;
        ha haVar;
        f07 f07Var;
        a67 a67Var;
        j2c j2cVar3;
        Object obj;
        g2c g2cVar;
        long j2;
        long j3;
        i2c i2cVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        f07 f07Var2 = e07Var.g;
        long j7 = (e07Var.p + f07Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!f07Var2.g) {
            a67 a67Var2 = f07Var2.a;
            Object obj2 = a67Var2.a;
            int i = a67Var2.e;
            g2c g2cVar2 = this.a;
            j2cVar.g(obj2, g2cVar2);
            if (!a67Var2.c()) {
                if (i != -1) {
                    g2cVar2.f(i);
                }
                int e = g2cVar2.e(i);
                g2cVar2.g(i);
                ha haVar2 = ha.c;
                if (e != haVar2.a(i).a) {
                    return i(j2cVar, a67Var2.a, a67Var2.e, e, f07Var2.e, a67Var2.d);
                }
                j2cVar.g(obj2, g2cVar2);
                g2cVar2.d(i);
                haVar2.a(i).getClass();
                return j(j2cVar, a67Var2.a, 0L, -9223372036854775807L, f07Var2.e, a67Var2.d);
            }
            int i2 = a67Var2.b;
            ha haVar3 = ha.c;
            int i3 = haVar3.a(i2).a;
            if (i3 != -1) {
                int a = haVar3.a(i2).a(a67Var2.c);
                if (a < i3) {
                    return i(j2cVar, a67Var2.a, i2, a, f07Var2.d, a67Var2.d);
                }
                long j10 = f07Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = g2cVar2.c;
                    long j11 = g2cVar2.d;
                    i2c i2cVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        j2cVar.n(i4, i2cVar2);
                        if (i2cVar2.h && !i2cVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    j2cVar2 = j2cVar;
                    haVar = haVar3;
                    long j12 = j9;
                    Pair j13 = j2cVar2.j(i2cVar2, g2cVar2, g2cVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    j2cVar2 = j2cVar;
                    haVar = haVar3;
                }
                int i5 = a67Var2.b;
                j2cVar2.g(obj2, g2cVar2);
                g2cVar2.d(i5);
                haVar.a(i5).getClass();
                return j(j2cVar2, a67Var2.a, Math.max(0L, j10), j9, f07Var2.d, a67Var2.d);
            }
            return null;
        }
        f07 f07Var3 = e07Var.g;
        a67 a67Var3 = f07Var3.a;
        long j14 = f07Var3.d;
        int b = j2cVar.b(a67Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        g2c g2cVar3 = this.a;
        i2c i2cVar3 = this.b;
        int d = j2cVar.d(b, g2cVar3, i2cVar3, i6, z);
        if (d != -1) {
            int i7 = j2cVar.f(d, g2cVar3, true).c;
            Object obj3 = g2cVar3.b;
            obj3.getClass();
            long j15 = a67Var3.d;
            f07Var = null;
            if (j2cVar.m(i7, i2cVar3, 0L).m == d) {
                int i8 = g2cVar3.c;
                if (g2cVar3.d == -9223372036854775807L) {
                    j2cVar.n(i8, i2cVar3);
                    if (i2cVar3.h && !i2cVar3.j) {
                        j5 = Math.max(0L, j7);
                        a67Var = a67Var3;
                        long j16 = j5;
                        j6 = j2cVar.j(i2cVar3, g2cVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            e07 e07Var2 = e07Var.m;
                            if (e07Var2 == null || !e07Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = e07Var2.g.a.d;
                            }
                            j2cVar3 = j2cVar;
                            j3 = j16;
                            i2cVar = i2cVar3;
                            g2cVar = g2cVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                a67Var = a67Var3;
                long j162 = j5;
                j6 = j2cVar.j(i2cVar3, g2cVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                a67Var = a67Var3;
                j2cVar3 = j2cVar;
                obj = obj3;
                g2cVar = g2cVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                i2cVar = i2cVar3;
                j4 = 0;
            }
            a67 t = t(j2cVar3, obj, j4, j2, i2cVar, g2cVar);
            long j17 = j4;
            g2c g2cVar4 = g2cVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                j2cVar3.g(a67Var.a, g2cVar4).getClass();
                if (ha.c.a > 0) {
                    g2cVar4.g(0);
                }
            }
            return h(j2cVar3, t, j8, j17, j3);
        }
        f07Var = null;
        return f07Var;
    }

    public final e07 f() {
        e07[] e07VarArr = this.j;
        if (e07VarArr.length == 0) {
            return null;
        }
        e07 e07Var = e07VarArr[0];
        for (e07 e07Var2 = this.i; e07Var2 != null; e07Var2 = e07Var2.m) {
            int length = e07VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (e07Var2 == e07VarArr[i]) {
                    e07Var = e07Var2;
                    break;
                }
                i++;
            }
        }
        return e07Var;
    }

    public final long g(j2c j2cVar, a67 a67Var) {
        Object obj = a67Var.a;
        g2c g2cVar = this.a;
        j2cVar.g(obj, g2cVar);
        if (a67Var.c()) {
            return g2cVar.a(a67Var.b, a67Var.c);
        }
        int i = a67Var.e;
        if (i == -1) {
            return g2cVar.d;
        }
        g2cVar.d(i);
        return 0L;
    }

    public final f07 h(j2c j2cVar, a67 a67Var, long j, long j2, long j3) {
        j2cVar.g(a67Var.a, this.a);
        boolean c = a67Var.c();
        Object obj = a67Var.a;
        return c ? i(j2cVar, obj, a67Var.b, a67Var.c, j, a67Var.d) : j(j2cVar, obj, j2, j3, j, a67Var.d);
    }

    public final f07 i(j2c j2cVar, Object obj, int i, int i2, long j, long j2) {
        a67 a67Var = new a67(obj, i, i2, j2, -1);
        g2c g2cVar = this.a;
        long a = j2cVar.g(obj, g2cVar).a(i, i2);
        if (i2 == g2cVar.e(i)) {
            ha haVar = ha.c;
        }
        g2cVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new f07(a67Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final f07 j(j2c j2cVar, Object obj, long j, long j2, long j3, long j4) {
        g2c g2cVar = this.a;
        j2cVar.g(obj, g2cVar);
        int b = g2cVar.b(j);
        if (b != -1) {
            g2cVar.g(b);
            g2cVar.g(b);
        }
        a67 a67Var = new a67(obj, j4, b);
        boolean z = !a67Var.c() && b == -1;
        boolean o = o(j2cVar, a67Var);
        boolean n = n(j2cVar, a67Var, z);
        long g = g(j2cVar, a67Var);
        return new f07(a67Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final e07 k(int i) {
        return this.k[i];
    }

    public final f07 l(j2c j2cVar, f07 f07Var) {
        a67 a67Var = f07Var.a;
        int i = a67Var.e;
        boolean z = !a67Var.c() && i == -1;
        boolean o = o(j2cVar, a67Var);
        boolean n = n(j2cVar, a67Var, z);
        long g = g(j2cVar, a67Var);
        Object obj = a67Var.a;
        g2c g2cVar = this.a;
        j2cVar.g(obj, g2cVar);
        if (a67Var.c()) {
            g2cVar.g(a67Var.b);
        } else if (i != -1) {
            g2cVar.g(i);
        }
        return new f07(a67Var, f07Var.b, f07Var.c, f07Var.d, g, false, z, o, n);
    }

    public final boolean n(j2c j2cVar, a67 a67Var, boolean z) {
        int b = j2cVar.b(a67Var.a);
        g2c g2cVar = this.a;
        int i = j2cVar.f(b, g2cVar, false).c;
        i2c i2cVar = this.b;
        return !j2cVar.m(i, i2cVar, 0L).h && j2cVar.d(b, g2cVar, i2cVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(j2c j2cVar, a67 a67Var) {
        boolean z = !a67Var.c() && a67Var.e == -1;
        Object obj = a67Var.a;
        if (z) {
            if (j2cVar.m(j2cVar.g(obj, this.a).c, this.b, 0L).n == j2cVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        e07 e07Var = this.m;
        if (e07Var == null || e07Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                e07 e07Var2 = (e07) this.q.get(i);
                if (!e07Var2.h()) {
                    this.m = e07Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        e07 e07Var;
        wu5 p = zu5.p();
        for (e07 e07Var2 = this.i; e07Var2 != null; e07Var2 = e07Var2.m) {
            p.c(e07Var2.g.a);
        }
        e07[] e07VarArr = this.j;
        this.d.e(new un6((Object) this, (Object) p, (Object) ((e07VarArr.length == 0 || (e07Var = e07VarArr[0]) == null) ? null : e07Var.g.a), (byte) 10));
    }

    public final void r(long j) {
        e07 e07Var = this.l;
        if (e07Var != null) {
            m7f.p(e07Var.m == null);
            if (e07Var.e) {
                e07Var.a.w(j - e07Var.p);
            }
        }
    }

    public final int s(e07 e07Var) {
        e07[] e07VarArr;
        e07[] e07VarArr2;
        e07Var.getClass();
        if (e07Var == this.l) {
            return 0;
        }
        this.l = e07Var;
        int i = 0;
        while (true) {
            e07Var = e07Var.m;
            if (e07Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                e07VarArr = this.j;
                int length = e07VarArr.length;
                e07VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (e07Var == e07VarArr[i2]) {
                    e07 e07Var2 = this.i;
                    e07VarArr[i2] = e07Var2;
                    e07VarArr2[i2] = e07Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < e07VarArr2.length; i3++) {
                if (e07Var == e07VarArr2[i3]) {
                    e07VarArr2[i3] = e07VarArr[i3];
                    i |= 2;
                }
            }
            e07Var.i();
            this.n--;
        }
        e07 e07Var3 = this.l;
        e07Var3.getClass();
        if (e07Var3.m != null) {
            e07Var3.b();
            e07Var3.m = null;
            e07Var3.c();
        }
        q();
        return i;
    }

    public final a67 u(io8 io8Var, j2c j2cVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        g2c g2cVar = this.a;
        int i = j2cVar.g(obj, g2cVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = j2cVar.b(obj2)) == -1 || j2cVar.f(b, g2cVar, false).c != i) {
            e07 e07Var = this.i;
            while (true) {
                if (e07Var == null) {
                    e07 e07Var2 = this.i;
                    while (true) {
                        if (e07Var2 != null) {
                            int b2 = j2cVar.b(e07Var2.b);
                            if (b2 != -1 && j2cVar.f(b2, g2cVar, false).c == i) {
                                v = e07Var2.g.a.d;
                                break;
                            }
                            e07Var2 = e07Var2.m;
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
                    if (e07Var.b.equals(obj)) {
                        v = e07Var.g.a.d;
                        break;
                    }
                    e07Var = e07Var.m;
                }
            }
        } else {
            v = this.p;
        }
        i2c i2cVar = this.b;
        if (!z && !z2) {
            a67 a67Var = io8Var.b;
            long j2 = v;
            a67 t = t(j2cVar, obj, j, j2, i2cVar, g2cVar);
            if (a67Var.c() && a67Var.equals(t)) {
                return a67Var;
            }
            j2cVar.g(obj, g2cVar);
            return new a67(obj, j2, g2cVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        j2cVar.g(obj3, g2cVar);
        j2cVar.n(g2cVar.c, i2cVar);
        int b3 = j2cVar.b(obj);
        boolean z4 = false;
        while (b3 >= i2cVar.m) {
            j2cVar.f(b3, g2cVar, true);
            boolean z5 = ha.c.a <= 0 ? z3 : true;
            z4 |= z5;
            i2c i2cVar2 = i2cVar;
            if (g2cVar.c(g2cVar.d) != -1) {
                obj3 = g2cVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || g2cVar.d != 0)) {
                i2cVar = i2cVar2;
                break;
            }
            b3--;
            z3 = false;
            i2cVar = i2cVar2;
        }
        a67 t2 = t(j2cVar, obj3, j, j3, i2cVar, g2cVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            j2cVar.g(obj4, g2cVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new a67(obj4, t2.d, g2cVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            e07 e07Var = (e07) this.q.get(i);
            if (e07Var.b.equals(obj)) {
                return e07Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(j2c j2cVar) {
        j2c j2cVar2;
        e07 e07Var;
        e07 e07Var2 = this.i;
        if (e07Var2 == null) {
            return 0;
        }
        int b = j2cVar.b(e07Var2.b);
        while (true) {
            j2cVar2 = j2cVar;
            b = j2cVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                e07Var = e07Var2.m;
                if (e07Var == null || e07Var2.g.g) {
                    break;
                }
                e07Var2 = e07Var;
            }
            if (b == -1 || e07Var == null || j2cVar2.b(e07Var.b) != b) {
                break;
            }
            e07Var2 = e07Var;
            j2cVar = j2cVar2;
        }
        int s = s(e07Var2);
        e07Var2.g = l(j2cVar2, e07Var2.g);
        return s;
    }

    public final int x(j2c j2cVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        f07 b;
        e07 e07Var = null;
        for (e07 e07Var2 = this.i; e07Var2 != null; e07Var2 = e07Var2.m) {
            f07 f07Var = e07Var2.g;
            a67 a67Var = f07Var.a;
            if (e07Var != null) {
                f07 e = e(j2cVar, e07Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = f07Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = f07Var.b;
                    i = 0;
                    if (a67Var.equals(e.a)) {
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
                return s(e07Var);
            }
            b = l(j2cVar, f07Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = f07Var.d;
            long j8 = f07Var.e;
            f07 a = b.a(j7);
            e07Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + e07Var2.p;
                int i2 = (a.f || !m(this.j, jArr, e07Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, e07Var2, j10);
                int s = s(e07Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && a67Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            e07Var = e07Var2;
        }
        return 0;
    }
}
