// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hw6 {
    public final qa3 c;
    public final ukb d;
    public final yu3 e;
    public long f;
    public int g;
    public boolean h;
    public fw6 i;
    public final fw6[] j;
    public final fw6[] k;
    public fw6 l;
    public fw6 m;
    public int n;
    public Object o;
    public long p;
    public final uvb a = new uvb();
    public final wvb b = new wvb();
    public ArrayList q = new ArrayList();

    public hw6(qa3 qa3Var, ukb ukbVar, yu3 yu3Var, int i) {
        this.c = qa3Var;
        this.d = ukbVar;
        this.e = yu3Var;
        this.j = new fw6[i];
        this.k = new fw6[i];
    }

    public static boolean m(fw6[] fw6VarArr, long[] jArr, fw6 fw6Var, long j) {
        for (int i = 0; i < fw6VarArr.length; i++) {
            fw6 fw6Var2 = fw6VarArr[i];
            if (fw6Var2 != null) {
                fw6 fw6Var3 = fw6Var;
                do {
                    fw6Var3 = fw6Var3.m;
                    if (fw6Var3 == null) {
                        if (fw6Var2 == fw6Var) {
                            long j2 = jArr[i];
                            if (j2 == Long.MIN_VALUE || j2 >= j) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                } while (fw6Var3 != fw6Var2);
                return true;
            }
        }
        return false;
    }

    public static a27 t(xvb xvbVar, Object obj, long j, long j2, wvb wvbVar, uvb uvbVar) {
        xvbVar.g(obj, uvbVar);
        xvbVar.n(uvbVar.c, wvbVar);
        xvbVar.b(obj);
        int i = ea.c.a;
        if (i != 0) {
            if (i == 1) {
                uvbVar.f(0);
            }
            uvbVar.g(0);
        }
        xvbVar.g(obj, uvbVar);
        int c = uvbVar.c(j);
        return c == -1 ? new a27(obj, j2, uvbVar.b(j)) : new a27(obj, c, uvbVar.e(c), j2, -1);
    }

    public final fw6 a() {
        fw6 fw6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            fw6[] fw6VarArr = this.j;
            if (i2 >= fw6VarArr.length) {
                break;
            }
            if (this.i.equals(fw6VarArr[i2])) {
                fw6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            fw6[] fw6VarArr2 = this.k;
            int length = fw6VarArr2.length;
            fw6Var = this.i;
            if (i >= length) {
                break;
            }
            if (fw6Var.equals(fw6VarArr2[i])) {
                fw6VarArr2[i] = this.i.m;
            }
            i++;
        }
        fw6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            fw6 fw6Var2 = this.i;
            this.o = fw6Var2.b;
            this.p = fw6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        fw6 fw6Var = this.i;
        fw6Var.getClass();
        this.o = fw6Var.b;
        this.p = fw6Var.g.a.d;
        while (fw6Var != null) {
            fw6Var.i();
            fw6Var = fw6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final fw6 c() {
        fw6 fw6Var = this.i;
        while (fw6Var != null) {
            for (fw6 fw6Var2 : this.k) {
                if (fw6Var == fw6Var2) {
                    return fw6Var;
                }
            }
            fw6Var = fw6Var.m;
        }
        return fw6Var;
    }

    public final fw6 d() {
        fw6 fw6Var = this.i;
        while (fw6Var != null) {
            for (fw6 fw6Var2 : this.j) {
                if (fw6Var == fw6Var2) {
                    return fw6Var;
                }
            }
            fw6Var = fw6Var.m;
        }
        return fw6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gw6 e(xvb xvbVar, fw6 fw6Var, long j) {
        xvb xvbVar2;
        ea eaVar;
        gw6 gw6Var;
        a27 a27Var;
        xvb xvbVar3;
        Object obj;
        uvb uvbVar;
        long j2;
        long j3;
        wvb wvbVar;
        long j4;
        long j5;
        Pair j6;
        long v;
        gw6 gw6Var2 = fw6Var.g;
        long j7 = (fw6Var.p + gw6Var2.e) - j;
        long j8 = 0;
        long j9 = -9223372036854775807L;
        if (!gw6Var2.g) {
            a27 a27Var2 = gw6Var2.a;
            Object obj2 = a27Var2.a;
            int i = a27Var2.e;
            uvb uvbVar2 = this.a;
            xvbVar.g(obj2, uvbVar2);
            if (!a27Var2.c()) {
                if (i != -1) {
                    uvbVar2.f(i);
                }
                int e = uvbVar2.e(i);
                uvbVar2.g(i);
                ea eaVar2 = ea.c;
                if (e != eaVar2.a(i).a) {
                    return i(xvbVar, a27Var2.a, a27Var2.e, e, gw6Var2.e, a27Var2.d);
                }
                xvbVar.g(obj2, uvbVar2);
                uvbVar2.d(i);
                eaVar2.a(i).getClass();
                return j(xvbVar, a27Var2.a, 0L, -9223372036854775807L, gw6Var2.e, a27Var2.d);
            }
            int i2 = a27Var2.b;
            ea eaVar3 = ea.c;
            int i3 = eaVar3.a(i2).a;
            if (i3 != -1) {
                int a = eaVar3.a(i2).a(a27Var2.c);
                if (a < i3) {
                    return i(xvbVar, a27Var2.a, i2, a, gw6Var2.d, a27Var2.d);
                }
                long j10 = gw6Var2.d;
                if (j10 == -9223372036854775807L) {
                    int i4 = uvbVar2.c;
                    long j11 = uvbVar2.d;
                    wvb wvbVar2 = this.b;
                    if (j11 == -9223372036854775807L) {
                        xvbVar.n(i4, wvbVar2);
                        if (wvbVar2.h && !wvbVar2.j) {
                            j9 = Math.max(0L, j7);
                        }
                    }
                    xvbVar2 = xvbVar;
                    eaVar = eaVar3;
                    long j12 = j9;
                    Pair j13 = xvbVar2.j(wvbVar2, uvbVar2, uvbVar2.c, -9223372036854775807L, j12);
                    if (j13 != null) {
                        j9 = j12;
                        j10 = ((Long) j13.second).longValue();
                    }
                } else {
                    xvbVar2 = xvbVar;
                    eaVar = eaVar3;
                }
                int i5 = a27Var2.b;
                xvbVar2.g(obj2, uvbVar2);
                uvbVar2.d(i5);
                eaVar.a(i5).getClass();
                return j(xvbVar2, a27Var2.a, Math.max(0L, j10), j9, gw6Var2.d, a27Var2.d);
            }
            return null;
        }
        gw6 gw6Var3 = fw6Var.g;
        a27 a27Var3 = gw6Var3.a;
        long j14 = gw6Var3.d;
        int b = xvbVar.b(a27Var3.a);
        int i6 = this.g;
        boolean z = this.h;
        uvb uvbVar3 = this.a;
        wvb wvbVar3 = this.b;
        int d = xvbVar.d(b, uvbVar3, wvbVar3, i6, z);
        if (d != -1) {
            int i7 = xvbVar.f(d, uvbVar3, true).c;
            Object obj3 = uvbVar3.b;
            obj3.getClass();
            long j15 = a27Var3.d;
            gw6Var = null;
            if (xvbVar.m(i7, wvbVar3, 0L).m == d) {
                int i8 = uvbVar3.c;
                if (uvbVar3.d == -9223372036854775807L) {
                    xvbVar.n(i8, wvbVar3);
                    if (wvbVar3.h && !wvbVar3.j) {
                        j5 = Math.max(0L, j7);
                        a27Var = a27Var3;
                        long j16 = j5;
                        j6 = xvbVar.j(wvbVar3, uvbVar3, i7, -9223372036854775807L, j16);
                        if (j6 != null) {
                            Object obj4 = j6.first;
                            long longValue = ((Long) j6.second).longValue();
                            fw6 fw6Var2 = fw6Var.m;
                            if (fw6Var2 == null || !fw6Var2.b.equals(obj4)) {
                                v = v(obj4);
                                if (v == -1) {
                                    v = this.f;
                                    this.f = 1 + v;
                                }
                            } else {
                                v = fw6Var2.g.a.d;
                            }
                            xvbVar3 = xvbVar;
                            j3 = j16;
                            wvbVar = wvbVar3;
                            uvbVar = uvbVar3;
                            obj = obj4;
                            j2 = v;
                            j4 = longValue;
                            j8 = -9223372036854775807L;
                        }
                    }
                }
                j5 = -9223372036854775807L;
                a27Var = a27Var3;
                long j162 = j5;
                j6 = xvbVar.j(wvbVar3, uvbVar3, i7, -9223372036854775807L, j162);
                if (j6 != null) {
                }
            } else {
                a27Var = a27Var3;
                xvbVar3 = xvbVar;
                obj = obj3;
                uvbVar = uvbVar3;
                j2 = j15;
                j3 = -9223372036854775807L;
                wvbVar = wvbVar3;
                j4 = 0;
            }
            a27 t = t(xvbVar3, obj, j4, j2, wvbVar, uvbVar);
            long j17 = j4;
            uvb uvbVar4 = uvbVar;
            if (j8 != -9223372036854775807L && j14 != -9223372036854775807L) {
                xvbVar3.g(a27Var.a, uvbVar4).getClass();
                if (ea.c.a > 0) {
                    uvbVar4.g(0);
                }
            }
            return h(xvbVar3, t, j8, j17, j3);
        }
        gw6Var = null;
        return gw6Var;
    }

    public final fw6 f() {
        fw6[] fw6VarArr = this.j;
        if (fw6VarArr.length == 0) {
            return null;
        }
        fw6 fw6Var = fw6VarArr[0];
        for (fw6 fw6Var2 = this.i; fw6Var2 != null; fw6Var2 = fw6Var2.m) {
            int length = fw6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (fw6Var2 == fw6VarArr[i]) {
                    fw6Var = fw6Var2;
                    break;
                }
                i++;
            }
        }
        return fw6Var;
    }

    public final long g(xvb xvbVar, a27 a27Var) {
        Object obj = a27Var.a;
        uvb uvbVar = this.a;
        xvbVar.g(obj, uvbVar);
        if (a27Var.c()) {
            return uvbVar.a(a27Var.b, a27Var.c);
        }
        int i = a27Var.e;
        if (i == -1) {
            return uvbVar.d;
        }
        uvbVar.d(i);
        return 0L;
    }

    public final gw6 h(xvb xvbVar, a27 a27Var, long j, long j2, long j3) {
        xvbVar.g(a27Var.a, this.a);
        boolean c = a27Var.c();
        Object obj = a27Var.a;
        return c ? i(xvbVar, obj, a27Var.b, a27Var.c, j, a27Var.d) : j(xvbVar, obj, j2, j3, j, a27Var.d);
    }

    public final gw6 i(xvb xvbVar, Object obj, int i, int i2, long j, long j2) {
        a27 a27Var = new a27(obj, i, i2, j2, -1);
        uvb uvbVar = this.a;
        long a = xvbVar.g(obj, uvbVar).a(i, i2);
        if (i2 == uvbVar.e(i)) {
            ea eaVar = ea.c;
        }
        uvbVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new gw6(a27Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final gw6 j(xvb xvbVar, Object obj, long j, long j2, long j3, long j4) {
        uvb uvbVar = this.a;
        xvbVar.g(obj, uvbVar);
        int b = uvbVar.b(j);
        if (b != -1) {
            uvbVar.g(b);
            uvbVar.g(b);
        }
        a27 a27Var = new a27(obj, j4, b);
        boolean z = !a27Var.c() && b == -1;
        boolean o = o(xvbVar, a27Var);
        boolean n = n(xvbVar, a27Var, z);
        long g = g(xvbVar, a27Var);
        return new gw6(a27Var, (g == -9223372036854775807L || j < g) ? j : Math.max(0L, g - 1), j2, j3, g, false, z, o, n);
    }

    public final fw6 k(int i) {
        return this.k[i];
    }

    public final gw6 l(xvb xvbVar, gw6 gw6Var) {
        a27 a27Var = gw6Var.a;
        int i = a27Var.e;
        boolean z = !a27Var.c() && i == -1;
        boolean o = o(xvbVar, a27Var);
        boolean n = n(xvbVar, a27Var, z);
        long g = g(xvbVar, a27Var);
        Object obj = a27Var.a;
        uvb uvbVar = this.a;
        xvbVar.g(obj, uvbVar);
        if (a27Var.c()) {
            uvbVar.g(a27Var.b);
        } else if (i != -1) {
            uvbVar.g(i);
        }
        return new gw6(a27Var, gw6Var.b, gw6Var.c, gw6Var.d, g, false, z, o, n);
    }

    public final boolean n(xvb xvbVar, a27 a27Var, boolean z) {
        int b = xvbVar.b(a27Var.a);
        uvb uvbVar = this.a;
        int i = xvbVar.f(b, uvbVar, false).c;
        wvb wvbVar = this.b;
        return !xvbVar.m(i, wvbVar, 0L).h && xvbVar.d(b, uvbVar, wvbVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(xvb xvbVar, a27 a27Var) {
        boolean z = !a27Var.c() && a27Var.e == -1;
        Object obj = a27Var.a;
        if (z) {
            if (xvbVar.m(xvbVar.g(obj, this.a).c, this.b, 0L).n == xvbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        fw6 fw6Var = this.m;
        if (fw6Var == null || fw6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                fw6 fw6Var2 = (fw6) this.q.get(i);
                if (!fw6Var2.h()) {
                    this.m = fw6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        fw6 fw6Var;
        pq5 p = sq5.p();
        for (fw6 fw6Var2 = this.i; fw6Var2 != null; fw6Var2 = fw6Var2.m) {
            p.c(fw6Var2.g.a);
        }
        fw6[] fw6VarArr = this.j;
        this.d.e(new ij6(this, p, (fw6VarArr.length == 0 || (fw6Var = fw6VarArr[0]) == null) ? null : fw6Var.g.a, (byte) 9));
    }

    public final void r(long j) {
        fw6 fw6Var = this.l;
        if (fw6Var != null) {
            u0f.p(fw6Var.m == null);
            if (fw6Var.e) {
                fw6Var.a.t(j - fw6Var.p);
            }
        }
    }

    public final int s(fw6 fw6Var) {
        fw6[] fw6VarArr;
        fw6[] fw6VarArr2;
        fw6Var.getClass();
        if (fw6Var == this.l) {
            return 0;
        }
        this.l = fw6Var;
        int i = 0;
        while (true) {
            fw6Var = fw6Var.m;
            if (fw6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                fw6VarArr = this.j;
                int length = fw6VarArr.length;
                fw6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (fw6Var == fw6VarArr[i2]) {
                    fw6 fw6Var2 = this.i;
                    fw6VarArr[i2] = fw6Var2;
                    fw6VarArr2[i2] = fw6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < fw6VarArr2.length; i3++) {
                if (fw6Var == fw6VarArr2[i3]) {
                    fw6VarArr2[i3] = fw6VarArr[i3];
                    i |= 2;
                }
            }
            fw6Var.i();
            this.n--;
        }
        fw6 fw6Var3 = this.l;
        fw6Var3.getClass();
        if (fw6Var3.m != null) {
            fw6Var3.b();
            fw6Var3.m = null;
            fw6Var3.c();
        }
        q();
        return i;
    }

    public final a27 u(xi8 xi8Var, xvb xvbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        uvb uvbVar = this.a;
        int i = xvbVar.g(obj, uvbVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (b = xvbVar.b(obj2)) == -1 || xvbVar.f(b, uvbVar, false).c != i) {
            fw6 fw6Var = this.i;
            while (true) {
                if (fw6Var == null) {
                    fw6 fw6Var2 = this.i;
                    while (true) {
                        if (fw6Var2 != null) {
                            int b2 = xvbVar.b(fw6Var2.b);
                            if (b2 != -1 && xvbVar.f(b2, uvbVar, false).c == i) {
                                v = fw6Var2.g.a.d;
                                break;
                            }
                            fw6Var2 = fw6Var2.m;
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
                    if (fw6Var.b.equals(obj)) {
                        v = fw6Var.g.a.d;
                        break;
                    }
                    fw6Var = fw6Var.m;
                }
            }
        } else {
            v = this.p;
        }
        wvb wvbVar = this.b;
        if (!z && !z2) {
            a27 a27Var = xi8Var.b;
            long j2 = v;
            a27 t = t(xvbVar, obj, j, j2, wvbVar, uvbVar);
            if (a27Var.c() && a27Var.equals(t)) {
                return a27Var;
            }
            xvbVar.g(obj, uvbVar);
            return new a27(obj, j2, uvbVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        xvbVar.g(obj3, uvbVar);
        xvbVar.n(uvbVar.c, wvbVar);
        int b3 = xvbVar.b(obj);
        boolean z4 = false;
        while (b3 >= wvbVar.m) {
            xvbVar.f(b3, uvbVar, true);
            boolean z5 = ea.c.a <= 0 ? z3 : true;
            z4 |= z5;
            wvb wvbVar2 = wvbVar;
            if (uvbVar.c(uvbVar.d) != -1) {
                obj3 = uvbVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || uvbVar.d != 0)) {
                wvbVar = wvbVar2;
                break;
            }
            b3--;
            z3 = false;
            wvbVar = wvbVar2;
        }
        a27 t2 = t(xvbVar, obj3, j, j3, wvbVar, uvbVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            xvbVar.g(obj4, uvbVar);
            ea.c.a(i2).getClass();
            if (0 != j) {
                return new a27(obj4, t2.d, uvbVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            fw6 fw6Var = (fw6) this.q.get(i);
            if (fw6Var.b.equals(obj)) {
                return fw6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(xvb xvbVar) {
        xvb xvbVar2;
        fw6 fw6Var;
        fw6 fw6Var2 = this.i;
        if (fw6Var2 == null) {
            return 0;
        }
        int b = xvbVar.b(fw6Var2.b);
        while (true) {
            xvbVar2 = xvbVar;
            b = xvbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                fw6Var = fw6Var2.m;
                if (fw6Var == null || fw6Var2.g.g) {
                    break;
                }
                fw6Var2 = fw6Var;
            }
            if (b == -1 || fw6Var == null || xvbVar2.b(fw6Var.b) != b) {
                break;
            }
            fw6Var2 = fw6Var;
            xvbVar = xvbVar2;
        }
        int s = s(fw6Var2);
        fw6Var2.g = l(xvbVar2, fw6Var2.g);
        return s;
    }

    public final int x(xvb xvbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        gw6 b;
        fw6 fw6Var = null;
        for (fw6 fw6Var2 = this.i; fw6Var2 != null; fw6Var2 = fw6Var2.m) {
            gw6 gw6Var = fw6Var2.g;
            a27 a27Var = gw6Var.a;
            if (fw6Var != null) {
                gw6 e = e(xvbVar, fw6Var, j);
                if (e != null) {
                    long j3 = e.b;
                    long j4 = gw6Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = gw6Var.b;
                    i = 0;
                    if (a27Var.equals(e.a)) {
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
                return s(fw6Var);
            }
            b = l(xvbVar, gw6Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = gw6Var.d;
            long j8 = gw6Var.e;
            gw6 a = b.a(j7);
            fw6Var2.g = a;
            long j9 = b.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + fw6Var2.p;
                int i2 = (a.f || !m(this.j, jArr, fw6Var2, j10)) ? i : 1;
                boolean m = m(this.k, jArr2, fw6Var2, j10);
                int s = s(fw6Var2);
                if (s != 0) {
                    return s;
                }
                int i3 = (i2 == 0 || (j8 == j2 && a27Var.e == -1)) ? i : 1;
                return m ? i3 | 2 : i3;
            }
            fw6Var = fw6Var2;
        }
        return 0;
    }
}
