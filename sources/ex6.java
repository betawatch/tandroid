// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ex6 {
    public final kb3 c;
    public final amb d;
    public final ov3 e;
    public long f;
    public int g;
    public boolean h;
    public cx6 i;
    public final cx6[] j;
    public final cx6[] k;
    public cx6 l;
    public cx6 m;
    public int n;
    public Object o;
    public long p;
    public final bxb a = new bxb();
    public final dxb b = new dxb();
    public ArrayList q = new ArrayList();

    public ex6(kb3 kb3Var, amb ambVar, ov3 ov3Var, int i) {
        this.c = kb3Var;
        this.d = ambVar;
        this.e = ov3Var;
        this.j = new cx6[i];
        this.k = new cx6[i];
    }

    public static boolean m(cx6[] cx6VarArr, long[] jArr, cx6 cx6Var, long j) {
        for (int i = 0; i < cx6VarArr.length; i++) {
            cx6 cx6Var2 = cx6VarArr[i];
            if (cx6Var2 != null) {
                cx6 cx6Var3 = cx6Var;
                do {
                    cx6Var3 = cx6Var3.m;
                    if (cx6Var3 == null) {
                        if (cx6Var2 == cx6Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (cx6Var3 != cx6Var2);
                return true;
            }
        }
        return false;
    }

    public static y27 t(exb exbVar, Object obj, long j, long j2, dxb dxbVar, bxb bxbVar) {
        exbVar.g(obj, bxbVar);
        exbVar.n(bxbVar.c, dxbVar);
        exbVar.b(obj);
        int i = da.c.a;
        if (i != 0) {
            if (i == 1) {
                bxbVar.f(0);
            }
            bxbVar.g(0);
        }
        exbVar.g(obj, bxbVar);
        int c = bxbVar.c(j);
        return c == -1 ? new y27(obj, j2, bxbVar.b(j)) : new y27(obj, c, bxbVar.e(c), j2, -1);
    }

    public final cx6 a() {
        cx6 cx6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            cx6[] cx6VarArr = this.j;
            if (i2 >= cx6VarArr.length) {
                break;
            }
            if (this.i.equals(cx6VarArr[i2])) {
                cx6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            cx6[] cx6VarArr2 = this.k;
            int length = cx6VarArr2.length;
            cx6Var = this.i;
            if (i >= length) {
                break;
            }
            if (cx6Var.equals(cx6VarArr2[i])) {
                cx6VarArr2[i] = this.i.m;
            }
            i++;
        }
        cx6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            cx6 cx6Var2 = this.i;
            this.o = cx6Var2.b;
            this.p = cx6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        cx6 cx6Var = this.i;
        cx6Var.getClass();
        this.o = cx6Var.b;
        this.p = cx6Var.g.a.d;
        while (cx6Var != null) {
            cx6Var.i();
            cx6Var = cx6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final cx6 c() {
        cx6 cx6Var = this.i;
        while (cx6Var != null) {
            for (cx6 cx6Var2 : this.k) {
                if (cx6Var == cx6Var2) {
                    return cx6Var;
                }
            }
            cx6Var = cx6Var.m;
        }
        return cx6Var;
    }

    public final cx6 d() {
        cx6 cx6Var = this.i;
        while (cx6Var != null) {
            for (cx6 cx6Var2 : this.j) {
                if (cx6Var == cx6Var2) {
                    return cx6Var;
                }
            }
            cx6Var = cx6Var.m;
        }
        return cx6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dx6 e(exb exbVar, cx6 cx6Var, long j) {
        exb exbVar2;
        da daVar;
        dx6 dx6Var;
        y27 y27Var;
        exb exbVar3;
        Object obj;
        bxb bxbVar;
        long j2;
        long j3;
        dxb dxbVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        dx6 dx6Var2 = cx6Var.g;
        long j7 = (cx6Var.p + dx6Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!dx6Var2.g) {
            y27 y27Var2 = dx6Var2.a;
            Object obj2 = y27Var2.a;
            int i = y27Var2.e;
            bxb bxbVar2 = this.a;
            exbVar.g(obj2, bxbVar2);
            if (!y27Var2.c()) {
                if (i != -1) {
                    bxbVar2.f(i);
                }
                int e = bxbVar2.e(i);
                bxbVar2.g(i);
                da daVar2 = da.c;
                if (e != daVar2.a(i).a) {
                    return i(exbVar, y27Var2.a, y27Var2.e, e, dx6Var2.e, y27Var2.d);
                }
                exbVar.g(obj2, bxbVar2);
                bxbVar2.d(i);
                daVar2.a(i).getClass();
                return j(exbVar, y27Var2.a, 0L, -9223372036854775807L, dx6Var2.e, y27Var2.d);
            }
            int i2 = y27Var2.b;
            da daVar3 = da.c;
            int i3 = daVar3.a(i2).a;
            if (i3 != -1) {
                int a = daVar3.a(i2).a(y27Var2.c);
                if (a < i3) {
                    return i(exbVar, y27Var2.a, i2, a, dx6Var2.d, y27Var2.d);
                }
                long j10 = dx6Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = bxbVar2.c;
                    long j11 = bxbVar2.d;
                    dxb dxbVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        exbVar.n(i4, dxbVar2);
                        if (dxbVar2.h && !dxbVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    exbVar2 = exbVar;
                    daVar = daVar3;
                    long j12 = j9;
                    Pair j13 = exbVar2.j(dxbVar2, bxbVar2, bxbVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    exbVar2 = exbVar;
                    daVar = daVar3;
                }
                int i5 = y27Var2.b;
                exbVar2.g(obj2, bxbVar2);
                bxbVar2.d(i5);
                daVar.a(i5).getClass();
                return j(exbVar2, y27Var2.a, Math.max(0L, j10), j9, dx6Var2.d, y27Var2.d);
            }
            return null;
        }
        dx6 dx6Var3 = cx6Var.g;
        y27 y27Var3 = dx6Var3.a;
        long j14 = dx6Var3.d;
        int b = exbVar.b(y27Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        bxb bxbVar3 = this.a;
        dxb dxbVar3 = this.b;
        int d = exbVar.d(b, bxbVar3, dxbVar3, i6, z);
        if (d != -1) {
            int i7 = exbVar.f(d, bxbVar3, true).c;
            Object obj3 = bxbVar3.b;
            obj3.getClass();
            long j15 = y27Var3.d;
            dx6Var = null;
            if (exbVar.m(i7, dxbVar3, 0L).m == d) {
                int i8 = bxbVar3.c;
                if (bxbVar3.d == -9223372036854775807L) {
                    exbVar.n(i8, dxbVar3);
                    if (dxbVar3.h && !dxbVar3.j) {
                        j5 = Math.max(0L, j7);
                        y27Var = y27Var3;
                        long j16 = j5;
                        j6 = exbVar.j(dxbVar3, bxbVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            cx6 cx6Var2 = cx6Var.m;
                            if (cx6Var2 == null || !cx6Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = cx6Var2.g.a.d;
                            }
                            exbVar3 = exbVar;
                            j3 = j16;
                            dxbVar = dxbVar3;
                            bxbVar = bxbVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                y27Var = y27Var3;
                long j162 = j5;
                j6 = exbVar.j(dxbVar3, bxbVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                y27Var = y27Var3;
                exbVar3 = exbVar;
                obj = obj3;
                bxbVar = bxbVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                dxbVar = dxbVar3;
                j4 = 0;
            }
            y27 t = t(exbVar3, obj, j4, j2, dxbVar, bxbVar);
            long j17 = j4;
            bxb bxbVar4 = bxbVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                exbVar3.g(y27Var.a, bxbVar4).getClass();
                if (da.c.a > 0) {
                    bxbVar4.g(0);
                }
            }
            return h(exbVar3, t, j8, j17, j3);
        }
        dx6Var = null;
        return dx6Var;
    }

    public final cx6 f() {
        cx6[] cx6VarArr = this.j;
        if (cx6VarArr.length == 0) {
            return null;
        }
        cx6 cx6Var = cx6VarArr[0];
        for (cx6 cx6Var2 = this.i; cx6Var2 != null; cx6Var2 = cx6Var2.m) {
            int length = cx6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (cx6Var2 == cx6VarArr[i]) {
                    cx6Var = cx6Var2;
                    break;
                }
                i++;
            }
        }
        return cx6Var;
    }

    public final long g(exb exbVar, y27 y27Var) {
        Object obj = y27Var.a;
        bxb bxbVar = this.a;
        exbVar.g(obj, bxbVar);
        if (y27Var.c()) {
            return bxbVar.a(y27Var.b, y27Var.c);
        }
        int i = y27Var.e;
        if (i == -1) {
            return bxbVar.d;
        }
        bxbVar.d(i);
        return 0L;
    }

    public final dx6 h(exb exbVar, y27 y27Var, long j, long j2, long j3) {
        exbVar.g(y27Var.a, this.a);
        boolean c = y27Var.c();
        Object obj = y27Var.a;
        return c ? i(exbVar, obj, y27Var.b, y27Var.c, j, y27Var.d) : j(exbVar, obj, j2, j3, j, y27Var.d);
    }

    public final dx6 i(exb exbVar, Object obj, int i, int i2, long j, long j2) {
        y27 y27Var = new y27(obj, i, i2, j2, -1);
        bxb bxbVar = this.a;
        long a = exbVar.g(obj, bxbVar).a(i, i2);
        if (i2 == bxbVar.e(i)) {
            da daVar = da.c;
        }
        bxbVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new dx6(y27Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final dx6 j(exb exbVar, Object obj, long j, long j2, long j3, long j4) {
        bxb bxbVar = this.a;
        exbVar.g(obj, bxbVar);
        int b = bxbVar.b(j);
        if (b != -1) {
            bxbVar.g(b);
            bxbVar.g(b);
        }
        y27 y27Var = new y27(obj, j4, b);
        boolean z = !y27Var.c() && b == -1;
        boolean o = o(exbVar, y27Var);
        boolean n = n(exbVar, y27Var, z);
        long g = g(exbVar, y27Var);
        return new dx6(y27Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final cx6 k(int i) {
        return this.k[i];
    }

    public final dx6 l(exb exbVar, dx6 dx6Var) {
        y27 y27Var = dx6Var.a;
        int i = y27Var.e;
        boolean z = !y27Var.c() && i == -1;
        boolean o = o(exbVar, y27Var);
        boolean n = n(exbVar, y27Var, z);
        long g = g(exbVar, y27Var);
        Object obj = y27Var.a;
        bxb bxbVar = this.a;
        exbVar.g(obj, bxbVar);
        if (y27Var.c()) {
            bxbVar.g(y27Var.b);
        } else if (i != -1) {
            bxbVar.g(i);
        }
        return new dx6(y27Var, dx6Var.b, dx6Var.c, dx6Var.d, g, false, z, o, n);
    }

    public final boolean n(exb exbVar, y27 y27Var, boolean z) {
        int b = exbVar.b(y27Var.a);
        bxb bxbVar = this.a;
        int i = exbVar.f(b, bxbVar, false).c;
        dxb dxbVar = this.b;
        return !exbVar.m(i, dxbVar, 0L).h && exbVar.d(b, bxbVar, dxbVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(exb exbVar, y27 y27Var) {
        boolean z = !y27Var.c() && y27Var.e == -1;
        Object obj = y27Var.a;
        if (z) {
            if (exbVar.m(exbVar.g(obj, this.a).c, this.b, 0L).n == exbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        cx6 cx6Var = this.m;
        if (cx6Var == null || cx6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                cx6 cx6Var2 = (cx6) this.q.get(i);
                if (!cx6Var2.h()) {
                    this.m = cx6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        cx6 cx6Var;
        lr5 p = or5.p();
        for (cx6 cx6Var2 = this.i; cx6Var2 != null; cx6Var2 = cx6Var2.m) {
            p.c(cx6Var2.g.a);
        }
        cx6[] cx6VarArr = this.j;
        this.d.e(new ok6((Object) this, (Object) p, (Object) ((cx6VarArr.length == 0 || (cx6Var = cx6VarArr[0]) == null) ? null : cx6Var.g.a), (byte) 8));
    }

    public final void r(long j) {
        cx6 cx6Var = this.l;
        if (cx6Var != null) {
            y1f.p(cx6Var.m == null);
            if (cx6Var.e) {
                cx6Var.a.t(j - cx6Var.p);
            }
        }
    }

    public final int s(cx6 cx6Var) {
        cx6[] cx6VarArr;
        cx6[] cx6VarArr2;
        cx6Var.getClass();
        if (cx6Var == this.l) {
            return 0;
        }
        this.l = cx6Var;
        int i = 0;
        while (true) {
            cx6Var = cx6Var.m;
            if (cx6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                cx6VarArr = this.j;
                int length = cx6VarArr.length;
                cx6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (cx6Var == cx6VarArr[i2]) {
                    cx6 cx6Var2 = this.i;
                    cx6VarArr[i2] = cx6Var2;
                    cx6VarArr2[i2] = cx6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < cx6VarArr2.length; i3++) {
                if (cx6Var == cx6VarArr2[i3]) {
                    cx6VarArr2[i3] = cx6VarArr[i3];
                    i |= 2;
                }
            }
            cx6Var.i();
            this.n--;
        }
        cx6 cx6Var3 = this.l;
        cx6Var3.getClass();
        if (cx6Var3.m != null) {
            cx6Var3.b();
            cx6Var3.m = null;
            cx6Var3.c();
        }
        q();
        return i;
    }

    public final y27 u(dk8 dk8Var, exb exbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        bxb bxbVar = this.a;
        int i = exbVar.g(obj, bxbVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = exbVar.b(obj2)) == -1 || exbVar.f(b, bxbVar, false).c != i) {
            cx6 cx6Var = this.i;
            while (true) {
                if (cx6Var == null) {
                    cx6 cx6Var2 = this.i;
                    while (true) {
                        if (cx6Var2 != null) {
                            int b2 = exbVar.b(cx6Var2.b);
                            if (b2 != -1 && exbVar.f(b2, bxbVar, false).c == i) {
                                v = cx6Var2.g.a.d;
                                break;
                            }
                            cx6Var2 = cx6Var2.m;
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
                    if (cx6Var.b.equals(obj)) {
                        v = cx6Var.g.a.d;
                        break;
                    }
                    cx6Var = cx6Var.m;
                }
            }
        } else {
            v = this.p;
        }
        dxb dxbVar = this.b;
        if (!z && !z2) {
            y27 y27Var = dk8Var.b;
            long j2 = v;
            y27 t = t(exbVar, obj, j, j2, dxbVar, bxbVar);
            if (y27Var.c() && y27Var.equals(t)) {
                return y27Var;
            }
            exbVar.g(obj, bxbVar);
            return new y27(obj, j2, bxbVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        exbVar.g(obj3, bxbVar);
        exbVar.n(bxbVar.c, dxbVar);
        int b3 = exbVar.b(obj);
        boolean z4 = false;
        while (b3 >= dxbVar.m) {
            exbVar.f(b3, bxbVar, true);
            boolean z5 = da.c.a <= 0 ? z3 : true;
            z4 |= z5;
            dxb dxbVar2 = dxbVar;
            if (bxbVar.c(bxbVar.d) != -1) {
                obj3 = bxbVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || bxbVar.d != 0)) {
                dxbVar = dxbVar2;
                break;
            }
            b3--;
            z3 = false;
            dxbVar = dxbVar2;
        }
        y27 t2 = t(exbVar, obj3, j, j3, dxbVar, bxbVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            exbVar.g(obj4, bxbVar);
            da.c.a(i2).getClass();
            if (0 != j) {
                return new y27(obj4, t2.d, bxbVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            cx6 cx6Var = (cx6) this.q.get(i);
            if (cx6Var.b.equals(obj)) {
                return cx6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(exb exbVar) {
        exb exbVar2;
        cx6 cx6Var;
        cx6 cx6Var2 = this.i;
        if (cx6Var2 == null) {
            return 0;
        }
        int b = exbVar.b(cx6Var2.b);
        while (true) {
            exbVar2 = exbVar;
            b = exbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                cx6Var = cx6Var2.m;
                if (cx6Var == null || cx6Var2.g.g) {
                    break;
                }
                cx6Var2 = cx6Var;
            }
            if (b == -1 || cx6Var == null || exbVar2.b(cx6Var.b) != b) {
                break;
            }
            cx6Var2 = cx6Var;
            exbVar = exbVar2;
        }
        int s = s(cx6Var2);
        cx6Var2.g = l(exbVar2, cx6Var2.g);
        return s;
    }

    public final int x(exb exbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        dx6 b;
        cx6 cx6Var = null;
        for (cx6 cx6Var2 = this.i; cx6Var2 != null; cx6Var2 = cx6Var2.m) {
            dx6 dx6Var = cx6Var2.g;
            y27 y27Var = dx6Var.a;
            if (cx6Var != null) {
                dx6 e = e(exbVar, cx6Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = dx6Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = dx6Var.b;
                    i = 0;
                    if (y27Var.equals(e.a)) {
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
                return s(cx6Var);
            }
            b = l(exbVar, dx6Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = dx6Var.d;
            long j8 = dx6Var.e;
            dx6 a = b.a(j7);
            cx6Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + cx6Var2.p;
                int i2 = (a.f || !m(this.j, jArr, cx6Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, cx6Var2, j10);
                int s = s(cx6Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && y27Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            cx6Var = cx6Var2;
        }
        return 0;
    }
}
