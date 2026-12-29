// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class p17 {
    public final jc3 c;
    public final krb d;
    public final uu3 e;
    public long f;
    public int g;
    public boolean h;
    public n17 i;
    public final n17[] j;
    public final n17[] k;
    public n17 l;
    public n17 m;
    public int n;
    public Object o;
    public long p;
    public final aqe a = new aqe();
    public final cqe b = new cqe();
    public ArrayList q = new ArrayList();

    public p17(jc3 jc3Var, krb krbVar, uu3 uu3Var, int i) {
        this.c = jc3Var;
        this.d = krbVar;
        this.e = uu3Var;
        this.j = new n17[i];
        this.k = new n17[i];
    }

    public static boolean m(n17[] n17VarArr, long[] jArr, n17 n17Var, long j) {
        for (int i = 0; i < n17VarArr.length; i++) {
            n17 n17Var2 = n17VarArr[i];
            if (n17Var2 != null) {
                n17 n17Var3 = n17Var;
                do {
                    n17Var3 = n17Var3.m;
                    if (n17Var3 == null) {
                        if (n17Var2 == n17Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (n17Var3 != n17Var2);
                return true;
            }
        }
        return false;
    }

    public static h77 t(dqe dqeVar, Object obj, long j, long j2, cqe cqeVar, aqe aqeVar) {
        dqeVar.g(obj, aqeVar);
        dqeVar.n(aqeVar.c, cqeVar);
        dqeVar.b(obj);
        int i = fa.c.a;
        if (i != 0) {
            if (i == 1) {
                aqeVar.f(0);
            }
            aqeVar.g(0);
        }
        dqeVar.g(obj, aqeVar);
        int c = aqeVar.c(j);
        return c == -1 ? new h77(obj, j2, aqeVar.b(j)) : new h77(obj, c, aqeVar.e(c), j2, -1);
    }

    public final n17 a() {
        n17 n17Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            n17[] n17VarArr = this.j;
            if (i2 >= n17VarArr.length) {
                break;
            }
            if (this.i.equals(n17VarArr[i2])) {
                n17VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            n17[] n17VarArr2 = this.k;
            int length = n17VarArr2.length;
            n17Var = this.i;
            if (i >= length) {
                break;
            }
            if (n17Var.equals(n17VarArr2[i])) {
                n17VarArr2[i] = this.i.m;
            }
            i++;
        }
        n17Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            n17 n17Var2 = this.i;
            this.o = n17Var2.b;
            this.p = n17Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        n17 n17Var = this.i;
        n17Var.getClass();
        this.o = n17Var.b;
        this.p = n17Var.g.a.d;
        while (n17Var != null) {
            n17Var.i();
            n17Var = n17Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final n17 c() {
        n17 n17Var = this.i;
        while (n17Var != null) {
            for (n17 n17Var2 : this.k) {
                if (n17Var == n17Var2) {
                    return n17Var;
                }
            }
            n17Var = n17Var.m;
        }
        return n17Var;
    }

    public final n17 d() {
        n17 n17Var = this.i;
        while (n17Var != null) {
            for (n17 n17Var2 : this.j) {
                if (n17Var == n17Var2) {
                    return n17Var;
                }
            }
            n17Var = n17Var.m;
        }
        return n17Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o17 e(dqe dqeVar, n17 n17Var, long j) {
        dqe dqeVar2;
        fa faVar;
        o17 o17Var;
        h77 h77Var;
        dqe dqeVar3;
        Object obj;
        aqe aqeVar;
        long j2;
        long j3;
        cqe cqeVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        o17 o17Var2 = n17Var.g;
        long j7 = (n17Var.p + o17Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!o17Var2.g) {
            h77 h77Var2 = o17Var2.a;
            Object obj2 = h77Var2.a;
            int i = h77Var2.e;
            aqe aqeVar2 = this.a;
            dqeVar.g(obj2, aqeVar2);
            if (!h77Var2.c()) {
                if (i != -1) {
                    aqeVar2.f(i);
                }
                int e = aqeVar2.e(i);
                aqeVar2.g(i);
                fa faVar2 = fa.c;
                if (e != faVar2.a(i).a) {
                    return i(dqeVar, h77Var2.a, h77Var2.e, e, o17Var2.e, h77Var2.d);
                }
                dqeVar.g(obj2, aqeVar2);
                aqeVar2.d(i);
                faVar2.a(i).getClass();
                return j(dqeVar, h77Var2.a, 0L, -9223372036854775807L, o17Var2.e, h77Var2.d);
            }
            int i2 = h77Var2.b;
            fa faVar3 = fa.c;
            int i3 = faVar3.a(i2).a;
            if (i3 != -1) {
                int a = faVar3.a(i2).a(h77Var2.c);
                if (a < i3) {
                    return i(dqeVar, h77Var2.a, i2, a, o17Var2.d, h77Var2.d);
                }
                long j10 = o17Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = aqeVar2.c;
                    long j11 = aqeVar2.d;
                    cqe cqeVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        dqeVar.n(i4, cqeVar2);
                        if (cqeVar2.h && !cqeVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    dqeVar2 = dqeVar;
                    faVar = faVar3;
                    long j12 = j9;
                    Pair j13 = dqeVar2.j(cqeVar2, aqeVar2, aqeVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    dqeVar2 = dqeVar;
                    faVar = faVar3;
                }
                int i5 = h77Var2.b;
                dqeVar2.g(obj2, aqeVar2);
                aqeVar2.d(i5);
                faVar.a(i5).getClass();
                return j(dqeVar2, h77Var2.a, Math.max(0L, j10), j9, o17Var2.d, h77Var2.d);
            }
            return null;
        }
        o17 o17Var3 = n17Var.g;
        h77 h77Var3 = o17Var3.a;
        long j14 = o17Var3.d;
        int b = dqeVar.b(h77Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        aqe aqeVar3 = this.a;
        cqe cqeVar3 = this.b;
        int d = dqeVar.d(b, aqeVar3, cqeVar3, i6, z);
        if (d != -1) {
            int i7 = dqeVar.f(d, aqeVar3, true).c;
            Object obj3 = aqeVar3.b;
            obj3.getClass();
            long j15 = h77Var3.d;
            o17Var = null;
            if (dqeVar.m(i7, cqeVar3, 0L).m == d) {
                int i8 = aqeVar3.c;
                if (aqeVar3.d == -9223372036854775807L) {
                    dqeVar.n(i8, cqeVar3);
                    if (cqeVar3.h && !cqeVar3.j) {
                        j5 = Math.max(0L, j7);
                        h77Var = h77Var3;
                        long j16 = j5;
                        j6 = dqeVar.j(cqeVar3, aqeVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            n17 n17Var2 = n17Var.m;
                            if (n17Var2 == null || !n17Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = n17Var2.g.a.d;
                            }
                            dqeVar3 = dqeVar;
                            j3 = j16;
                            cqeVar = cqeVar3;
                            aqeVar = aqeVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                h77Var = h77Var3;
                long j162 = j5;
                j6 = dqeVar.j(cqeVar3, aqeVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                h77Var = h77Var3;
                dqeVar3 = dqeVar;
                obj = obj3;
                aqeVar = aqeVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                cqeVar = cqeVar3;
                j4 = 0;
            }
            h77 t = t(dqeVar3, obj, j4, j2, cqeVar, aqeVar);
            long j17 = j4;
            aqe aqeVar4 = aqeVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                dqeVar3.g(h77Var.a, aqeVar4).getClass();
                if (fa.c.a > 0) {
                    aqeVar4.g(0);
                }
            }
            return h(dqeVar3, t, j8, j17, j3);
        }
        o17Var = null;
        return o17Var;
    }

    public final n17 f() {
        n17[] n17VarArr = this.j;
        if (n17VarArr.length == 0) {
            return null;
        }
        n17 n17Var = n17VarArr[0];
        for (n17 n17Var2 = this.i; n17Var2 != null; n17Var2 = n17Var2.m) {
            int length = n17VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (n17Var2 == n17VarArr[i]) {
                    n17Var = n17Var2;
                    break;
                }
                i++;
            }
        }
        return n17Var;
    }

    public final long g(dqe dqeVar, h77 h77Var) {
        Object obj = h77Var.a;
        aqe aqeVar = this.a;
        dqeVar.g(obj, aqeVar);
        if (h77Var.c()) {
            return aqeVar.a(h77Var.b, h77Var.c);
        }
        int i = h77Var.e;
        if (i == -1) {
            return aqeVar.d;
        }
        aqeVar.d(i);
        return 0L;
    }

    public final o17 h(dqe dqeVar, h77 h77Var, long j, long j2, long j3) {
        dqeVar.g(h77Var.a, this.a);
        boolean c = h77Var.c();
        Object obj = h77Var.a;
        return c ? i(dqeVar, obj, h77Var.b, h77Var.c, j, h77Var.d) : j(dqeVar, obj, j2, j3, j, h77Var.d);
    }

    public final o17 i(dqe dqeVar, Object obj, int i, int i2, long j, long j2) {
        h77 h77Var = new h77(obj, i, i2, j2, -1);
        aqe aqeVar = this.a;
        long a = dqeVar.g(obj, aqeVar).a(i, i2);
        if (i2 == aqeVar.e(i)) {
            fa faVar = fa.c;
        }
        aqeVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new o17(h77Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final o17 j(dqe dqeVar, Object obj, long j, long j2, long j3, long j4) {
        aqe aqeVar = this.a;
        dqeVar.g(obj, aqeVar);
        int b = aqeVar.b(j);
        if (b != -1) {
            aqeVar.g(b);
            aqeVar.g(b);
        }
        h77 h77Var = new h77(obj, j4, b);
        boolean z = !h77Var.c() && b == -1;
        boolean o = o(dqeVar, h77Var);
        boolean n = n(dqeVar, h77Var, z);
        long g = g(dqeVar, h77Var);
        return new o17(h77Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final n17 k(int i) {
        return this.k[i];
    }

    public final o17 l(dqe dqeVar, o17 o17Var) {
        h77 h77Var = o17Var.a;
        int i = h77Var.e;
        boolean z = !h77Var.c() && i == -1;
        boolean o = o(dqeVar, h77Var);
        boolean n = n(dqeVar, h77Var, z);
        long g = g(dqeVar, h77Var);
        Object obj = h77Var.a;
        aqe aqeVar = this.a;
        dqeVar.g(obj, aqeVar);
        if (h77Var.c()) {
            aqeVar.g(h77Var.b);
        } else if (i != -1) {
            aqeVar.g(i);
        }
        return new o17(h77Var, o17Var.b, o17Var.c, o17Var.d, g, false, z, o, n);
    }

    public final boolean n(dqe dqeVar, h77 h77Var, boolean z) {
        int b = dqeVar.b(h77Var.a);
        aqe aqeVar = this.a;
        int i = dqeVar.f(b, aqeVar, false).c;
        cqe cqeVar = this.b;
        return !dqeVar.m(i, cqeVar, 0L).h && dqeVar.d(b, aqeVar, cqeVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(dqe dqeVar, h77 h77Var) {
        boolean z = !h77Var.c() && h77Var.e == -1;
        Object obj = h77Var.a;
        if (z) {
            if (dqeVar.m(dqeVar.g(obj, this.a).c, this.b, 0L).n == dqeVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        n17 n17Var = this.m;
        if (n17Var == null || n17Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                n17 n17Var2 = (n17) this.q.get(i);
                if (!n17Var2.h()) {
                    this.m = n17Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        n17 n17Var;
        dv5 p = fv5.p();
        for (n17 n17Var2 = this.i; n17Var2 != null; n17Var2 = n17Var2.m) {
            p.c(n17Var2.g.a);
        }
        n17[] n17VarArr = this.j;
        this.d.f(new un6(this, p, (n17VarArr.length == 0 || (n17Var = n17VarArr[0]) == null) ? null : n17Var.g.a, (byte) 15));
    }

    public final void r(long j) {
        n17 n17Var = this.l;
        if (n17Var != null) {
            wyh.q(n17Var.m == null);
            if (n17Var.e) {
                n17Var.a.v(j - n17Var.p);
            }
        }
    }

    public final int s(n17 n17Var) {
        n17[] n17VarArr;
        n17[] n17VarArr2;
        n17Var.getClass();
        if (n17Var == this.l) {
            return 0;
        }
        this.l = n17Var;
        int i = 0;
        while (true) {
            n17Var = n17Var.m;
            if (n17Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                n17VarArr = this.j;
                int length = n17VarArr.length;
                n17VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (n17Var == n17VarArr[i2]) {
                    n17 n17Var2 = this.i;
                    n17VarArr[i2] = n17Var2;
                    n17VarArr2[i2] = n17Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < n17VarArr2.length; i3++) {
                if (n17Var == n17VarArr2[i3]) {
                    n17VarArr2[i3] = n17VarArr[i3];
                    i |= 2;
                }
            }
            n17Var.i();
            this.n--;
        }
        n17 n17Var3 = this.l;
        n17Var3.getClass();
        if (n17Var3.m != null) {
            n17Var3.b();
            n17Var3.m = null;
            n17Var3.c();
        }
        q();
        return i;
    }

    public final h77 u(qp8 qp8Var, dqe dqeVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        aqe aqeVar = this.a;
        int i = dqeVar.g(obj, aqeVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = dqeVar.b(obj2)) == -1 || dqeVar.f(b, aqeVar, false).c != i) {
            n17 n17Var = this.i;
            while (true) {
                if (n17Var == null) {
                    n17 n17Var2 = this.i;
                    while (true) {
                        if (n17Var2 != null) {
                            int b2 = dqeVar.b(n17Var2.b);
                            if (b2 != -1 && dqeVar.f(b2, aqeVar, false).c == i) {
                                v = n17Var2.g.a.d;
                                break;
                            }
                            n17Var2 = n17Var2.m;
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
                    if (n17Var.b.equals(obj)) {
                        v = n17Var.g.a.d;
                        break;
                    }
                    n17Var = n17Var.m;
                }
            }
        } else {
            v = this.p;
        }
        cqe cqeVar = this.b;
        if (!z && !z2) {
            h77 h77Var = qp8Var.b;
            long j2 = v;
            h77 t = t(dqeVar, obj, j, j2, cqeVar, aqeVar);
            if (h77Var.c() && h77Var.equals(t)) {
                return h77Var;
            }
            dqeVar.g(obj, aqeVar);
            return new h77(obj, j2, aqeVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        dqeVar.g(obj3, aqeVar);
        dqeVar.n(aqeVar.c, cqeVar);
        int b3 = dqeVar.b(obj);
        boolean z4 = false;
        while (b3 >= cqeVar.m) {
            dqeVar.f(b3, aqeVar, true);
            boolean z5 = fa.c.a <= 0 ? z3 : true;
            z4 |= z5;
            cqe cqeVar2 = cqeVar;
            if (aqeVar.c(aqeVar.d) != -1) {
                obj3 = aqeVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || aqeVar.d != 0)) {
                cqeVar = cqeVar2;
                break;
            }
            b3--;
            z3 = false;
            cqeVar = cqeVar2;
        }
        h77 t2 = t(dqeVar, obj3, j, j3, cqeVar, aqeVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            dqeVar.g(obj4, aqeVar);
            fa.c.a(i2).getClass();
            if (0 != j) {
                return new h77(obj4, t2.d, aqeVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            n17 n17Var = (n17) this.q.get(i);
            if (n17Var.b.equals(obj)) {
                return n17Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(dqe dqeVar) {
        dqe dqeVar2;
        n17 n17Var;
        n17 n17Var2 = this.i;
        if (n17Var2 == null) {
            return 0;
        }
        int b = dqeVar.b(n17Var2.b);
        while (true) {
            dqeVar2 = dqeVar;
            b = dqeVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                n17Var = n17Var2.m;
                if (n17Var == null || n17Var2.g.g) {
                    break;
                }
                n17Var2 = n17Var;
            }
            if (b == -1 || n17Var == null || dqeVar2.b(n17Var.b) != b) {
                break;
            }
            n17Var2 = n17Var;
            dqeVar = dqeVar2;
        }
        int s = s(n17Var2);
        n17Var2.g = l(dqeVar2, n17Var2.g);
        return s;
    }

    public final int x(dqe dqeVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        o17 b;
        n17 n17Var = null;
        for (n17 n17Var2 = this.i; n17Var2 != null; n17Var2 = n17Var2.m) {
            o17 o17Var = n17Var2.g;
            h77 h77Var = o17Var.a;
            if (n17Var != null) {
                o17 e = e(dqeVar, n17Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = o17Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = o17Var.b;
                    i = 0;
                    if (h77Var.equals(e.a)) {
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
                return s(n17Var);
            }
            b = l(dqeVar, o17Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = o17Var.d;
            long j8 = o17Var.e;
            o17 a = b.a(j7);
            n17Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + n17Var2.p;
                int i2 = (a.f || !m(this.j, jArr, n17Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, n17Var2, j10);
                int s = s(n17Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && h77Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            n17Var = n17Var2;
        }
        return 0;
    }
}
