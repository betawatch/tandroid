// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kv6 {
    public final p93 c;
    public final reb d;
    public final ur3 e;
    public long f;
    public int g;
    public boolean h;
    public iv6 i;
    public final iv6[] j;
    public final iv6[] k;
    public iv6 l;
    public iv6 m;
    public int n;
    public Object o;
    public long p;
    public final aze a = new aze();
    public final cze b = new cze();
    public ArrayList q = new ArrayList();

    public kv6(p93 p93Var, reb rebVar, ur3 ur3Var, int i) {
        this.c = p93Var;
        this.d = rebVar;
        this.e = ur3Var;
        this.j = new iv6[i];
        this.k = new iv6[i];
    }

    public static boolean m(iv6[] iv6VarArr, long[] jArr, iv6 iv6Var, long j) {
        for (int i = 0; i < iv6VarArr.length; i++) {
            iv6 iv6Var2 = iv6VarArr[i];
            if (iv6Var2 != null) {
                iv6 iv6Var3 = iv6Var;
                do {
                    iv6Var3 = iv6Var3.m;
                    if (iv6Var3 == null) {
                        if (iv6Var2 == iv6Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (iv6Var3 != iv6Var2);
                return true;
            }
        }
        return false;
    }

    public static c17 t(dze dzeVar, Object obj, long j, long j2, cze czeVar, aze azeVar) {
        dzeVar.g(obj, azeVar);
        dzeVar.n(azeVar.c, czeVar);
        dzeVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                azeVar.f(0);
            }
            azeVar.g(0);
        }
        dzeVar.g(obj, azeVar);
        int c = azeVar.c(j);
        return c == -1 ? new c17(obj, j2, azeVar.b(j)) : new c17(obj, c, azeVar.e(c), j2, -1);
    }

    public final iv6 a() {
        iv6 iv6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            iv6[] iv6VarArr = this.j;
            if (i2 >= iv6VarArr.length) {
                break;
            }
            if (this.i.equals(iv6VarArr[i2])) {
                iv6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            iv6[] iv6VarArr2 = this.k;
            int length = iv6VarArr2.length;
            iv6Var = this.i;
            if (i >= length) {
                break;
            }
            if (iv6Var.equals(iv6VarArr2[i])) {
                iv6VarArr2[i] = this.i.m;
            }
            i++;
        }
        iv6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            iv6 iv6Var2 = this.i;
            this.o = iv6Var2.b;
            this.p = iv6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        iv6 iv6Var = this.i;
        iv6Var.getClass();
        this.o = iv6Var.b;
        this.p = iv6Var.g.a.d;
        while (iv6Var != null) {
            iv6Var.i();
            iv6Var = iv6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final iv6 c() {
        iv6 iv6Var = this.i;
        while (iv6Var != null) {
            for (iv6 iv6Var2 : this.k) {
                if (iv6Var == iv6Var2) {
                    return iv6Var;
                }
            }
            iv6Var = iv6Var.m;
        }
        return iv6Var;
    }

    public final iv6 d() {
        iv6 iv6Var = this.i;
        while (iv6Var != null) {
            for (iv6 iv6Var2 : this.j) {
                if (iv6Var == iv6Var2) {
                    return iv6Var;
                }
            }
            iv6Var = iv6Var.m;
        }
        return iv6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jv6 e(dze dzeVar, iv6 iv6Var, long j) {
        dze dzeVar2;
        ha haVar;
        jv6 jv6Var;
        c17 c17Var;
        dze dzeVar3;
        Object obj;
        aze azeVar;
        long j2;
        long j3;
        cze czeVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        jv6 jv6Var2 = iv6Var.g;
        long j7 = (iv6Var.p + jv6Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!jv6Var2.g) {
            c17 c17Var2 = jv6Var2.a;
            Object obj2 = c17Var2.a;
            int i = c17Var2.e;
            aze azeVar2 = this.a;
            dzeVar.g(obj2, azeVar2);
            if (!c17Var2.c()) {
                if (i != -1) {
                    azeVar2.f(i);
                }
                int e = azeVar2.e(i);
                azeVar2.g(i);
                ha haVar2 = ha.c;
                if (e != haVar2.a(i).a) {
                    return i(dzeVar, c17Var2.a, c17Var2.e, e, jv6Var2.e, c17Var2.d);
                }
                dzeVar.g(obj2, azeVar2);
                azeVar2.d(i);
                haVar2.a(i).getClass();
                return j(dzeVar, c17Var2.a, 0L, -9223372036854775807L, jv6Var2.e, c17Var2.d);
            }
            int i2 = c17Var2.b;
            ha haVar3 = ha.c;
            int i3 = haVar3.a(i2).a;
            if (i3 != -1) {
                int a = haVar3.a(i2).a(c17Var2.c);
                if (a < i3) {
                    return i(dzeVar, c17Var2.a, i2, a, jv6Var2.d, c17Var2.d);
                }
                long j10 = jv6Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = azeVar2.c;
                    long j11 = azeVar2.d;
                    cze czeVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        dzeVar.n(i4, czeVar2);
                        if (czeVar2.h && !czeVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    dzeVar2 = dzeVar;
                    haVar = haVar3;
                    long j12 = j9;
                    Pair j13 = dzeVar2.j(czeVar2, azeVar2, azeVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    dzeVar2 = dzeVar;
                    haVar = haVar3;
                }
                int i5 = c17Var2.b;
                dzeVar2.g(obj2, azeVar2);
                azeVar2.d(i5);
                haVar.a(i5).getClass();
                return j(dzeVar2, c17Var2.a, Math.max(0L, j10), j9, jv6Var2.d, c17Var2.d);
            }
            return null;
        }
        jv6 jv6Var3 = iv6Var.g;
        c17 c17Var3 = jv6Var3.a;
        long j14 = jv6Var3.d;
        int b = dzeVar.b(c17Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        aze azeVar3 = this.a;
        cze czeVar3 = this.b;
        int d = dzeVar.d(b, azeVar3, czeVar3, i6, z);
        if (d != -1) {
            int i7 = dzeVar.f(d, azeVar3, true).c;
            Object obj3 = azeVar3.b;
            obj3.getClass();
            long j15 = c17Var3.d;
            jv6Var = null;
            if (dzeVar.m(i7, czeVar3, 0L).m == d) {
                int i8 = azeVar3.c;
                if (azeVar3.d == -9223372036854775807L) {
                    dzeVar.n(i8, czeVar3);
                    if (czeVar3.h && !czeVar3.j) {
                        j5 = Math.max(0L, j7);
                        c17Var = c17Var3;
                        long j16 = j5;
                        j6 = dzeVar.j(czeVar3, azeVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            iv6 iv6Var2 = iv6Var.m;
                            if (iv6Var2 == null || !iv6Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = iv6Var2.g.a.d;
                            }
                            dzeVar3 = dzeVar;
                            j3 = j16;
                            czeVar = czeVar3;
                            azeVar = azeVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                c17Var = c17Var3;
                long j162 = j5;
                j6 = dzeVar.j(czeVar3, azeVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                c17Var = c17Var3;
                dzeVar3 = dzeVar;
                obj = obj3;
                azeVar = azeVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                czeVar = czeVar3;
                j4 = 0;
            }
            c17 t = t(dzeVar3, obj, j4, j2, czeVar, azeVar);
            long j17 = j4;
            aze azeVar4 = azeVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                dzeVar3.g(c17Var.a, azeVar4).getClass();
                if (ha.c.a > 0) {
                    azeVar4.g(0);
                }
            }
            return h(dzeVar3, t, j8, j17, j3);
        }
        jv6Var = null;
        return jv6Var;
    }

    public final iv6 f() {
        iv6[] iv6VarArr = this.j;
        if (iv6VarArr.length == 0) {
            return null;
        }
        iv6 iv6Var = iv6VarArr[0];
        for (iv6 iv6Var2 = this.i; iv6Var2 != null; iv6Var2 = iv6Var2.m) {
            int length = iv6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (iv6Var2 == iv6VarArr[i]) {
                    iv6Var = iv6Var2;
                    break;
                }
                i++;
            }
        }
        return iv6Var;
    }

    public final long g(dze dzeVar, c17 c17Var) {
        Object obj = c17Var.a;
        aze azeVar = this.a;
        dzeVar.g(obj, azeVar);
        if (c17Var.c()) {
            return azeVar.a(c17Var.b, c17Var.c);
        }
        int i = c17Var.e;
        if (i == -1) {
            return azeVar.d;
        }
        azeVar.d(i);
        return 0L;
    }

    public final jv6 h(dze dzeVar, c17 c17Var, long j, long j2, long j3) {
        dzeVar.g(c17Var.a, this.a);
        boolean c = c17Var.c();
        Object obj = c17Var.a;
        return c ? i(dzeVar, obj, c17Var.b, c17Var.c, j, c17Var.d) : j(dzeVar, obj, j2, j3, j, c17Var.d);
    }

    public final jv6 i(dze dzeVar, Object obj, int i, int i2, long j, long j2) {
        c17 c17Var = new c17(obj, i, i2, j2, -1);
        aze azeVar = this.a;
        long a = dzeVar.g(obj, azeVar).a(i, i2);
        if (i2 == azeVar.e(i)) {
            ha haVar = ha.c;
        }
        azeVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new jv6(c17Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final jv6 j(dze dzeVar, Object obj, long j, long j2, long j3, long j4) {
        aze azeVar = this.a;
        dzeVar.g(obj, azeVar);
        int b = azeVar.b(j);
        if (b != -1) {
            azeVar.g(b);
            azeVar.g(b);
        }
        c17 c17Var = new c17(obj, j4, b);
        boolean z = !c17Var.c() && b == -1;
        boolean o = o(dzeVar, c17Var);
        boolean n = n(dzeVar, c17Var, z);
        long g = g(dzeVar, c17Var);
        return new jv6(c17Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final iv6 k(int i) {
        return this.k[i];
    }

    public final jv6 l(dze dzeVar, jv6 jv6Var) {
        c17 c17Var = jv6Var.a;
        int i = c17Var.e;
        boolean z = !c17Var.c() && i == -1;
        boolean o = o(dzeVar, c17Var);
        boolean n = n(dzeVar, c17Var, z);
        long g = g(dzeVar, c17Var);
        Object obj = c17Var.a;
        aze azeVar = this.a;
        dzeVar.g(obj, azeVar);
        if (c17Var.c()) {
            azeVar.g(c17Var.b);
        } else if (i != -1) {
            azeVar.g(i);
        }
        return new jv6(c17Var, jv6Var.b, jv6Var.c, jv6Var.d, g, false, z, o, n);
    }

    public final boolean n(dze dzeVar, c17 c17Var, boolean z) {
        int b = dzeVar.b(c17Var.a);
        aze azeVar = this.a;
        int i = dzeVar.f(b, azeVar, false).c;
        cze czeVar = this.b;
        return !dzeVar.m(i, czeVar, 0L).h && dzeVar.d(b, azeVar, czeVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(dze dzeVar, c17 c17Var) {
        boolean z = !c17Var.c() && c17Var.e == -1;
        Object obj = c17Var.a;
        if (z) {
            if (dzeVar.m(dzeVar.g(obj, this.a).c, this.b, 0L).n == dzeVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        iv6 iv6Var = this.m;
        if (iv6Var == null || iv6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                iv6 iv6Var2 = (iv6) this.q.get(i);
                if (!iv6Var2.h()) {
                    this.m = iv6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        iv6 iv6Var;
        vp5 p = xp5.p();
        for (iv6 iv6Var2 = this.i; iv6Var2 != null; iv6Var2 = iv6Var2.m) {
            p.c(iv6Var2.g.a);
        }
        iv6[] iv6VarArr = this.j;
        this.d.f(new yh6(this, p, (iv6VarArr.length == 0 || (iv6Var = iv6VarArr[0]) == null) ? null : iv6Var.g.a, (byte) 15));
    }

    public final void r(long j) {
        iv6 iv6Var = this.l;
        if (iv6Var != null) {
            d7i.q(iv6Var.m == null);
            if (iv6Var.e) {
                iv6Var.a.u(j - iv6Var.p);
            }
        }
    }

    public final int s(iv6 iv6Var) {
        iv6[] iv6VarArr;
        iv6[] iv6VarArr2;
        iv6Var.getClass();
        if (iv6Var == this.l) {
            return 0;
        }
        this.l = iv6Var;
        int i = 0;
        while (true) {
            iv6Var = iv6Var.m;
            if (iv6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                iv6VarArr = this.j;
                int length = iv6VarArr.length;
                iv6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (iv6Var == iv6VarArr[i2]) {
                    iv6 iv6Var2 = this.i;
                    iv6VarArr[i2] = iv6Var2;
                    iv6VarArr2[i2] = iv6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < iv6VarArr2.length; i3++) {
                if (iv6Var == iv6VarArr2[i3]) {
                    iv6VarArr2[i3] = iv6VarArr[i3];
                    i |= 2;
                }
            }
            iv6Var.i();
            this.n--;
        }
        iv6 iv6Var3 = this.l;
        iv6Var3.getClass();
        if (iv6Var3.m != null) {
            iv6Var3.b();
            iv6Var3.m = null;
            iv6Var3.c();
        }
        q();
        return i;
    }

    public final c17 u(ci8 ci8Var, dze dzeVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        aze azeVar = this.a;
        int i = dzeVar.g(obj, azeVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = dzeVar.b(obj2)) == -1 || dzeVar.f(b, azeVar, false).c != i) {
            iv6 iv6Var = this.i;
            while (true) {
                if (iv6Var == null) {
                    iv6 iv6Var2 = this.i;
                    while (true) {
                        if (iv6Var2 != null) {
                            int b2 = dzeVar.b(iv6Var2.b);
                            if (b2 != -1 && dzeVar.f(b2, azeVar, false).c == i) {
                                v = iv6Var2.g.a.d;
                                break;
                            }
                            iv6Var2 = iv6Var2.m;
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
                    if (iv6Var.b.equals(obj)) {
                        v = iv6Var.g.a.d;
                        break;
                    }
                    iv6Var = iv6Var.m;
                }
            }
        } else {
            v = this.p;
        }
        cze czeVar = this.b;
        if (!z && !z2) {
            c17 c17Var = ci8Var.b;
            long j2 = v;
            c17 t = t(dzeVar, obj, j, j2, czeVar, azeVar);
            if (c17Var.c() && c17Var.equals(t)) {
                return c17Var;
            }
            dzeVar.g(obj, azeVar);
            return new c17(obj, j2, azeVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        dzeVar.g(obj3, azeVar);
        dzeVar.n(azeVar.c, czeVar);
        int b3 = dzeVar.b(obj);
        boolean z4 = false;
        while (b3 >= czeVar.m) {
            dzeVar.f(b3, azeVar, true);
            boolean z5 = ha.c.a <= 0 ? z3 : true;
            z4 |= z5;
            cze czeVar2 = czeVar;
            if (azeVar.c(azeVar.d) != -1) {
                obj3 = azeVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || azeVar.d != 0)) {
                czeVar = czeVar2;
                break;
            }
            b3--;
            z3 = false;
            czeVar = czeVar2;
        }
        c17 t2 = t(dzeVar, obj3, j, j3, czeVar, azeVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            dzeVar.g(obj4, azeVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new c17(obj4, t2.d, azeVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            iv6 iv6Var = (iv6) this.q.get(i);
            if (iv6Var.b.equals(obj)) {
                return iv6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(dze dzeVar) {
        dze dzeVar2;
        iv6 iv6Var;
        iv6 iv6Var2 = this.i;
        if (iv6Var2 == null) {
            return 0;
        }
        int b = dzeVar.b(iv6Var2.b);
        while (true) {
            dzeVar2 = dzeVar;
            b = dzeVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                iv6Var = iv6Var2.m;
                if (iv6Var == null || iv6Var2.g.g) {
                    break;
                }
                iv6Var2 = iv6Var;
            }
            if (b == -1 || iv6Var == null || dzeVar2.b(iv6Var.b) != b) {
                break;
            }
            iv6Var2 = iv6Var;
            dzeVar = dzeVar2;
        }
        int s = s(iv6Var2);
        iv6Var2.g = l(dzeVar2, iv6Var2.g);
        return s;
    }

    public final int x(dze dzeVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        jv6 b;
        iv6 iv6Var = null;
        for (iv6 iv6Var2 = this.i; iv6Var2 != null; iv6Var2 = iv6Var2.m) {
            jv6 jv6Var = iv6Var2.g;
            c17 c17Var = jv6Var.a;
            if (iv6Var != null) {
                jv6 e = e(dzeVar, iv6Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = jv6Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = jv6Var.b;
                    i = 0;
                    if (c17Var.equals(e.a)) {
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
                return s(iv6Var);
            }
            b = l(dzeVar, jv6Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = jv6Var.d;
            long j8 = jv6Var.e;
            jv6 a = b.a(j7);
            iv6Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + iv6Var2.p;
                int i2 = (a.f || !m(this.j, jArr, iv6Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, iv6Var2, j10);
                int s = s(iv6Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && c17Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            iv6Var = iv6Var2;
        }
        return 0;
    }
}
