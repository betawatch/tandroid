// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fx6 {
    public final kb3 c;
    public final zlb d;
    public final pv3 e;
    public long f;
    public int g;
    public boolean h;
    public dx6 i;
    public final dx6[] j;
    public final dx6[] k;
    public dx6 l;
    public dx6 m;
    public int n;
    public Object o;
    public long p;
    public final zwb a = new zwb();
    public final bxb b = new bxb();
    public ArrayList q = new ArrayList();

    public fx6(kb3 kb3Var, zlb zlbVar, pv3 pv3Var, int i) {
        this.c = kb3Var;
        this.d = zlbVar;
        this.e = pv3Var;
        this.j = new dx6[i];
        this.k = new dx6[i];
    }

    public static boolean m(dx6[] dx6VarArr, long[] jArr, dx6 dx6Var, long j) {
        for (int i = 0; i < dx6VarArr.length; i++) {
            dx6 dx6Var2 = dx6VarArr[i];
            if (dx6Var2 != null) {
                dx6 dx6Var3 = dx6Var;
                do {
                    dx6Var3 = dx6Var3.m;
                    if (dx6Var3 == null) {
                        if (dx6Var2 == dx6Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (dx6Var3 != dx6Var2);
                return true;
            }
        }
        return false;
    }

    public static z27 t(cxb cxbVar, Object obj, long j, long j2, bxb bxbVar, zwb zwbVar) {
        cxbVar.g(obj, zwbVar);
        cxbVar.n(zwbVar.c, bxbVar);
        cxbVar.b(obj);
        int i = da.c.a;
        if (i != 0) {
            if (i == 1) {
                zwbVar.f(0);
            }
            zwbVar.g(0);
        }
        cxbVar.g(obj, zwbVar);
        int c = zwbVar.c(j);
        return c == -1 ? new z27(obj, j2, zwbVar.b(j)) : new z27(obj, c, zwbVar.e(c), j2, -1);
    }

    public final dx6 a() {
        dx6 dx6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            dx6[] dx6VarArr = this.j;
            if (i2 >= dx6VarArr.length) {
                break;
            }
            if (this.i.equals(dx6VarArr[i2])) {
                dx6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            dx6[] dx6VarArr2 = this.k;
            int length = dx6VarArr2.length;
            dx6Var = this.i;
            if (i >= length) {
                break;
            }
            if (dx6Var.equals(dx6VarArr2[i])) {
                dx6VarArr2[i] = this.i.m;
            }
            i++;
        }
        dx6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            dx6 dx6Var2 = this.i;
            this.o = dx6Var2.b;
            this.p = dx6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        dx6 dx6Var = this.i;
        dx6Var.getClass();
        this.o = dx6Var.b;
        this.p = dx6Var.g.a.d;
        while (dx6Var != null) {
            dx6Var.i();
            dx6Var = dx6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final dx6 c() {
        dx6 dx6Var = this.i;
        while (dx6Var != null) {
            for (dx6 dx6Var2 : this.k) {
                if (dx6Var == dx6Var2) {
                    return dx6Var;
                }
            }
            dx6Var = dx6Var.m;
        }
        return dx6Var;
    }

    public final dx6 d() {
        dx6 dx6Var = this.i;
        while (dx6Var != null) {
            for (dx6 dx6Var2 : this.j) {
                if (dx6Var == dx6Var2) {
                    return dx6Var;
                }
            }
            dx6Var = dx6Var.m;
        }
        return dx6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ex6 e(cxb cxbVar, dx6 dx6Var, long j) {
        cxb cxbVar2;
        da daVar;
        ex6 ex6Var;
        z27 z27Var;
        cxb cxbVar3;
        Object obj;
        zwb zwbVar;
        long j2;
        long j3;
        bxb bxbVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        ex6 ex6Var2 = dx6Var.g;
        long j7 = (dx6Var.p + ex6Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!ex6Var2.g) {
            z27 z27Var2 = ex6Var2.a;
            Object obj2 = z27Var2.a;
            int i = z27Var2.e;
            zwb zwbVar2 = this.a;
            cxbVar.g(obj2, zwbVar2);
            if (!z27Var2.c()) {
                if (i != -1) {
                    zwbVar2.f(i);
                }
                int e = zwbVar2.e(i);
                zwbVar2.g(i);
                da daVar2 = da.c;
                if (e != daVar2.a(i).a) {
                    return i(cxbVar, z27Var2.a, z27Var2.e, e, ex6Var2.e, z27Var2.d);
                }
                cxbVar.g(obj2, zwbVar2);
                zwbVar2.d(i);
                daVar2.a(i).getClass();
                return j(cxbVar, z27Var2.a, 0L, -9223372036854775807L, ex6Var2.e, z27Var2.d);
            }
            int i2 = z27Var2.b;
            da daVar3 = da.c;
            int i3 = daVar3.a(i2).a;
            if (i3 != -1) {
                int a = daVar3.a(i2).a(z27Var2.c);
                if (a < i3) {
                    return i(cxbVar, z27Var2.a, i2, a, ex6Var2.d, z27Var2.d);
                }
                long j10 = ex6Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = zwbVar2.c;
                    long j11 = zwbVar2.d;
                    bxb bxbVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        cxbVar.n(i4, bxbVar2);
                        if (bxbVar2.h && !bxbVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    cxbVar2 = cxbVar;
                    daVar = daVar3;
                    long j12 = j9;
                    Pair j13 = cxbVar2.j(bxbVar2, zwbVar2, zwbVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    cxbVar2 = cxbVar;
                    daVar = daVar3;
                }
                int i5 = z27Var2.b;
                cxbVar2.g(obj2, zwbVar2);
                zwbVar2.d(i5);
                daVar.a(i5).getClass();
                return j(cxbVar2, z27Var2.a, Math.max(0L, j10), j9, ex6Var2.d, z27Var2.d);
            }
            return null;
        }
        ex6 ex6Var3 = dx6Var.g;
        z27 z27Var3 = ex6Var3.a;
        long j14 = ex6Var3.d;
        int b = cxbVar.b(z27Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        zwb zwbVar3 = this.a;
        bxb bxbVar3 = this.b;
        int d = cxbVar.d(b, zwbVar3, bxbVar3, i6, z);
        if (d != -1) {
            int i7 = cxbVar.f(d, zwbVar3, true).c;
            Object obj3 = zwbVar3.b;
            obj3.getClass();
            long j15 = z27Var3.d;
            ex6Var = null;
            if (cxbVar.m(i7, bxbVar3, 0L).m == d) {
                int i8 = zwbVar3.c;
                if (zwbVar3.d == -9223372036854775807L) {
                    cxbVar.n(i8, bxbVar3);
                    if (bxbVar3.h && !bxbVar3.j) {
                        j5 = Math.max(0L, j7);
                        z27Var = z27Var3;
                        long j16 = j5;
                        j6 = cxbVar.j(bxbVar3, zwbVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            dx6 dx6Var2 = dx6Var.m;
                            if (dx6Var2 == null || !dx6Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = dx6Var2.g.a.d;
                            }
                            cxbVar3 = cxbVar;
                            j3 = j16;
                            bxbVar = bxbVar3;
                            zwbVar = zwbVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                z27Var = z27Var3;
                long j162 = j5;
                j6 = cxbVar.j(bxbVar3, zwbVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                z27Var = z27Var3;
                cxbVar3 = cxbVar;
                obj = obj3;
                zwbVar = zwbVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                bxbVar = bxbVar3;
                j4 = 0;
            }
            z27 t = t(cxbVar3, obj, j4, j2, bxbVar, zwbVar);
            long j17 = j4;
            zwb zwbVar4 = zwbVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                cxbVar3.g(z27Var.a, zwbVar4).getClass();
                if (da.c.a > 0) {
                    zwbVar4.g(0);
                }
            }
            return h(cxbVar3, t, j8, j17, j3);
        }
        ex6Var = null;
        return ex6Var;
    }

    public final dx6 f() {
        dx6[] dx6VarArr = this.j;
        if (dx6VarArr.length == 0) {
            return null;
        }
        dx6 dx6Var = dx6VarArr[0];
        for (dx6 dx6Var2 = this.i; dx6Var2 != null; dx6Var2 = dx6Var2.m) {
            int length = dx6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (dx6Var2 == dx6VarArr[i]) {
                    dx6Var = dx6Var2;
                    break;
                }
                i++;
            }
        }
        return dx6Var;
    }

    public final long g(cxb cxbVar, z27 z27Var) {
        Object obj = z27Var.a;
        zwb zwbVar = this.a;
        cxbVar.g(obj, zwbVar);
        if (z27Var.c()) {
            return zwbVar.a(z27Var.b, z27Var.c);
        }
        int i = z27Var.e;
        if (i == -1) {
            return zwbVar.d;
        }
        zwbVar.d(i);
        return 0L;
    }

    public final ex6 h(cxb cxbVar, z27 z27Var, long j, long j2, long j3) {
        cxbVar.g(z27Var.a, this.a);
        boolean c = z27Var.c();
        Object obj = z27Var.a;
        return c ? i(cxbVar, obj, z27Var.b, z27Var.c, j, z27Var.d) : j(cxbVar, obj, j2, j3, j, z27Var.d);
    }

    public final ex6 i(cxb cxbVar, Object obj, int i, int i2, long j, long j2) {
        z27 z27Var = new z27(obj, i, i2, j2, -1);
        zwb zwbVar = this.a;
        long a = cxbVar.g(obj, zwbVar).a(i, i2);
        if (i2 == zwbVar.e(i)) {
            da daVar = da.c;
        }
        zwbVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new ex6(z27Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final ex6 j(cxb cxbVar, Object obj, long j, long j2, long j3, long j4) {
        zwb zwbVar = this.a;
        cxbVar.g(obj, zwbVar);
        int b = zwbVar.b(j);
        if (b != -1) {
            zwbVar.g(b);
            zwbVar.g(b);
        }
        z27 z27Var = new z27(obj, j4, b);
        boolean z = !z27Var.c() && b == -1;
        boolean o = o(cxbVar, z27Var);
        boolean n = n(cxbVar, z27Var, z);
        long g = g(cxbVar, z27Var);
        return new ex6(z27Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final dx6 k(int i) {
        return this.k[i];
    }

    public final ex6 l(cxb cxbVar, ex6 ex6Var) {
        z27 z27Var = ex6Var.a;
        int i = z27Var.e;
        boolean z = !z27Var.c() && i == -1;
        boolean o = o(cxbVar, z27Var);
        boolean n = n(cxbVar, z27Var, z);
        long g = g(cxbVar, z27Var);
        Object obj = z27Var.a;
        zwb zwbVar = this.a;
        cxbVar.g(obj, zwbVar);
        if (z27Var.c()) {
            zwbVar.g(z27Var.b);
        } else if (i != -1) {
            zwbVar.g(i);
        }
        return new ex6(z27Var, ex6Var.b, ex6Var.c, ex6Var.d, g, false, z, o, n);
    }

    public final boolean n(cxb cxbVar, z27 z27Var, boolean z) {
        int b = cxbVar.b(z27Var.a);
        zwb zwbVar = this.a;
        int i = cxbVar.f(b, zwbVar, false).c;
        bxb bxbVar = this.b;
        return !cxbVar.m(i, bxbVar, 0L).h && cxbVar.d(b, zwbVar, bxbVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(cxb cxbVar, z27 z27Var) {
        boolean z = !z27Var.c() && z27Var.e == -1;
        Object obj = z27Var.a;
        if (z) {
            if (cxbVar.m(cxbVar.g(obj, this.a).c, this.b, 0L).n == cxbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        dx6 dx6Var = this.m;
        if (dx6Var == null || dx6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                dx6 dx6Var2 = (dx6) this.q.get(i);
                if (!dx6Var2.h()) {
                    this.m = dx6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        dx6 dx6Var;
        mr5 p = pr5.p();
        for (dx6 dx6Var2 = this.i; dx6Var2 != null; dx6Var2 = dx6Var2.m) {
            p.c(dx6Var2.g.a);
        }
        dx6[] dx6VarArr = this.j;
        this.d.e(new pk6((Object) this, (Object) p, (Object) ((dx6VarArr.length == 0 || (dx6Var = dx6VarArr[0]) == null) ? null : dx6Var.g.a), (byte) 8));
    }

    public final void r(long j) {
        dx6 dx6Var = this.l;
        if (dx6Var != null) {
            x1f.p(dx6Var.m == null);
            if (dx6Var.e) {
                dx6Var.a.t(j - dx6Var.p);
            }
        }
    }

    public final int s(dx6 dx6Var) {
        dx6[] dx6VarArr;
        dx6[] dx6VarArr2;
        dx6Var.getClass();
        if (dx6Var == this.l) {
            return 0;
        }
        this.l = dx6Var;
        int i = 0;
        while (true) {
            dx6Var = dx6Var.m;
            if (dx6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                dx6VarArr = this.j;
                int length = dx6VarArr.length;
                dx6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (dx6Var == dx6VarArr[i2]) {
                    dx6 dx6Var2 = this.i;
                    dx6VarArr[i2] = dx6Var2;
                    dx6VarArr2[i2] = dx6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < dx6VarArr2.length; i3++) {
                if (dx6Var == dx6VarArr2[i3]) {
                    dx6VarArr2[i3] = dx6VarArr[i3];
                    i |= 2;
                }
            }
            dx6Var.i();
            this.n--;
        }
        dx6 dx6Var3 = this.l;
        dx6Var3.getClass();
        if (dx6Var3.m != null) {
            dx6Var3.b();
            dx6Var3.m = null;
            dx6Var3.c();
        }
        q();
        return i;
    }

    public final z27 u(bk8 bk8Var, cxb cxbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        zwb zwbVar = this.a;
        int i = cxbVar.g(obj, zwbVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = cxbVar.b(obj2)) == -1 || cxbVar.f(b, zwbVar, false).c != i) {
            dx6 dx6Var = this.i;
            while (true) {
                if (dx6Var == null) {
                    dx6 dx6Var2 = this.i;
                    while (true) {
                        if (dx6Var2 != null) {
                            int b2 = cxbVar.b(dx6Var2.b);
                            if (b2 != -1 && cxbVar.f(b2, zwbVar, false).c == i) {
                                v = dx6Var2.g.a.d;
                                break;
                            }
                            dx6Var2 = dx6Var2.m;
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
                    if (dx6Var.b.equals(obj)) {
                        v = dx6Var.g.a.d;
                        break;
                    }
                    dx6Var = dx6Var.m;
                }
            }
        } else {
            v = this.p;
        }
        bxb bxbVar = this.b;
        if (!z && !z2) {
            z27 z27Var = bk8Var.b;
            long j2 = v;
            z27 t = t(cxbVar, obj, j, j2, bxbVar, zwbVar);
            if (z27Var.c() && z27Var.equals(t)) {
                return z27Var;
            }
            cxbVar.g(obj, zwbVar);
            return new z27(obj, j2, zwbVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        cxbVar.g(obj3, zwbVar);
        cxbVar.n(zwbVar.c, bxbVar);
        int b3 = cxbVar.b(obj);
        boolean z4 = false;
        while (b3 >= bxbVar.m) {
            cxbVar.f(b3, zwbVar, true);
            boolean z5 = da.c.a <= 0 ? z3 : true;
            z4 |= z5;
            bxb bxbVar2 = bxbVar;
            if (zwbVar.c(zwbVar.d) != -1) {
                obj3 = zwbVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || zwbVar.d != 0)) {
                bxbVar = bxbVar2;
                break;
            }
            b3--;
            z3 = false;
            bxbVar = bxbVar2;
        }
        z27 t2 = t(cxbVar, obj3, j, j3, bxbVar, zwbVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            cxbVar.g(obj4, zwbVar);
            da.c.a(i2).getClass();
            if (0 != j) {
                return new z27(obj4, t2.d, zwbVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            dx6 dx6Var = (dx6) this.q.get(i);
            if (dx6Var.b.equals(obj)) {
                return dx6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(cxb cxbVar) {
        cxb cxbVar2;
        dx6 dx6Var;
        dx6 dx6Var2 = this.i;
        if (dx6Var2 == null) {
            return 0;
        }
        int b = cxbVar.b(dx6Var2.b);
        while (true) {
            cxbVar2 = cxbVar;
            b = cxbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                dx6Var = dx6Var2.m;
                if (dx6Var == null || dx6Var2.g.g) {
                    break;
                }
                dx6Var2 = dx6Var;
            }
            if (b == -1 || dx6Var == null || cxbVar2.b(dx6Var.b) != b) {
                break;
            }
            dx6Var2 = dx6Var;
            cxbVar = cxbVar2;
        }
        int s = s(dx6Var2);
        dx6Var2.g = l(cxbVar2, dx6Var2.g);
        return s;
    }

    public final int x(cxb cxbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        ex6 b;
        dx6 dx6Var = null;
        for (dx6 dx6Var2 = this.i; dx6Var2 != null; dx6Var2 = dx6Var2.m) {
            ex6 ex6Var = dx6Var2.g;
            z27 z27Var = ex6Var.a;
            if (dx6Var != null) {
                ex6 e = e(cxbVar, dx6Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = ex6Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = ex6Var.b;
                    i = 0;
                    if (z27Var.equals(e.a)) {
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
                return s(dx6Var);
            }
            b = l(cxbVar, ex6Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = ex6Var.d;
            long j8 = ex6Var.e;
            ex6 a = b.a(j7);
            dx6Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + dx6Var2.p;
                int i2 = (a.f || !m(this.j, jArr, dx6Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, dx6Var2, j10);
                int s = s(dx6Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && z27Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            dx6Var = dx6Var2;
        }
        return 0;
    }
}
