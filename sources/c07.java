// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class c07 {
    public final zc3 c;
    public final rqb d;
    public final ex3 e;
    public long f;
    public int g;
    public boolean h;
    public a07 i;
    public final a07[] j;
    public final a07[] k;
    public a07 l;
    public a07 m;
    public int n;
    public Object o;
    public long p;
    public final x1c a = new x1c();
    public final z1c b = new z1c();
    public ArrayList q = new ArrayList();

    public c07(zc3 zc3Var, rqb rqbVar, ex3 ex3Var, int i) {
        this.c = zc3Var;
        this.d = rqbVar;
        this.e = ex3Var;
        this.j = new a07[i];
        this.k = new a07[i];
    }

    public static boolean m(a07[] a07VarArr, long[] jArr, a07 a07Var, long j) {
        for (int i = 0; i < a07VarArr.length; i++) {
            a07 a07Var2 = a07VarArr[i];
            if (a07Var2 != null) {
                a07 a07Var3 = a07Var;
                do {
                    a07Var3 = a07Var3.m;
                    if (a07Var3 == null) {
                        if (a07Var2 == a07Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (a07Var3 != a07Var2);
                return true;
            }
        }
        return false;
    }

    public static w57 t(a2c a2cVar, Object obj, long j, long j2, z1c z1cVar, x1c x1cVar) {
        a2cVar.g(obj, x1cVar);
        a2cVar.n(x1cVar.c, z1cVar);
        a2cVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                x1cVar.f(0);
            }
            x1cVar.g(0);
        }
        a2cVar.g(obj, x1cVar);
        int c = x1cVar.c(j);
        return c == -1 ? new w57(obj, j2, x1cVar.b(j)) : new w57(obj, c, x1cVar.e(c), j2, -1);
    }

    public final a07 a() {
        a07 a07Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            a07[] a07VarArr = this.j;
            if (i2 >= a07VarArr.length) {
                break;
            }
            if (this.i.equals(a07VarArr[i2])) {
                a07VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            a07[] a07VarArr2 = this.k;
            int length = a07VarArr2.length;
            a07Var = this.i;
            if (i >= length) {
                break;
            }
            if (a07Var.equals(a07VarArr2[i])) {
                a07VarArr2[i] = this.i.m;
            }
            i++;
        }
        a07Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            a07 a07Var2 = this.i;
            this.o = a07Var2.b;
            this.p = a07Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        a07 a07Var = this.i;
        a07Var.getClass();
        this.o = a07Var.b;
        this.p = a07Var.g.a.d;
        while (a07Var != null) {
            a07Var.i();
            a07Var = a07Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final a07 c() {
        a07 a07Var = this.i;
        while (a07Var != null) {
            for (a07 a07Var2 : this.k) {
                if (a07Var == a07Var2) {
                    return a07Var;
                }
            }
            a07Var = a07Var.m;
        }
        return a07Var;
    }

    public final a07 d() {
        a07 a07Var = this.i;
        while (a07Var != null) {
            for (a07 a07Var2 : this.j) {
                if (a07Var == a07Var2) {
                    return a07Var;
                }
            }
            a07Var = a07Var.m;
        }
        return a07Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b07 e(a2c a2cVar, a07 a07Var, long j) {
        a2c a2cVar2;
        ha haVar;
        b07 b07Var;
        w57 w57Var;
        a2c a2cVar3;
        Object obj;
        x1c x1cVar;
        long j2;
        long j3;
        z1c z1cVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        b07 b07Var2 = a07Var.g;
        long j7 = (a07Var.p + b07Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!b07Var2.g) {
            w57 w57Var2 = b07Var2.a;
            Object obj2 = w57Var2.a;
            int i = w57Var2.e;
            x1c x1cVar2 = this.a;
            a2cVar.g(obj2, x1cVar2);
            if (!w57Var2.c()) {
                if (i != -1) {
                    x1cVar2.f(i);
                }
                int e = x1cVar2.e(i);
                x1cVar2.g(i);
                ha haVar2 = ha.c;
                if (e != haVar2.a(i).a) {
                    return i(a2cVar, w57Var2.a, w57Var2.e, e, b07Var2.e, w57Var2.d);
                }
                a2cVar.g(obj2, x1cVar2);
                x1cVar2.d(i);
                haVar2.a(i).getClass();
                return j(a2cVar, w57Var2.a, 0L, -9223372036854775807L, b07Var2.e, w57Var2.d);
            }
            int i2 = w57Var2.b;
            ha haVar3 = ha.c;
            int i3 = haVar3.a(i2).a;
            if (i3 != -1) {
                int a = haVar3.a(i2).a(w57Var2.c);
                if (a < i3) {
                    return i(a2cVar, w57Var2.a, i2, a, b07Var2.d, w57Var2.d);
                }
                long j10 = b07Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = x1cVar2.c;
                    long j11 = x1cVar2.d;
                    z1c z1cVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        a2cVar.n(i4, z1cVar2);
                        if (z1cVar2.h && !z1cVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    a2cVar2 = a2cVar;
                    haVar = haVar3;
                    long j12 = j9;
                    Pair j13 = a2cVar2.j(z1cVar2, x1cVar2, x1cVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    a2cVar2 = a2cVar;
                    haVar = haVar3;
                }
                int i5 = w57Var2.b;
                a2cVar2.g(obj2, x1cVar2);
                x1cVar2.d(i5);
                haVar.a(i5).getClass();
                return j(a2cVar2, w57Var2.a, Math.max(0L, j10), j9, b07Var2.d, w57Var2.d);
            }
            return null;
        }
        b07 b07Var3 = a07Var.g;
        w57 w57Var3 = b07Var3.a;
        long j14 = b07Var3.d;
        int b = a2cVar.b(w57Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        x1c x1cVar3 = this.a;
        z1c z1cVar3 = this.b;
        int d = a2cVar.d(b, x1cVar3, z1cVar3, i6, z);
        if (d != -1) {
            int i7 = a2cVar.f(d, x1cVar3, true).c;
            Object obj3 = x1cVar3.b;
            obj3.getClass();
            long j15 = w57Var3.d;
            b07Var = null;
            if (a2cVar.m(i7, z1cVar3, 0L).m == d) {
                int i8 = x1cVar3.c;
                if (x1cVar3.d == -9223372036854775807L) {
                    a2cVar.n(i8, z1cVar3);
                    if (z1cVar3.h && !z1cVar3.j) {
                        j5 = Math.max(0L, j7);
                        w57Var = w57Var3;
                        long j16 = j5;
                        j6 = a2cVar.j(z1cVar3, x1cVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            a07 a07Var2 = a07Var.m;
                            if (a07Var2 == null || !a07Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = a07Var2.g.a.d;
                            }
                            a2cVar3 = a2cVar;
                            j3 = j16;
                            z1cVar = z1cVar3;
                            x1cVar = x1cVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                w57Var = w57Var3;
                long j162 = j5;
                j6 = a2cVar.j(z1cVar3, x1cVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                w57Var = w57Var3;
                a2cVar3 = a2cVar;
                obj = obj3;
                x1cVar = x1cVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                z1cVar = z1cVar3;
                j4 = 0;
            }
            w57 t = t(a2cVar3, obj, j4, j2, z1cVar, x1cVar);
            long j17 = j4;
            x1c x1cVar4 = x1cVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                a2cVar3.g(w57Var.a, x1cVar4).getClass();
                if (ha.c.a > 0) {
                    x1cVar4.g(0);
                }
            }
            return h(a2cVar3, t, j8, j17, j3);
        }
        b07Var = null;
        return b07Var;
    }

    public final a07 f() {
        a07[] a07VarArr = this.j;
        if (a07VarArr.length == 0) {
            return null;
        }
        a07 a07Var = a07VarArr[0];
        for (a07 a07Var2 = this.i; a07Var2 != null; a07Var2 = a07Var2.m) {
            int length = a07VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (a07Var2 == a07VarArr[i]) {
                    a07Var = a07Var2;
                    break;
                }
                i++;
            }
        }
        return a07Var;
    }

    public final long g(a2c a2cVar, w57 w57Var) {
        Object obj = w57Var.a;
        x1c x1cVar = this.a;
        a2cVar.g(obj, x1cVar);
        if (w57Var.c()) {
            return x1cVar.a(w57Var.b, w57Var.c);
        }
        int i = w57Var.e;
        if (i == -1) {
            return x1cVar.d;
        }
        x1cVar.d(i);
        return 0L;
    }

    public final b07 h(a2c a2cVar, w57 w57Var, long j, long j2, long j3) {
        a2cVar.g(w57Var.a, this.a);
        boolean c = w57Var.c();
        Object obj = w57Var.a;
        return c ? i(a2cVar, obj, w57Var.b, w57Var.c, j, w57Var.d) : j(a2cVar, obj, j2, j3, j, w57Var.d);
    }

    public final b07 i(a2c a2cVar, Object obj, int i, int i2, long j, long j2) {
        w57 w57Var = new w57(obj, i, i2, j2, -1);
        x1c x1cVar = this.a;
        long a = a2cVar.g(obj, x1cVar).a(i, i2);
        if (i2 == x1cVar.e(i)) {
            ha haVar = ha.c;
        }
        x1cVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new b07(w57Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final b07 j(a2c a2cVar, Object obj, long j, long j2, long j3, long j4) {
        x1c x1cVar = this.a;
        a2cVar.g(obj, x1cVar);
        int b = x1cVar.b(j);
        if (b != -1) {
            x1cVar.g(b);
            x1cVar.g(b);
        }
        w57 w57Var = new w57(obj, j4, b);
        boolean z = !w57Var.c() && b == -1;
        boolean o = o(a2cVar, w57Var);
        boolean n = n(a2cVar, w57Var, z);
        long g = g(a2cVar, w57Var);
        return new b07(w57Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final a07 k(int i) {
        return this.k[i];
    }

    public final b07 l(a2c a2cVar, b07 b07Var) {
        w57 w57Var = b07Var.a;
        int i = w57Var.e;
        boolean z = !w57Var.c() && i == -1;
        boolean o = o(a2cVar, w57Var);
        boolean n = n(a2cVar, w57Var, z);
        long g = g(a2cVar, w57Var);
        Object obj = w57Var.a;
        x1c x1cVar = this.a;
        a2cVar.g(obj, x1cVar);
        if (w57Var.c()) {
            x1cVar.g(w57Var.b);
        } else if (i != -1) {
            x1cVar.g(i);
        }
        return new b07(w57Var, b07Var.b, b07Var.c, b07Var.d, g, false, z, o, n);
    }

    public final boolean n(a2c a2cVar, w57 w57Var, boolean z) {
        int b = a2cVar.b(w57Var.a);
        x1c x1cVar = this.a;
        int i = a2cVar.f(b, x1cVar, false).c;
        z1c z1cVar = this.b;
        return !a2cVar.m(i, z1cVar, 0L).h && a2cVar.d(b, x1cVar, z1cVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(a2c a2cVar, w57 w57Var) {
        boolean z = !w57Var.c() && w57Var.e == -1;
        Object obj = w57Var.a;
        if (z) {
            if (a2cVar.m(a2cVar.g(obj, this.a).c, this.b, 0L).n == a2cVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        a07 a07Var = this.m;
        if (a07Var == null || a07Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                a07 a07Var2 = (a07) this.q.get(i);
                if (!a07Var2.h()) {
                    this.m = a07Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        a07 a07Var;
        tu5 p = wu5.p();
        for (a07 a07Var2 = this.i; a07Var2 != null; a07Var2 = a07Var2.m) {
            p.c(a07Var2.g.a);
        }
        a07[] a07VarArr = this.j;
        this.d.e(new rn6((Object) this, (Object) p, (Object) ((a07VarArr.length == 0 || (a07Var = a07VarArr[0]) == null) ? null : a07Var.g.a), (byte) 10));
    }

    public final void r(long j) {
        a07 a07Var = this.l;
        if (a07Var != null) {
            a7f.p(a07Var.m == null);
            if (a07Var.e) {
                a07Var.a.w(j - a07Var.p);
            }
        }
    }

    public final int s(a07 a07Var) {
        a07[] a07VarArr;
        a07[] a07VarArr2;
        a07Var.getClass();
        if (a07Var == this.l) {
            return 0;
        }
        this.l = a07Var;
        int i = 0;
        while (true) {
            a07Var = a07Var.m;
            if (a07Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                a07VarArr = this.j;
                int length = a07VarArr.length;
                a07VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (a07Var == a07VarArr[i2]) {
                    a07 a07Var2 = this.i;
                    a07VarArr[i2] = a07Var2;
                    a07VarArr2[i2] = a07Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < a07VarArr2.length; i3++) {
                if (a07Var == a07VarArr2[i3]) {
                    a07VarArr2[i3] = a07VarArr[i3];
                    i |= 2;
                }
            }
            a07Var.i();
            this.n--;
        }
        a07 a07Var3 = this.l;
        a07Var3.getClass();
        if (a07Var3.m != null) {
            a07Var3.b();
            a07Var3.m = null;
            a07Var3.c();
        }
        q();
        return i;
    }

    public final w57 u(eo8 eo8Var, a2c a2cVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        x1c x1cVar = this.a;
        int i = a2cVar.g(obj, x1cVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = a2cVar.b(obj2)) == -1 || a2cVar.f(b, x1cVar, false).c != i) {
            a07 a07Var = this.i;
            while (true) {
                if (a07Var == null) {
                    a07 a07Var2 = this.i;
                    while (true) {
                        if (a07Var2 != null) {
                            int b2 = a2cVar.b(a07Var2.b);
                            if (b2 != -1 && a2cVar.f(b2, x1cVar, false).c == i) {
                                v = a07Var2.g.a.d;
                                break;
                            }
                            a07Var2 = a07Var2.m;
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
                    if (a07Var.b.equals(obj)) {
                        v = a07Var.g.a.d;
                        break;
                    }
                    a07Var = a07Var.m;
                }
            }
        } else {
            v = this.p;
        }
        z1c z1cVar = this.b;
        if (!z && !z2) {
            w57 w57Var = eo8Var.b;
            long j2 = v;
            w57 t = t(a2cVar, obj, j, j2, z1cVar, x1cVar);
            if (w57Var.c() && w57Var.equals(t)) {
                return w57Var;
            }
            a2cVar.g(obj, x1cVar);
            return new w57(obj, j2, x1cVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        a2cVar.g(obj3, x1cVar);
        a2cVar.n(x1cVar.c, z1cVar);
        int b3 = a2cVar.b(obj);
        boolean z4 = false;
        while (b3 >= z1cVar.m) {
            a2cVar.f(b3, x1cVar, true);
            boolean z5 = ha.c.a <= 0 ? z3 : true;
            z4 |= z5;
            z1c z1cVar2 = z1cVar;
            if (x1cVar.c(x1cVar.d) != -1) {
                obj3 = x1cVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || x1cVar.d != 0)) {
                z1cVar = z1cVar2;
                break;
            }
            b3--;
            z3 = false;
            z1cVar = z1cVar2;
        }
        w57 t2 = t(a2cVar, obj3, j, j3, z1cVar, x1cVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            a2cVar.g(obj4, x1cVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new w57(obj4, t2.d, x1cVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            a07 a07Var = (a07) this.q.get(i);
            if (a07Var.b.equals(obj)) {
                return a07Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(a2c a2cVar) {
        a2c a2cVar2;
        a07 a07Var;
        a07 a07Var2 = this.i;
        if (a07Var2 == null) {
            return 0;
        }
        int b = a2cVar.b(a07Var2.b);
        while (true) {
            a2cVar2 = a2cVar;
            b = a2cVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                a07Var = a07Var2.m;
                if (a07Var == null || a07Var2.g.g) {
                    break;
                }
                a07Var2 = a07Var;
            }
            if (b == -1 || a07Var == null || a2cVar2.b(a07Var.b) != b) {
                break;
            }
            a07Var2 = a07Var;
            a2cVar = a2cVar2;
        }
        int s = s(a07Var2);
        a07Var2.g = l(a2cVar2, a07Var2.g);
        return s;
    }

    public final int x(a2c a2cVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        b07 b;
        a07 a07Var = null;
        for (a07 a07Var2 = this.i; a07Var2 != null; a07Var2 = a07Var2.m) {
            b07 b07Var = a07Var2.g;
            w57 w57Var = b07Var.a;
            if (a07Var != null) {
                b07 e = e(a2cVar, a07Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = b07Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = b07Var.b;
                    i = 0;
                    if (w57Var.equals(e.a)) {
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
                return s(a07Var);
            }
            b = l(a2cVar, b07Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = b07Var.d;
            long j8 = b07Var.e;
            b07 a = b.a(j7);
            a07Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + a07Var2.p;
                int i2 = (a.f || !m(this.j, jArr, a07Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, a07Var2, j10);
                int s = s(a07Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && w57Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            a07Var = a07Var2;
        }
        return 0;
    }
}
