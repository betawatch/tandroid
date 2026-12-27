// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r67 {
    public final ef3 c;
    public final tzb d;
    public final tx3 e;
    public long f;
    public int g;
    public boolean h;
    public p67 i;
    public final p67[] j;
    public final p67[] k;
    public p67 l;
    public p67 m;
    public int n;
    public Object o;
    public long p;
    public final kud a = new kud();
    public final mud b = new mud();
    public ArrayList q = new ArrayList();

    public r67(ef3 ef3Var, tzb tzbVar, tx3 tx3Var, int i) {
        this.c = ef3Var;
        this.d = tzbVar;
        this.e = tx3Var;
        this.j = new p67[i];
        this.k = new p67[i];
    }

    public static boolean m(p67[] p67VarArr, long[] jArr, p67 p67Var, long j) {
        for (int i = 0; i < p67VarArr.length; i++) {
            p67 p67Var2 = p67VarArr[i];
            if (p67Var2 != null) {
                p67 p67Var3 = p67Var;
                do {
                    p67Var3 = p67Var3.m;
                    if (p67Var3 == null) {
                        if (p67Var2 == p67Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (p67Var3 != p67Var2);
                return true;
            }
        }
        return false;
    }

    public static jc7 t(nud nudVar, Object obj, long j, long j2, mud mudVar, kud kudVar) {
        nudVar.g(obj, kudVar);
        nudVar.n(kudVar.c, mudVar);
        nudVar.b(obj);
        int i = ha.c.a;
        if (i != 0) {
            if (i == 1) {
                kudVar.f(0);
            }
            kudVar.g(0);
        }
        nudVar.g(obj, kudVar);
        int c = kudVar.c(j);
        return c == -1 ? new jc7(obj, j2, kudVar.b(j)) : new jc7(obj, c, kudVar.e(c), j2, -1);
    }

    public final p67 a() {
        p67 p67Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            p67[] p67VarArr = this.j;
            if (i2 >= p67VarArr.length) {
                break;
            }
            if (this.i.equals(p67VarArr[i2])) {
                p67VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            p67[] p67VarArr2 = this.k;
            int length = p67VarArr2.length;
            p67Var = this.i;
            if (i >= length) {
                break;
            }
            if (p67Var.equals(p67VarArr2[i])) {
                p67VarArr2[i] = this.i.m;
            }
            i++;
        }
        p67Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            p67 p67Var2 = this.i;
            this.o = p67Var2.b;
            this.p = p67Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        p67 p67Var = this.i;
        p67Var.getClass();
        this.o = p67Var.b;
        this.p = p67Var.g.a.d;
        while (p67Var != null) {
            p67Var.i();
            p67Var = p67Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final p67 c() {
        p67 p67Var = this.i;
        while (p67Var != null) {
            for (p67 p67Var2 : this.k) {
                if (p67Var == p67Var2) {
                    return p67Var;
                }
            }
            p67Var = p67Var.m;
        }
        return p67Var;
    }

    public final p67 d() {
        p67 p67Var = this.i;
        while (p67Var != null) {
            for (p67 p67Var2 : this.j) {
                if (p67Var == p67Var2) {
                    return p67Var;
                }
            }
            p67Var = p67Var.m;
        }
        return p67Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q67 e(nud nudVar, p67 p67Var, long j) {
        nud nudVar2;
        ha haVar;
        q67 q67Var;
        jc7 jc7Var;
        nud nudVar3;
        Object obj;
        kud kudVar;
        long j2;
        long j3;
        mud mudVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        q67 q67Var2 = p67Var.g;
        long j7 = (p67Var.p + q67Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!q67Var2.g) {
            jc7 jc7Var2 = q67Var2.a;
            Object obj2 = jc7Var2.a;
            int i = jc7Var2.e;
            kud kudVar2 = this.a;
            nudVar.g(obj2, kudVar2);
            if (!jc7Var2.c()) {
                if (i != -1) {
                    kudVar2.f(i);
                }
                int e = kudVar2.e(i);
                kudVar2.g(i);
                ha haVar2 = ha.c;
                if (e != haVar2.a(i).a) {
                    return i(nudVar, jc7Var2.a, jc7Var2.e, e, q67Var2.e, jc7Var2.d);
                }
                nudVar.g(obj2, kudVar2);
                kudVar2.d(i);
                haVar2.a(i).getClass();
                return j(nudVar, jc7Var2.a, 0L, -9223372036854775807L, q67Var2.e, jc7Var2.d);
            }
            int i2 = jc7Var2.b;
            ha haVar3 = ha.c;
            int i3 = haVar3.a(i2).a;
            if (i3 != -1) {
                int a = haVar3.a(i2).a(jc7Var2.c);
                if (a < i3) {
                    return i(nudVar, jc7Var2.a, i2, a, q67Var2.d, jc7Var2.d);
                }
                long j10 = q67Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = kudVar2.c;
                    long j11 = kudVar2.d;
                    mud mudVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        nudVar.n(i4, mudVar2);
                        if (mudVar2.h && !mudVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    nudVar2 = nudVar;
                    haVar = haVar3;
                    long j12 = j9;
                    Pair j13 = nudVar2.j(mudVar2, kudVar2, kudVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    nudVar2 = nudVar;
                    haVar = haVar3;
                }
                int i5 = jc7Var2.b;
                nudVar2.g(obj2, kudVar2);
                kudVar2.d(i5);
                haVar.a(i5).getClass();
                return j(nudVar2, jc7Var2.a, Math.max(0L, j10), j9, q67Var2.d, jc7Var2.d);
            }
            return null;
        }
        q67 q67Var3 = p67Var.g;
        jc7 jc7Var3 = q67Var3.a;
        long j14 = q67Var3.d;
        int b = nudVar.b(jc7Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        kud kudVar3 = this.a;
        mud mudVar3 = this.b;
        int d = nudVar.d(b, kudVar3, mudVar3, i6, z);
        if (d != -1) {
            int i7 = nudVar.f(d, kudVar3, true).c;
            Object obj3 = kudVar3.b;
            obj3.getClass();
            long j15 = jc7Var3.d;
            q67Var = null;
            if (nudVar.m(i7, mudVar3, 0L).m == d) {
                int i8 = kudVar3.c;
                if (kudVar3.d == -9223372036854775807L) {
                    nudVar.n(i8, mudVar3);
                    if (mudVar3.h && !mudVar3.j) {
                        j5 = Math.max(0L, j7);
                        jc7Var = jc7Var3;
                        long j16 = j5;
                        j6 = nudVar.j(mudVar3, kudVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            p67 p67Var2 = p67Var.m;
                            if (p67Var2 == null || !p67Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = p67Var2.g.a.d;
                            }
                            nudVar3 = nudVar;
                            j3 = j16;
                            mudVar = mudVar3;
                            kudVar = kudVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                jc7Var = jc7Var3;
                long j162 = j5;
                j6 = nudVar.j(mudVar3, kudVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                jc7Var = jc7Var3;
                nudVar3 = nudVar;
                obj = obj3;
                kudVar = kudVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                mudVar = mudVar3;
                j4 = 0;
            }
            jc7 t = t(nudVar3, obj, j4, j2, mudVar, kudVar);
            long j17 = j4;
            kud kudVar4 = kudVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                nudVar3.g(jc7Var.a, kudVar4).getClass();
                if (ha.c.a > 0) {
                    kudVar4.g(0);
                }
            }
            return h(nudVar3, t, j8, j17, j3);
        }
        q67Var = null;
        return q67Var;
    }

    public final p67 f() {
        p67[] p67VarArr = this.j;
        if (p67VarArr.length == 0) {
            return null;
        }
        p67 p67Var = p67VarArr[0];
        for (p67 p67Var2 = this.i; p67Var2 != null; p67Var2 = p67Var2.m) {
            int length = p67VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (p67Var2 == p67VarArr[i]) {
                    p67Var = p67Var2;
                    break;
                }
                i++;
            }
        }
        return p67Var;
    }

    public final long g(nud nudVar, jc7 jc7Var) {
        Object obj = jc7Var.a;
        kud kudVar = this.a;
        nudVar.g(obj, kudVar);
        if (jc7Var.c()) {
            return kudVar.a(jc7Var.b, jc7Var.c);
        }
        int i = jc7Var.e;
        if (i == -1) {
            return kudVar.d;
        }
        kudVar.d(i);
        return 0L;
    }

    public final q67 h(nud nudVar, jc7 jc7Var, long j, long j2, long j3) {
        nudVar.g(jc7Var.a, this.a);
        boolean c = jc7Var.c();
        Object obj = jc7Var.a;
        return c ? i(nudVar, obj, jc7Var.b, jc7Var.c, j, jc7Var.d) : j(nudVar, obj, j2, j3, j, jc7Var.d);
    }

    public final q67 i(nud nudVar, Object obj, int i, int i2, long j, long j2) {
        jc7 jc7Var = new jc7(obj, i, i2, j2, -1);
        kud kudVar = this.a;
        long a = nudVar.g(obj, kudVar).a(i, i2);
        if (i2 == kudVar.e(i)) {
            ha haVar = ha.c;
        }
        kudVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new q67(jc7Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final q67 j(nud nudVar, Object obj, long j, long j2, long j3, long j4) {
        kud kudVar = this.a;
        nudVar.g(obj, kudVar);
        int b = kudVar.b(j);
        if (b != -1) {
            kudVar.g(b);
            kudVar.g(b);
        }
        jc7 jc7Var = new jc7(obj, j4, b);
        boolean z = !jc7Var.c() && b == -1;
        boolean o = o(nudVar, jc7Var);
        boolean n = n(nudVar, jc7Var, z);
        long g = g(nudVar, jc7Var);
        return new q67(jc7Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final p67 k(int i) {
        return this.k[i];
    }

    public final q67 l(nud nudVar, q67 q67Var) {
        jc7 jc7Var = q67Var.a;
        int i = jc7Var.e;
        boolean z = !jc7Var.c() && i == -1;
        boolean o = o(nudVar, jc7Var);
        boolean n = n(nudVar, jc7Var, z);
        long g = g(nudVar, jc7Var);
        Object obj = jc7Var.a;
        kud kudVar = this.a;
        nudVar.g(obj, kudVar);
        if (jc7Var.c()) {
            kudVar.g(jc7Var.b);
        } else if (i != -1) {
            kudVar.g(i);
        }
        return new q67(jc7Var, q67Var.b, q67Var.c, q67Var.d, g, false, z, o, n);
    }

    public final boolean n(nud nudVar, jc7 jc7Var, boolean z) {
        int b = nudVar.b(jc7Var.a);
        kud kudVar = this.a;
        int i = nudVar.f(b, kudVar, false).c;
        mud mudVar = this.b;
        return !nudVar.m(i, mudVar, 0L).h && nudVar.d(b, kudVar, mudVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(nud nudVar, jc7 jc7Var) {
        boolean z = !jc7Var.c() && jc7Var.e == -1;
        Object obj = jc7Var.a;
        if (z) {
            if (nudVar.m(nudVar.g(obj, this.a).c, this.b, 0L).n == nudVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        p67 p67Var = this.m;
        if (p67Var == null || p67Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                p67 p67Var2 = (p67) this.q.get(i);
                if (!p67Var2.h()) {
                    this.m = p67Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        p67 p67Var;
        p06 p = r06.p();
        for (p67 p67Var2 = this.i; p67Var2 != null; p67Var2 = p67Var2.m) {
            p.c(p67Var2.g.a);
        }
        p67[] p67VarArr = this.j;
        this.d.f(new pt6((Object) this, (Object) p, (Object) ((p67VarArr.length == 0 || (p67Var = p67VarArr[0]) == null) ? null : p67Var.g.a), (byte) 14));
    }

    public final void r(long j) {
        p67 p67Var = this.l;
        if (p67Var != null) {
            v2h.q(p67Var.m == null);
            if (p67Var.e) {
                p67Var.a.v(j - p67Var.p);
            }
        }
    }

    public final int s(p67 p67Var) {
        p67[] p67VarArr;
        p67[] p67VarArr2;
        p67Var.getClass();
        if (p67Var == this.l) {
            return 0;
        }
        this.l = p67Var;
        int i = 0;
        while (true) {
            p67Var = p67Var.m;
            if (p67Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                p67VarArr = this.j;
                int length = p67VarArr.length;
                p67VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (p67Var == p67VarArr[i2]) {
                    p67 p67Var2 = this.i;
                    p67VarArr[i2] = p67Var2;
                    p67VarArr2[i2] = p67Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < p67VarArr2.length; i3++) {
                if (p67Var == p67VarArr2[i3]) {
                    p67VarArr2[i3] = p67VarArr[i3];
                    i |= 2;
                }
            }
            p67Var.i();
            this.n--;
        }
        p67 p67Var3 = this.l;
        p67Var3.getClass();
        if (p67Var3.m != null) {
            p67Var3.b();
            p67Var3.m = null;
            p67Var3.c();
        }
        q();
        return i;
    }

    public final jc7 u(iv8 iv8Var, nud nudVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        kud kudVar = this.a;
        int i = nudVar.g(obj, kudVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = nudVar.b(obj2)) == -1 || nudVar.f(b, kudVar, false).c != i) {
            p67 p67Var = this.i;
            while (true) {
                if (p67Var == null) {
                    p67 p67Var2 = this.i;
                    while (true) {
                        if (p67Var2 != null) {
                            int b2 = nudVar.b(p67Var2.b);
                            if (b2 != -1 && nudVar.f(b2, kudVar, false).c == i) {
                                v = p67Var2.g.a.d;
                                break;
                            }
                            p67Var2 = p67Var2.m;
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
                    if (p67Var.b.equals(obj)) {
                        v = p67Var.g.a.d;
                        break;
                    }
                    p67Var = p67Var.m;
                }
            }
        } else {
            v = this.p;
        }
        mud mudVar = this.b;
        if (!z && !z2) {
            jc7 jc7Var = iv8Var.b;
            long j2 = v;
            jc7 t = t(nudVar, obj, j, j2, mudVar, kudVar);
            if (jc7Var.c() && jc7Var.equals(t)) {
                return jc7Var;
            }
            nudVar.g(obj, kudVar);
            return new jc7(obj, j2, kudVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        nudVar.g(obj3, kudVar);
        nudVar.n(kudVar.c, mudVar);
        int b3 = nudVar.b(obj);
        boolean z4 = false;
        while (b3 >= mudVar.m) {
            nudVar.f(b3, kudVar, true);
            boolean z5 = ha.c.a <= 0 ? z3 : true;
            z4 |= z5;
            mud mudVar2 = mudVar;
            if (kudVar.c(kudVar.d) != -1) {
                obj3 = kudVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || kudVar.d != 0)) {
                mudVar = mudVar2;
                break;
            }
            b3--;
            z3 = false;
            mudVar = mudVar2;
        }
        jc7 t2 = t(nudVar, obj3, j, j3, mudVar, kudVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            nudVar.g(obj4, kudVar);
            ha.c.a(i2).getClass();
            if (0 != j) {
                return new jc7(obj4, t2.d, kudVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            p67 p67Var = (p67) this.q.get(i);
            if (p67Var.b.equals(obj)) {
                return p67Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(nud nudVar) {
        nud nudVar2;
        p67 p67Var;
        p67 p67Var2 = this.i;
        if (p67Var2 == null) {
            return 0;
        }
        int b = nudVar.b(p67Var2.b);
        while (true) {
            nudVar2 = nudVar;
            b = nudVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                p67Var = p67Var2.m;
                if (p67Var == null || p67Var2.g.g) {
                    break;
                }
                p67Var2 = p67Var;
            }
            if (b == -1 || p67Var == null || nudVar2.b(p67Var.b) != b) {
                break;
            }
            p67Var2 = p67Var;
            nudVar = nudVar2;
        }
        int s = s(p67Var2);
        p67Var2.g = l(nudVar2, p67Var2.g);
        return s;
    }

    public final int x(nud nudVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        q67 b;
        p67 p67Var = null;
        for (p67 p67Var2 = this.i; p67Var2 != null; p67Var2 = p67Var2.m) {
            q67 q67Var = p67Var2.g;
            jc7 jc7Var = q67Var.a;
            if (p67Var != null) {
                q67 e = e(nudVar, p67Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = q67Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = q67Var.b;
                    i = 0;
                    if (jc7Var.equals(e.a)) {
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
                return s(p67Var);
            }
            b = l(nudVar, q67Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = q67Var.d;
            long j8 = q67Var.e;
            q67 a = b.a(j7);
            p67Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + p67Var2.p;
                int i2 = (a.f || !m(this.j, jArr, p67Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, p67Var2, j10);
                int s = s(p67Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && jc7Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            p67Var = p67Var2;
        }
        return 0;
    }
}
