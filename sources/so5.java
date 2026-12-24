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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class so5 implements sh6, wh6, hja, bb4, q3a {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final po5 G;
    public final po5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public bk2 L;
    public ro5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public qo5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public is4 W;
    public is4 X;
    public boolean Y;
    public tec Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final pr4 c;
    public int c0;
    public final qn5 d;
    public boolean d0;
    public final ue3 e;
    public boolean[] e0;
    public final is4 f;
    public boolean[] f0;
    public long g0;
    public final qu3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final nu3 n;
    public long n0;
    public iu3 o0;
    public sn5 p0;
    public final llf r;
    public final b57 s;
    public final kq w;
    public final boolean x;
    public final oy y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [po5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [po5] */
    public so5(String str, int i, pr4 pr4Var, qn5 qn5Var, Map map, ue3 ue3Var, long j, is4 is4Var, qu3 qu3Var, nu3 nu3Var, llf llfVar, kq kqVar, int i2, ok9 ok9Var) {
        this.a = str;
        this.b = i;
        this.c = pr4Var;
        this.d = qn5Var;
        this.K = map;
        this.e = ue3Var;
        this.f = is4Var;
        this.h = qu3Var;
        this.n = nu3Var;
        this.r = llfVar;
        this.w = kqVar;
        this.x = i2;
        this.s = ok9Var != null ? new b57((Object) ok9Var, (byte) 5) : new b57("Loader:HlsSampleStreamWrapper");
        oy oyVar = new oy();
        oyVar.c = null;
        final byte b = 0;
        oyVar.b = false;
        oyVar.d = null;
        this.y = oyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new ro5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: po5
            public final /* synthetic */ so5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                so5 so5Var = this.b;
                switch (b2) {
                    case 0:
                        so5Var.C();
                        break;
                    default:
                        for (ro5 ro5Var : so5Var.M) {
                            ro5Var.K(so5Var.l0);
                        }
                        so5Var.T = true;
                        so5Var.C();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: po5
            public final /* synthetic */ so5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                so5 so5Var = this.b;
                switch (b22) {
                    case 0:
                        so5Var.C();
                        break;
                    default:
                        for (ro5 ro5Var : so5Var.M) {
                            ro5Var.K(so5Var.l0);
                        }
                        so5Var.T = true;
                        so5Var.C();
                        break;
                }
            }
        };
        this.I = spc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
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

    public static sr3 o(int i, int i2) {
        rtd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new sr3();
    }

    public static is4 x(is4 is4Var, is4 is4Var2, boolean z) {
        String b;
        if (is4Var == null) {
            return is4Var2;
        }
        String str = is4Var.l;
        String str2 = is4Var2.t;
        int h = yn7.h(str2);
        if (spc.v(h, str) == 1) {
            b = spc.w(h, str);
            str2 = yn7.d(b);
        } else {
            b = yn7.b(str, str2);
        }
        is4Var2.o = is4Var.o;
        is4Var2.p = is4Var.p;
        is4Var2.q = is4Var.q;
        is4Var2.r = is4Var.r;
        hs4 a = is4Var2.a();
        a.a = is4Var.a;
        a.b = is4Var.b;
        a.c = lv5.q(is4Var.c);
        a.d = is4Var.d;
        a.e = is4Var.e;
        a.f = is4Var.f;
        a.i = z ? is4Var.i : -1;
        a.j = z ? is4Var.j : -1;
        a.k = b;
        a.q = is4Var.q;
        a.o = is4Var.p;
        a.n = is4Var.o;
        a.p = is4Var.r;
        if (h == 2) {
            a.z = is4Var.A;
            a.A = is4Var.B;
            a.a(is4Var.F);
        }
        if (str2 != null) {
            a.s = yn7.n(str2);
        }
        int i = is4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        pn7 pn7Var = is4Var.m;
        if (pn7Var != null) {
            pn7 pn7Var2 = is4Var2.m;
            if (pn7Var2 != null) {
                pn7Var = pn7Var2.b(pn7Var);
            }
            a.l = pn7Var;
        }
        return new is4(a);
    }

    public final boolean B() {
        return this.h0 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() {
        int i;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (ro5 ro5Var : this.M) {
                if (ro5Var.y() == null) {
                    return;
                }
            }
            tec tecVar = this.Z;
            if (tecVar != null) {
                int i3 = tecVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        ro5[] ro5VarArr = this.M;
                        if (i5 < ro5VarArr.length) {
                            is4 y = ro5VarArr[i5].y();
                            y.getClass();
                            is4 is4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = is4Var.t;
                            int h = yn7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == is4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == yn7.h(str2)) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                    this.b0[i4] = i5;
                }
                ArrayList arrayList = this.J;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((oo5) obj).b();
                }
                return;
            }
            int length = this.M.length;
            int i6 = 0;
            int i7 = -1;
            int i8 = -2;
            while (true) {
                int i9 = 1;
                if (i6 >= length) {
                    break;
                }
                is4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (yn7.m(str3)) {
                    i9 = 2;
                } else if (!yn7.i(str3)) {
                    i9 = yn7.l(str3) ? 3 : -2;
                }
                if (A(i9) > A(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            sec secVar = this.d.i;
            int i10 = secVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            sec[] secVarArr = new sec[length];
            int i12 = 0;
            while (i12 < length) {
                is4 y3 = this.M[i12].y();
                y3.getClass();
                is4 is4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    is4[] is4VarArr = new is4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        is4 is4Var3 = secVar.d[i13];
                        if (i8 == 1 && is4Var2 != null) {
                            is4Var3 = is4Var3.d(is4Var2);
                        }
                        is4VarArr[i13] = i10 == 1 ? y3.d(is4Var3) : x(is4Var3, y3, true);
                    }
                    secVarArr[i12] = new sec(str4, is4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !yn7.i(y3.t)) {
                        is4Var2 = null;
                    }
                    StringBuilder m = o40.m(str4, ":muxed:");
                    m.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = m.toString();
                    i = 0;
                    hs4 a = x(is4Var2, y3, false).a();
                    a.m = str4;
                    secVarArr[i12] = new sec(sb, new is4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = r(secVarArr);
            vaf.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.w();
        }
    }

    public final void D() {
        this.s.f();
        qn5 qn5Var = this.d;
        ti0 ti0Var = qn5Var.o;
        if (ti0Var != null) {
            throw ti0Var;
        }
        Uri uri = qn5Var.p;
        if (uri == null || !uri.equals(qn5Var.q)) {
            return;
        }
        qn5Var.g.j(qn5Var.p);
    }

    public final void E(sec[] secVarArr, int... iArr) {
        this.Z = r(secVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new ya5(this.c, (byte) 16));
        this.U = true;
    }

    public final void F() {
        for (ro5 ro5Var : this.M) {
            ro5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean G(long j, boolean z) {
        sn5 sn5Var;
        int i;
        boolean J;
        this.g0 = j;
        if (B()) {
            this.h0 = j;
            return true;
        }
        boolean z2 = this.d.r;
        ArrayList arrayList = this.E;
        if (z2) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                sn5Var = (sn5) arrayList.get(i2);
                if (sn5Var.h == j) {
                    break;
                }
            }
        }
        sn5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                ro5 ro5Var = this.M[i];
                if (sn5Var != null) {
                    J = ro5Var.I(sn5Var.g(i));
                } else {
                    long h = h();
                    J = ro5Var.J(j, h == Long.MIN_VALUE || j < h);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        b57 b57Var = this.s;
        if (!b57Var.a0()) {
            b57Var.d = null;
            F();
            return true;
        }
        if (this.T) {
            for (ro5 ro5Var2 : this.M) {
                ro5Var2.l();
            }
        }
        b57Var.n();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013a  */
    @Override // sh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final th6 K(vh6 vh6Var, long j, long j2, IOException iOException, int i) {
        nh6 nh6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        th6 th6Var;
        boolean a2;
        int i2;
        bk2 bk2Var = (bk2) vh6Var;
        qn5 qn5Var = this.d;
        rn5 rn5Var = qn5Var.h;
        boolean z3 = bk2Var instanceof sn5;
        if (z3 && !((sn5) bk2Var).h() && (iOException instanceof kp5) && ((i2 = ((kp5) iOException).c) == 410 || i2 == 404)) {
            return b57.x;
        }
        long j4 = bk2Var.r.b;
        ph6 ph6Var = new ph6(bk2Var.a, bk2Var.b, j);
        udb udbVar = bk2Var.r;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = j4;
        qh6 qh6Var = new qh6(ph6Var);
        spc.i0(bk2Var.h);
        spc.i0(bk2Var.n);
        qd qdVar = new qd((Object) iOException, i, (byte) 7);
        boolean z4 = bk2Var instanceof sn5;
        if (z4) {
            nh6Var = qn5Var.a(((sn5) bk2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = qn5Var.s.length();
            boolean z5 = rn5Var != null && rn5Var.k;
            nh6Var = new nh6(z5, 1, 0, length, qn5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        oh6 u3 = llf.u3(nh6Var, qdVar);
        if (u3 != null) {
            byte b = u3.a;
            if (rn5Var == null || !rn5Var.k) {
                rn5Var = null;
            }
            int i3 = u3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (rn5Var != null) {
                    qn5Var.s.f();
                    a = rn5Var.a(j5);
                } else if (z4) {
                    de3 de3Var = qn5Var.g;
                    Uri uri = ((sn5) bk2Var).y;
                    ce3 ce3Var = (ce3) de3Var.d.get(uri);
                    a = ce3Var != null ? ce3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    cub.b(nu9.k(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = qn5Var.i.a(bk2Var.d);
                if (a3 != -1 && (u = qn5Var.s.u(a3)) != -1) {
                    a = qn5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long w3 = llf.w3(qdVar);
                th6Var = w3 != -9223372036854775807L ? new th6(0, w3) : b57.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    vaf.p(((sn5) ho4.l(1, arrayList)) == bk2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((sn5) t4f.b(arrayList)).a0 = true;
                    }
                }
                th6Var = b57.y;
            }
            th6 th6Var2 = th6Var;
            a2 = th6Var2.a();
            this.w.s(qh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    di6 di6Var = new di6();
                    di6Var.a = this.g0;
                    t(new ei6(di6Var));
                    return th6Var2;
                }
                this.c.f(this);
            }
            return th6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        th6 th6Var22 = th6Var;
        a2 = th6Var22.a();
        this.w.s(qh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return th6Var22;
    }

    @Override // q3a
    public final void a() {
        this.I.post(this.G);
    }

    @Override // wh6
    public final void b() {
        for (ro5 ro5Var : this.M) {
            ro5Var.G(true);
            ku3 ku3Var = ro5Var.h;
            if (ku3Var != null) {
                ku3Var.c(ro5Var.e);
                ro5Var.h = null;
                ro5Var.g = null;
            }
        }
    }

    @Override // sh6
    public final void d(vh6 vh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) vh6Var;
        this.L = null;
        ph6 ph6Var = new ph6(bk2Var.a, bk2Var.b, j);
        udb udbVar = bk2Var.r;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        this.r.getClass();
        this.w.p(qh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (z) {
            return;
        }
        if (B() || this.V == 0) {
            F();
        }
        if (this.V > 0) {
            this.c.f(this);
        }
    }

    public final void f() {
        vaf.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override // hja
    public final boolean g() {
        return this.s.a0();
    }

    @Override // hja
    public final long h() {
        if (B()) {
            return this.h0;
        }
        if (this.k0) {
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
            ArrayList arrayList = this.E;
            if (i2 >= arrayList.size()) {
                sn5 sn5Var = (sn5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= sn5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((sn5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    @Override // bb4
    public final void j0() {
        this.m0 = true;
        this.I.post(this.H);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sh6
    public final void m(vh6 vh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) vh6Var;
        this.L = null;
        if (bk2Var instanceof mn5) {
            mn5 mn5Var = (mn5) bk2Var;
            byte[] bArr = mn5Var.s;
            qn5 qn5Var = this.d;
            qn5Var.n = bArr;
            zd3 zd3Var = qn5Var.k;
            Uri uri = mn5Var.b.a;
            byte[] bArr2 = mn5Var.x;
            bArr2.getClass();
            xv4 xv4Var = (xv4) zd3Var.a;
            uri.getClass();
        }
        ph6 ph6Var = new ph6(bk2Var.a, bk2Var.b, j);
        udb udbVar = bk2Var.r;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        this.r.getClass();
        this.w.r(qh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (this.U) {
            this.c.f(this);
            return;
        }
        di6 di6Var = new di6();
        di6Var.a = this.g0;
        t(new ei6(di6Var));
    }

    public final tec r(sec[] secVarArr) {
        for (int i = 0; i < secVarArr.length; i++) {
            sec secVar = secVarArr[i];
            is4[] is4VarArr = new is4[secVar.a];
            for (int i2 = 0; i2 < secVar.a; i2++) {
                is4 is4Var = secVar.d[i2];
                int v = this.h.v(is4Var);
                hs4 a = is4Var.a();
                a.W = v;
                is4VarArr[i2] = new is4(a);
            }
            secVarArr[i] = new sec(secVar.b, is4VarArr);
        }
        return new tec(secVarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [ro5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [ro5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [wec] */
    /* JADX WARN: Type inference failed for: r5v4, types: [r3a, ro5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [sr3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // bb4
    public final wec r0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            vaf.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.N[i3] = i;
                }
                r5 = this.N[i3] == i ? this.M[i3] : o(i, i2);
            }
        } else {
            int i4 = 0;
            while (true) {
                ?? r1 = this.M;
                if (i4 >= r1.length) {
                    break;
                }
                if (this.N[i4] == i) {
                    r5 = r1[i4];
                    break;
                }
                i4++;
            }
        }
        if (r5 == 0) {
            if (this.m0) {
                return o(i, i2);
            }
            int length = this.M.length;
            boolean z = i2 == 1 || i2 == 2;
            r5 = new ro5(this.e, this.h, this.n, this.K);
            r5.t = this.g0;
            if (z) {
                r5.L = this.o0;
                r5.C = true;
            }
            long j = this.n0;
            if (r5.I != j) {
                r5.I = j;
                r5.C = true;
            }
            if (this.p0 != null) {
                r5.F = r6.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            ro5[] ro5VarArr = this.M;
            String str = spc.a;
            ?? copyOf2 = Arrays.copyOf(ro5VarArr, ro5VarArr.length + 1);
            copyOf2[ro5VarArr.length] = r5;
            this.M = (ro5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.f0, i5);
            this.f0 = copyOf3;
            copyOf3[length] = z;
            this.d0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (A(i2) > A(this.R)) {
                this.S = length;
                this.R = i2;
            }
            this.e0 = Arrays.copyOf(this.e0, i5);
        }
        if (i2 != 5) {
            return r5;
        }
        qo5 qo5Var = this.Q;
        if (qo5Var != null) {
            return qo5Var;
        }
        qo5 qo5Var2 = new qo5(r5, this.x ? 1 : 0);
        this.Q = qo5Var2;
        return qo5Var2;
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
    @Override // hja
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(ei6 ei6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        ei6 ei6Var2;
        xv4 xv4Var;
        long j3;
        qn5 qn5Var;
        boolean z;
        Uri b;
        long j4;
        qn5 qn5Var2;
        sn5 sn5Var;
        long j5;
        oy oyVar;
        boolean z2;
        byte[] bArr;
        b57 b57Var;
        boolean z3;
        byte[] bArr2;
        x93 x93Var;
        zn5 zn5Var;
        vq8 vq8Var;
        da3 da3Var;
        x93 x93Var2;
        boolean z4;
        ts5 ts5Var;
        m88 m88Var;
        w41 w41Var;
        w5c w5cVar;
        byte[] bArr3;
        x93 x93Var3;
        String str;
        ce3 ce3Var;
        pn5 f;
        boolean z5;
        bk2 bk2Var;
        boolean z6;
        long j6;
        ce3 ce3Var2;
        if (!this.k0) {
            b57 b57Var2 = this.s;
            if (!b57Var2.a0() && !b57Var2.W()) {
                if (B()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (ro5 ro5Var : this.M) {
                        ro5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    sn5 z7 = z();
                    boolean z8 = z7.Y;
                    long j7 = z7.h;
                    if (z8 && z7.h()) {
                        long j8 = z7.b0;
                        max = j8 != -9223372036854775807L ? j7 + j8 : -9223372036854775807L;
                    } else {
                        max = Math.max(this.g0, j7);
                    }
                    long j9 = this.g0;
                    boolean z9 = this.T;
                    List list3 = this.F;
                    if (z9) {
                        for (ro5 ro5Var2 : this.M) {
                            j9 = Math.max(j9, ro5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                oy oyVar2 = this.y;
                oyVar2.c = null;
                oyVar2.b = false;
                oyVar2.d = null;
                boolean z10 = this.U || !list.isEmpty();
                qn5 qn5Var3 = this.d;
                xv4 xv4Var2 = (xv4) qn5Var3.k.a;
                no5[] no5VarArr = qn5Var3.e;
                de3 de3Var = qn5Var3.g;
                sn5 sn5Var2 = list.isEmpty() ? null : (sn5) t4f.b(list);
                if (sn5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    xv4Var = xv4Var2;
                    ei6Var2 = ei6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = qn5Var3.i.a(sn5Var2.d);
                    ei6Var2 = ei6Var;
                    xv4Var = xv4Var2;
                }
                long j10 = ei6Var2.a;
                long j11 = max - j10;
                long j12 = qn5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (sn5Var2 == null || qn5Var3.r) {
                    j3 = j13;
                    qn5Var = qn5Var3;
                } else {
                    qn5Var = qn5Var3;
                    j3 = j13;
                    long j14 = sn5Var2.n - sn5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                du6[] b2 = qn5Var.b(sn5Var2, max);
                if (a != -1) {
                    aa4 aa4Var = qn5Var.s;
                    if (aa4Var.a(aa4Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        sn5 sn5Var3 = sn5Var2;
                        qn5Var.s.b(j10, j11, j3, list, b2);
                        int m = qn5Var.s.m();
                        boolean z11 = a == m;
                        b = no5VarArr[m].b();
                        rn5 rn5Var = qn5Var.h;
                        String str2 = (rn5Var == null && rn5Var.k) ? no5VarArr[m].d : null;
                        if (de3Var.h(b)) {
                            oyVar2.d = b;
                            qn5Var.q = b;
                            b57Var = b57Var2;
                            oyVar = oyVar2;
                        } else {
                            co5 b3 = de3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            qn5Var.r = b3.c;
                            qn5Var.t = b3.o ? j2 : (j16 + b3.u) - de3Var.M;
                            long j17 = j16 - de3Var.M;
                            xv4 xv4Var3 = xv4Var;
                            qn5 qn5Var4 = qn5Var;
                            Pair e = qn5Var4.e(sn5Var3, z11, b3, j17, j15);
                            boolean z12 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z11 || z12 || sn5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = qn5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = no5VarArr[a].b();
                                    b3 = de3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - de3Var.M;
                                    Pair e2 = qn5Var4.e(sn5Var3, false, b3, j18, j15);
                                    sn5Var = sn5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    qn5Var2 = qn5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z13 = b3.c;
                                    j5 = b3.k;
                                    lv5 lv5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = no5VarArr[a].b();
                                        ce3Var = (ce3) de3Var.d.get(b4);
                                        if (ce3Var != null) {
                                            HashMap hashMap = ce3Var.b;
                                            vaf.p(hashMap.containsKey(b4));
                                            be3 be3Var = (be3) hashMap.get(b4);
                                            be3Var.getClass();
                                            be3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        qn5Var2.o = new ti0();
                                        b57Var = b57Var2;
                                        oyVar = oyVar2;
                                    } else {
                                        pn5 f2 = qn5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            oyVar = oyVar2;
                                            if (!b3.o) {
                                                oyVar.d = b;
                                                qn5Var2.q = b;
                                            } else if (z10 || lv5Var.isEmpty()) {
                                                oyVar.b = true;
                                            } else {
                                                f2 = new pn5((ao5) t4f.b(lv5Var), (j5 + lv5Var.size()) - 1, -1);
                                            }
                                            b57Var = b57Var2;
                                        } else {
                                            oyVar = oyVar2;
                                        }
                                        boolean z14 = f2.d;
                                        ao5 ao5Var = f2.a;
                                        qn5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        zn5 zn5Var2 = ao5Var.b;
                                        long j19 = ao5Var.e;
                                        Uri d = (zn5Var2 == null || (str = zn5Var2.h) == null) ? null : ygf.d(str3, str);
                                        mn5 g = qn5Var2.g(d, m, true);
                                        oyVar.c = g;
                                        if (g == null) {
                                            String str4 = ao5Var.h;
                                            Uri d2 = str4 == null ? null : ygf.d(str3, str4);
                                            mn5 g2 = qn5Var2.g(d2, m, false);
                                            oyVar.c = g2;
                                            if (g2 == null) {
                                                boolean z15 = ao5Var instanceof xn5 ? ((xn5) ao5Var).x || (f2.c == 0 && z13) : z13;
                                                if (sn5Var == null) {
                                                    AtomicInteger atomicInteger = sn5.d0;
                                                } else if (!b.equals(sn5Var.y) || !sn5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z15 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z14) {
                                                            yd3 yd3Var = qn5Var2.a;
                                                            x93 x93Var4 = qn5Var2.b;
                                                            is4 is4Var = qn5Var2.f[m];
                                                            List list4 = qn5Var2.j;
                                                            int o = qn5Var2.s.o();
                                                            Object r = qn5Var2.s.r();
                                                            boolean z16 = qn5Var2.m;
                                                            wh8 wh8Var = qn5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) xv4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) xv4Var3.get(d);
                                                            vq8 vq8Var2 = qn5Var2.l;
                                                            AtomicInteger atomicInteger2 = sn5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = ygf.d(str3, ao5Var.a);
                                                            b57Var = b57Var2;
                                                            long j21 = ao5Var.r;
                                                            long j22 = ao5Var.s;
                                                            int i = !z14 ? 8 : 0;
                                                            vaf.l(d3, "The uri must be set.");
                                                            da3 da3Var2 = new da3(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = ao5Var.n;
                                                                str5.getClass();
                                                                bArr2 = sn5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                x93Var = new qb(x93Var4, bArr, bArr2);
                                                            } else {
                                                                x93Var = x93Var4;
                                                            }
                                                            zn5Var = ao5Var.b;
                                                            if (zn5Var == null) {
                                                                boolean z17 = bArr4 != null;
                                                                if (z17) {
                                                                    String str6 = zn5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = sn5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z18 = z17;
                                                                Uri d4 = ygf.d(str3, zn5Var.a);
                                                                vq8Var = vq8Var2;
                                                                long j23 = zn5Var.r;
                                                                long j24 = zn5Var.s;
                                                                vaf.l(d4, "The uri must be set.");
                                                                da3 da3Var3 = new da3(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    x93Var3 = new qb(x93Var4, bArr4, bArr3);
                                                                } else {
                                                                    x93Var3 = x93Var4;
                                                                }
                                                                x93Var2 = x93Var3;
                                                                z4 = z18;
                                                                da3Var = da3Var3;
                                                            } else {
                                                                vq8Var = vq8Var2;
                                                                da3Var = null;
                                                                x93Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + ao5Var.c;
                                                            int i2 = b3.j + ao5Var.d;
                                                            if (sn5Var == null) {
                                                                da3 da3Var4 = sn5Var.H;
                                                                boolean z19 = da3Var == da3Var4 || (da3Var != null && da3Var4 != null && da3Var.a.equals(da3Var4.a) && da3Var.e == da3Var4.e);
                                                                boolean z20 = b.equals(sn5Var.y) && sn5Var.Y;
                                                                ts5Var = sn5Var.P;
                                                                m88Var = sn5Var.Q;
                                                                w41Var = (z19 && z20 && !sn5Var.a0 && sn5Var.x == i2) ? sn5Var.T : null;
                                                            } else {
                                                                ts5Var = new ts5(null);
                                                                m88Var = new m88(10);
                                                                w41Var = null;
                                                            }
                                                            ts5 ts5Var2 = ts5Var;
                                                            m88 m88Var2 = m88Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z21 = !z14;
                                                            boolean z22 = ao5Var.w;
                                                            SparseArray sparseArray = (SparseArray) wh8Var.b;
                                                            w5cVar = (w5c) sparseArray.get(i2);
                                                            if (w5cVar == null) {
                                                                w5cVar = new w5c(9223372036854775806L);
                                                                sparseArray.put(i2, w5cVar);
                                                            }
                                                            oyVar.c = new sn5(yd3Var, x93Var, da3Var2, is4Var, z3, x93Var2, da3Var, z4, b, list4, o, r, j25, j26, j27, i3, z21, i2, z22, z16, w5cVar, ao5Var.f, w41Var, ts5Var2, m88Var2, z2, z15, vq8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                yd3 yd3Var2 = qn5Var2.a;
                                                x93 x93Var42 = qn5Var2.b;
                                                is4 is4Var2 = qn5Var2.f[m];
                                                List list42 = qn5Var2.j;
                                                int o2 = qn5Var2.s.o();
                                                Object r2 = qn5Var2.s.r();
                                                boolean z162 = qn5Var2.m;
                                                wh8 wh8Var2 = qn5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                vq8 vq8Var22 = qn5Var2.l;
                                                AtomicInteger atomicInteger22 = sn5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = ygf.d(str3, ao5Var.a);
                                                b57Var = b57Var2;
                                                long j212 = ao5Var.r;
                                                long j222 = ao5Var.s;
                                                if (!z14) {
                                                }
                                                vaf.l(d32, "The uri must be set.");
                                                da3 da3Var22 = new da3(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                zn5Var = ao5Var.b;
                                                if (zn5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + ao5Var.c;
                                                int i22 = b3.j + ao5Var.d;
                                                if (sn5Var == null) {
                                                }
                                                ts5 ts5Var22 = ts5Var;
                                                m88 m88Var22 = m88Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z212 = !z14;
                                                boolean z222 = ao5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) wh8Var2.b;
                                                w5cVar = (w5c) sparseArray2.get(i22);
                                                if (w5cVar == null) {
                                                }
                                                oyVar.c = new sn5(yd3Var2, x93Var, da3Var22, is4Var2, z3, x93Var2, da3Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z212, i22, z222, z162, w5cVar, ao5Var.f, w41Var, ts5Var22, m88Var22, z2, z15, vq8Var, str2);
                                            }
                                        }
                                        b57Var = b57Var2;
                                    }
                                }
                            }
                            sn5Var = sn5Var3;
                            qn5Var2 = qn5Var4;
                            String str32 = b3.a;
                            boolean z132 = b3.c;
                            j5 = b3.k;
                            lv5 lv5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = no5VarArr[a].b();
                                ce3Var = (ce3) de3Var.d.get(b42);
                                if (ce3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = oyVar.b;
                        bk2Var = (bk2) oyVar.c;
                        Uri uri = (Uri) oyVar.d;
                        if (bk2Var != null) {
                            long j28 = this.l0;
                            if (j28 != Long.MIN_VALUE && bk2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (bk2Var == null) {
                                            if (uri == null || (ce3Var2 = (ce3) ((tn5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            ce3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (bk2Var instanceof sn5) {
                                            sn5 sn5Var4 = (sn5) bk2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!z().h()) {
                                                    y(arrayList.size() - 1);
                                                }
                                                if (sn5Var4.E && sn5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((sn5) arrayList.get(size)).h;
                                                        long j30 = sn5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && j(size)) {
                                                            y(size);
                                                            sn5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = sn5Var4;
                                            this.W = sn5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(sn5Var4);
                                            iv5 p = lv5.p();
                                            for (ro5 ro5Var3 : this.M) {
                                                p.c(Integer.valueOf(ro5Var3.z()));
                                            }
                                            gk9 f3 = p.f();
                                            sn5Var4.U = this;
                                            sn5Var4.Z = f3;
                                            for (ro5 ro5Var4 : this.M) {
                                                ro5Var4.getClass();
                                                ro5Var4.F = sn5Var4.w;
                                                if (sn5Var4.c0) {
                                                    ro5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = bk2Var;
                                        b57Var.x0(bk2Var, this, this.r.v3(bk2Var.c));
                                        return true;
                                    }
                                    j6 = j2;
                                }
                                this.h0 = j6;
                                this.k0 = true;
                                return true;
                            }
                        }
                        z6 = false;
                        if (z5) {
                        }
                        this.h0 = j6;
                        this.k0 = true;
                        return true;
                    }
                }
                z = false;
                long j152 = max;
                sn5 sn5Var32 = sn5Var2;
                qn5Var.s.b(j10, j11, j3, list, b2);
                int m2 = qn5Var.s.m();
                if (a == m2) {
                }
                b = no5VarArr[m2].b();
                rn5 rn5Var2 = qn5Var.h;
                if (rn5Var2 == null) {
                }
                if (de3Var.h(b)) {
                }
                z5 = oyVar.b;
                bk2Var = (bk2) oyVar.c;
                Uri uri2 = (Uri) oyVar.d;
                if (bk2Var != null) {
                }
                z6 = false;
                if (z5) {
                }
                this.h0 = j6;
                this.k0 = true;
                return true;
            }
        }
        return false;
    }

    @Override // sh6
    public final void u(vh6 vh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) vh6Var;
        ph6 ph6Var = new ph6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            udb udbVar = bk2Var.r;
            ph6Var.d = udbVar.c;
            ph6Var.e = udbVar.d;
            ph6Var.f = j2;
            ph6Var.g = udbVar.b;
        }
        this.w.v(new qh6(ph6Var), bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
    }

    @Override // hja
    public final long v() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.h0;
        }
        long j = this.g0;
        sn5 z = z();
        if (!z.Y) {
            ArrayList arrayList = this.E;
            z = arrayList.size() > 1 ? (sn5) o40.h(2, arrayList) : null;
        }
        if (z != null) {
            j = Math.max(j, z.n);
        }
        if (this.T) {
            for (ro5 ro5Var : this.M) {
                j = Math.max(j, ro5Var.s());
            }
        }
        return j;
    }

    @Override // hja
    public final void w(long j) {
        b57 b57Var = this.s;
        if (b57Var.W() || B()) {
            return;
        }
        boolean a0 = b57Var.a0();
        qn5 qn5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (a0) {
            bk2 bk2Var = this.L;
            bk2Var.getClass();
            if (!(bk2Var instanceof sn5) || j(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || bk2Var.h < j2) {
                    if (!(qn5Var.o == null ? qn5Var.s.g(j, bk2Var, list) : false)) {
                        return;
                    }
                }
                b57Var.n();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && qn5Var.c((sn5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            y(size);
        }
        int min = Math.min(arrayList.size(), (qn5Var.o != null || qn5Var.s.length() < 2) ? list.size() : qn5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((sn5) arrayList.get(min - 1)).h >= this.l0) {
                min--;
                r2 = true;
            }
        }
        if (min < arrayList.size()) {
            y(min);
        }
        if (r2) {
            this.h0 = -9223372036854775807L;
            this.k0 = true;
        }
    }

    public final void y(int i) {
        ArrayList arrayList;
        vaf.p(!this.s.a0());
        while (true) {
            arrayList = this.E;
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
        sn5 sn5Var = (sn5) arrayList.get(i);
        spc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(sn5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, sn5Var.h);
        } else {
            ((sn5) t4f.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(sn5Var.h, this.R, j);
    }

    public final sn5 z() {
        return (sn5) o40.h(1, this.E);
    }

    @Override // bb4
    public final void u0(v9a v9aVar) {
    }
}
