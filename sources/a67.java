// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a67 {
    public final je3 c;
    public final fzb d;
    public final b04 e;
    public long f;
    public int g;
    public boolean h;
    public y57 i;
    public final y57[] j;
    public final y57[] k;
    public y57 l;
    public y57 m;
    public int n;
    public Object o;
    public long p;
    public final rac a = new rac();
    public final tac b = new tac();
    public ArrayList q = new ArrayList();

    public a67(je3 je3Var, fzb fzbVar, b04 b04Var, int i) {
        this.c = je3Var;
        this.d = fzbVar;
        this.e = b04Var;
        this.j = new y57[i];
        this.k = new y57[i];
    }

    public static boolean m(y57[] y57VarArr, long[] jArr, y57 y57Var, long j) {
        for (int i = 0; i < y57VarArr.length; i++) {
            y57 y57Var2 = y57VarArr[i];
            if (y57Var2 != null) {
                y57 y57Var3 = y57Var;
                do {
                    y57Var3 = y57Var3.m;
                    if (y57Var3 == null) {
                        if (y57Var2 == y57Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (y57Var3 != y57Var2);
                return true;
            }
        }
        return false;
    }

    public static sb7 t(uac uacVar, Object obj, long j, long j2, tac tacVar, rac racVar) {
        uacVar.g(obj, racVar);
        uacVar.n(racVar.c, tacVar);
        uacVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                racVar.f(0);
            }
            racVar.g(0);
        }
        uacVar.g(obj, racVar);
        int c = racVar.c(j);
        return c == -1 ? new sb7(obj, j2, racVar.b(j)) : new sb7(obj, c, racVar.e(c), j2, -1);
    }

    public final y57 a() {
        y57 y57Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            y57[] y57VarArr = this.j;
            if (i2 >= y57VarArr.length) {
                break;
            }
            if (this.i.equals(y57VarArr[i2])) {
                y57VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            y57[] y57VarArr2 = this.k;
            int length = y57VarArr2.length;
            y57Var = this.i;
            if (i >= length) {
                break;
            }
            if (y57Var.equals(y57VarArr2[i])) {
                y57VarArr2[i] = this.i.m;
            }
            i++;
        }
        y57Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            y57 y57Var2 = this.i;
            this.o = y57Var2.b;
            this.p = y57Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        y57 y57Var = this.i;
        y57Var.getClass();
        this.o = y57Var.b;
        this.p = y57Var.g.a.d;
        while (y57Var != null) {
            y57Var.i();
            y57Var = y57Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final y57 c() {
        y57 y57Var = this.i;
        while (y57Var != null) {
            for (y57 y57Var2 : this.k) {
                if (y57Var == y57Var2) {
                    return y57Var;
                }
            }
            y57Var = y57Var.m;
        }
        return y57Var;
    }

    public final y57 d() {
        y57 y57Var = this.i;
        while (y57Var != null) {
            for (y57 y57Var2 : this.j) {
                if (y57Var == y57Var2) {
                    return y57Var;
                }
            }
            y57Var = y57Var.m;
        }
        return y57Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z57 e(uac uacVar, y57 y57Var, long j) {
        uac uacVar2;
        ha haVar;
        z57 z57Var;
        sb7 sb7Var;
        uac uacVar3;
        Object obj;
        rac racVar;
        long j2;
        long j3;
        tac tacVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        z57 z57Var2 = y57Var.g;
        long j7 = (y57Var.p + z57Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!z57Var2.g) {
            sb7 sb7Var2 = z57Var2.a;
            Object obj2 = sb7Var2.a;
            int i = sb7Var2.e;
            rac racVar2 = this.a;
            uacVar.g(obj2, racVar2);
            if (!sb7Var2.c()) {
                if (i != -1) {
                    racVar2.f(i);
                }
                int e = racVar2.e(i);
                racVar2.g(i);
                ha haVar2 = ha.c;
                if (e != haVar2.a(i).a) {
                    return i(uacVar, sb7Var2.a, sb7Var2.e, e, z57Var2.e, sb7Var2.d);
                }
                uacVar.g(obj2, racVar2);
                racVar2.d(i);
                haVar2.a(i).getClass();
                return j(uacVar, sb7Var2.a, 0L, -9223372036854775807L, z57Var2.e, sb7Var2.d);
            }
            int i2 = sb7Var2.b;
            ha haVar3 = ha.c;
            int i3 = haVar3.a(i2).a;
            if (i3 != -1) {
                int a = haVar3.a(i2).a(sb7Var2.c);
                if (a < i3) {
                    return i(uacVar, sb7Var2.a, i2, a, z57Var2.d, sb7Var2.d);
                }
                long j10 = z57Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = racVar2.c;
                    long j11 = racVar2.d;
                    tac tacVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        uacVar.n(i4, tacVar2);
                        if (tacVar2.h && !tacVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    uacVar2 = uacVar;
                    haVar = haVar3;
                    long j12 = j9;
                    Pair j13 = uacVar2.j(tacVar2, racVar2, racVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    uacVar2 = uacVar;
                    haVar = haVar3;
                }
                int i5 = sb7Var2.b;
                uacVar2.g(obj2, racVar2);
                racVar2.d(i5);
                haVar.a(i5).getClass();
                return j(uacVar2, sb7Var2.a, Math.max(0L, j10), j9, z57Var2.d, sb7Var2.d);
            }
            return null;
        }
        z57 z57Var3 = y57Var.g;
        sb7 sb7Var3 = z57Var3.a;
        long j14 = z57Var3.d;
        int b = uacVar.b(sb7Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        rac racVar3 = this.a;
        tac tacVar3 = this.b;
        int d = uacVar.d(b, racVar3, tacVar3, i6, z);
        if (d != -1) {
            int i7 = uacVar.f(d, racVar3, true).c;
            Object obj3 = racVar3.b;
            obj3.getClass();
            long j15 = sb7Var3.d;
            z57Var = null;
            if (uacVar.m(i7, tacVar3, 0L).m == d) {
                int i8 = racVar3.c;
                if (racVar3.d == -9223372036854775807L) {
                    uacVar.n(i8, tacVar3);
                    if (tacVar3.h && !tacVar3.j) {
                        j5 = Math.max(0L, j7);
                        sb7Var = sb7Var3;
                        long j16 = j5;
                        j6 = uacVar.j(tacVar3, racVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            y57 y57Var2 = y57Var.m;
                            if (y57Var2 == null || !y57Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = y57Var2.g.a.d;
                            }
                            uacVar3 = uacVar;
                            j3 = j16;
                            tacVar = tacVar3;
                            racVar = racVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                sb7Var = sb7Var3;
                long j162 = j5;
                j6 = uacVar.j(tacVar3, racVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                sb7Var = sb7Var3;
                uacVar3 = uacVar;
                obj = obj3;
                racVar = racVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                tacVar = tacVar3;
                j4 = 0;
            }
            sb7 t = t(uacVar3, obj, j4, j2, tacVar, racVar);
            long j17 = j4;
            rac racVar4 = racVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                uacVar3.g(sb7Var.a, racVar4).getClass();
                if (ha.c.a > 0) {
                    racVar4.g(0);
                }
            }
            return h(uacVar3, t, j8, j17, j3);
        }
        z57Var = null;
        return z57Var;
    }

    public final y57 f() {
        y57[] y57VarArr = this.j;
        if (y57VarArr.length == 0) {
            return null;
        }
        y57 y57Var = y57VarArr[0];
        for (y57 y57Var2 = this.i; y57Var2 != null; y57Var2 = y57Var2.m) {
            int length = y57VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (y57Var2 == y57VarArr[i]) {
                    y57Var = y57Var2;
                    break;
                }
                i++;
            }
        }
        return y57Var;
    }

    public final long g(uac uacVar, sb7 sb7Var) {
        Object obj = sb7Var.a;
        rac racVar = this.a;
        uacVar.g(obj, racVar);
        if (sb7Var.c()) {
            return racVar.a(sb7Var.b, sb7Var.c);
        }
        int i = sb7Var.e;
        if (i == -1) {
            return racVar.d;
        }
        racVar.d(i);
        return 0L;
    }

    public final z57 h(uac uacVar, sb7 sb7Var, long j, long j2, long j3) {
        uacVar.g(sb7Var.a, this.a);
        boolean c = sb7Var.c();
        Object obj = sb7Var.a;
        return c ? i(uacVar, obj, sb7Var.b, sb7Var.c, j, sb7Var.d) : j(uacVar, obj, j2, j3, j, sb7Var.d);
    }

    public final z57 i(uac uacVar, Object obj, int i, int i2, long j, long j2) {
        sb7 sb7Var = new sb7(obj, i, i2, j2, -1);
        rac racVar = this.a;
        long a = uacVar.g(obj, racVar).a(i, i2);
        if (i2 == racVar.e(i)) {
            ha haVar = ha.c;
        }
        racVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new z57(sb7Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final z57 j(uac uacVar, Object obj, long j, long j2, long j3, long j4) {
        rac racVar = this.a;
        uacVar.g(obj, racVar);
        int b = racVar.b(j);
        if (b != -1) {
            racVar.g(b);
            racVar.g(b);
        }
        sb7 sb7Var = new sb7(obj, j4, b);
        boolean z = !sb7Var.c() && b == -1;
        boolean o = o(uacVar, sb7Var);
        boolean n = n(uacVar, sb7Var, z);
        long g = g(uacVar, sb7Var);
        return new z57(sb7Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final y57 k(int i) {
        return this.k[i];
    }

    public final z57 l(uac uacVar, z57 z57Var) {
        sb7 sb7Var = z57Var.a;
        int i = sb7Var.e;
        boolean z = !sb7Var.c() && i == -1;
        boolean o = o(uacVar, sb7Var);
        boolean n = n(uacVar, sb7Var, z);
        long g = g(uacVar, sb7Var);
        Object obj = sb7Var.a;
        rac racVar = this.a;
        uacVar.g(obj, racVar);
        if (sb7Var.c()) {
            racVar.g(sb7Var.b);
        } else if (i != -1) {
            racVar.g(i);
        }
        return new z57(sb7Var, z57Var.b, z57Var.c, z57Var.d, g, false, z, o, n);
    }

    public final boolean n(uac uacVar, sb7 sb7Var, boolean z) {
        int b = uacVar.b(sb7Var.a);
        rac racVar = this.a;
        int i = uacVar.f(b, racVar, false).c;
        tac tacVar = this.b;
        return !uacVar.m(i, tacVar, 0L).h && uacVar.d(b, racVar, tacVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(uac uacVar, sb7 sb7Var) {
        boolean z = !sb7Var.c() && sb7Var.e == -1;
        Object obj = sb7Var.a;
        if (z) {
            if (uacVar.m(uacVar.g(obj, this.a).c, this.b, 0L).n == uacVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        y57 y57Var = this.m;
        if (y57Var == null || y57Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                y57 y57Var2 = (y57) this.q.get(i);
                if (!y57Var2.h()) {
                    this.m = y57Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        y57 y57Var;
        sz5 p = uz5.p();
        for (y57 y57Var2 = this.i; y57Var2 != null; y57Var2 = y57Var2.m) {
            p.c(y57Var2.g.a);
        }
        y57[] y57VarArr = this.j;
        this.d.f(new qs6((Object) this, (Object) p, (Object) ((y57VarArr.length == 0 || (y57Var = y57VarArr[0]) == null) ? null : y57Var.g.a), (byte) 11));
    }

    public final void r(long j) {
        y57 y57Var = this.l;
        if (y57Var != null) {
            nif.q(y57Var.m == null);
            if (y57Var.e) {
                y57Var.a.w(j - y57Var.p);
            }
        }
    }

    public final int s(y57 y57Var) {
        y57[] y57VarArr;
        y57[] y57VarArr2;
        y57Var.getClass();
        if (y57Var == this.l) {
            return 0;
        }
        this.l = y57Var;
        int i = 0;
        while (true) {
            y57Var = y57Var.m;
            if (y57Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                y57VarArr = this.j;
                int length = y57VarArr.length;
                y57VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (y57Var == y57VarArr[i2]) {
                    y57 y57Var2 = this.i;
                    y57VarArr[i2] = y57Var2;
                    y57VarArr2[i2] = y57Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < y57VarArr2.length; i3++) {
                if (y57Var == y57VarArr2[i3]) {
                    y57VarArr2[i3] = y57VarArr[i3];
                    i |= 2;
                }
            }
            y57Var.i();
            this.n--;
        }
        y57 y57Var3 = this.l;
        y57Var3.getClass();
        if (y57Var3.m != null) {
            y57Var3.b();
            y57Var3.m = null;
            y57Var3.c();
        }
        q();
        return i;
    }

    public final sb7 u(av8 av8Var, uac uacVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        rac racVar = this.a;
        int i = uacVar.g(obj, racVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = uacVar.b(obj2)) == -1 || uacVar.f(b, racVar, false).c != i) {
            y57 y57Var = this.i;
            while (true) {
                if (y57Var == null) {
                    y57 y57Var2 = this.i;
                    while (true) {
                        if (y57Var2 != null) {
                            int b2 = uacVar.b(y57Var2.b);
                            if (b2 != -1 && uacVar.f(b2, racVar, false).c == i) {
                                v = y57Var2.g.a.d;
                                break;
                            }
                            y57Var2 = y57Var2.m;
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
                    if (y57Var.b.equals(obj)) {
                        v = y57Var.g.a.d;
                        break;
                    }
                    y57Var = y57Var.m;
                }
            }
        } else {
            v = this.p;
        }
        tac tacVar = this.b;
        if (!z && !z2) {
            sb7 sb7Var = av8Var.b;
            long j2 = v;
            sb7 t = t(uacVar, obj, j, j2, tacVar, racVar);
            if (sb7Var.c() && sb7Var.equals(t)) {
                return sb7Var;
            }
            uacVar.g(obj, racVar);
            return new sb7(obj, j2, racVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        uacVar.g(obj3, racVar);
        uacVar.n(racVar.c, tacVar);
        int b3 = uacVar.b(obj);
        boolean z4 = false;
        while (b3 >= tacVar.m) {
            uacVar.f(b3, racVar, true);
            boolean z5 = ha.c.a <= 0 ? z3 : true;
            z4 |= z5;
            tac tacVar2 = tacVar;
            if (racVar.c(racVar.d) != -1) {
                obj3 = racVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || racVar.d != 0)) {
                tacVar = tacVar2;
                break;
            }
            b3--;
            z3 = false;
            tacVar = tacVar2;
        }
        sb7 t2 = t(uacVar, obj3, j, j3, tacVar, racVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            uacVar.g(obj4, racVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new sb7(obj4, t2.d, racVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            y57 y57Var = (y57) this.q.get(i);
            if (y57Var.b.equals(obj)) {
                return y57Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(uac uacVar) {
        uac uacVar2;
        y57 y57Var;
        y57 y57Var2 = this.i;
        if (y57Var2 == null) {
            return 0;
        }
        int b = uacVar.b(y57Var2.b);
        while (true) {
            uacVar2 = uacVar;
            b = uacVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                y57Var = y57Var2.m;
                if (y57Var == null || y57Var2.g.g) {
                    break;
                }
                y57Var2 = y57Var;
            }
            if (b == -1 || y57Var == null || uacVar2.b(y57Var.b) != b) {
                break;
            }
            y57Var2 = y57Var;
            uacVar = uacVar2;
        }
        int s = s(y57Var2);
        y57Var2.g = l(uacVar2, y57Var2.g);
        return s;
    }

    public final int x(uac uacVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        z57 b;
        y57 y57Var = null;
        for (y57 y57Var2 = this.i; y57Var2 != null; y57Var2 = y57Var2.m) {
            z57 z57Var = y57Var2.g;
            sb7 sb7Var = z57Var.a;
            if (y57Var != null) {
                z57 e = e(uacVar, y57Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = z57Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = z57Var.b;
                    i = 0;
                    if (sb7Var.equals(e.a)) {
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
                return s(y57Var);
            }
            b = l(uacVar, z57Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = z57Var.d;
            long j8 = z57Var.e;
            z57 a = b.a(j7);
            y57Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + y57Var2.p;
                int i2 = (a.f || !m(this.j, jArr, y57Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, y57Var2, j10);
                int s = s(y57Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && sb7Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            y57Var = y57Var2;
        }
        return 0;
    }
}
