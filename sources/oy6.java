// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oy6 {
    public final ic3 c;
    public final oob d;
    public final ow3 e;
    public long f;
    public int g;
    public boolean h;
    public my6 i;
    public final my6[] j;
    public final my6[] k;
    public my6 l;
    public my6 m;
    public int n;
    public Object o;
    public long p;
    public final rzb a = new rzb();
    public final tzb b = new tzb();
    public ArrayList q = new ArrayList();

    public oy6(ic3 ic3Var, oob oobVar, ow3 ow3Var, int i) {
        this.c = ic3Var;
        this.d = oobVar;
        this.e = ow3Var;
        this.j = new my6[i];
        this.k = new my6[i];
    }

    public static boolean m(my6[] my6VarArr, long[] jArr, my6 my6Var, long j) {
        for (int i = 0; i < my6VarArr.length; i++) {
            my6 my6Var2 = my6VarArr[i];
            if (my6Var2 != null) {
                my6 my6Var3 = my6Var;
                do {
                    my6Var3 = my6Var3.m;
                    if (my6Var3 == null) {
                        if (my6Var2 == my6Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (my6Var3 != my6Var2);
                return true;
            }
        }
        return false;
    }

    public static j47 t(uzb uzbVar, Object obj, long j, long j2, tzb tzbVar, rzb rzbVar) {
        uzbVar.g(obj, rzbVar);
        uzbVar.n(rzbVar.c, tzbVar);
        uzbVar.b(obj);
        int i = ga.c.a;
        if (i != 0) {
            if (i == 1) {
                rzbVar.f(0);
            }
            rzbVar.g(0);
        }
        uzbVar.g(obj, rzbVar);
        int c = rzbVar.c(j);
        return c == -1 ? new j47(obj, j2, rzbVar.b(j)) : new j47(obj, c, rzbVar.e(c), j2, -1);
    }

    public final my6 a() {
        my6 my6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            my6[] my6VarArr = this.j;
            if (i2 >= my6VarArr.length) {
                break;
            }
            if (this.i.equals(my6VarArr[i2])) {
                my6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            my6[] my6VarArr2 = this.k;
            int length = my6VarArr2.length;
            my6Var = this.i;
            if (i >= length) {
                break;
            }
            if (my6Var.equals(my6VarArr2[i])) {
                my6VarArr2[i] = this.i.m;
            }
            i++;
        }
        my6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            my6 my6Var2 = this.i;
            this.o = my6Var2.b;
            this.p = my6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        my6 my6Var = this.i;
        my6Var.getClass();
        this.o = my6Var.b;
        this.p = my6Var.g.a.d;
        while (my6Var != null) {
            my6Var.i();
            my6Var = my6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final my6 c() {
        my6 my6Var = this.i;
        while (my6Var != null) {
            for (my6 my6Var2 : this.k) {
                if (my6Var == my6Var2) {
                    return my6Var;
                }
            }
            my6Var = my6Var.m;
        }
        return my6Var;
    }

    public final my6 d() {
        my6 my6Var = this.i;
        while (my6Var != null) {
            for (my6 my6Var2 : this.j) {
                if (my6Var == my6Var2) {
                    return my6Var;
                }
            }
            my6Var = my6Var.m;
        }
        return my6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ny6 e(uzb uzbVar, my6 my6Var, long j) {
        uzb uzbVar2;
        ga gaVar;
        ny6 ny6Var;
        j47 j47Var;
        uzb uzbVar3;
        Object obj;
        rzb rzbVar;
        long j2;
        long j3;
        tzb tzbVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        ny6 ny6Var2 = my6Var.g;
        long j7 = (my6Var.p + ny6Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!ny6Var2.g) {
            j47 j47Var2 = ny6Var2.a;
            Object obj2 = j47Var2.a;
            int i = j47Var2.e;
            rzb rzbVar2 = this.a;
            uzbVar.g(obj2, rzbVar2);
            if (!j47Var2.c()) {
                if (i != -1) {
                    rzbVar2.f(i);
                }
                int e = rzbVar2.e(i);
                rzbVar2.g(i);
                ga gaVar2 = ga.c;
                if (e != gaVar2.a(i).a) {
                    return i(uzbVar, j47Var2.a, j47Var2.e, e, ny6Var2.e, j47Var2.d);
                }
                uzbVar.g(obj2, rzbVar2);
                rzbVar2.d(i);
                gaVar2.a(i).getClass();
                return j(uzbVar, j47Var2.a, 0L, -9223372036854775807L, ny6Var2.e, j47Var2.d);
            }
            int i2 = j47Var2.b;
            ga gaVar3 = ga.c;
            int i3 = gaVar3.a(i2).a;
            if (i3 != -1) {
                int a = gaVar3.a(i2).a(j47Var2.c);
                if (a < i3) {
                    return i(uzbVar, j47Var2.a, i2, a, ny6Var2.d, j47Var2.d);
                }
                long j10 = ny6Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = rzbVar2.c;
                    long j11 = rzbVar2.d;
                    tzb tzbVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        uzbVar.n(i4, tzbVar2);
                        if (tzbVar2.h && !tzbVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    uzbVar2 = uzbVar;
                    gaVar = gaVar3;
                    long j12 = j9;
                    Pair j13 = uzbVar2.j(tzbVar2, rzbVar2, rzbVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    uzbVar2 = uzbVar;
                    gaVar = gaVar3;
                }
                int i5 = j47Var2.b;
                uzbVar2.g(obj2, rzbVar2);
                rzbVar2.d(i5);
                gaVar.a(i5).getClass();
                return j(uzbVar2, j47Var2.a, Math.max(0L, j10), j9, ny6Var2.d, j47Var2.d);
            }
            return null;
        }
        ny6 ny6Var3 = my6Var.g;
        j47 j47Var3 = ny6Var3.a;
        long j14 = ny6Var3.d;
        int b = uzbVar.b(j47Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        rzb rzbVar3 = this.a;
        tzb tzbVar3 = this.b;
        int d = uzbVar.d(b, rzbVar3, tzbVar3, i6, z);
        if (d != -1) {
            int i7 = uzbVar.f(d, rzbVar3, true).c;
            Object obj3 = rzbVar3.b;
            obj3.getClass();
            long j15 = j47Var3.d;
            ny6Var = null;
            if (uzbVar.m(i7, tzbVar3, 0L).m == d) {
                int i8 = rzbVar3.c;
                if (rzbVar3.d == -9223372036854775807L) {
                    uzbVar.n(i8, tzbVar3);
                    if (tzbVar3.h && !tzbVar3.j) {
                        j5 = Math.max(0L, j7);
                        j47Var = j47Var3;
                        long j16 = j5;
                        j6 = uzbVar.j(tzbVar3, rzbVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            my6 my6Var2 = my6Var.m;
                            if (my6Var2 == null || !my6Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = my6Var2.g.a.d;
                            }
                            uzbVar3 = uzbVar;
                            j3 = j16;
                            tzbVar = tzbVar3;
                            rzbVar = rzbVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                j47Var = j47Var3;
                long j162 = j5;
                j6 = uzbVar.j(tzbVar3, rzbVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                j47Var = j47Var3;
                uzbVar3 = uzbVar;
                obj = obj3;
                rzbVar = rzbVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                tzbVar = tzbVar3;
                j4 = 0;
            }
            j47 t = t(uzbVar3, obj, j4, j2, tzbVar, rzbVar);
            long j17 = j4;
            rzb rzbVar4 = rzbVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                uzbVar3.g(j47Var.a, rzbVar4).getClass();
                if (ga.c.a > 0) {
                    rzbVar4.g(0);
                }
            }
            return h(uzbVar3, t, j8, j17, j3);
        }
        ny6Var = null;
        return ny6Var;
    }

    public final my6 f() {
        my6[] my6VarArr = this.j;
        if (my6VarArr.length == 0) {
            return null;
        }
        my6 my6Var = my6VarArr[0];
        for (my6 my6Var2 = this.i; my6Var2 != null; my6Var2 = my6Var2.m) {
            int length = my6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (my6Var2 == my6VarArr[i]) {
                    my6Var = my6Var2;
                    break;
                }
                i++;
            }
        }
        return my6Var;
    }

    public final long g(uzb uzbVar, j47 j47Var) {
        Object obj = j47Var.a;
        rzb rzbVar = this.a;
        uzbVar.g(obj, rzbVar);
        if (j47Var.c()) {
            return rzbVar.a(j47Var.b, j47Var.c);
        }
        int i = j47Var.e;
        if (i == -1) {
            return rzbVar.d;
        }
        rzbVar.d(i);
        return 0L;
    }

    public final ny6 h(uzb uzbVar, j47 j47Var, long j, long j2, long j3) {
        uzbVar.g(j47Var.a, this.a);
        boolean c = j47Var.c();
        Object obj = j47Var.a;
        return c ? i(uzbVar, obj, j47Var.b, j47Var.c, j, j47Var.d) : j(uzbVar, obj, j2, j3, j, j47Var.d);
    }

    public final ny6 i(uzb uzbVar, Object obj, int i, int i2, long j, long j2) {
        j47 j47Var = new j47(obj, i, i2, j2, -1);
        rzb rzbVar = this.a;
        long a = uzbVar.g(obj, rzbVar).a(i, i2);
        if (i2 == rzbVar.e(i)) {
            ga gaVar = ga.c;
        }
        rzbVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new ny6(j47Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final ny6 j(uzb uzbVar, Object obj, long j, long j2, long j3, long j4) {
        rzb rzbVar = this.a;
        uzbVar.g(obj, rzbVar);
        int b = rzbVar.b(j);
        if (b != -1) {
            rzbVar.g(b);
            rzbVar.g(b);
        }
        j47 j47Var = new j47(obj, j4, b);
        boolean z = !j47Var.c() && b == -1;
        boolean o = o(uzbVar, j47Var);
        boolean n = n(uzbVar, j47Var, z);
        long g = g(uzbVar, j47Var);
        return new ny6(j47Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final my6 k(int i) {
        return this.k[i];
    }

    public final ny6 l(uzb uzbVar, ny6 ny6Var) {
        j47 j47Var = ny6Var.a;
        int i = j47Var.e;
        boolean z = !j47Var.c() && i == -1;
        boolean o = o(uzbVar, j47Var);
        boolean n = n(uzbVar, j47Var, z);
        long g = g(uzbVar, j47Var);
        Object obj = j47Var.a;
        rzb rzbVar = this.a;
        uzbVar.g(obj, rzbVar);
        if (j47Var.c()) {
            rzbVar.g(j47Var.b);
        } else if (i != -1) {
            rzbVar.g(i);
        }
        return new ny6(j47Var, ny6Var.b, ny6Var.c, ny6Var.d, g, false, z, o, n);
    }

    public final boolean n(uzb uzbVar, j47 j47Var, boolean z) {
        int b = uzbVar.b(j47Var.a);
        rzb rzbVar = this.a;
        int i = uzbVar.f(b, rzbVar, false).c;
        tzb tzbVar = this.b;
        return !uzbVar.m(i, tzbVar, 0L).h && uzbVar.d(b, rzbVar, tzbVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(uzb uzbVar, j47 j47Var) {
        boolean z = !j47Var.c() && j47Var.e == -1;
        Object obj = j47Var.a;
        if (z) {
            if (uzbVar.m(uzbVar.g(obj, this.a).c, this.b, 0L).n == uzbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        my6 my6Var = this.m;
        if (my6Var == null || my6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                my6 my6Var2 = (my6) this.q.get(i);
                if (!my6Var2.h()) {
                    this.m = my6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        my6 my6Var;
        vs5 p = ys5.p();
        for (my6 my6Var2 = this.i; my6Var2 != null; my6Var2 = my6Var2.m) {
            p.c(my6Var2.g.a);
        }
        my6[] my6VarArr = this.j;
        this.d.e(new ql6(this, p, (my6VarArr.length == 0 || (my6Var = my6VarArr[0]) == null) ? null : my6Var.g.a, (byte) 9));
    }

    public final void r(long j) {
        my6 my6Var = this.l;
        if (my6Var != null) {
            u4f.p(my6Var.m == null);
            if (my6Var.e) {
                my6Var.a.t(j - my6Var.p);
            }
        }
    }

    public final int s(my6 my6Var) {
        my6[] my6VarArr;
        my6[] my6VarArr2;
        my6Var.getClass();
        if (my6Var == this.l) {
            return 0;
        }
        this.l = my6Var;
        int i = 0;
        while (true) {
            my6Var = my6Var.m;
            if (my6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                my6VarArr = this.j;
                int length = my6VarArr.length;
                my6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (my6Var == my6VarArr[i2]) {
                    my6 my6Var2 = this.i;
                    my6VarArr[i2] = my6Var2;
                    my6VarArr2[i2] = my6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < my6VarArr2.length; i3++) {
                if (my6Var == my6VarArr2[i3]) {
                    my6VarArr2[i3] = my6VarArr[i3];
                    i |= 2;
                }
            }
            my6Var.i();
            this.n--;
        }
        my6 my6Var3 = this.l;
        my6Var3.getClass();
        if (my6Var3.m != null) {
            my6Var3.b();
            my6Var3.m = null;
            my6Var3.c();
        }
        q();
        return i;
    }

    public final j47 u(hm8 hm8Var, uzb uzbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        rzb rzbVar = this.a;
        int i = uzbVar.g(obj, rzbVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = uzbVar.b(obj2)) == -1 || uzbVar.f(b, rzbVar, false).c != i) {
            my6 my6Var = this.i;
            while (true) {
                if (my6Var == null) {
                    my6 my6Var2 = this.i;
                    while (true) {
                        if (my6Var2 != null) {
                            int b2 = uzbVar.b(my6Var2.b);
                            if (b2 != -1 && uzbVar.f(b2, rzbVar, false).c == i) {
                                v = my6Var2.g.a.d;
                                break;
                            }
                            my6Var2 = my6Var2.m;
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
                    if (my6Var.b.equals(obj)) {
                        v = my6Var.g.a.d;
                        break;
                    }
                    my6Var = my6Var.m;
                }
            }
        } else {
            v = this.p;
        }
        tzb tzbVar = this.b;
        if (!z && !z2) {
            j47 j47Var = hm8Var.b;
            long j2 = v;
            j47 t = t(uzbVar, obj, j, j2, tzbVar, rzbVar);
            if (j47Var.c() && j47Var.equals(t)) {
                return j47Var;
            }
            uzbVar.g(obj, rzbVar);
            return new j47(obj, j2, rzbVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        uzbVar.g(obj3, rzbVar);
        uzbVar.n(rzbVar.c, tzbVar);
        int b3 = uzbVar.b(obj);
        boolean z4 = false;
        while (b3 >= tzbVar.m) {
            uzbVar.f(b3, rzbVar, true);
            boolean z5 = ga.c.a <= 0 ? z3 : true;
            z4 |= z5;
            tzb tzbVar2 = tzbVar;
            if (rzbVar.c(rzbVar.d) != -1) {
                obj3 = rzbVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || rzbVar.d != 0)) {
                tzbVar = tzbVar2;
                break;
            }
            b3--;
            z3 = false;
            tzbVar = tzbVar2;
        }
        j47 t2 = t(uzbVar, obj3, j, j3, tzbVar, rzbVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            uzbVar.g(obj4, rzbVar);
            ga.c.a(i2).getClass();
            if (0 != j) {
                return new j47(obj4, t2.d, rzbVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            my6 my6Var = (my6) this.q.get(i);
            if (my6Var.b.equals(obj)) {
                return my6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(uzb uzbVar) {
        uzb uzbVar2;
        my6 my6Var;
        my6 my6Var2 = this.i;
        if (my6Var2 == null) {
            return 0;
        }
        int b = uzbVar.b(my6Var2.b);
        while (true) {
            uzbVar2 = uzbVar;
            b = uzbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                my6Var = my6Var2.m;
                if (my6Var == null || my6Var2.g.g) {
                    break;
                }
                my6Var2 = my6Var;
            }
            if (b == -1 || my6Var == null || uzbVar2.b(my6Var.b) != b) {
                break;
            }
            my6Var2 = my6Var;
            uzbVar = uzbVar2;
        }
        int s = s(my6Var2);
        my6Var2.g = l(uzbVar2, my6Var2.g);
        return s;
    }

    public final int x(uzb uzbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        ny6 b;
        my6 my6Var = null;
        for (my6 my6Var2 = this.i; my6Var2 != null; my6Var2 = my6Var2.m) {
            ny6 ny6Var = my6Var2.g;
            j47 j47Var = ny6Var.a;
            if (my6Var != null) {
                ny6 e = e(uzbVar, my6Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = ny6Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = ny6Var.b;
                    i = 0;
                    if (j47Var.equals(e.a)) {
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
                return s(my6Var);
            }
            b = l(uzbVar, ny6Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = ny6Var.d;
            long j8 = ny6Var.e;
            ny6 a = b.a(j7);
            my6Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + my6Var2.p;
                int i2 = (a.f || !m(this.j, jArr, my6Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, my6Var2, j10);
                int s = s(my6Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && j47Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            my6Var = my6Var2;
        }
        return 0;
    }
}
