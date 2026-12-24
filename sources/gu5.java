// default package

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gu5 implements tn6, xn6, zqa, vf4, zaa {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final du5 J;
    public final du5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public hm2 O;
    public fu5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public eu5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public ix4 Z;
    public final String a;
    public ix4 a0;
    public final byte b;
    public boolean b0;
    public final lo4 c;
    public smc c0;
    public final et5 d;
    public Set d0;
    public final b73 e;
    public int[] e0;
    public final ix4 f;
    public int f0;
    public boolean g0;
    public final ly3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final iy3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final sye r;
    public dy3 r0;
    public final bb7 s;
    public gt5 s0;
    public final lr w;
    public final boolean x;
    public final tz y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [du5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [du5] */
    public gu5(String str, int i, lo4 lo4Var, et5 et5Var, Map map, b73 b73Var, long j, ix4 ix4Var, ly3 ly3Var, iy3 iy3Var, sye syeVar, lr lrVar, int i2, hr9 hr9Var) {
        this.a = str;
        this.b = i;
        this.c = lo4Var;
        this.d = et5Var;
        this.N = map;
        this.e = b73Var;
        this.f = ix4Var;
        this.h = ly3Var;
        this.n = iy3Var;
        this.r = syeVar;
        this.w = lrVar;
        this.x = i2;
        this.s = hr9Var != null ? new bb7((Object) hr9Var, (byte) 5) : new bb7("Loader:HlsSampleStreamWrapper");
        tz tzVar = new tz();
        tzVar.c = null;
        final byte b = 0;
        tzVar.b = false;
        tzVar.d = null;
        this.y = tzVar;
        this.Q = new int[0];
        Set set = t0;
        this.R = new HashSet(set.size());
        this.S = new SparseIntArray(set.size());
        this.P = new fu5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) { // from class: du5
            public final /* synthetic */ gu5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                gu5 gu5Var = this.b;
                switch (b2) {
                    case 0:
                        gu5Var.C();
                        break;
                    default:
                        for (fu5 fu5Var : gu5Var.P) {
                            fu5Var.K(gu5Var.o0);
                        }
                        gu5Var.W = true;
                        gu5Var.C();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new Runnable(this) { // from class: du5
            public final /* synthetic */ gu5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                gu5 gu5Var = this.b;
                switch (b22) {
                    case 0:
                        gu5Var.C();
                        break;
                    default:
                        for (fu5 fu5Var : gu5Var.P) {
                            fu5Var.K(gu5Var.o0);
                        }
                        gu5Var.W = true;
                        gu5Var.C();
                        break;
                }
            }
        };
        this.L = ayc.r(null);
        this.j0 = j;
        this.k0 = j;
        this.o0 = Long.MIN_VALUE;
    }

    public static int A(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public static lv3 o(int i, int i2) {
        j3e.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new lv3();
    }

    public static ix4 x(ix4 ix4Var, ix4 ix4Var2, boolean z) {
        String b;
        if (ix4Var == null) {
            return ix4Var2;
        }
        String str = ix4Var.l;
        String str2 = ix4Var2.t;
        int h = zt7.h(str2);
        if (ayc.x(h, str) == 1) {
            b = ayc.y(h, str);
            str2 = zt7.d(b);
        } else {
            b = zt7.b(str, str2);
        }
        ix4Var2.o = ix4Var.o;
        ix4Var2.p = ix4Var.p;
        ix4Var2.q = ix4Var.q;
        ix4Var2.r = ix4Var.r;
        hx4 a = ix4Var2.a();
        a.a = ix4Var.a;
        a.b = ix4Var.b;
        a.c = b16.q(ix4Var.c);
        a.d = ix4Var.d;
        a.e = ix4Var.e;
        a.f = ix4Var.f;
        a.i = z ? ix4Var.i : -1;
        a.j = z ? ix4Var.j : -1;
        a.k = b;
        a.q = ix4Var.q;
        a.o = ix4Var.p;
        a.n = ix4Var.o;
        a.p = ix4Var.r;
        if (h == 2) {
            a.z = ix4Var.A;
            a.A = ix4Var.B;
            a.a(ix4Var.F);
        }
        if (str2 != null) {
            a.s = zt7.n(str2);
        }
        int i = ix4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        qt7 qt7Var = ix4Var.m;
        if (qt7Var != null) {
            qt7 qt7Var2 = ix4Var2.m;
            if (qt7Var2 != null) {
                qt7Var = qt7Var2.b(qt7Var);
            }
            a.l = qt7Var;
        }
        return new ix4(a);
    }

    public final boolean B() {
        return this.k0 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() {
        int i;
        if (!this.b0 && this.e0 == null && this.W) {
            int i2 = 0;
            for (fu5 fu5Var : this.P) {
                if (fu5Var.y() == null) {
                    return;
                }
            }
            smc smcVar = this.c0;
            if (smcVar != null) {
                int i3 = smcVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        fu5[] fu5VarArr = this.P;
                        if (i5 < fu5VarArr.length) {
                            ix4 y = fu5VarArr[i5].y();
                            y.getClass();
                            ix4 ix4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = ix4Var.t;
                            int h = zt7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == ix4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == zt7.h(str2)) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                    this.e0[i4] = i5;
                }
                ArrayList arrayList = this.M;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((cu5) obj).b();
                }
                return;
            }
            int length = this.P.length;
            int i6 = 0;
            int i7 = -1;
            int i8 = -2;
            while (true) {
                int i9 = 1;
                if (i6 >= length) {
                    break;
                }
                ix4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (zt7.m(str3)) {
                    i9 = 2;
                } else if (!zt7.i(str3)) {
                    i9 = zt7.l(str3) ? 3 : -2;
                }
                if (A(i9) > A(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            rmc rmcVar = this.d.i;
            int i10 = rmcVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            rmc[] rmcVarArr = new rmc[length];
            int i12 = 0;
            while (i12 < length) {
                ix4 y3 = this.P[i12].y();
                y3.getClass();
                ix4 ix4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    ix4[] ix4VarArr = new ix4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        ix4 ix4Var3 = rmcVar.d[i13];
                        if (i8 == 1 && ix4Var2 != null) {
                            ix4Var3 = ix4Var3.e(ix4Var2);
                        }
                        ix4VarArr[i13] = i10 == 1 ? y3.e(ix4Var3) : x(ix4Var3, y3, true);
                    }
                    rmcVarArr[i12] = new rmc(str4, ix4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !zt7.i(y3.t)) {
                        ix4Var2 = null;
                    }
                    StringBuilder l = y50.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    hx4 a = x(ix4Var2, y3, false).a();
                    a.m = str4;
                    rmcVarArr[i12] = new rmc(sb, new ix4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = r(rmcVarArr);
            alf.q(this.d0 == null ? 1 : i14);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.O0();
        }
    }

    public final void D() {
        this.s.g();
        et5 et5Var = this.d;
        fk0 fk0Var = et5Var.o;
        if (fk0Var != null) {
            throw fk0Var;
        }
        Uri uri = et5Var.p;
        if (uri == null || !uri.equals(et5Var.q)) {
            return;
        }
        et5Var.g.i(et5Var.p);
    }

    public final void E(rmc[] rmcVarArr, int... iArr) {
        this.c0 = r(rmcVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new rb5(this.c, (byte) 22));
        this.X = true;
    }

    @Override // tn6
    public final void F(wn6 wn6Var, long j, long j2, int i) {
        hm2 hm2Var = (hm2) wn6Var;
        qn6 qn6Var = new qn6(hm2Var.a, hm2Var.b, j);
        if (i != 0) {
            qlb qlbVar = hm2Var.r;
            qn6Var.d = qlbVar.c;
            qn6Var.e = qlbVar.d;
            qn6Var.f = j2;
            qn6Var.g = qlbVar.b;
        }
        this.w.v(new rn6(qn6Var), hm2Var.c, this.b, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n, i);
    }

    public final void G() {
        for (fu5 fu5Var : this.P) {
            fu5Var.G(this.l0);
        }
        this.l0 = false;
    }

    public final boolean H(long j, boolean z) {
        gt5 gt5Var;
        int i;
        boolean J;
        this.j0 = j;
        if (B()) {
            this.k0 = j;
            return true;
        }
        boolean z2 = this.d.r;
        ArrayList arrayList = this.H;
        if (z2) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                gt5Var = (gt5) arrayList.get(i2);
                if (gt5Var.h == j) {
                    break;
                }
            }
        }
        gt5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (0; i < length; i + 1) {
                fu5 fu5Var = this.P[i];
                if (gt5Var != null) {
                    J = fu5Var.I(gt5Var.f(i));
                } else {
                    long h = h();
                    J = fu5Var.J(j, h == Long.MIN_VALUE || j < h);
                }
                i = (J || (!this.i0[i] && this.g0)) ? i + 1 : 0;
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        bb7 bb7Var = this.s;
        if (!bb7Var.d0()) {
            bb7Var.d = null;
            G();
            return true;
        }
        if (this.W) {
            for (fu5 fu5Var2 : this.P) {
                fu5Var2.l();
            }
        }
        bb7Var.p();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(long j) {
        boolean z;
        if (this.n0) {
            long j2 = this.o0;
            if (j2 != Long.MIN_VALUE && (j == Long.MIN_VALUE || j > j2)) {
                z = true;
                this.o0 = j;
                if (this.W) {
                    for (fu5 fu5Var : this.P) {
                        fu5Var.K(j);
                    }
                }
                if (z) {
                    return;
                }
                this.n0 = false;
                this.c.R(this);
                return;
            }
        }
        z = false;
        this.o0 = j;
        if (this.W) {
        }
        if (z) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013a  */
    @Override // tn6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final un6 V(wn6 wn6Var, long j, long j2, IOException iOException, int i) {
        on6 on6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        un6 un6Var;
        boolean a2;
        int i2;
        hm2 hm2Var = (hm2) wn6Var;
        et5 et5Var = this.d;
        ft5 ft5Var = et5Var.h;
        boolean z3 = hm2Var instanceof gt5;
        if (z3 && !((gt5) hm2Var).g() && (iOException instanceof yu5) && ((i2 = ((yu5) iOException).c) == 410 || i2 == 404)) {
            return bb7.x;
        }
        long j4 = hm2Var.r.b;
        qn6 qn6Var = new qn6(hm2Var.a, hm2Var.b, j);
        qlb qlbVar = hm2Var.r;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = j4;
        rn6 rn6Var = new rn6(qn6Var);
        ayc.n0(hm2Var.h);
        ayc.n0(hm2Var.n);
        re reVar = new re((Object) iOException, i, (byte) 6);
        boolean z4 = hm2Var instanceof gt5;
        if (z4) {
            on6Var = et5Var.a(((gt5) hm2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = et5Var.s.length();
            boolean z5 = ft5Var != null && ft5Var.k;
            on6Var = new on6(z5, 1, 0, length, et5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        pn6 d = sye.d(on6Var, reVar);
        if (d != null) {
            byte b = d.a;
            if (ft5Var == null || !ft5Var.k) {
                ft5Var = null;
            }
            int i3 = d.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (ft5Var != null) {
                    et5Var.s.f();
                    a = ft5Var.a(j5);
                } else if (z4) {
                    hh3 hh3Var = et5Var.g;
                    Uri uri = ((gt5) hm2Var).y;
                    gh3 gh3Var = (gh3) hh3Var.d.get(uri);
                    a = gh3Var != null ? gh3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    w5c.h(dg9.m(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = et5Var.i.a(hm2Var.d);
                if (a3 != -1 && (u = et5Var.s.u(a3)) != -1) {
                    a = et5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long i4 = sye.i(reVar);
                un6Var = i4 != -9223372036854775807L ? new un6(0, i4) : bb7.H;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.H;
                    alf.q(((gt5) rl4.n(1, arrayList)) == hm2Var);
                    if (arrayList.isEmpty()) {
                        this.k0 = this.j0;
                    } else {
                        ((gt5) xef.c(arrayList)).d0 = true;
                    }
                }
                un6Var = bb7.y;
            }
            un6 un6Var2 = un6Var;
            a2 = un6Var2.a();
            this.w.s(rn6Var, hm2Var.c, this.b, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n, iOException, !a2);
            if (!a2) {
                this.O = null;
            }
            if (z2) {
                if (!this.X) {
                    eo6 eo6Var = new eo6();
                    eo6Var.a = this.j0;
                    t(new fo6(eo6Var));
                    return un6Var2;
                }
                this.c.R(this);
            }
            return un6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        un6 un6Var22 = un6Var;
        a2 = un6Var22.a();
        this.w.s(rn6Var, hm2Var.c, this.b, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return un6Var22;
    }

    @Override // zaa
    public final void a() {
        this.L.post(this.J);
    }

    @Override // vf4
    public final void a0() {
        this.p0 = true;
        this.L.post(this.K);
    }

    @Override // xn6
    public final void c() {
        for (fu5 fu5Var : this.P) {
            fu5Var.G(true);
            fy3 fy3Var = fu5Var.h;
            if (fy3Var != null) {
                fy3Var.c(fu5Var.e);
                fu5Var.h = null;
                fu5Var.g = null;
            }
        }
    }

    @Override // zqa
    public final boolean f() {
        return this.s.d0();
    }

    public final void g() {
        alf.q(this.X);
        this.c0.getClass();
        this.d0.getClass();
    }

    @Override // zqa
    public final long h() {
        if (B()) {
            return this.k0;
        }
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        return z().n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(int i) {
        int i2 = i;
        while (true) {
            ArrayList arrayList = this.H;
            if (i2 >= arrayList.size()) {
                gt5 gt5Var = (gt5) arrayList.get(i);
                for (int i3 = 0; i3 < this.P.length; i3++) {
                    if (this.P[i3].v() <= gt5Var.f(i3)) {
                    }
                }
                return true;
            }
            if (((gt5) arrayList.get(i2)).f0) {
                break;
            }
            i2++;
        }
    }

    @Override // tn6
    public final void l(wn6 wn6Var, long j, long j2, boolean z) {
        hm2 hm2Var = (hm2) wn6Var;
        this.O = null;
        qn6 qn6Var = new qn6(hm2Var.a, hm2Var.b, j);
        qlb qlbVar = hm2Var.r;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        this.r.getClass();
        this.w.p(rn6Var, hm2Var.c, this.b, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n);
        if (z) {
            return;
        }
        if (B() || this.Y == 0) {
            G();
        }
        if (this.Y > 0) {
            this.c.R(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [fu5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [fu5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [vmc] */
    /* JADX WARN: Type inference failed for: r5v4, types: [aba, fu5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [lv3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // vf4
    public final vmc n1(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            alf.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.Q[i3] = i;
                }
                r5 = this.Q[i3] == i ? this.P[i3] : o(i, i2);
            }
        } else {
            int i4 = 0;
            while (true) {
                ?? r1 = this.P;
                if (i4 >= r1.length) {
                    break;
                }
                if (this.Q[i4] == i) {
                    r5 = r1[i4];
                    break;
                }
                i4++;
            }
        }
        if (r5 == 0) {
            if (this.p0) {
                return o(i, i2);
            }
            int length = this.P.length;
            boolean z = i2 == 1 || i2 == 2;
            r5 = new fu5(this.e, this.h, this.n, this.N);
            r5.t = this.j0;
            if (z) {
                r5.L = this.r0;
                r5.C = true;
            }
            long j = this.q0;
            if (r5.I != j) {
                r5.I = j;
                r5.C = true;
            }
            if (this.s0 != null) {
                r5.F = r6.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.Q, i5);
            this.Q = copyOf;
            copyOf[length] = i;
            fu5[] fu5VarArr = this.P;
            String str = ayc.a;
            ?? copyOf2 = Arrays.copyOf(fu5VarArr, fu5VarArr.length + 1);
            copyOf2[fu5VarArr.length] = r5;
            this.P = (fu5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.i0, i5);
            this.i0 = copyOf3;
            copyOf3[length] = z;
            this.g0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (A(i2) > A(this.U)) {
                this.V = length;
                this.U = i2;
            }
            this.h0 = Arrays.copyOf(this.h0, i5);
        }
        if (i2 != 5) {
            return r5;
        }
        eu5 eu5Var = this.T;
        if (eu5Var != null) {
            return eu5Var;
        }
        eu5 eu5Var2 = new eu5(r5, this.x ? 1 : 0);
        this.T = eu5Var2;
        return eu5Var2;
    }

    public final smc r(rmc[] rmcVarArr) {
        for (int i = 0; i < rmcVarArr.length; i++) {
            rmc rmcVar = rmcVarArr[i];
            ix4[] ix4VarArr = new ix4[rmcVar.a];
            for (int i2 = 0; i2 < rmcVar.a; i2++) {
                ix4 ix4Var = rmcVar.d[i2];
                int E0 = this.h.E0(ix4Var);
                hx4 a = ix4Var.a();
                a.W = E0;
                ix4VarArr[i2] = new ix4(a);
            }
            rmcVarArr[i] = new rmc(rmcVar.b, ix4VarArr);
        }
        return new smc(rmcVarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x049d  */
    @Override // zqa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(fo6 fo6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        fo6 fo6Var2;
        z05 z05Var;
        long j3;
        et5 et5Var;
        boolean z;
        Uri b;
        long j4;
        et5 et5Var2;
        gt5 gt5Var;
        long j5;
        tz tzVar;
        boolean z2;
        byte[] bArr;
        bb7 bb7Var;
        boolean z3;
        byte[] bArr2;
        mc3 mc3Var;
        nt5 nt5Var;
        jx8 jx8Var;
        sc3 sc3Var;
        mc3 mc3Var2;
        boolean z4;
        hy5 hy5Var;
        ye8 ye8Var;
        q61 q61Var;
        udc udcVar;
        byte[] bArr3;
        mc3 mc3Var3;
        String str;
        gh3 gh3Var;
        dt5 f;
        boolean z5;
        hm2 hm2Var;
        boolean z6;
        long j6;
        gh3 gh3Var2;
        if (!this.n0) {
            bb7 bb7Var2 = this.s;
            if (!bb7Var2.d0() && !bb7Var2.Y()) {
                if (B()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.k0;
                    for (fu5 fu5Var : this.P) {
                        fu5Var.t = this.k0;
                    }
                    list = list2;
                    j = max;
                } else {
                    gt5 z7 = z();
                    boolean z8 = z7.b0;
                    long j7 = z7.h;
                    if (z8 && z7.g()) {
                        long j8 = z7.e0;
                        max = j8 != -9223372036854775807L ? j7 + j8 : -9223372036854775807L;
                    } else {
                        max = Math.max(this.j0, j7);
                    }
                    long j9 = this.j0;
                    boolean z9 = this.W;
                    List list3 = this.I;
                    if (z9) {
                        for (fu5 fu5Var2 : this.P) {
                            j9 = Math.max(j9, fu5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                tz tzVar2 = this.y;
                tzVar2.c = null;
                tzVar2.b = false;
                tzVar2.d = null;
                boolean z10 = this.X || !list.isEmpty();
                et5 et5Var3 = this.d;
                z05 z05Var2 = (z05) et5Var3.k.a;
                bu5[] bu5VarArr = et5Var3.e;
                hh3 hh3Var = et5Var3.g;
                gt5 gt5Var2 = list.isEmpty() ? null : (gt5) xef.c(list);
                if (gt5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    z05Var = z05Var2;
                    fo6Var2 = fo6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = et5Var3.i.a(gt5Var2.d);
                    fo6Var2 = fo6Var;
                    z05Var = z05Var2;
                }
                long j10 = fo6Var2.a;
                long j11 = max - j10;
                long j12 = et5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (gt5Var2 == null || et5Var3.r) {
                    j3 = j13;
                    et5Var = et5Var3;
                } else {
                    et5Var = et5Var3;
                    j3 = j13;
                    long j14 = gt5Var2.n - gt5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                h07[] b2 = et5Var.b(gt5Var2, max);
                if (a != -1) {
                    ne4 ne4Var = et5Var.s;
                    if (ne4Var.a(ne4Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        gt5 gt5Var3 = gt5Var2;
                        et5Var.s.b(j10, j11, j3, list, b2);
                        int m = et5Var.s.m();
                        boolean z11 = a == m;
                        b = bu5VarArr[m].b();
                        ft5 ft5Var = et5Var.h;
                        String str2 = (ft5Var == null && ft5Var.k) ? bu5VarArr[m].d : null;
                        if (hh3Var.g(b)) {
                            tzVar2.d = b;
                            et5Var.q = b;
                            bb7Var = bb7Var2;
                            tzVar = tzVar2;
                        } else {
                            qt5 b3 = hh3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            et5Var.r = b3.c;
                            et5Var.t = b3.o ? j2 : (j16 + b3.u) - hh3Var.P;
                            long j17 = j16 - hh3Var.P;
                            z05 z05Var3 = z05Var;
                            et5 et5Var4 = et5Var;
                            Pair e = et5Var4.e(gt5Var3, z11, b3, j17, j15);
                            boolean z12 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z11 || z12 || gt5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = et5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = bu5VarArr[a].b();
                                    b3 = hh3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - hh3Var.P;
                                    Pair e2 = et5Var4.e(gt5Var3, false, b3, j18, j15);
                                    gt5Var = gt5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    et5Var2 = et5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z13 = b3.c;
                                    j5 = b3.k;
                                    b16 b16Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = bu5VarArr[a].b();
                                        gh3Var = (gh3) hh3Var.d.get(b4);
                                        if (gh3Var != null) {
                                            HashMap hashMap = gh3Var.b;
                                            alf.q(hashMap.containsKey(b4));
                                            fh3 fh3Var = (fh3) hashMap.get(b4);
                                            fh3Var.getClass();
                                            fh3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        et5Var2.o = new fk0();
                                        bb7Var = bb7Var2;
                                        tzVar = tzVar2;
                                    } else {
                                        dt5 f2 = et5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            tzVar = tzVar2;
                                            if (!b3.o) {
                                                tzVar.d = b;
                                                et5Var2.q = b;
                                            } else if (z10 || b16Var.isEmpty()) {
                                                tzVar.b = true;
                                            } else {
                                                f2 = new dt5((ot5) xef.c(b16Var), (j5 + b16Var.size()) - 1, -1);
                                            }
                                            bb7Var = bb7Var2;
                                        } else {
                                            tzVar = tzVar2;
                                        }
                                        boolean z14 = f2.d;
                                        ot5 ot5Var = f2.a;
                                        et5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        nt5 nt5Var2 = ot5Var.b;
                                        long j19 = ot5Var.e;
                                        Uri d = (nt5Var2 == null || (str = nt5Var2.h) == null) ? null : brf.d(str3, str);
                                        at5 g = et5Var2.g(d, m, true);
                                        tzVar.c = g;
                                        if (g == null) {
                                            String str4 = ot5Var.h;
                                            Uri d2 = str4 == null ? null : brf.d(str3, str4);
                                            at5 g2 = et5Var2.g(d2, m, false);
                                            tzVar.c = g2;
                                            if (g2 == null) {
                                                boolean z15 = ot5Var instanceof lt5 ? ((lt5) ot5Var).x || (f2.c == 0 && z13) : z13;
                                                if (gt5Var == null) {
                                                    AtomicInteger atomicInteger = gt5.g0;
                                                } else if (!b.equals(gt5Var.y) || !gt5Var.b0) {
                                                    long j20 = j4 + j19;
                                                    if (!z15 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z14) {
                                                            dh3 dh3Var = et5Var2.a;
                                                            mc3 mc3Var4 = et5Var2.b;
                                                            ix4 ix4Var = et5Var2.f[m];
                                                            List list4 = et5Var2.j;
                                                            int o = et5Var2.s.o();
                                                            Object r = et5Var2.s.r();
                                                            boolean z16 = et5Var2.m;
                                                            eg9 eg9Var = et5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) z05Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) z05Var3.get(d);
                                                            jx8 jx8Var2 = et5Var2.l;
                                                            AtomicInteger atomicInteger2 = gt5.g0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = brf.d(str3, ot5Var.a);
                                                            bb7Var = bb7Var2;
                                                            long j21 = ot5Var.r;
                                                            long j22 = ot5Var.s;
                                                            int i = !z14 ? 8 : 0;
                                                            alf.l(d3, "The uri must be set.");
                                                            sc3 sc3Var2 = new sc3(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = ot5Var.n;
                                                                str5.getClass();
                                                                bArr2 = gt5.e(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                mc3Var = new qb(mc3Var4, bArr, bArr2);
                                                            } else {
                                                                mc3Var = mc3Var4;
                                                            }
                                                            nt5Var = ot5Var.b;
                                                            if (nt5Var == null) {
                                                                boolean z17 = bArr4 != null;
                                                                if (z17) {
                                                                    String str6 = nt5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = gt5.e(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z18 = z17;
                                                                Uri d4 = brf.d(str3, nt5Var.a);
                                                                jx8Var = jx8Var2;
                                                                long j23 = nt5Var.r;
                                                                long j24 = nt5Var.s;
                                                                alf.l(d4, "The uri must be set.");
                                                                sc3 sc3Var3 = new sc3(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    mc3Var3 = new qb(mc3Var4, bArr4, bArr3);
                                                                } else {
                                                                    mc3Var3 = mc3Var4;
                                                                }
                                                                mc3Var2 = mc3Var3;
                                                                z4 = z18;
                                                                sc3Var = sc3Var3;
                                                            } else {
                                                                jx8Var = jx8Var2;
                                                                sc3Var = null;
                                                                mc3Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + ot5Var.c;
                                                            int i2 = b3.j + ot5Var.d;
                                                            if (gt5Var == null) {
                                                                sc3 sc3Var4 = gt5Var.K;
                                                                boolean z19 = sc3Var == sc3Var4 || (sc3Var != null && sc3Var4 != null && sc3Var.a.equals(sc3Var4.a) && sc3Var.e == sc3Var4.e);
                                                                boolean z20 = b.equals(gt5Var.y) && gt5Var.b0;
                                                                hy5Var = gt5Var.S;
                                                                ye8Var = gt5Var.T;
                                                                q61Var = (z19 && z20 && !gt5Var.d0 && gt5Var.x == i2) ? gt5Var.W : null;
                                                            } else {
                                                                hy5Var = new hy5(null);
                                                                ye8Var = new ye8(10);
                                                                q61Var = null;
                                                            }
                                                            hy5 hy5Var2 = hy5Var;
                                                            ye8 ye8Var2 = ye8Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z21 = !z14;
                                                            boolean z22 = ot5Var.w;
                                                            SparseArray sparseArray = (SparseArray) eg9Var.b;
                                                            udcVar = (udc) sparseArray.get(i2);
                                                            if (udcVar == null) {
                                                                udcVar = new udc(9223372036854775806L);
                                                                sparseArray.put(i2, udcVar);
                                                            }
                                                            tzVar.c = new gt5(dh3Var, mc3Var, sc3Var2, ix4Var, z3, mc3Var2, sc3Var, z4, b, list4, o, r, j25, j26, j27, i3, z21, i2, z22, z16, udcVar, ot5Var.f, q61Var, hy5Var2, ye8Var2, z2, z15, jx8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                dh3 dh3Var2 = et5Var2.a;
                                                mc3 mc3Var42 = et5Var2.b;
                                                ix4 ix4Var2 = et5Var2.f[m];
                                                List list42 = et5Var2.j;
                                                int o2 = et5Var2.s.o();
                                                Object r2 = et5Var2.s.r();
                                                boolean z162 = et5Var2.m;
                                                eg9 eg9Var2 = et5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                jx8 jx8Var22 = et5Var2.l;
                                                AtomicInteger atomicInteger22 = gt5.g0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = brf.d(str3, ot5Var.a);
                                                bb7Var = bb7Var2;
                                                long j212 = ot5Var.r;
                                                long j222 = ot5Var.s;
                                                if (!z14) {
                                                }
                                                alf.l(d32, "The uri must be set.");
                                                sc3 sc3Var22 = new sc3(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                nt5Var = ot5Var.b;
                                                if (nt5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + ot5Var.c;
                                                int i22 = b3.j + ot5Var.d;
                                                if (gt5Var == null) {
                                                }
                                                hy5 hy5Var22 = hy5Var;
                                                ye8 ye8Var22 = ye8Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z212 = !z14;
                                                boolean z222 = ot5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) eg9Var2.b;
                                                udcVar = (udc) sparseArray2.get(i22);
                                                if (udcVar == null) {
                                                }
                                                tzVar.c = new gt5(dh3Var2, mc3Var, sc3Var22, ix4Var2, z3, mc3Var2, sc3Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z212, i22, z222, z162, udcVar, ot5Var.f, q61Var, hy5Var22, ye8Var22, z2, z15, jx8Var, str2);
                                            }
                                        }
                                        bb7Var = bb7Var2;
                                    }
                                }
                            }
                            gt5Var = gt5Var3;
                            et5Var2 = et5Var4;
                            String str32 = b3.a;
                            boolean z132 = b3.c;
                            j5 = b3.k;
                            b16 b16Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = bu5VarArr[a].b();
                                gh3Var = (gh3) hh3Var.d.get(b42);
                                if (gh3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = tzVar.b;
                        hm2Var = (hm2) tzVar.c;
                        Uri uri = (Uri) tzVar.d;
                        if (hm2Var != null) {
                            long j28 = this.o0;
                            if (j28 != Long.MIN_VALUE && hm2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (hm2Var == null) {
                                            if (uri == null || (gh3Var2 = (gh3) ((ht5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            gh3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (hm2Var instanceof gt5) {
                                            gt5 gt5Var4 = (gt5) hm2Var;
                                            ArrayList arrayList = this.H;
                                            if (!arrayList.isEmpty()) {
                                                if (!z().g()) {
                                                    y(arrayList.size() - 1);
                                                }
                                                if (gt5Var4.H && gt5Var4.f0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((gt5) arrayList.get(size)).h;
                                                        long j30 = gt5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && j(size)) {
                                                            y(size);
                                                            gt5Var4.f0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.s0 = gt5Var4;
                                            this.Z = gt5Var4.d;
                                            this.k0 = j2;
                                            arrayList.add(gt5Var4);
                                            z06 p = b16.p();
                                            for (fu5 fu5Var3 : this.P) {
                                                p.c(Integer.valueOf(fu5Var3.z()));
                                            }
                                            zq9 g3 = p.g();
                                            gt5Var4.X = this;
                                            gt5Var4.c0 = g3;
                                            for (fu5 fu5Var4 : this.P) {
                                                fu5Var4.getClass();
                                                fu5Var4.F = gt5Var4.w;
                                                if (gt5Var4.f0) {
                                                    fu5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.O = hm2Var;
                                        bb7Var.C0(hm2Var, this, this.r.e(hm2Var.c));
                                        return true;
                                    }
                                    j6 = j2;
                                }
                                this.k0 = j6;
                                this.n0 = true;
                                return true;
                            }
                        }
                        z6 = false;
                        if (z5) {
                        }
                        this.k0 = j6;
                        this.n0 = true;
                        return true;
                    }
                }
                z = false;
                long j152 = max;
                gt5 gt5Var32 = gt5Var2;
                et5Var.s.b(j10, j11, j3, list, b2);
                int m2 = et5Var.s.m();
                if (a == m2) {
                }
                b = bu5VarArr[m2].b();
                ft5 ft5Var2 = et5Var.h;
                if (ft5Var2 == null) {
                }
                if (hh3Var.g(b)) {
                }
                z5 = tzVar.b;
                hm2Var = (hm2) tzVar.c;
                Uri uri2 = (Uri) tzVar.d;
                if (hm2Var != null) {
                }
                z6 = false;
                if (z5) {
                }
                this.k0 = j6;
                this.n0 = true;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tn6
    public final void u(wn6 wn6Var, long j, long j2) {
        hm2 hm2Var = (hm2) wn6Var;
        this.O = null;
        if (hm2Var instanceof at5) {
            at5 at5Var = (at5) hm2Var;
            byte[] bArr = at5Var.s;
            et5 et5Var = this.d;
            et5Var.n = bArr;
            ei3 ei3Var = et5Var.k;
            Uri uri = at5Var.b.a;
            byte[] bArr2 = at5Var.x;
            bArr2.getClass();
            z05 z05Var = (z05) ei3Var.a;
            uri.getClass();
        }
        qn6 qn6Var = new qn6(hm2Var.a, hm2Var.b, j);
        qlb qlbVar = hm2Var.r;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        this.r.getClass();
        this.w.r(rn6Var, hm2Var.c, this.b, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n);
        if (this.X) {
            this.c.R(this);
            return;
        }
        eo6 eo6Var = new eo6();
        eo6Var.a = this.j0;
        t(new fo6(eo6Var));
    }

    @Override // zqa
    public final long v() {
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.k0;
        }
        long j = this.j0;
        gt5 z = z();
        if (!z.b0) {
            ArrayList arrayList = this.H;
            z = arrayList.size() > 1 ? (gt5) y50.g(2, arrayList) : null;
        }
        if (z != null) {
            j = Math.max(j, z.n);
        }
        if (this.W) {
            for (fu5 fu5Var : this.P) {
                j = Math.max(j, fu5Var.s());
            }
        }
        return j;
    }

    @Override // zqa
    public final void w(long j) {
        bb7 bb7Var = this.s;
        if (bb7Var.Y() || B()) {
            return;
        }
        boolean d0 = bb7Var.d0();
        et5 et5Var = this.d;
        ArrayList arrayList = this.H;
        List list = this.I;
        if (d0) {
            hm2 hm2Var = this.O;
            hm2Var.getClass();
            if (!(hm2Var instanceof gt5) || j(arrayList.size() - 1)) {
                long j2 = this.o0;
                if (j2 == Long.MIN_VALUE || hm2Var.h < j2) {
                    if (!(et5Var.o == null ? et5Var.s.g(j, hm2Var, list) : false)) {
                        return;
                    }
                }
                bb7Var.p();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && et5Var.c((gt5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            y(size);
        }
        int min = Math.min(arrayList.size(), (et5Var.o != null || et5Var.s.length() < 2) ? list.size() : et5Var.s.k(j, list));
        if (this.o0 != Long.MIN_VALUE) {
            while (min > 0 && ((gt5) arrayList.get(min - 1)).h >= this.o0) {
                min--;
                r2 = true;
            }
        }
        if (min < arrayList.size()) {
            y(min);
        }
        if (r2) {
            this.k0 = -9223372036854775807L;
            this.n0 = true;
        }
    }

    public final void y(int i) {
        ArrayList arrayList;
        alf.q(!this.s.d0());
        while (true) {
            arrayList = this.H;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (j(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = z().n;
        gt5 gt5Var = (gt5) arrayList.get(i);
        ayc.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(gt5Var.f(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, gt5Var.h);
        } else {
            ((gt5) xef.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.B(gt5Var.h, this.U, j);
    }

    public final gt5 z() {
        return (gt5) y50.g(1, this.H);
    }

    @Override // vf4
    public final void A1(iha ihaVar) {
    }
}
