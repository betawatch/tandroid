// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class k17 {
    public final uc3 c;
    public final ktb d;
    public final dx3 e;
    public long f;
    public int g;
    public boolean h;
    public i17 i;
    public final i17[] j;
    public final i17[] k;
    public i17 l;
    public i17 m;
    public int n;
    public Object o;
    public long p;
    public final v4c a = new v4c();
    public final x4c b = new x4c();
    public ArrayList q = new ArrayList();

    public k17(uc3 uc3Var, ktb ktbVar, dx3 dx3Var, int i) {
        this.c = uc3Var;
        this.d = ktbVar;
        this.e = dx3Var;
        this.j = new i17[i];
        this.k = new i17[i];
    }

    public static boolean m(i17[] i17VarArr, long[] jArr, i17 i17Var, long j) {
        for (int i = 0; i < i17VarArr.length; i++) {
            i17 i17Var2 = i17VarArr[i];
            if (i17Var2 != null) {
                i17 i17Var3 = i17Var;
                do {
                    i17Var3 = i17Var3.m;
                    if (i17Var3 == null) {
                        if (i17Var2 == i17Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (i17Var3 != i17Var2);
                return true;
            }
        }
        return false;
    }

    public static f77 t(y4c y4cVar, Object obj, long j, long j2, x4c x4cVar, v4c v4cVar) {
        y4cVar.g(obj, v4cVar);
        y4cVar.n(v4cVar.c, x4cVar);
        y4cVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                v4cVar.f(0);
            }
            v4cVar.g(0);
        }
        y4cVar.g(obj, v4cVar);
        int c = v4cVar.c(j);
        return c == -1 ? new f77(obj, j2, v4cVar.b(j)) : new f77(obj, c, v4cVar.e(c), j2, -1);
    }

    public final i17 a() {
        i17 i17Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            i17[] i17VarArr = this.j;
            if (i2 >= i17VarArr.length) {
                break;
            }
            if (this.i.equals(i17VarArr[i2])) {
                i17VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            i17[] i17VarArr2 = this.k;
            int length = i17VarArr2.length;
            i17Var = this.i;
            if (i >= length) {
                break;
            }
            if (i17Var.equals(i17VarArr2[i])) {
                i17VarArr2[i] = this.i.m;
            }
            i++;
        }
        i17Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            i17 i17Var2 = this.i;
            this.o = i17Var2.b;
            this.p = i17Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        i17 i17Var = this.i;
        i17Var.getClass();
        this.o = i17Var.b;
        this.p = i17Var.g.a.d;
        while (i17Var != null) {
            i17Var.i();
            i17Var = i17Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final i17 c() {
        i17 i17Var = this.i;
        while (i17Var != null) {
            for (i17 i17Var2 : this.k) {
                if (i17Var == i17Var2) {
                    return i17Var;
                }
            }
            i17Var = i17Var.m;
        }
        return i17Var;
    }

    public final i17 d() {
        i17 i17Var = this.i;
        while (i17Var != null) {
            for (i17 i17Var2 : this.j) {
                if (i17Var == i17Var2) {
                    return i17Var;
                }
            }
            i17Var = i17Var.m;
        }
        return i17Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j17 e(y4c y4cVar, i17 i17Var, long j) {
        y4c y4cVar2;
        ha haVar;
        j17 j17Var;
        f77 f77Var;
        y4c y4cVar3;
        Object obj;
        v4c v4cVar;
        long j2;
        long j3;
        x4c x4cVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        j17 j17Var2 = i17Var.g;
        long j7 = (i17Var.p + j17Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!j17Var2.g) {
            f77 f77Var2 = j17Var2.a;
            Object obj2 = f77Var2.a;
            int i = f77Var2.e;
            v4c v4cVar2 = this.a;
            y4cVar.g(obj2, v4cVar2);
            if (!f77Var2.c()) {
                if (i != -1) {
                    v4cVar2.f(i);
                }
                int e = v4cVar2.e(i);
                v4cVar2.g(i);
                ha haVar2 = ha.c;
                if (e != haVar2.a(i).a) {
                    return i(y4cVar, f77Var2.a, f77Var2.e, e, j17Var2.e, f77Var2.d);
                }
                y4cVar.g(obj2, v4cVar2);
                v4cVar2.d(i);
                haVar2.a(i).getClass();
                return j(y4cVar, f77Var2.a, 0L, -9223372036854775807L, j17Var2.e, f77Var2.d);
            }
            int i2 = f77Var2.b;
            ha haVar3 = ha.c;
            int i3 = haVar3.a(i2).a;
            if (i3 != -1) {
                int a = haVar3.a(i2).a(f77Var2.c);
                if (a < i3) {
                    return i(y4cVar, f77Var2.a, i2, a, j17Var2.d, f77Var2.d);
                }
                long j10 = j17Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = v4cVar2.c;
                    long j11 = v4cVar2.d;
                    x4c x4cVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        y4cVar.n(i4, x4cVar2);
                        if (x4cVar2.h && !x4cVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    y4cVar2 = y4cVar;
                    haVar = haVar3;
                    long j12 = j9;
                    Pair j13 = y4cVar2.j(x4cVar2, v4cVar2, v4cVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    y4cVar2 = y4cVar;
                    haVar = haVar3;
                }
                int i5 = f77Var2.b;
                y4cVar2.g(obj2, v4cVar2);
                v4cVar2.d(i5);
                haVar.a(i5).getClass();
                return j(y4cVar2, f77Var2.a, Math.max(0L, j10), j9, j17Var2.d, f77Var2.d);
            }
            return null;
        }
        j17 j17Var3 = i17Var.g;
        f77 f77Var3 = j17Var3.a;
        long j14 = j17Var3.d;
        int b = y4cVar.b(f77Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        v4c v4cVar3 = this.a;
        x4c x4cVar3 = this.b;
        int d = y4cVar.d(b, v4cVar3, x4cVar3, i6, z);
        if (d != -1) {
            int i7 = y4cVar.f(d, v4cVar3, true).c;
            Object obj3 = v4cVar3.b;
            obj3.getClass();
            long j15 = f77Var3.d;
            j17Var = null;
            if (y4cVar.m(i7, x4cVar3, 0L).m == d) {
                int i8 = v4cVar3.c;
                if (v4cVar3.d == -9223372036854775807L) {
                    y4cVar.n(i8, x4cVar3);
                    if (x4cVar3.h && !x4cVar3.j) {
                        j5 = Math.max(0L, j7);
                        f77Var = f77Var3;
                        long j16 = j5;
                        j6 = y4cVar.j(x4cVar3, v4cVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            i17 i17Var2 = i17Var.m;
                            if (i17Var2 == null || !i17Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = i17Var2.g.a.d;
                            }
                            y4cVar3 = y4cVar;
                            j3 = j16;
                            x4cVar = x4cVar3;
                            v4cVar = v4cVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                f77Var = f77Var3;
                long j162 = j5;
                j6 = y4cVar.j(x4cVar3, v4cVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                f77Var = f77Var3;
                y4cVar3 = y4cVar;
                obj = obj3;
                v4cVar = v4cVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                x4cVar = x4cVar3;
                j4 = 0;
            }
            f77 t = t(y4cVar3, obj, j4, j2, x4cVar, v4cVar);
            long j17 = j4;
            v4c v4cVar4 = v4cVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                y4cVar3.g(f77Var.a, v4cVar4).getClass();
                if (ha.c.a > 0) {
                    v4cVar4.g(0);
                }
            }
            return h(y4cVar3, t, j8, j17, j3);
        }
        j17Var = null;
        return j17Var;
    }

    public final i17 f() {
        i17[] i17VarArr = this.j;
        if (i17VarArr.length == 0) {
            return null;
        }
        i17 i17Var = i17VarArr[0];
        for (i17 i17Var2 = this.i; i17Var2 != null; i17Var2 = i17Var2.m) {
            int length = i17VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (i17Var2 == i17VarArr[i]) {
                    i17Var = i17Var2;
                    break;
                }
                i++;
            }
        }
        return i17Var;
    }

    public final long g(y4c y4cVar, f77 f77Var) {
        Object obj = f77Var.a;
        v4c v4cVar = this.a;
        y4cVar.g(obj, v4cVar);
        if (f77Var.c()) {
            return v4cVar.a(f77Var.b, f77Var.c);
        }
        int i = f77Var.e;
        if (i == -1) {
            return v4cVar.d;
        }
        v4cVar.d(i);
        return 0L;
    }

    public final j17 h(y4c y4cVar, f77 f77Var, long j, long j2, long j3) {
        y4cVar.g(f77Var.a, this.a);
        boolean c = f77Var.c();
        Object obj = f77Var.a;
        return c ? i(y4cVar, obj, f77Var.b, f77Var.c, j, f77Var.d) : j(y4cVar, obj, j2, j3, j, f77Var.d);
    }

    public final j17 i(y4c y4cVar, Object obj, int i, int i2, long j, long j2) {
        f77 f77Var = new f77(obj, i, i2, j2, -1);
        v4c v4cVar = this.a;
        long a = y4cVar.g(obj, v4cVar).a(i, i2);
        if (i2 == v4cVar.e(i)) {
            ha haVar = ha.c;
        }
        v4cVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new j17(f77Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final j17 j(y4c y4cVar, Object obj, long j, long j2, long j3, long j4) {
        v4c v4cVar = this.a;
        y4cVar.g(obj, v4cVar);
        int b = v4cVar.b(j);
        if (b != -1) {
            v4cVar.g(b);
            v4cVar.g(b);
        }
        f77 f77Var = new f77(obj, j4, b);
        boolean z = !f77Var.c() && b == -1;
        boolean o = o(y4cVar, f77Var);
        boolean n = n(y4cVar, f77Var, z);
        long g = g(y4cVar, f77Var);
        return new j17(f77Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final i17 k(int i) {
        return this.k[i];
    }

    public final j17 l(y4c y4cVar, j17 j17Var) {
        f77 f77Var = j17Var.a;
        int i = f77Var.e;
        boolean z = !f77Var.c() && i == -1;
        boolean o = o(y4cVar, f77Var);
        boolean n = n(y4cVar, f77Var, z);
        long g = g(y4cVar, f77Var);
        Object obj = f77Var.a;
        v4c v4cVar = this.a;
        y4cVar.g(obj, v4cVar);
        if (f77Var.c()) {
            v4cVar.g(f77Var.b);
        } else if (i != -1) {
            v4cVar.g(i);
        }
        return new j17(f77Var, j17Var.b, j17Var.c, j17Var.d, g, false, z, o, n);
    }

    public final boolean n(y4c y4cVar, f77 f77Var, boolean z) {
        int b = y4cVar.b(f77Var.a);
        v4c v4cVar = this.a;
        int i = y4cVar.f(b, v4cVar, false).c;
        x4c x4cVar = this.b;
        return !y4cVar.m(i, x4cVar, 0L).h && y4cVar.d(b, v4cVar, x4cVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(y4c y4cVar, f77 f77Var) {
        boolean z = !f77Var.c() && f77Var.e == -1;
        Object obj = f77Var.a;
        if (z) {
            if (y4cVar.m(y4cVar.g(obj, this.a).c, this.b, 0L).n == y4cVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        i17 i17Var = this.m;
        if (i17Var == null || i17Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                i17 i17Var2 = (i17) this.q.get(i);
                if (!i17Var2.h()) {
                    this.m = i17Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        i17 i17Var;
        iv5 p = lv5.p();
        for (i17 i17Var2 = this.i; i17Var2 != null; i17Var2 = i17Var2.m) {
            p.c(i17Var2.g.a);
        }
        i17[] i17VarArr = this.j;
        this.d.e(new vn6(this, p, (i17VarArr.length == 0 || (i17Var = i17VarArr[0]) == null) ? null : i17Var.g.a, (byte) 13));
    }

    public final void r(long j) {
        i17 i17Var = this.l;
        if (i17Var != null) {
            vaf.p(i17Var.m == null);
            if (i17Var.e) {
                i17Var.a.w(j - i17Var.p);
            }
        }
    }

    public final int s(i17 i17Var) {
        i17[] i17VarArr;
        i17[] i17VarArr2;
        i17Var.getClass();
        if (i17Var == this.l) {
            return 0;
        }
        this.l = i17Var;
        int i = 0;
        while (true) {
            i17Var = i17Var.m;
            if (i17Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                i17VarArr = this.j;
                int length = i17VarArr.length;
                i17VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (i17Var == i17VarArr[i2]) {
                    i17 i17Var2 = this.i;
                    i17VarArr[i2] = i17Var2;
                    i17VarArr2[i2] = i17Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < i17VarArr2.length; i3++) {
                if (i17Var == i17VarArr2[i3]) {
                    i17VarArr2[i3] = i17VarArr[i3];
                    i |= 2;
                }
            }
            i17Var.i();
            this.n--;
        }
        i17 i17Var3 = this.l;
        i17Var3.getClass();
        if (i17Var3.m != null) {
            i17Var3.b();
            i17Var3.m = null;
            i17Var3.c();
        }
        q();
        return i;
    }

    public final f77 u(aq8 aq8Var, y4c y4cVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        v4c v4cVar = this.a;
        int i = y4cVar.g(obj, v4cVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = y4cVar.b(obj2)) == -1 || y4cVar.f(b, v4cVar, false).c != i) {
            i17 i17Var = this.i;
            while (true) {
                if (i17Var == null) {
                    i17 i17Var2 = this.i;
                    while (true) {
                        if (i17Var2 != null) {
                            int b2 = y4cVar.b(i17Var2.b);
                            if (b2 != -1 && y4cVar.f(b2, v4cVar, false).c == i) {
                                v = i17Var2.g.a.d;
                                break;
                            }
                            i17Var2 = i17Var2.m;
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
                    if (i17Var.b.equals(obj)) {
                        v = i17Var.g.a.d;
                        break;
                    }
                    i17Var = i17Var.m;
                }
            }
        } else {
            v = this.p;
        }
        x4c x4cVar = this.b;
        if (!z && !z2) {
            f77 f77Var = aq8Var.b;
            long j2 = v;
            f77 t = t(y4cVar, obj, j, j2, x4cVar, v4cVar);
            if (f77Var.c() && f77Var.equals(t)) {
                return f77Var;
            }
            y4cVar.g(obj, v4cVar);
            return new f77(obj, j2, v4cVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        y4cVar.g(obj3, v4cVar);
        y4cVar.n(v4cVar.c, x4cVar);
        int b3 = y4cVar.b(obj);
        boolean z4 = false;
        while (b3 >= x4cVar.m) {
            y4cVar.f(b3, v4cVar, true);
            boolean z5 = ha.c.a <= 0 ? z3 : true;
            z4 |= z5;
            x4c x4cVar2 = x4cVar;
            if (v4cVar.c(v4cVar.d) != -1) {
                obj3 = v4cVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || v4cVar.d != 0)) {
                x4cVar = x4cVar2;
                break;
            }
            b3--;
            z3 = false;
            x4cVar = x4cVar2;
        }
        f77 t2 = t(y4cVar, obj3, j, j3, x4cVar, v4cVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            y4cVar.g(obj4, v4cVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new f77(obj4, t2.d, v4cVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            i17 i17Var = (i17) this.q.get(i);
            if (i17Var.b.equals(obj)) {
                return i17Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(y4c y4cVar) {
        y4c y4cVar2;
        i17 i17Var;
        i17 i17Var2 = this.i;
        if (i17Var2 == null) {
            return 0;
        }
        int b = y4cVar.b(i17Var2.b);
        while (true) {
            y4cVar2 = y4cVar;
            b = y4cVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                i17Var = i17Var2.m;
                if (i17Var == null || i17Var2.g.g) {
                    break;
                }
                i17Var2 = i17Var;
            }
            if (b == -1 || i17Var == null || y4cVar2.b(i17Var.b) != b) {
                break;
            }
            i17Var2 = i17Var;
            y4cVar = y4cVar2;
        }
        int s = s(i17Var2);
        i17Var2.g = l(y4cVar2, i17Var2.g);
        return s;
    }

    public final int x(y4c y4cVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        j17 b;
        i17 i17Var = null;
        for (i17 i17Var2 = this.i; i17Var2 != null; i17Var2 = i17Var2.m) {
            j17 j17Var = i17Var2.g;
            f77 f77Var = j17Var.a;
            if (i17Var != null) {
                j17 e = e(y4cVar, i17Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = j17Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = j17Var.b;
                    i = 0;
                    if (f77Var.equals(e.a)) {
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
                return s(i17Var);
            }
            b = l(y4cVar, j17Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = j17Var.d;
            long j8 = j17Var.e;
            j17 a = b.a(j7);
            i17Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + i17Var2.p;
                int i2 = (a.f || !m(this.j, jArr, i17Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, i17Var2, j10);
                int s = s(i17Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && f77Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            i17Var = i17Var2;
        }
        return 0;
    }
}
