// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jy6 {
    public final dc3 c;
    public final gob d;
    public final kw3 e;
    public long f;
    public int g;
    public boolean h;
    public hy6 i;
    public final hy6[] j;
    public final hy6[] k;
    public hy6 l;
    public hy6 m;
    public int n;
    public Object o;
    public long p;
    public final kzb a = new kzb();
    public final mzb b = new mzb();
    public ArrayList q = new ArrayList();

    public jy6(dc3 dc3Var, gob gobVar, kw3 kw3Var, int i) {
        this.c = dc3Var;
        this.d = gobVar;
        this.e = kw3Var;
        this.j = new hy6[i];
        this.k = new hy6[i];
    }

    public static boolean m(hy6[] hy6VarArr, long[] jArr, hy6 hy6Var, long j) {
        for (int i = 0; i < hy6VarArr.length; i++) {
            hy6 hy6Var2 = hy6VarArr[i];
            if (hy6Var2 != null) {
                hy6 hy6Var3 = hy6Var;
                do {
                    hy6Var3 = hy6Var3.m;
                    if (hy6Var3 == null) {
                        if (hy6Var2 == hy6Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (hy6Var3 != hy6Var2);
                return true;
            }
        }
        return false;
    }

    public static d47 t(nzb nzbVar, Object obj, long j, long j2, mzb mzbVar, kzb kzbVar) {
        nzbVar.g(obj, kzbVar);
        nzbVar.n(kzbVar.c, mzbVar);
        nzbVar.b(obj);
        int i = ea.c.a;
        if (i != 0) {
            if (i == 1) {
                kzbVar.f(0);
            }
            kzbVar.g(0);
        }
        nzbVar.g(obj, kzbVar);
        int c = kzbVar.c(j);
        return c == -1 ? new d47(obj, j2, kzbVar.b(j)) : new d47(obj, c, kzbVar.e(c), j2, -1);
    }

    public final hy6 a() {
        hy6 hy6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            hy6[] hy6VarArr = this.j;
            if (i2 >= hy6VarArr.length) {
                break;
            }
            if (this.i.equals(hy6VarArr[i2])) {
                hy6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            hy6[] hy6VarArr2 = this.k;
            int length = hy6VarArr2.length;
            hy6Var = this.i;
            if (i >= length) {
                break;
            }
            if (hy6Var.equals(hy6VarArr2[i])) {
                hy6VarArr2[i] = this.i.m;
            }
            i++;
        }
        hy6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            hy6 hy6Var2 = this.i;
            this.o = hy6Var2.b;
            this.p = hy6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        hy6 hy6Var = this.i;
        hy6Var.getClass();
        this.o = hy6Var.b;
        this.p = hy6Var.g.a.d;
        while (hy6Var != null) {
            hy6Var.i();
            hy6Var = hy6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final hy6 c() {
        hy6 hy6Var = this.i;
        while (hy6Var != null) {
            for (hy6 hy6Var2 : this.k) {
                if (hy6Var == hy6Var2) {
                    return hy6Var;
                }
            }
            hy6Var = hy6Var.m;
        }
        return hy6Var;
    }

    public final hy6 d() {
        hy6 hy6Var = this.i;
        while (hy6Var != null) {
            for (hy6 hy6Var2 : this.j) {
                if (hy6Var == hy6Var2) {
                    return hy6Var;
                }
            }
            hy6Var = hy6Var.m;
        }
        return hy6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final iy6 e(nzb nzbVar, hy6 hy6Var, long j) {
        nzb nzbVar2;
        ea eaVar;
        iy6 iy6Var;
        d47 d47Var;
        nzb nzbVar3;
        Object obj;
        kzb kzbVar;
        long j2;
        long j3;
        mzb mzbVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        iy6 iy6Var2 = hy6Var.g;
        long j7 = (hy6Var.p + iy6Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!iy6Var2.g) {
            d47 d47Var2 = iy6Var2.a;
            Object obj2 = d47Var2.a;
            int i = d47Var2.e;
            kzb kzbVar2 = this.a;
            nzbVar.g(obj2, kzbVar2);
            if (!d47Var2.c()) {
                if (i != -1) {
                    kzbVar2.f(i);
                }
                int e = kzbVar2.e(i);
                kzbVar2.g(i);
                ea eaVar2 = ea.c;
                if (e != eaVar2.a(i).a) {
                    return i(nzbVar, d47Var2.a, d47Var2.e, e, iy6Var2.e, d47Var2.d);
                }
                nzbVar.g(obj2, kzbVar2);
                kzbVar2.d(i);
                eaVar2.a(i).getClass();
                return j(nzbVar, d47Var2.a, 0L, -9223372036854775807L, iy6Var2.e, d47Var2.d);
            }
            int i2 = d47Var2.b;
            ea eaVar3 = ea.c;
            int i3 = eaVar3.a(i2).a;
            if (i3 != -1) {
                int a = eaVar3.a(i2).a(d47Var2.c);
                if (a < i3) {
                    return i(nzbVar, d47Var2.a, i2, a, iy6Var2.d, d47Var2.d);
                }
                long j10 = iy6Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = kzbVar2.c;
                    long j11 = kzbVar2.d;
                    mzb mzbVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        nzbVar.n(i4, mzbVar2);
                        if (mzbVar2.h && !mzbVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    nzbVar2 = nzbVar;
                    eaVar = eaVar3;
                    long j12 = j9;
                    Pair j13 = nzbVar2.j(mzbVar2, kzbVar2, kzbVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    nzbVar2 = nzbVar;
                    eaVar = eaVar3;
                }
                int i5 = d47Var2.b;
                nzbVar2.g(obj2, kzbVar2);
                kzbVar2.d(i5);
                eaVar.a(i5).getClass();
                return j(nzbVar2, d47Var2.a, Math.max(0L, j10), j9, iy6Var2.d, d47Var2.d);
            }
            return null;
        }
        iy6 iy6Var3 = hy6Var.g;
        d47 d47Var3 = iy6Var3.a;
        long j14 = iy6Var3.d;
        int b = nzbVar.b(d47Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        kzb kzbVar3 = this.a;
        mzb mzbVar3 = this.b;
        int d = nzbVar.d(b, kzbVar3, mzbVar3, i6, z);
        if (d != -1) {
            int i7 = nzbVar.f(d, kzbVar3, true).c;
            Object obj3 = kzbVar3.b;
            obj3.getClass();
            long j15 = d47Var3.d;
            iy6Var = null;
            if (nzbVar.m(i7, mzbVar3, 0L).m == d) {
                int i8 = kzbVar3.c;
                if (kzbVar3.d == -9223372036854775807L) {
                    nzbVar.n(i8, mzbVar3);
                    if (mzbVar3.h && !mzbVar3.j) {
                        j5 = Math.max(0L, j7);
                        d47Var = d47Var3;
                        long j16 = j5;
                        j6 = nzbVar.j(mzbVar3, kzbVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            hy6 hy6Var2 = hy6Var.m;
                            if (hy6Var2 == null || !hy6Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = hy6Var2.g.a.d;
                            }
                            nzbVar3 = nzbVar;
                            j3 = j16;
                            mzbVar = mzbVar3;
                            kzbVar = kzbVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                d47Var = d47Var3;
                long j162 = j5;
                j6 = nzbVar.j(mzbVar3, kzbVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                d47Var = d47Var3;
                nzbVar3 = nzbVar;
                obj = obj3;
                kzbVar = kzbVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                mzbVar = mzbVar3;
                j4 = 0;
            }
            d47 t = t(nzbVar3, obj, j4, j2, mzbVar, kzbVar);
            long j17 = j4;
            kzb kzbVar4 = kzbVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                nzbVar3.g(d47Var.a, kzbVar4).getClass();
                if (ea.c.a > 0) {
                    kzbVar4.g(0);
                }
            }
            return h(nzbVar3, t, j8, j17, j3);
        }
        iy6Var = null;
        return iy6Var;
    }

    public final hy6 f() {
        hy6[] hy6VarArr = this.j;
        if (hy6VarArr.length == 0) {
            return null;
        }
        hy6 hy6Var = hy6VarArr[0];
        for (hy6 hy6Var2 = this.i; hy6Var2 != null; hy6Var2 = hy6Var2.m) {
            int length = hy6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (hy6Var2 == hy6VarArr[i]) {
                    hy6Var = hy6Var2;
                    break;
                }
                i++;
            }
        }
        return hy6Var;
    }

    public final long g(nzb nzbVar, d47 d47Var) {
        Object obj = d47Var.a;
        kzb kzbVar = this.a;
        nzbVar.g(obj, kzbVar);
        if (d47Var.c()) {
            return kzbVar.a(d47Var.b, d47Var.c);
        }
        int i = d47Var.e;
        if (i == -1) {
            return kzbVar.d;
        }
        kzbVar.d(i);
        return 0L;
    }

    public final iy6 h(nzb nzbVar, d47 d47Var, long j, long j2, long j3) {
        nzbVar.g(d47Var.a, this.a);
        boolean c = d47Var.c();
        Object obj = d47Var.a;
        return c ? i(nzbVar, obj, d47Var.b, d47Var.c, j, d47Var.d) : j(nzbVar, obj, j2, j3, j, d47Var.d);
    }

    public final iy6 i(nzb nzbVar, Object obj, int i, int i2, long j, long j2) {
        d47 d47Var = new d47(obj, i, i2, j2, -1);
        kzb kzbVar = this.a;
        long a = nzbVar.g(obj, kzbVar).a(i, i2);
        if (i2 == kzbVar.e(i)) {
            ea eaVar = ea.c;
        }
        kzbVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new iy6(d47Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final iy6 j(nzb nzbVar, Object obj, long j, long j2, long j3, long j4) {
        kzb kzbVar = this.a;
        nzbVar.g(obj, kzbVar);
        int b = kzbVar.b(j);
        if (b != -1) {
            kzbVar.g(b);
            kzbVar.g(b);
        }
        d47 d47Var = new d47(obj, j4, b);
        boolean z = !d47Var.c() && b == -1;
        boolean o = o(nzbVar, d47Var);
        boolean n = n(nzbVar, d47Var, z);
        long g = g(nzbVar, d47Var);
        return new iy6(d47Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final hy6 k(int i) {
        return this.k[i];
    }

    public final iy6 l(nzb nzbVar, iy6 iy6Var) {
        d47 d47Var = iy6Var.a;
        int i = d47Var.e;
        boolean z = !d47Var.c() && i == -1;
        boolean o = o(nzbVar, d47Var);
        boolean n = n(nzbVar, d47Var, z);
        long g = g(nzbVar, d47Var);
        Object obj = d47Var.a;
        kzb kzbVar = this.a;
        nzbVar.g(obj, kzbVar);
        if (d47Var.c()) {
            kzbVar.g(d47Var.b);
        } else if (i != -1) {
            kzbVar.g(i);
        }
        return new iy6(d47Var, iy6Var.b, iy6Var.c, iy6Var.d, g, false, z, o, n);
    }

    public final boolean n(nzb nzbVar, d47 d47Var, boolean z) {
        int b = nzbVar.b(d47Var.a);
        kzb kzbVar = this.a;
        int i = nzbVar.f(b, kzbVar, false).c;
        mzb mzbVar = this.b;
        return !nzbVar.m(i, mzbVar, 0L).h && nzbVar.d(b, kzbVar, mzbVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(nzb nzbVar, d47 d47Var) {
        boolean z = !d47Var.c() && d47Var.e == -1;
        Object obj = d47Var.a;
        if (z) {
            if (nzbVar.m(nzbVar.g(obj, this.a).c, this.b, 0L).n == nzbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        hy6 hy6Var = this.m;
        if (hy6Var == null || hy6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                hy6 hy6Var2 = (hy6) this.q.get(i);
                if (!hy6Var2.h()) {
                    this.m = hy6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        hy6 hy6Var;
        os5 p = rs5.p();
        for (hy6 hy6Var2 = this.i; hy6Var2 != null; hy6Var2 = hy6Var2.m) {
            p.c(hy6Var2.g.a);
        }
        hy6[] hy6VarArr = this.j;
        this.d.e(new ll6(this, p, (hy6VarArr.length == 0 || (hy6Var = hy6VarArr[0]) == null) ? null : hy6Var.g.a, (byte) 9));
    }

    public final void r(long j) {
        hy6 hy6Var = this.l;
        if (hy6Var != null) {
            q4f.p(hy6Var.m == null);
            if (hy6Var.e) {
                hy6Var.a.t(j - hy6Var.p);
            }
        }
    }

    public final int s(hy6 hy6Var) {
        hy6[] hy6VarArr;
        hy6[] hy6VarArr2;
        hy6Var.getClass();
        if (hy6Var == this.l) {
            return 0;
        }
        this.l = hy6Var;
        int i = 0;
        while (true) {
            hy6Var = hy6Var.m;
            if (hy6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                hy6VarArr = this.j;
                int length = hy6VarArr.length;
                hy6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (hy6Var == hy6VarArr[i2]) {
                    hy6 hy6Var2 = this.i;
                    hy6VarArr[i2] = hy6Var2;
                    hy6VarArr2[i2] = hy6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < hy6VarArr2.length; i3++) {
                if (hy6Var == hy6VarArr2[i3]) {
                    hy6VarArr2[i3] = hy6VarArr[i3];
                    i |= 2;
                }
            }
            hy6Var.i();
            this.n--;
        }
        hy6 hy6Var3 = this.l;
        hy6Var3.getClass();
        if (hy6Var3.m != null) {
            hy6Var3.b();
            hy6Var3.m = null;
            hy6Var3.c();
        }
        q();
        return i;
    }

    public final d47 u(am8 am8Var, nzb nzbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        kzb kzbVar = this.a;
        int i = nzbVar.g(obj, kzbVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = nzbVar.b(obj2)) == -1 || nzbVar.f(b, kzbVar, false).c != i) {
            hy6 hy6Var = this.i;
            while (true) {
                if (hy6Var == null) {
                    hy6 hy6Var2 = this.i;
                    while (true) {
                        if (hy6Var2 != null) {
                            int b2 = nzbVar.b(hy6Var2.b);
                            if (b2 != -1 && nzbVar.f(b2, kzbVar, false).c == i) {
                                v = hy6Var2.g.a.d;
                                break;
                            }
                            hy6Var2 = hy6Var2.m;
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
                    if (hy6Var.b.equals(obj)) {
                        v = hy6Var.g.a.d;
                        break;
                    }
                    hy6Var = hy6Var.m;
                }
            }
        } else {
            v = this.p;
        }
        mzb mzbVar = this.b;
        if (!z && !z2) {
            d47 d47Var = am8Var.b;
            long j2 = v;
            d47 t = t(nzbVar, obj, j, j2, mzbVar, kzbVar);
            if (d47Var.c() && d47Var.equals(t)) {
                return d47Var;
            }
            nzbVar.g(obj, kzbVar);
            return new d47(obj, j2, kzbVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        nzbVar.g(obj3, kzbVar);
        nzbVar.n(kzbVar.c, mzbVar);
        int b3 = nzbVar.b(obj);
        boolean z4 = false;
        while (b3 >= mzbVar.m) {
            nzbVar.f(b3, kzbVar, true);
            boolean z5 = ea.c.a <= 0 ? z3 : true;
            z4 |= z5;
            mzb mzbVar2 = mzbVar;
            if (kzbVar.c(kzbVar.d) != -1) {
                obj3 = kzbVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || kzbVar.d != 0)) {
                mzbVar = mzbVar2;
                break;
            }
            b3--;
            z3 = false;
            mzbVar = mzbVar2;
        }
        d47 t2 = t(nzbVar, obj3, j, j3, mzbVar, kzbVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            nzbVar.g(obj4, kzbVar);
            ea.c.a(i2).getClass();
            if (0 != j) {
                return new d47(obj4, t2.d, kzbVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            hy6 hy6Var = (hy6) this.q.get(i);
            if (hy6Var.b.equals(obj)) {
                return hy6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(nzb nzbVar) {
        nzb nzbVar2;
        hy6 hy6Var;
        hy6 hy6Var2 = this.i;
        if (hy6Var2 == null) {
            return 0;
        }
        int b = nzbVar.b(hy6Var2.b);
        while (true) {
            nzbVar2 = nzbVar;
            b = nzbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                hy6Var = hy6Var2.m;
                if (hy6Var == null || hy6Var2.g.g) {
                    break;
                }
                hy6Var2 = hy6Var;
            }
            if (b == -1 || hy6Var == null || nzbVar2.b(hy6Var.b) != b) {
                break;
            }
            hy6Var2 = hy6Var;
            nzbVar = nzbVar2;
        }
        int s = s(hy6Var2);
        hy6Var2.g = l(nzbVar2, hy6Var2.g);
        return s;
    }

    public final int x(nzb nzbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        iy6 b;
        hy6 hy6Var = null;
        for (hy6 hy6Var2 = this.i; hy6Var2 != null; hy6Var2 = hy6Var2.m) {
            iy6 iy6Var = hy6Var2.g;
            d47 d47Var = iy6Var.a;
            if (hy6Var != null) {
                iy6 e = e(nzbVar, hy6Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = iy6Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = iy6Var.b;
                    i = 0;
                    if (d47Var.equals(e.a)) {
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
                return s(hy6Var);
            }
            b = l(nzbVar, iy6Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = iy6Var.d;
            long j8 = iy6Var.e;
            iy6 a = b.a(j7);
            hy6Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + hy6Var2.p;
                int i2 = (a.f || !m(this.j, jArr, hy6Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, hy6Var2, j10);
                int s = s(hy6Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && d47Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            hy6Var = hy6Var2;
        }
        return 0;
    }
}
