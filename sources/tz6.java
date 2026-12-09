// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tz6 {
    public final nc3 c;
    public final kpb d;
    public final nw3 e;
    public long f;
    public int g;
    public boolean h;
    public rz6 i;
    public final rz6[] j;
    public final rz6[] k;
    public rz6 l;
    public rz6 m;
    public int n;
    public Object o;
    public long p;
    public final l0c a = new l0c();
    public final n0c b = new n0c();
    public ArrayList q = new ArrayList();

    public tz6(nc3 nc3Var, kpb kpbVar, nw3 nw3Var, int i) {
        this.c = nc3Var;
        this.d = kpbVar;
        this.e = nw3Var;
        this.j = new rz6[i];
        this.k = new rz6[i];
    }

    public static boolean m(rz6[] rz6VarArr, long[] jArr, rz6 rz6Var, long j) {
        for (int i = 0; i < rz6VarArr.length; i++) {
            rz6 rz6Var2 = rz6VarArr[i];
            if (rz6Var2 != null) {
                rz6 rz6Var3 = rz6Var;
                do {
                    rz6Var3 = rz6Var3.m;
                    if (rz6Var3 == null) {
                        if (rz6Var2 == rz6Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (rz6Var3 != rz6Var2);
                return true;
            }
        }
        return false;
    }

    public static n57 t(o0c o0cVar, Object obj, long j, long j2, n0c n0cVar, l0c l0cVar) {
        o0cVar.g(obj, l0cVar);
        o0cVar.n(l0cVar.c, n0cVar);
        o0cVar.b(obj);
        int i = ga.c.a;
        if (i != 0) {
            if (i == 1) {
                l0cVar.f(0);
            }
            l0cVar.g(0);
        }
        o0cVar.g(obj, l0cVar);
        int c = l0cVar.c(j);
        return c == -1 ? new n57(obj, j2, l0cVar.b(j)) : new n57(obj, c, l0cVar.e(c), j2, -1);
    }

    public final rz6 a() {
        rz6 rz6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            rz6[] rz6VarArr = this.j;
            if (i2 >= rz6VarArr.length) {
                break;
            }
            if (this.i.equals(rz6VarArr[i2])) {
                rz6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            rz6[] rz6VarArr2 = this.k;
            int length = rz6VarArr2.length;
            rz6Var = this.i;
            if (i >= length) {
                break;
            }
            if (rz6Var.equals(rz6VarArr2[i])) {
                rz6VarArr2[i] = this.i.m;
            }
            i++;
        }
        rz6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            rz6 rz6Var2 = this.i;
            this.o = rz6Var2.b;
            this.p = rz6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        rz6 rz6Var = this.i;
        rz6Var.getClass();
        this.o = rz6Var.b;
        this.p = rz6Var.g.a.d;
        while (rz6Var != null) {
            rz6Var.i();
            rz6Var = rz6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final rz6 c() {
        rz6 rz6Var = this.i;
        while (rz6Var != null) {
            for (rz6 rz6Var2 : this.k) {
                if (rz6Var == rz6Var2) {
                    return rz6Var;
                }
            }
            rz6Var = rz6Var.m;
        }
        return rz6Var;
    }

    public final rz6 d() {
        rz6 rz6Var = this.i;
        while (rz6Var != null) {
            for (rz6 rz6Var2 : this.j) {
                if (rz6Var == rz6Var2) {
                    return rz6Var;
                }
            }
            rz6Var = rz6Var.m;
        }
        return rz6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sz6 e(o0c o0cVar, rz6 rz6Var, long j) {
        o0c o0cVar2;
        ga gaVar;
        sz6 sz6Var;
        n57 n57Var;
        o0c o0cVar3;
        Object obj;
        l0c l0cVar;
        long j2;
        long j3;
        n0c n0cVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        sz6 sz6Var2 = rz6Var.g;
        long j7 = (rz6Var.p + sz6Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!sz6Var2.g) {
            n57 n57Var2 = sz6Var2.a;
            Object obj2 = n57Var2.a;
            int i = n57Var2.e;
            l0c l0cVar2 = this.a;
            o0cVar.g(obj2, l0cVar2);
            if (!n57Var2.c()) {
                if (i != -1) {
                    l0cVar2.f(i);
                }
                int e = l0cVar2.e(i);
                l0cVar2.g(i);
                ga gaVar2 = ga.c;
                if (e != gaVar2.a(i).a) {
                    return i(o0cVar, n57Var2.a, n57Var2.e, e, sz6Var2.e, n57Var2.d);
                }
                o0cVar.g(obj2, l0cVar2);
                l0cVar2.d(i);
                gaVar2.a(i).getClass();
                return j(o0cVar, n57Var2.a, 0L, -9223372036854775807L, sz6Var2.e, n57Var2.d);
            }
            int i2 = n57Var2.b;
            ga gaVar3 = ga.c;
            int i3 = gaVar3.a(i2).a;
            if (i3 != -1) {
                int a = gaVar3.a(i2).a(n57Var2.c);
                if (a < i3) {
                    return i(o0cVar, n57Var2.a, i2, a, sz6Var2.d, n57Var2.d);
                }
                long j10 = sz6Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = l0cVar2.c;
                    long j11 = l0cVar2.d;
                    n0c n0cVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        o0cVar.n(i4, n0cVar2);
                        if (n0cVar2.h && !n0cVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    o0cVar2 = o0cVar;
                    gaVar = gaVar3;
                    long j12 = j9;
                    Pair j13 = o0cVar2.j(n0cVar2, l0cVar2, l0cVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    o0cVar2 = o0cVar;
                    gaVar = gaVar3;
                }
                int i5 = n57Var2.b;
                o0cVar2.g(obj2, l0cVar2);
                l0cVar2.d(i5);
                gaVar.a(i5).getClass();
                return j(o0cVar2, n57Var2.a, Math.max(0L, j10), j9, sz6Var2.d, n57Var2.d);
            }
            return null;
        }
        sz6 sz6Var3 = rz6Var.g;
        n57 n57Var3 = sz6Var3.a;
        long j14 = sz6Var3.d;
        int b = o0cVar.b(n57Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        l0c l0cVar3 = this.a;
        n0c n0cVar3 = this.b;
        int d = o0cVar.d(b, l0cVar3, n0cVar3, i6, z);
        if (d != -1) {
            int i7 = o0cVar.f(d, l0cVar3, true).c;
            Object obj3 = l0cVar3.b;
            obj3.getClass();
            long j15 = n57Var3.d;
            sz6Var = null;
            if (o0cVar.m(i7, n0cVar3, 0L).m == d) {
                int i8 = l0cVar3.c;
                if (l0cVar3.d == -9223372036854775807L) {
                    o0cVar.n(i8, n0cVar3);
                    if (n0cVar3.h && !n0cVar3.j) {
                        j5 = Math.max(0L, j7);
                        n57Var = n57Var3;
                        long j16 = j5;
                        j6 = o0cVar.j(n0cVar3, l0cVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            rz6 rz6Var2 = rz6Var.m;
                            if (rz6Var2 == null || !rz6Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = rz6Var2.g.a.d;
                            }
                            o0cVar3 = o0cVar;
                            j3 = j16;
                            n0cVar = n0cVar3;
                            l0cVar = l0cVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                n57Var = n57Var3;
                long j162 = j5;
                j6 = o0cVar.j(n0cVar3, l0cVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                n57Var = n57Var3;
                o0cVar3 = o0cVar;
                obj = obj3;
                l0cVar = l0cVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                n0cVar = n0cVar3;
                j4 = 0;
            }
            n57 t = t(o0cVar3, obj, j4, j2, n0cVar, l0cVar);
            long j17 = j4;
            l0c l0cVar4 = l0cVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                o0cVar3.g(n57Var.a, l0cVar4).getClass();
                if (ga.c.a > 0) {
                    l0cVar4.g(0);
                }
            }
            return h(o0cVar3, t, j8, j17, j3);
        }
        sz6Var = null;
        return sz6Var;
    }

    public final rz6 f() {
        rz6[] rz6VarArr = this.j;
        if (rz6VarArr.length == 0) {
            return null;
        }
        rz6 rz6Var = rz6VarArr[0];
        for (rz6 rz6Var2 = this.i; rz6Var2 != null; rz6Var2 = rz6Var2.m) {
            int length = rz6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (rz6Var2 == rz6VarArr[i]) {
                    rz6Var = rz6Var2;
                    break;
                }
                i++;
            }
        }
        return rz6Var;
    }

    public final long g(o0c o0cVar, n57 n57Var) {
        Object obj = n57Var.a;
        l0c l0cVar = this.a;
        o0cVar.g(obj, l0cVar);
        if (n57Var.c()) {
            return l0cVar.a(n57Var.b, n57Var.c);
        }
        int i = n57Var.e;
        if (i == -1) {
            return l0cVar.d;
        }
        l0cVar.d(i);
        return 0L;
    }

    public final sz6 h(o0c o0cVar, n57 n57Var, long j, long j2, long j3) {
        o0cVar.g(n57Var.a, this.a);
        boolean c = n57Var.c();
        Object obj = n57Var.a;
        return c ? i(o0cVar, obj, n57Var.b, n57Var.c, j, n57Var.d) : j(o0cVar, obj, j2, j3, j, n57Var.d);
    }

    public final sz6 i(o0c o0cVar, Object obj, int i, int i2, long j, long j2) {
        n57 n57Var = new n57(obj, i, i2, j2, -1);
        l0c l0cVar = this.a;
        long a = o0cVar.g(obj, l0cVar).a(i, i2);
        if (i2 == l0cVar.e(i)) {
            ga gaVar = ga.c;
        }
        l0cVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new sz6(n57Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final sz6 j(o0c o0cVar, Object obj, long j, long j2, long j3, long j4) {
        l0c l0cVar = this.a;
        o0cVar.g(obj, l0cVar);
        int b = l0cVar.b(j);
        if (b != -1) {
            l0cVar.g(b);
            l0cVar.g(b);
        }
        n57 n57Var = new n57(obj, j4, b);
        boolean z = !n57Var.c() && b == -1;
        boolean o = o(o0cVar, n57Var);
        boolean n = n(o0cVar, n57Var, z);
        long g = g(o0cVar, n57Var);
        return new sz6(n57Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final rz6 k(int i) {
        return this.k[i];
    }

    public final sz6 l(o0c o0cVar, sz6 sz6Var) {
        n57 n57Var = sz6Var.a;
        int i = n57Var.e;
        boolean z = !n57Var.c() && i == -1;
        boolean o = o(o0cVar, n57Var);
        boolean n = n(o0cVar, n57Var, z);
        long g = g(o0cVar, n57Var);
        Object obj = n57Var.a;
        l0c l0cVar = this.a;
        o0cVar.g(obj, l0cVar);
        if (n57Var.c()) {
            l0cVar.g(n57Var.b);
        } else if (i != -1) {
            l0cVar.g(i);
        }
        return new sz6(n57Var, sz6Var.b, sz6Var.c, sz6Var.d, g, false, z, o, n);
    }

    public final boolean n(o0c o0cVar, n57 n57Var, boolean z) {
        int b = o0cVar.b(n57Var.a);
        l0c l0cVar = this.a;
        int i = o0cVar.f(b, l0cVar, false).c;
        n0c n0cVar = this.b;
        return !o0cVar.m(i, n0cVar, 0L).h && o0cVar.d(b, l0cVar, n0cVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(o0c o0cVar, n57 n57Var) {
        boolean z = !n57Var.c() && n57Var.e == -1;
        Object obj = n57Var.a;
        if (z) {
            if (o0cVar.m(o0cVar.g(obj, this.a).c, this.b, 0L).n == o0cVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        rz6 rz6Var = this.m;
        if (rz6Var == null || rz6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                rz6 rz6Var2 = (rz6) this.q.get(i);
                if (!rz6Var2.h()) {
                    this.m = rz6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        rz6 rz6Var;
        zt5 p = cu5.p();
        for (rz6 rz6Var2 = this.i; rz6Var2 != null; rz6Var2 = rz6Var2.m) {
            p.c(rz6Var2.g.a);
        }
        rz6[] rz6VarArr = this.j;
        this.d.e(new fn6((Object) this, (Object) p, (Object) ((rz6VarArr.length == 0 || (rz6Var = rz6VarArr[0]) == null) ? null : rz6Var.g.a), (byte) 8));
    }

    public final void r(long j) {
        rz6 rz6Var = this.l;
        if (rz6Var != null) {
            p5f.p(rz6Var.m == null);
            if (rz6Var.e) {
                rz6Var.a.u(j - rz6Var.p);
            }
        }
    }

    public final int s(rz6 rz6Var) {
        rz6[] rz6VarArr;
        rz6[] rz6VarArr2;
        rz6Var.getClass();
        if (rz6Var == this.l) {
            return 0;
        }
        this.l = rz6Var;
        int i = 0;
        while (true) {
            rz6Var = rz6Var.m;
            if (rz6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                rz6VarArr = this.j;
                int length = rz6VarArr.length;
                rz6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (rz6Var == rz6VarArr[i2]) {
                    rz6 rz6Var2 = this.i;
                    rz6VarArr[i2] = rz6Var2;
                    rz6VarArr2[i2] = rz6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < rz6VarArr2.length; i3++) {
                if (rz6Var == rz6VarArr2[i3]) {
                    rz6VarArr2[i3] = rz6VarArr[i3];
                    i |= 2;
                }
            }
            rz6Var.i();
            this.n--;
        }
        rz6 rz6Var3 = this.l;
        rz6Var3.getClass();
        if (rz6Var3.m != null) {
            rz6Var3.b();
            rz6Var3.m = null;
            rz6Var3.c();
        }
        q();
        return i;
    }

    public final n57 u(on8 on8Var, o0c o0cVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        l0c l0cVar = this.a;
        int i = o0cVar.g(obj, l0cVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = o0cVar.b(obj2)) == -1 || o0cVar.f(b, l0cVar, false).c != i) {
            rz6 rz6Var = this.i;
            while (true) {
                if (rz6Var == null) {
                    rz6 rz6Var2 = this.i;
                    while (true) {
                        if (rz6Var2 != null) {
                            int b2 = o0cVar.b(rz6Var2.b);
                            if (b2 != -1 && o0cVar.f(b2, l0cVar, false).c == i) {
                                v = rz6Var2.g.a.d;
                                break;
                            }
                            rz6Var2 = rz6Var2.m;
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
                    if (rz6Var.b.equals(obj)) {
                        v = rz6Var.g.a.d;
                        break;
                    }
                    rz6Var = rz6Var.m;
                }
            }
        } else {
            v = this.p;
        }
        n0c n0cVar = this.b;
        if (!z && !z2) {
            n57 n57Var = on8Var.b;
            long j2 = v;
            n57 t = t(o0cVar, obj, j, j2, n0cVar, l0cVar);
            if (n57Var.c() && n57Var.equals(t)) {
                return n57Var;
            }
            o0cVar.g(obj, l0cVar);
            return new n57(obj, j2, l0cVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        o0cVar.g(obj3, l0cVar);
        o0cVar.n(l0cVar.c, n0cVar);
        int b3 = o0cVar.b(obj);
        boolean z4 = false;
        while (b3 >= n0cVar.m) {
            o0cVar.f(b3, l0cVar, true);
            boolean z5 = ga.c.a <= 0 ? z3 : true;
            z4 |= z5;
            n0c n0cVar2 = n0cVar;
            if (l0cVar.c(l0cVar.d) != -1) {
                obj3 = l0cVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || l0cVar.d != 0)) {
                n0cVar = n0cVar2;
                break;
            }
            b3--;
            z3 = false;
            n0cVar = n0cVar2;
        }
        n57 t2 = t(o0cVar, obj3, j, j3, n0cVar, l0cVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            o0cVar.g(obj4, l0cVar);
            ga.c.a(i2).getClass();
            if (0 != j) {
                return new n57(obj4, t2.d, l0cVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            rz6 rz6Var = (rz6) this.q.get(i);
            if (rz6Var.b.equals(obj)) {
                return rz6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(o0c o0cVar) {
        o0c o0cVar2;
        rz6 rz6Var;
        rz6 rz6Var2 = this.i;
        if (rz6Var2 == null) {
            return 0;
        }
        int b = o0cVar.b(rz6Var2.b);
        while (true) {
            o0cVar2 = o0cVar;
            b = o0cVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                rz6Var = rz6Var2.m;
                if (rz6Var == null || rz6Var2.g.g) {
                    break;
                }
                rz6Var2 = rz6Var;
            }
            if (b == -1 || rz6Var == null || o0cVar2.b(rz6Var.b) != b) {
                break;
            }
            rz6Var2 = rz6Var;
            o0cVar = o0cVar2;
        }
        int s = s(rz6Var2);
        rz6Var2.g = l(o0cVar2, rz6Var2.g);
        return s;
    }

    public final int x(o0c o0cVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        sz6 b;
        rz6 rz6Var = null;
        for (rz6 rz6Var2 = this.i; rz6Var2 != null; rz6Var2 = rz6Var2.m) {
            sz6 sz6Var = rz6Var2.g;
            n57 n57Var = sz6Var.a;
            if (rz6Var != null) {
                sz6 e = e(o0cVar, rz6Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = sz6Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = sz6Var.b;
                    i = 0;
                    if (n57Var.equals(e.a)) {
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
                return s(rz6Var);
            }
            b = l(o0cVar, sz6Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = sz6Var.d;
            long j8 = sz6Var.e;
            sz6 a = b.a(j7);
            rz6Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + rz6Var2.p;
                int i2 = (a.f || !m(this.j, jArr, rz6Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, rz6Var2, j10);
                int s = s(rz6Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && n57Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            rz6Var = rz6Var2;
        }
        return 0;
    }
}
