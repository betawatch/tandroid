// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hz6 {
    public final lc3 c;
    public final gpb d;
    public final lw3 e;
    public long f;
    public int g;
    public boolean h;
    public fz6 i;
    public final fz6[] j;
    public final fz6[] k;
    public fz6 l;
    public fz6 m;
    public int n;
    public Object o;
    public long p;
    public final g0c a = new g0c();
    public final i0c b = new i0c();
    public ArrayList q = new ArrayList();

    public hz6(lc3 lc3Var, gpb gpbVar, lw3 lw3Var, int i) {
        this.c = lc3Var;
        this.d = gpbVar;
        this.e = lw3Var;
        this.j = new fz6[i];
        this.k = new fz6[i];
    }

    public static boolean m(fz6[] fz6VarArr, long[] jArr, fz6 fz6Var, long j) {
        for (int i = 0; i < fz6VarArr.length; i++) {
            fz6 fz6Var2 = fz6VarArr[i];
            if (fz6Var2 != null) {
                fz6 fz6Var3 = fz6Var;
                do {
                    fz6Var3 = fz6Var3.m;
                    if (fz6Var3 == null) {
                        if (fz6Var2 == fz6Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (fz6Var3 != fz6Var2);
                return true;
            }
        }
        return false;
    }

    public static b57 t(j0c j0cVar, Object obj, long j, long j2, i0c i0cVar, g0c g0cVar) {
        j0cVar.g(obj, g0cVar);
        j0cVar.n(g0cVar.c, i0cVar);
        j0cVar.b(obj);
        int i = ga.c.a;
        if (i != 0) {
            if (i == 1) {
                g0cVar.f(0);
            }
            g0cVar.g(0);
        }
        j0cVar.g(obj, g0cVar);
        int c = g0cVar.c(j);
        return c == -1 ? new b57(obj, j2, g0cVar.b(j)) : new b57(obj, c, g0cVar.e(c), j2, -1);
    }

    public final fz6 a() {
        fz6 fz6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            fz6[] fz6VarArr = this.j;
            if (i2 >= fz6VarArr.length) {
                break;
            }
            if (this.i.equals(fz6VarArr[i2])) {
                fz6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            fz6[] fz6VarArr2 = this.k;
            int length = fz6VarArr2.length;
            fz6Var = this.i;
            if (i >= length) {
                break;
            }
            if (fz6Var.equals(fz6VarArr2[i])) {
                fz6VarArr2[i] = this.i.m;
            }
            i++;
        }
        fz6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            fz6 fz6Var2 = this.i;
            this.o = fz6Var2.b;
            this.p = fz6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        fz6 fz6Var = this.i;
        fz6Var.getClass();
        this.o = fz6Var.b;
        this.p = fz6Var.g.a.d;
        while (fz6Var != null) {
            fz6Var.i();
            fz6Var = fz6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final fz6 c() {
        fz6 fz6Var = this.i;
        while (fz6Var != null) {
            for (fz6 fz6Var2 : this.k) {
                if (fz6Var == fz6Var2) {
                    return fz6Var;
                }
            }
            fz6Var = fz6Var.m;
        }
        return fz6Var;
    }

    public final fz6 d() {
        fz6 fz6Var = this.i;
        while (fz6Var != null) {
            for (fz6 fz6Var2 : this.j) {
                if (fz6Var == fz6Var2) {
                    return fz6Var;
                }
            }
            fz6Var = fz6Var.m;
        }
        return fz6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gz6 e(j0c j0cVar, fz6 fz6Var, long j) {
        j0c j0cVar2;
        ga gaVar;
        gz6 gz6Var;
        b57 b57Var;
        j0c j0cVar3;
        Object obj;
        g0c g0cVar;
        long j2;
        long j3;
        i0c i0cVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        gz6 gz6Var2 = fz6Var.g;
        long j7 = (fz6Var.p + gz6Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!gz6Var2.g) {
            b57 b57Var2 = gz6Var2.a;
            Object obj2 = b57Var2.a;
            int i = b57Var2.e;
            g0c g0cVar2 = this.a;
            j0cVar.g(obj2, g0cVar2);
            if (!b57Var2.c()) {
                if (i != -1) {
                    g0cVar2.f(i);
                }
                int e = g0cVar2.e(i);
                g0cVar2.g(i);
                ga gaVar2 = ga.c;
                if (e != gaVar2.a(i).a) {
                    return i(j0cVar, b57Var2.a, b57Var2.e, e, gz6Var2.e, b57Var2.d);
                }
                j0cVar.g(obj2, g0cVar2);
                g0cVar2.d(i);
                gaVar2.a(i).getClass();
                return j(j0cVar, b57Var2.a, 0L, -9223372036854775807L, gz6Var2.e, b57Var2.d);
            }
            int i2 = b57Var2.b;
            ga gaVar3 = ga.c;
            int i3 = gaVar3.a(i2).a;
            if (i3 != -1) {
                int a = gaVar3.a(i2).a(b57Var2.c);
                if (a < i3) {
                    return i(j0cVar, b57Var2.a, i2, a, gz6Var2.d, b57Var2.d);
                }
                long j10 = gz6Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = g0cVar2.c;
                    long j11 = g0cVar2.d;
                    i0c i0cVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        j0cVar.n(i4, i0cVar2);
                        if (i0cVar2.h && !i0cVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    j0cVar2 = j0cVar;
                    gaVar = gaVar3;
                    long j12 = j9;
                    Pair j13 = j0cVar2.j(i0cVar2, g0cVar2, g0cVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    j0cVar2 = j0cVar;
                    gaVar = gaVar3;
                }
                int i5 = b57Var2.b;
                j0cVar2.g(obj2, g0cVar2);
                g0cVar2.d(i5);
                gaVar.a(i5).getClass();
                return j(j0cVar2, b57Var2.a, Math.max(0L, j10), j9, gz6Var2.d, b57Var2.d);
            }
            return null;
        }
        gz6 gz6Var3 = fz6Var.g;
        b57 b57Var3 = gz6Var3.a;
        long j14 = gz6Var3.d;
        int b = j0cVar.b(b57Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        g0c g0cVar3 = this.a;
        i0c i0cVar3 = this.b;
        int d = j0cVar.d(b, g0cVar3, i0cVar3, i6, z);
        if (d != -1) {
            int i7 = j0cVar.f(d, g0cVar3, true).c;
            Object obj3 = g0cVar3.b;
            obj3.getClass();
            long j15 = b57Var3.d;
            gz6Var = null;
            if (j0cVar.m(i7, i0cVar3, 0L).m == d) {
                int i8 = g0cVar3.c;
                if (g0cVar3.d == -9223372036854775807L) {
                    j0cVar.n(i8, i0cVar3);
                    if (i0cVar3.h && !i0cVar3.j) {
                        j5 = Math.max(0L, j7);
                        b57Var = b57Var3;
                        long j16 = j5;
                        j6 = j0cVar.j(i0cVar3, g0cVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            fz6 fz6Var2 = fz6Var.m;
                            if (fz6Var2 == null || !fz6Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = fz6Var2.g.a.d;
                            }
                            j0cVar3 = j0cVar;
                            j3 = j16;
                            i0cVar = i0cVar3;
                            g0cVar = g0cVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                b57Var = b57Var3;
                long j162 = j5;
                j6 = j0cVar.j(i0cVar3, g0cVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                b57Var = b57Var3;
                j0cVar3 = j0cVar;
                obj = obj3;
                g0cVar = g0cVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                i0cVar = i0cVar3;
                j4 = 0;
            }
            b57 t = t(j0cVar3, obj, j4, j2, i0cVar, g0cVar);
            long j17 = j4;
            g0c g0cVar4 = g0cVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                j0cVar3.g(b57Var.a, g0cVar4).getClass();
                if (ga.c.a > 0) {
                    g0cVar4.g(0);
                }
            }
            return h(j0cVar3, t, j8, j17, j3);
        }
        gz6Var = null;
        return gz6Var;
    }

    public final fz6 f() {
        fz6[] fz6VarArr = this.j;
        if (fz6VarArr.length == 0) {
            return null;
        }
        fz6 fz6Var = fz6VarArr[0];
        for (fz6 fz6Var2 = this.i; fz6Var2 != null; fz6Var2 = fz6Var2.m) {
            int length = fz6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (fz6Var2 == fz6VarArr[i]) {
                    fz6Var = fz6Var2;
                    break;
                }
                i++;
            }
        }
        return fz6Var;
    }

    public final long g(j0c j0cVar, b57 b57Var) {
        Object obj = b57Var.a;
        g0c g0cVar = this.a;
        j0cVar.g(obj, g0cVar);
        if (b57Var.c()) {
            return g0cVar.a(b57Var.b, b57Var.c);
        }
        int i = b57Var.e;
        if (i == -1) {
            return g0cVar.d;
        }
        g0cVar.d(i);
        return 0L;
    }

    public final gz6 h(j0c j0cVar, b57 b57Var, long j, long j2, long j3) {
        j0cVar.g(b57Var.a, this.a);
        boolean c = b57Var.c();
        Object obj = b57Var.a;
        return c ? i(j0cVar, obj, b57Var.b, b57Var.c, j, b57Var.d) : j(j0cVar, obj, j2, j3, j, b57Var.d);
    }

    public final gz6 i(j0c j0cVar, Object obj, int i, int i2, long j, long j2) {
        b57 b57Var = new b57(obj, i, i2, j2, -1);
        g0c g0cVar = this.a;
        long a = j0cVar.g(obj, g0cVar).a(i, i2);
        if (i2 == g0cVar.e(i)) {
            ga gaVar = ga.c;
        }
        g0cVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new gz6(b57Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final gz6 j(j0c j0cVar, Object obj, long j, long j2, long j3, long j4) {
        g0c g0cVar = this.a;
        j0cVar.g(obj, g0cVar);
        int b = g0cVar.b(j);
        if (b != -1) {
            g0cVar.g(b);
            g0cVar.g(b);
        }
        b57 b57Var = new b57(obj, j4, b);
        boolean z = !b57Var.c() && b == -1;
        boolean o = o(j0cVar, b57Var);
        boolean n = n(j0cVar, b57Var, z);
        long g = g(j0cVar, b57Var);
        return new gz6(b57Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final fz6 k(int i) {
        return this.k[i];
    }

    public final gz6 l(j0c j0cVar, gz6 gz6Var) {
        b57 b57Var = gz6Var.a;
        int i = b57Var.e;
        boolean z = !b57Var.c() && i == -1;
        boolean o = o(j0cVar, b57Var);
        boolean n = n(j0cVar, b57Var, z);
        long g = g(j0cVar, b57Var);
        Object obj = b57Var.a;
        g0c g0cVar = this.a;
        j0cVar.g(obj, g0cVar);
        if (b57Var.c()) {
            g0cVar.g(b57Var.b);
        } else if (i != -1) {
            g0cVar.g(i);
        }
        return new gz6(b57Var, gz6Var.b, gz6Var.c, gz6Var.d, g, false, z, o, n);
    }

    public final boolean n(j0c j0cVar, b57 b57Var, boolean z) {
        int b = j0cVar.b(b57Var.a);
        g0c g0cVar = this.a;
        int i = j0cVar.f(b, g0cVar, false).c;
        i0c i0cVar = this.b;
        return !j0cVar.m(i, i0cVar, 0L).h && j0cVar.d(b, g0cVar, i0cVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(j0c j0cVar, b57 b57Var) {
        boolean z = !b57Var.c() && b57Var.e == -1;
        Object obj = b57Var.a;
        if (z) {
            if (j0cVar.m(j0cVar.g(obj, this.a).c, this.b, 0L).n == j0cVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        fz6 fz6Var = this.m;
        if (fz6Var == null || fz6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                fz6 fz6Var2 = (fz6) this.q.get(i);
                if (!fz6Var2.h()) {
                    this.m = fz6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        fz6 fz6Var;
        yt5 p = bu5.p();
        for (fz6 fz6Var2 = this.i; fz6Var2 != null; fz6Var2 = fz6Var2.m) {
            p.c(fz6Var2.g.a);
        }
        fz6[] fz6VarArr = this.j;
        this.d.e(new vm6((Object) this, (Object) p, (Object) ((fz6VarArr.length == 0 || (fz6Var = fz6VarArr[0]) == null) ? null : fz6Var.g.a), (byte) 10));
    }

    public final void r(long j) {
        fz6 fz6Var = this.l;
        if (fz6Var != null) {
            g5f.p(fz6Var.m == null);
            if (fz6Var.e) {
                fz6Var.a.u(j - fz6Var.p);
            }
        }
    }

    public final int s(fz6 fz6Var) {
        fz6[] fz6VarArr;
        fz6[] fz6VarArr2;
        fz6Var.getClass();
        if (fz6Var == this.l) {
            return 0;
        }
        this.l = fz6Var;
        int i = 0;
        while (true) {
            fz6Var = fz6Var.m;
            if (fz6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                fz6VarArr = this.j;
                int length = fz6VarArr.length;
                fz6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (fz6Var == fz6VarArr[i2]) {
                    fz6 fz6Var2 = this.i;
                    fz6VarArr[i2] = fz6Var2;
                    fz6VarArr2[i2] = fz6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < fz6VarArr2.length; i3++) {
                if (fz6Var == fz6VarArr2[i3]) {
                    fz6VarArr2[i3] = fz6VarArr[i3];
                    i |= 2;
                }
            }
            fz6Var.i();
            this.n--;
        }
        fz6 fz6Var3 = this.l;
        fz6Var3.getClass();
        if (fz6Var3.m != null) {
            fz6Var3.b();
            fz6Var3.m = null;
            fz6Var3.c();
        }
        q();
        return i;
    }

    public final b57 u(en8 en8Var, j0c j0cVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        g0c g0cVar = this.a;
        int i = j0cVar.g(obj, g0cVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = j0cVar.b(obj2)) == -1 || j0cVar.f(b, g0cVar, false).c != i) {
            fz6 fz6Var = this.i;
            while (true) {
                if (fz6Var == null) {
                    fz6 fz6Var2 = this.i;
                    while (true) {
                        if (fz6Var2 != null) {
                            int b2 = j0cVar.b(fz6Var2.b);
                            if (b2 != -1 && j0cVar.f(b2, g0cVar, false).c == i) {
                                v = fz6Var2.g.a.d;
                                break;
                            }
                            fz6Var2 = fz6Var2.m;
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
                    if (fz6Var.b.equals(obj)) {
                        v = fz6Var.g.a.d;
                        break;
                    }
                    fz6Var = fz6Var.m;
                }
            }
        } else {
            v = this.p;
        }
        i0c i0cVar = this.b;
        if (!z && !z2) {
            b57 b57Var = en8Var.b;
            long j2 = v;
            b57 t = t(j0cVar, obj, j, j2, i0cVar, g0cVar);
            if (b57Var.c() && b57Var.equals(t)) {
                return b57Var;
            }
            j0cVar.g(obj, g0cVar);
            return new b57(obj, j2, g0cVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        j0cVar.g(obj3, g0cVar);
        j0cVar.n(g0cVar.c, i0cVar);
        int b3 = j0cVar.b(obj);
        boolean z4 = false;
        while (b3 >= i0cVar.m) {
            j0cVar.f(b3, g0cVar, true);
            boolean z5 = ga.c.a <= 0 ? z3 : true;
            z4 |= z5;
            i0c i0cVar2 = i0cVar;
            if (g0cVar.c(g0cVar.d) != -1) {
                obj3 = g0cVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || g0cVar.d != 0)) {
                i0cVar = i0cVar2;
                break;
            }
            b3--;
            z3 = false;
            i0cVar = i0cVar2;
        }
        b57 t2 = t(j0cVar, obj3, j, j3, i0cVar, g0cVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            j0cVar.g(obj4, g0cVar);
            ga.c.a(i2).getClass();
            if (0 != j) {
                return new b57(obj4, t2.d, g0cVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            fz6 fz6Var = (fz6) this.q.get(i);
            if (fz6Var.b.equals(obj)) {
                return fz6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(j0c j0cVar) {
        j0c j0cVar2;
        fz6 fz6Var;
        fz6 fz6Var2 = this.i;
        if (fz6Var2 == null) {
            return 0;
        }
        int b = j0cVar.b(fz6Var2.b);
        while (true) {
            j0cVar2 = j0cVar;
            b = j0cVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                fz6Var = fz6Var2.m;
                if (fz6Var == null || fz6Var2.g.g) {
                    break;
                }
                fz6Var2 = fz6Var;
            }
            if (b == -1 || fz6Var == null || j0cVar2.b(fz6Var.b) != b) {
                break;
            }
            fz6Var2 = fz6Var;
            j0cVar = j0cVar2;
        }
        int s = s(fz6Var2);
        fz6Var2.g = l(j0cVar2, fz6Var2.g);
        return s;
    }

    public final int x(j0c j0cVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        gz6 b;
        fz6 fz6Var = null;
        for (fz6 fz6Var2 = this.i; fz6Var2 != null; fz6Var2 = fz6Var2.m) {
            gz6 gz6Var = fz6Var2.g;
            b57 b57Var = gz6Var.a;
            if (fz6Var != null) {
                gz6 e = e(j0cVar, fz6Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = gz6Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = gz6Var.b;
                    i = 0;
                    if (b57Var.equals(e.a)) {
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
                return s(fz6Var);
            }
            b = l(j0cVar, gz6Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = gz6Var.d;
            long j8 = gz6Var.e;
            gz6 a = b.a(j7);
            fz6Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + fz6Var2.p;
                int i2 = (a.f || !m(this.j, jArr, fz6Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, fz6Var2, j10);
                int s = s(fz6Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && b57Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            fz6Var = fz6Var2;
        }
        return 0;
    }
}
