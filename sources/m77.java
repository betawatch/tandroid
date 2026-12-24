// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class m77 {
    public final nf3 c;
    public final h1c d;
    public final ay3 e;
    public long f;
    public int g;
    public boolean h;
    public k77 i;
    public final k77[] j;
    public final k77[] k;
    public k77 l;
    public k77 m;
    public int n;
    public Object o;
    public long p;
    public final tcc a = new tcc();
    public final vcc b = new vcc();
    public ArrayList q = new ArrayList();

    public m77(nf3 nf3Var, h1c h1cVar, ay3 ay3Var, int i) {
        this.c = nf3Var;
        this.d = h1cVar;
        this.e = ay3Var;
        this.j = new k77[i];
        this.k = new k77[i];
    }

    public static boolean m(k77[] k77VarArr, long[] jArr, k77 k77Var, long j) {
        for (int i = 0; i < k77VarArr.length; i++) {
            k77 k77Var2 = k77VarArr[i];
            if (k77Var2 != null) {
                k77 k77Var3 = k77Var;
                do {
                    k77Var3 = k77Var3.m;
                    if (k77Var3 == null) {
                        if (k77Var2 == k77Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (k77Var3 != k77Var2);
                return true;
            }
        }
        return false;
    }

    public static fd7 t(wcc wccVar, Object obj, long j, long j2, vcc vccVar, tcc tccVar) {
        wccVar.g(obj, tccVar);
        wccVar.n(tccVar.c, vccVar);
        wccVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                tccVar.f(0);
            }
            tccVar.g(0);
        }
        wccVar.g(obj, tccVar);
        int c = tccVar.c(j);
        return c == -1 ? new fd7(obj, j2, tccVar.b(j)) : new fd7(obj, c, tccVar.e(c), j2, -1);
    }

    public final k77 a() {
        k77 k77Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            k77[] k77VarArr = this.j;
            if (i2 >= k77VarArr.length) {
                break;
            }
            if (this.i.equals(k77VarArr[i2])) {
                k77VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            k77[] k77VarArr2 = this.k;
            int length = k77VarArr2.length;
            k77Var = this.i;
            if (i >= length) {
                break;
            }
            if (k77Var.equals(k77VarArr2[i])) {
                k77VarArr2[i] = this.i.m;
            }
            i++;
        }
        k77Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            k77 k77Var2 = this.i;
            this.o = k77Var2.b;
            this.p = k77Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        k77 k77Var = this.i;
        k77Var.getClass();
        this.o = k77Var.b;
        this.p = k77Var.g.a.d;
        while (k77Var != null) {
            k77Var.i();
            k77Var = k77Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final k77 c() {
        k77 k77Var = this.i;
        while (k77Var != null) {
            for (k77 k77Var2 : this.k) {
                if (k77Var == k77Var2) {
                    return k77Var;
                }
            }
            k77Var = k77Var.m;
        }
        return k77Var;
    }

    public final k77 d() {
        k77 k77Var = this.i;
        while (k77Var != null) {
            for (k77 k77Var2 : this.j) {
                if (k77Var == k77Var2) {
                    return k77Var;
                }
            }
            k77Var = k77Var.m;
        }
        return k77Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final l77 e(wcc wccVar, k77 k77Var, long j) {
        wcc wccVar2;
        ha haVar;
        l77 l77Var;
        fd7 fd7Var;
        wcc wccVar3;
        Object obj;
        tcc tccVar;
        long j2;
        long j3;
        vcc vccVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        l77 l77Var2 = k77Var.g;
        long j7 = (k77Var.p + l77Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!l77Var2.g) {
            fd7 fd7Var2 = l77Var2.a;
            Object obj2 = fd7Var2.a;
            int i = fd7Var2.e;
            tcc tccVar2 = this.a;
            wccVar.g(obj2, tccVar2);
            if (!fd7Var2.c()) {
                if (i != -1) {
                    tccVar2.f(i);
                }
                int e = tccVar2.e(i);
                tccVar2.g(i);
                ha haVar2 = ha.c;
                if (e != haVar2.a(i).a) {
                    return i(wccVar, fd7Var2.a, fd7Var2.e, e, l77Var2.e, fd7Var2.d);
                }
                wccVar.g(obj2, tccVar2);
                tccVar2.d(i);
                haVar2.a(i).getClass();
                return j(wccVar, fd7Var2.a, 0L, -9223372036854775807L, l77Var2.e, fd7Var2.d);
            }
            int i2 = fd7Var2.b;
            ha haVar3 = ha.c;
            int i3 = haVar3.a(i2).a;
            if (i3 != -1) {
                int a = haVar3.a(i2).a(fd7Var2.c);
                if (a < i3) {
                    return i(wccVar, fd7Var2.a, i2, a, l77Var2.d, fd7Var2.d);
                }
                long j10 = l77Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = tccVar2.c;
                    long j11 = tccVar2.d;
                    vcc vccVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        wccVar.n(i4, vccVar2);
                        if (vccVar2.h && !vccVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    wccVar2 = wccVar;
                    haVar = haVar3;
                    long j12 = j9;
                    Pair j13 = wccVar2.j(vccVar2, tccVar2, tccVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    wccVar2 = wccVar;
                    haVar = haVar3;
                }
                int i5 = fd7Var2.b;
                wccVar2.g(obj2, tccVar2);
                tccVar2.d(i5);
                haVar.a(i5).getClass();
                return j(wccVar2, fd7Var2.a, Math.max(0L, j10), j9, l77Var2.d, fd7Var2.d);
            }
            return null;
        }
        l77 l77Var3 = k77Var.g;
        fd7 fd7Var3 = l77Var3.a;
        long j14 = l77Var3.d;
        int b = wccVar.b(fd7Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        tcc tccVar3 = this.a;
        vcc vccVar3 = this.b;
        int d = wccVar.d(b, tccVar3, vccVar3, i6, z);
        if (d != -1) {
            int i7 = wccVar.f(d, tccVar3, true).c;
            Object obj3 = tccVar3.b;
            obj3.getClass();
            long j15 = fd7Var3.d;
            l77Var = null;
            if (wccVar.m(i7, vccVar3, 0L).m == d) {
                int i8 = tccVar3.c;
                if (tccVar3.d == -9223372036854775807L) {
                    wccVar.n(i8, vccVar3);
                    if (vccVar3.h && !vccVar3.j) {
                        j5 = Math.max(0L, j7);
                        fd7Var = fd7Var3;
                        long j16 = j5;
                        j6 = wccVar.j(vccVar3, tccVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            k77 k77Var2 = k77Var.m;
                            if (k77Var2 == null || !k77Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = k77Var2.g.a.d;
                            }
                            wccVar3 = wccVar;
                            j3 = j16;
                            vccVar = vccVar3;
                            tccVar = tccVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                fd7Var = fd7Var3;
                long j162 = j5;
                j6 = wccVar.j(vccVar3, tccVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                fd7Var = fd7Var3;
                wccVar3 = wccVar;
                obj = obj3;
                tccVar = tccVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                vccVar = vccVar3;
                j4 = 0;
            }
            fd7 t = t(wccVar3, obj, j4, j2, vccVar, tccVar);
            long j17 = j4;
            tcc tccVar4 = tccVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                wccVar3.g(fd7Var.a, tccVar4).getClass();
                if (ha.c.a > 0) {
                    tccVar4.g(0);
                }
            }
            return h(wccVar3, t, j8, j17, j3);
        }
        l77Var = null;
        return l77Var;
    }

    public final k77 f() {
        k77[] k77VarArr = this.j;
        if (k77VarArr.length == 0) {
            return null;
        }
        k77 k77Var = k77VarArr[0];
        for (k77 k77Var2 = this.i; k77Var2 != null; k77Var2 = k77Var2.m) {
            int length = k77VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (k77Var2 == k77VarArr[i]) {
                    k77Var = k77Var2;
                    break;
                }
                i++;
            }
        }
        return k77Var;
    }

    public final long g(wcc wccVar, fd7 fd7Var) {
        Object obj = fd7Var.a;
        tcc tccVar = this.a;
        wccVar.g(obj, tccVar);
        if (fd7Var.c()) {
            return tccVar.a(fd7Var.b, fd7Var.c);
        }
        int i = fd7Var.e;
        if (i == -1) {
            return tccVar.d;
        }
        tccVar.d(i);
        return 0L;
    }

    public final l77 h(wcc wccVar, fd7 fd7Var, long j, long j2, long j3) {
        wccVar.g(fd7Var.a, this.a);
        boolean c = fd7Var.c();
        Object obj = fd7Var.a;
        return c ? i(wccVar, obj, fd7Var.b, fd7Var.c, j, fd7Var.d) : j(wccVar, obj, j2, j3, j, fd7Var.d);
    }

    public final l77 i(wcc wccVar, Object obj, int i, int i2, long j, long j2) {
        fd7 fd7Var = new fd7(obj, i, i2, j2, -1);
        tcc tccVar = this.a;
        long a = wccVar.g(obj, tccVar).a(i, i2);
        if (i2 == tccVar.e(i)) {
            ha haVar = ha.c;
        }
        tccVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new l77(fd7Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final l77 j(wcc wccVar, Object obj, long j, long j2, long j3, long j4) {
        tcc tccVar = this.a;
        wccVar.g(obj, tccVar);
        int b = tccVar.b(j);
        if (b != -1) {
            tccVar.g(b);
            tccVar.g(b);
        }
        fd7 fd7Var = new fd7(obj, j4, b);
        boolean z = !fd7Var.c() && b == -1;
        boolean o = o(wccVar, fd7Var);
        boolean n = n(wccVar, fd7Var, z);
        long g = g(wccVar, fd7Var);
        return new l77(fd7Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final k77 k(int i) {
        return this.k[i];
    }

    public final l77 l(wcc wccVar, l77 l77Var) {
        fd7 fd7Var = l77Var.a;
        int i = fd7Var.e;
        boolean z = !fd7Var.c() && i == -1;
        boolean o = o(wccVar, fd7Var);
        boolean n = n(wccVar, fd7Var, z);
        long g = g(wccVar, fd7Var);
        Object obj = fd7Var.a;
        tcc tccVar = this.a;
        wccVar.g(obj, tccVar);
        if (fd7Var.c()) {
            tccVar.g(fd7Var.b);
        } else if (i != -1) {
            tccVar.g(i);
        }
        return new l77(fd7Var, l77Var.b, l77Var.c, l77Var.d, g, false, z, o, n);
    }

    public final boolean n(wcc wccVar, fd7 fd7Var, boolean z) {
        int b = wccVar.b(fd7Var.a);
        tcc tccVar = this.a;
        int i = wccVar.f(b, tccVar, false).c;
        vcc vccVar = this.b;
        return !wccVar.m(i, vccVar, 0L).h && wccVar.d(b, tccVar, vccVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(wcc wccVar, fd7 fd7Var) {
        boolean z = !fd7Var.c() && fd7Var.e == -1;
        Object obj = fd7Var.a;
        if (z) {
            if (wccVar.m(wccVar.g(obj, this.a).c, this.b, 0L).n == wccVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        k77 k77Var = this.m;
        if (k77Var == null || k77Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                k77 k77Var2 = (k77) this.q.get(i);
                if (!k77Var2.h()) {
                    this.m = k77Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        k77 k77Var;
        z06 p = b16.p();
        for (k77 k77Var2 = this.i; k77Var2 != null; k77Var2 = k77Var2.m) {
            p.c(k77Var2.g.a);
        }
        k77[] k77VarArr = this.j;
        this.d.f(new yt6((Object) this, (Object) p, (Object) ((k77VarArr.length == 0 || (k77Var = k77VarArr[0]) == null) ? null : k77Var.g.a), (byte) 14));
    }

    public final void r(long j) {
        k77 k77Var = this.l;
        if (k77Var != null) {
            alf.q(k77Var.m == null);
            if (k77Var.e) {
                k77Var.a.w(j - k77Var.p);
            }
        }
    }

    public final int s(k77 k77Var) {
        k77[] k77VarArr;
        k77[] k77VarArr2;
        k77Var.getClass();
        if (k77Var == this.l) {
            return 0;
        }
        this.l = k77Var;
        int i = 0;
        while (true) {
            k77Var = k77Var.m;
            if (k77Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                k77VarArr = this.j;
                int length = k77VarArr.length;
                k77VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (k77Var == k77VarArr[i2]) {
                    k77 k77Var2 = this.i;
                    k77VarArr[i2] = k77Var2;
                    k77VarArr2[i2] = k77Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < k77VarArr2.length; i3++) {
                if (k77Var == k77VarArr2[i3]) {
                    k77VarArr2[i3] = k77VarArr[i3];
                    i |= 2;
                }
            }
            k77Var.i();
            this.n--;
        }
        k77 k77Var3 = this.l;
        k77Var3.getClass();
        if (k77Var3.m != null) {
            k77Var3.b();
            k77Var3.m = null;
            k77Var3.c();
        }
        q();
        return i;
    }

    public final fd7 u(nw8 nw8Var, wcc wccVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        tcc tccVar = this.a;
        int i = wccVar.g(obj, tccVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = wccVar.b(obj2)) == -1 || wccVar.f(b, tccVar, false).c != i) {
            k77 k77Var = this.i;
            while (true) {
                if (k77Var == null) {
                    k77 k77Var2 = this.i;
                    while (true) {
                        if (k77Var2 != null) {
                            int b2 = wccVar.b(k77Var2.b);
                            if (b2 != -1 && wccVar.f(b2, tccVar, false).c == i) {
                                v = k77Var2.g.a.d;
                                break;
                            }
                            k77Var2 = k77Var2.m;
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
                    if (k77Var.b.equals(obj)) {
                        v = k77Var.g.a.d;
                        break;
                    }
                    k77Var = k77Var.m;
                }
            }
        } else {
            v = this.p;
        }
        vcc vccVar = this.b;
        if (!z && !z2) {
            fd7 fd7Var = nw8Var.b;
            long j2 = v;
            fd7 t = t(wccVar, obj, j, j2, vccVar, tccVar);
            if (fd7Var.c() && fd7Var.equals(t)) {
                return fd7Var;
            }
            wccVar.g(obj, tccVar);
            return new fd7(obj, j2, tccVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        wccVar.g(obj3, tccVar);
        wccVar.n(tccVar.c, vccVar);
        int b3 = wccVar.b(obj);
        boolean z4 = false;
        while (b3 >= vccVar.m) {
            wccVar.f(b3, tccVar, true);
            boolean z5 = ha.c.a <= 0 ? z3 : true;
            z4 |= z5;
            vcc vccVar2 = vccVar;
            if (tccVar.c(tccVar.d) != -1) {
                obj3 = tccVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || tccVar.d != 0)) {
                vccVar = vccVar2;
                break;
            }
            b3--;
            z3 = false;
            vccVar = vccVar2;
        }
        fd7 t2 = t(wccVar, obj3, j, j3, vccVar, tccVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            wccVar.g(obj4, tccVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new fd7(obj4, t2.d, tccVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            k77 k77Var = (k77) this.q.get(i);
            if (k77Var.b.equals(obj)) {
                return k77Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(wcc wccVar) {
        wcc wccVar2;
        k77 k77Var;
        k77 k77Var2 = this.i;
        if (k77Var2 == null) {
            return 0;
        }
        int b = wccVar.b(k77Var2.b);
        while (true) {
            wccVar2 = wccVar;
            b = wccVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                k77Var = k77Var2.m;
                if (k77Var == null || k77Var2.g.g) {
                    break;
                }
                k77Var2 = k77Var;
            }
            if (b == -1 || k77Var == null || wccVar2.b(k77Var.b) != b) {
                break;
            }
            k77Var2 = k77Var;
            wccVar = wccVar2;
        }
        int s = s(k77Var2);
        k77Var2.g = l(wccVar2, k77Var2.g);
        return s;
    }

    public final int x(wcc wccVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        l77 b;
        k77 k77Var = null;
        for (k77 k77Var2 = this.i; k77Var2 != null; k77Var2 = k77Var2.m) {
            l77 l77Var = k77Var2.g;
            fd7 fd7Var = l77Var.a;
            if (k77Var != null) {
                l77 e = e(wccVar, k77Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = l77Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = l77Var.b;
                    i = 0;
                    if (fd7Var.equals(e.a)) {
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
                return s(k77Var);
            }
            b = l(wccVar, l77Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = l77Var.d;
            long j8 = l77Var.e;
            l77 a = b.a(j7);
            k77Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + k77Var2.p;
                int i2 = (a.f || !m(this.j, jArr, k77Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, k77Var2, j10);
                int s = s(k77Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && fd7Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            k77Var = k77Var2;
        }
        return 0;
    }
}
