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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ij5 implements ub6, yb6, o7a, g84, ps9 {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final fj5 J;
    public final fj5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public eh2 O;
    public hj5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public gj5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public wo4 Z;
    public final String a;
    public wo4 a0;
    public final byte b;
    public boolean b0;
    public final se3 c;
    public m8f c0;
    public final gi5 d;
    public Set d0;
    public final qg2 e;
    public int[] e0;
    public final wo4 f;
    public int f0;
    public boolean g0;
    public final fs3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final cs3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final kfi r;
    public xr3 r0;
    public final yy6 s;
    public ii5 s0;
    public final yq w;
    public final boolean x;
    public final xy y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [fj5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [fj5] */
    public ij5(String str, int i, se3 se3Var, gi5 gi5Var, Map map, qg2 qg2Var, long j, wo4 wo4Var, fs3 fs3Var, cs3 cs3Var, kfi kfiVar, yq yqVar, int i2, la9 la9Var) {
        this.a = str;
        this.b = i;
        this.c = se3Var;
        this.d = gi5Var;
        this.N = map;
        this.e = qg2Var;
        this.f = wo4Var;
        this.h = fs3Var;
        this.n = cs3Var;
        this.r = kfiVar;
        this.w = yqVar;
        this.x = i2;
        this.s = la9Var != null ? new yy6((Object) la9Var, (byte) 5) : new yy6("Loader:HlsSampleStreamWrapper");
        xy xyVar = new xy();
        xyVar.c = null;
        final byte b = 0;
        xyVar.b = false;
        xyVar.d = null;
        this.y = xyVar;
        this.Q = new int[0];
        Set set = t0;
        this.R = new HashSet(set.size());
        this.S = new SparseIntArray(set.size());
        this.P = new hj5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) { // from class: fj5
            public final /* synthetic */ ij5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ij5 ij5Var = this.b;
                switch (b2) {
                    case 0:
                        ij5Var.B();
                        break;
                    default:
                        for (hj5 hj5Var : ij5Var.P) {
                            hj5Var.K(ij5Var.o0);
                        }
                        ij5Var.W = true;
                        ij5Var.B();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new Runnable(this) { // from class: fj5
            public final /* synthetic */ ij5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                ij5 ij5Var = this.b;
                switch (b22) {
                    case 0:
                        ij5Var.B();
                        break;
                    default:
                        for (hj5 hj5Var : ij5Var.P) {
                            hj5Var.K(ij5Var.o0);
                        }
                        ij5Var.W = true;
                        ij5Var.B();
                        break;
                }
            }
        };
        this.L = ojf.r(null);
        this.j0 = j;
        this.k0 = j;
        this.o0 = Long.MIN_VALUE;
    }

    public static gp3 n(int i, int i2) {
        dog.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new gp3();
    }

    public static wo4 w(wo4 wo4Var, wo4 wo4Var2, boolean z) {
        String b;
        if (wo4Var == null) {
            return wo4Var2;
        }
        String str = wo4Var.l;
        String str2 = wo4Var2.t;
        int h = ch7.h(str2);
        if (ojf.x(h, str) == 1) {
            b = ojf.y(h, str);
            str2 = ch7.d(b);
        } else {
            b = ch7.b(str, str2);
        }
        wo4Var2.o = wo4Var.o;
        wo4Var2.p = wo4Var.p;
        wo4Var2.q = wo4Var.q;
        wo4Var2.r = wo4Var.r;
        vo4 a = wo4Var2.a();
        a.a = wo4Var.a;
        a.b = wo4Var.b;
        a.c = xp5.q(wo4Var.c);
        a.d = wo4Var.d;
        a.e = wo4Var.e;
        a.f = wo4Var.f;
        a.i = z ? wo4Var.i : -1;
        a.j = z ? wo4Var.j : -1;
        a.k = b;
        a.q = wo4Var.q;
        a.o = wo4Var.p;
        a.n = wo4Var.o;
        a.p = wo4Var.r;
        if (h == 2) {
            a.z = wo4Var.A;
            a.A = wo4Var.B;
            a.a(wo4Var.F);
        }
        if (str2 != null) {
            a.s = ch7.n(str2);
        }
        int i = wo4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        tg7 tg7Var = wo4Var.m;
        if (tg7Var != null) {
            tg7 tg7Var2 = wo4Var2.m;
            if (tg7Var2 != null) {
                tg7Var = tg7Var2.b(tg7Var);
            }
            a.l = tg7Var;
        }
        return new wo4(a);
    }

    public static int z(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public final boolean A() {
        return this.k0 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B() {
        int i;
        if (!this.b0 && this.e0 == null && this.W) {
            int i2 = 0;
            for (hj5 hj5Var : this.P) {
                if (hj5Var.y() == null) {
                    return;
                }
            }
            m8f m8fVar = this.c0;
            if (m8fVar != null) {
                int i3 = m8fVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        hj5[] hj5VarArr = this.P;
                        if (i5 < hj5VarArr.length) {
                            wo4 y = hj5VarArr[i5].y();
                            y.getClass();
                            wo4 wo4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = wo4Var.t;
                            int h = ch7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == wo4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == ch7.h(str2)) {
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
                    ((ej5) obj).b();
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
                wo4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (ch7.m(str3)) {
                    i9 = 2;
                } else if (!ch7.i(str3)) {
                    i9 = ch7.l(str3) ? 3 : -2;
                }
                if (z(i9) > z(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            l8f l8fVar = this.d.i;
            int i10 = l8fVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            l8f[] l8fVarArr = new l8f[length];
            int i12 = 0;
            while (i12 < length) {
                wo4 y3 = this.P[i12].y();
                y3.getClass();
                wo4 wo4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    wo4[] wo4VarArr = new wo4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        wo4 wo4Var3 = l8fVar.d[i13];
                        if (i8 == 1 && wo4Var2 != null) {
                            wo4Var3 = wo4Var3.e(wo4Var2);
                        }
                        wo4VarArr[i13] = i10 == 1 ? y3.e(wo4Var3) : w(wo4Var3, y3, true);
                    }
                    l8fVarArr[i12] = new l8f(str4, wo4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !ch7.i(y3.t)) {
                        wo4Var2 = null;
                    }
                    StringBuilder l = b50.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    vo4 a = w(wo4Var2, y3, false).a();
                    a.m = str4;
                    l8fVarArr[i12] = new l8f(sb, new wo4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = o(l8fVarArr);
            d7i.q(this.d0 == null ? 1 : i14);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.q0();
        }
    }

    public final void C() {
        this.s.e();
        gi5 gi5Var = this.d;
        cj0 cj0Var = gi5Var.o;
        if (cj0Var != null) {
            throw cj0Var;
        }
        Uri uri = gi5Var.p;
        if (uri == null || !uri.equals(gi5Var.q)) {
            return;
        }
        gi5Var.g.i(gi5Var.p);
    }

    public final void D(l8f[] l8fVarArr, int... iArr) {
        this.c0 = o(l8fVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new c55(this.c, (byte) 20));
        this.X = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [hj5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [hj5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [p8f] */
    /* JADX WARN: Type inference failed for: r5v4, types: [hj5, qs9] */
    /* JADX WARN: Type inference failed for: r5v6, types: [gp3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // g84
    public final p8f D1(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            d7i.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.Q[i3] = i;
                }
                r5 = this.Q[i3] == i ? this.P[i3] : n(i, i2);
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
                return n(i, i2);
            }
            int length = this.P.length;
            boolean z = i2 == 1 || i2 == 2;
            r5 = new hj5(this.e, this.h, this.n, this.N);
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
            hj5[] hj5VarArr = this.P;
            String str = ojf.a;
            ?? copyOf2 = Arrays.copyOf(hj5VarArr, hj5VarArr.length + 1);
            copyOf2[hj5VarArr.length] = r5;
            this.P = (hj5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.i0, i5);
            this.i0 = copyOf3;
            copyOf3[length] = z;
            this.g0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (z(i2) > z(this.U)) {
                this.V = length;
                this.U = i2;
            }
            this.h0 = Arrays.copyOf(this.h0, i5);
        }
        if (i2 != 5) {
            return r5;
        }
        gj5 gj5Var = this.T;
        if (gj5Var != null) {
            return gj5Var;
        }
        gj5 gj5Var2 = new gj5(r5, this.x ? 1 : 0);
        this.T = gj5Var2;
        return gj5Var2;
    }

    public final void E() {
        for (hj5 hj5Var : this.P) {
            hj5Var.G(this.l0);
        }
        this.l0 = false;
    }

    public final boolean F(long j, boolean z) {
        ii5 ii5Var;
        int i;
        boolean J;
        this.j0 = j;
        if (A()) {
            this.k0 = j;
            return true;
        }
        boolean z2 = this.d.r;
        ArrayList arrayList = this.H;
        if (z2) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ii5Var = (ii5) arrayList.get(i2);
                if (ii5Var.h == j) {
                    break;
                }
            }
        }
        ii5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (0; i < length; i + 1) {
                hj5 hj5Var = this.P[i];
                if (ii5Var != null) {
                    J = hj5Var.I(ii5Var.g(i));
                } else {
                    long h = h();
                    J = hj5Var.J(j, h == Long.MIN_VALUE || j < h);
                }
                i = (J || (!this.i0[i] && this.g0)) ? i + 1 : 0;
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        yy6 yy6Var = this.s;
        if (!yy6Var.V()) {
            yy6Var.d = null;
            E();
            return true;
        }
        if (this.W) {
            for (hj5 hj5Var2 : this.P) {
                hj5Var2.l();
            }
        }
        yy6Var.r();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(long j) {
        boolean z;
        if (this.n0) {
            long j2 = this.o0;
            if (j2 != Long.MIN_VALUE && (j == Long.MIN_VALUE || j > j2)) {
                z = true;
                this.o0 = j;
                if (this.W) {
                    for (hj5 hj5Var : this.P) {
                        hj5Var.K(j);
                    }
                }
                if (z) {
                    return;
                }
                this.n0 = false;
                this.c.n(this);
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ub6
    public final void H(xb6 xb6Var, long j, long j2) {
        eh2 eh2Var = (eh2) xb6Var;
        this.O = null;
        if (eh2Var instanceof ci5) {
            ci5 ci5Var = (ci5) eh2Var;
            byte[] bArr = ci5Var.s;
            gi5 gi5Var = this.d;
            gi5Var.n = bArr;
            se3 se3Var = gi5Var.k;
            Uri uri = ci5Var.b.a;
            byte[] bArr2 = ci5Var.x;
            bArr2.getClass();
            ks4 ks4Var = (ks4) se3Var.b;
            uri.getClass();
        }
        rb6 rb6Var = new rb6(eh2Var.a, eh2Var.b, j);
        wza wzaVar = eh2Var.r;
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        sb6 sb6Var = new sb6(rb6Var);
        this.r.getClass();
        this.w.E(sb6Var, eh2Var.c, this.b, eh2Var.d, eh2Var.e, eh2Var.f, eh2Var.h, eh2Var.n);
        if (this.X) {
            this.c.n(this);
            return;
        }
        fc6 fc6Var = new fc6();
        fc6Var.a = this.j0;
        s(new gc6(fc6Var));
    }

    @Override // g84
    public final void J0() {
        this.p0 = true;
        this.L.post(this.K);
    }

    @Override // ub6
    public final void S(xb6 xb6Var, long j, long j2, int i) {
        eh2 eh2Var = (eh2) xb6Var;
        rb6 rb6Var = new rb6(eh2Var.a, eh2Var.b, j);
        if (i != 0) {
            wza wzaVar = eh2Var.r;
            rb6Var.d = wzaVar.c;
            rb6Var.e = wzaVar.d;
            rb6Var.f = j2;
            rb6Var.g = wzaVar.b;
        }
        this.w.K(new sb6(rb6Var), eh2Var.c, this.b, eh2Var.d, eh2Var.e, eh2Var.f, eh2Var.h, eh2Var.n, i);
    }

    @Override // ps9
    public final void a() {
        this.L.post(this.J);
    }

    @Override // yb6
    public final void c() {
        for (hj5 hj5Var : this.P) {
            hj5Var.G(true);
            zr3 zr3Var = hj5Var.h;
            if (zr3Var != null) {
                zr3Var.c(hj5Var.e);
                hj5Var.h = null;
                hj5Var.g = null;
            }
        }
    }

    @Override // o7a
    public final boolean d() {
        return this.s.V();
    }

    public final void e() {
        d7i.q(this.X);
        this.c0.getClass();
        this.d0.getClass();
    }

    @Override // o7a
    public final long h() {
        if (A()) {
            return this.k0;
        }
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // ub6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vb6 h2(xb6 xb6Var, long j, long j2, IOException iOException, int i) {
        pb6 pb6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        vb6 vb6Var;
        boolean a2;
        int i2;
        eh2 eh2Var = (eh2) xb6Var;
        gi5 gi5Var = this.d;
        hi5 hi5Var = gi5Var.h;
        boolean z3 = eh2Var instanceof ii5;
        if (z3 && !((ii5) eh2Var).h() && (iOException instanceof ak5) && ((i2 = ((ak5) iOException).c) == 410 || i2 == 404)) {
            return yy6.x;
        }
        long j4 = eh2Var.r.b;
        rb6 rb6Var = new rb6(eh2Var.a, eh2Var.b, j);
        wza wzaVar = eh2Var.r;
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = j4;
        sb6 sb6Var = new sb6(rb6Var);
        ojf.n0(eh2Var.h);
        ojf.n0(eh2Var.n);
        pe peVar = new pe((Object) iOException, i, (byte) 10);
        boolean z4 = eh2Var instanceof ii5;
        if (z4) {
            pb6Var = gi5Var.a(((ii5) eh2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = gi5Var.s.length();
            boolean z5 = hi5Var != null && hi5Var.k;
            pb6Var = new pb6(z5, 1, 0, length, gi5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        qb6 d = kfi.d(pb6Var, peVar);
        if (d != null) {
            byte b = d.a;
            if (hi5Var == null || !hi5Var.k) {
                hi5Var = null;
            }
            int i3 = d.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (hi5Var != null) {
                    gi5Var.s.f();
                    a = hi5Var.a(j5);
                } else if (z4) {
                    kb3 kb3Var = gi5Var.g;
                    Uri uri = ((ii5) eh2Var).y;
                    jb3 jb3Var = (jb3) kb3Var.d.get(uri);
                    a = jb3Var != null ? jb3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    fce.b(dja.j(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = gi5Var.i.a(eh2Var.d);
                if (a3 != -1 && (u = gi5Var.s.u(a3)) != -1) {
                    a = gi5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long f = kfi.f(peVar);
                vb6Var = f != -9223372036854775807L ? new vb6(0, f) : yy6.H;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.H;
                    d7i.q(((ii5) vd4.o(1, arrayList)) == eh2Var);
                    if (arrayList.isEmpty()) {
                        this.k0 = this.j0;
                    } else {
                        ((ii5) p1i.c(arrayList)).d0 = true;
                    }
                }
                vb6Var = yy6.y;
            }
            vb6 vb6Var2 = vb6Var;
            a2 = vb6Var2.a();
            this.w.G(sb6Var, eh2Var.c, this.b, eh2Var.d, eh2Var.e, eh2Var.f, eh2Var.h, eh2Var.n, iOException, !a2);
            if (!a2) {
                this.O = null;
            }
            if (z2) {
                if (!this.X) {
                    fc6 fc6Var = new fc6();
                    fc6Var.a = this.j0;
                    s(new gc6(fc6Var));
                    return vb6Var2;
                }
                this.c.n(this);
            }
            return vb6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        vb6 vb6Var22 = vb6Var;
        a2 = vb6Var22.a();
        this.w.G(sb6Var, eh2Var.c, this.b, eh2Var.d, eh2Var.e, eh2Var.f, eh2Var.h, eh2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return vb6Var22;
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
                ii5 ii5Var = (ii5) arrayList.get(i);
                for (int i3 = 0; i3 < this.P.length; i3++) {
                    if (this.P[i3].v() <= ii5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((ii5) arrayList.get(i2)).f0) {
                break;
            }
            i2++;
        }
    }

    public final m8f o(l8f[] l8fVarArr) {
        for (int i = 0; i < l8fVarArr.length; i++) {
            l8f l8fVar = l8fVarArr[i];
            wo4[] wo4VarArr = new wo4[l8fVar.a];
            for (int i2 = 0; i2 < l8fVar.a; i2++) {
                wo4 wo4Var = l8fVar.d[i2];
                int u = this.h.u(wo4Var);
                vo4 a = wo4Var.a();
                a.W = u;
                wo4VarArr[i2] = new wo4(a);
            }
            l8fVarArr[i] = new l8f(l8fVar.b, wo4VarArr);
        }
        return new m8f(l8fVarArr);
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
    @Override // o7a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(gc6 gc6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        gc6 gc6Var2;
        ks4 ks4Var;
        long j3;
        gi5 gi5Var;
        boolean z;
        Uri b;
        long j4;
        gi5 gi5Var2;
        ii5 ii5Var;
        long j5;
        xy xyVar;
        boolean z2;
        byte[] bArr;
        yy6 yy6Var;
        boolean z3;
        byte[] bArr2;
        p63 p63Var;
        pi5 pi5Var;
        yi8 yi8Var;
        v63 v63Var;
        p63 p63Var2;
        boolean z4;
        gn5 gn5Var;
        r18 r18Var;
        q41 q41Var;
        c0f c0fVar;
        byte[] bArr3;
        p63 p63Var3;
        String str;
        jb3 jb3Var;
        fi5 f;
        boolean z5;
        eh2 eh2Var;
        boolean z6;
        long j6;
        jb3 jb3Var2;
        if (!this.n0) {
            yy6 yy6Var2 = this.s;
            if (!yy6Var2.V() && !yy6Var2.S()) {
                if (A()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.k0;
                    for (hj5 hj5Var : this.P) {
                        hj5Var.t = this.k0;
                    }
                    list = list2;
                    j = max;
                } else {
                    ii5 y = y();
                    boolean z7 = y.b0;
                    long j7 = y.h;
                    if (z7 && y.h()) {
                        long j8 = y.e0;
                        max = j8 != -9223372036854775807L ? j7 + j8 : -9223372036854775807L;
                    } else {
                        max = Math.max(this.j0, j7);
                    }
                    long j9 = this.j0;
                    boolean z8 = this.W;
                    List list3 = this.I;
                    if (z8) {
                        for (hj5 hj5Var2 : this.P) {
                            j9 = Math.max(j9, hj5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                xy xyVar2 = this.y;
                xyVar2.c = null;
                xyVar2.b = false;
                xyVar2.d = null;
                boolean z9 = this.X || !list.isEmpty();
                gi5 gi5Var3 = this.d;
                ks4 ks4Var2 = (ks4) gi5Var3.k.b;
                dj5[] dj5VarArr = gi5Var3.e;
                kb3 kb3Var = gi5Var3.g;
                ii5 ii5Var2 = list.isEmpty() ? null : (ii5) p1i.c(list);
                if (ii5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    ks4Var = ks4Var2;
                    gc6Var2 = gc6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = gi5Var3.i.a(ii5Var2.d);
                    gc6Var2 = gc6Var;
                    ks4Var = ks4Var2;
                }
                long j10 = gc6Var2.a;
                long j11 = max - j10;
                long j12 = gi5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (ii5Var2 == null || gi5Var3.r) {
                    j3 = j13;
                    gi5Var = gi5Var3;
                } else {
                    gi5Var = gi5Var3;
                    j3 = j13;
                    long j14 = ii5Var2.n - ii5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                fo6[] b2 = gi5Var.b(ii5Var2, max);
                if (a != -1) {
                    z64 z64Var = gi5Var.s;
                    if (z64Var.a(z64Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        ii5 ii5Var3 = ii5Var2;
                        gi5Var.s.b(j10, j11, j3, list, b2);
                        int m = gi5Var.s.m();
                        boolean z10 = a == m;
                        b = dj5VarArr[m].b();
                        hi5 hi5Var = gi5Var.h;
                        String str2 = (hi5Var == null && hi5Var.k) ? dj5VarArr[m].d : null;
                        if (kb3Var.g(b)) {
                            xyVar2.d = b;
                            gi5Var.q = b;
                            yy6Var = yy6Var2;
                            xyVar = xyVar2;
                        } else {
                            si5 b3 = kb3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            gi5Var.r = b3.c;
                            gi5Var.t = b3.o ? j2 : (j16 + b3.u) - kb3Var.P;
                            long j17 = j16 - kb3Var.P;
                            ks4 ks4Var3 = ks4Var;
                            gi5 gi5Var4 = gi5Var;
                            Pair e = gi5Var4.e(ii5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || ii5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = gi5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = dj5VarArr[a].b();
                                    b3 = kb3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - kb3Var.P;
                                    Pair e2 = gi5Var4.e(ii5Var3, false, b3, j18, j15);
                                    ii5Var = ii5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    gi5Var2 = gi5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    xp5 xp5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = dj5VarArr[a].b();
                                        jb3Var = (jb3) kb3Var.d.get(b4);
                                        if (jb3Var != null) {
                                            HashMap hashMap = jb3Var.b;
                                            d7i.q(hashMap.containsKey(b4));
                                            ib3 ib3Var = (ib3) hashMap.get(b4);
                                            ib3Var.getClass();
                                            ib3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        gi5Var2.o = new cj0();
                                        yy6Var = yy6Var2;
                                        xyVar = xyVar2;
                                    } else {
                                        fi5 f2 = gi5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            xyVar = xyVar2;
                                            if (!b3.o) {
                                                xyVar.d = b;
                                                gi5Var2.q = b;
                                            } else if (z9 || xp5Var.isEmpty()) {
                                                xyVar.b = true;
                                            } else {
                                                f2 = new fi5((qi5) p1i.c(xp5Var), (j5 + xp5Var.size()) - 1, -1);
                                            }
                                            yy6Var = yy6Var2;
                                        } else {
                                            xyVar = xyVar2;
                                        }
                                        boolean z13 = f2.d;
                                        qi5 qi5Var = f2.a;
                                        gi5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        pi5 pi5Var2 = qi5Var.b;
                                        long j19 = qi5Var.e;
                                        Uri d = (pi5Var2 == null || (str = pi5Var2.h) == null) ? null : yei.d(str3, str);
                                        ci5 g = gi5Var2.g(d, m, true);
                                        xyVar.c = g;
                                        if (g == null) {
                                            String str4 = qi5Var.h;
                                            Uri d2 = str4 == null ? null : yei.d(str3, str4);
                                            ci5 g2 = gi5Var2.g(d2, m, false);
                                            xyVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = qi5Var instanceof ni5 ? ((ni5) qi5Var).x || (f2.c == 0 && z12) : z12;
                                                if (ii5Var == null) {
                                                    AtomicInteger atomicInteger = ii5.g0;
                                                } else if (!b.equals(ii5Var.y) || !ii5Var.b0) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            gb3 gb3Var = gi5Var2.a;
                                                            p63 p63Var4 = gi5Var2.b;
                                                            wo4 wo4Var = gi5Var2.f[m];
                                                            List list4 = gi5Var2.j;
                                                            int o = gi5Var2.s.o();
                                                            Object r = gi5Var2.s.r();
                                                            boolean z15 = gi5Var2.m;
                                                            abb abbVar = gi5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) ks4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) ks4Var3.get(d);
                                                            yi8 yi8Var2 = gi5Var2.l;
                                                            AtomicInteger atomicInteger2 = ii5.g0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = yei.d(str3, qi5Var.a);
                                                            yy6Var = yy6Var2;
                                                            long j21 = qi5Var.r;
                                                            long j22 = qi5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            d7i.l(d3, "The uri must be set.");
                                                            v63 v63Var2 = new v63(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = qi5Var.n;
                                                                str5.getClass();
                                                                bArr2 = ii5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                p63Var = new qb(p63Var4, bArr, bArr2);
                                                            } else {
                                                                p63Var = p63Var4;
                                                            }
                                                            pi5Var = qi5Var.b;
                                                            if (pi5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = pi5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = ii5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = yei.d(str3, pi5Var.a);
                                                                yi8Var = yi8Var2;
                                                                long j23 = pi5Var.r;
                                                                long j24 = pi5Var.s;
                                                                d7i.l(d4, "The uri must be set.");
                                                                v63 v63Var3 = new v63(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    p63Var3 = new qb(p63Var4, bArr4, bArr3);
                                                                } else {
                                                                    p63Var3 = p63Var4;
                                                                }
                                                                p63Var2 = p63Var3;
                                                                z4 = z17;
                                                                v63Var = v63Var3;
                                                            } else {
                                                                yi8Var = yi8Var2;
                                                                v63Var = null;
                                                                p63Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + qi5Var.c;
                                                            int i2 = b3.j + qi5Var.d;
                                                            if (ii5Var == null) {
                                                                v63 v63Var4 = ii5Var.K;
                                                                boolean z18 = v63Var == v63Var4 || (v63Var != null && v63Var4 != null && v63Var.a.equals(v63Var4.a) && v63Var.e == v63Var4.e);
                                                                boolean z19 = b.equals(ii5Var.y) && ii5Var.b0;
                                                                gn5Var = ii5Var.S;
                                                                r18Var = ii5Var.T;
                                                                q41Var = (z18 && z19 && !ii5Var.d0 && ii5Var.x == i2) ? ii5Var.W : null;
                                                            } else {
                                                                gn5Var = new gn5(null);
                                                                r18Var = new r18(10);
                                                                q41Var = null;
                                                            }
                                                            gn5 gn5Var2 = gn5Var;
                                                            r18 r18Var2 = r18Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = qi5Var.w;
                                                            SparseArray sparseArray = (SparseArray) abbVar.b;
                                                            c0fVar = (c0f) sparseArray.get(i2);
                                                            if (c0fVar == null) {
                                                                c0fVar = new c0f(9223372036854775806L);
                                                                sparseArray.put(i2, c0fVar);
                                                            }
                                                            xyVar.c = new ii5(gb3Var, p63Var, v63Var2, wo4Var, z3, p63Var2, v63Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, c0fVar, qi5Var.f, q41Var, gn5Var2, r18Var2, z2, z14, yi8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                gb3 gb3Var2 = gi5Var2.a;
                                                p63 p63Var42 = gi5Var2.b;
                                                wo4 wo4Var2 = gi5Var2.f[m];
                                                List list42 = gi5Var2.j;
                                                int o2 = gi5Var2.s.o();
                                                Object r2 = gi5Var2.s.r();
                                                boolean z152 = gi5Var2.m;
                                                abb abbVar2 = gi5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                yi8 yi8Var22 = gi5Var2.l;
                                                AtomicInteger atomicInteger22 = ii5.g0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = yei.d(str3, qi5Var.a);
                                                yy6Var = yy6Var2;
                                                long j212 = qi5Var.r;
                                                long j222 = qi5Var.s;
                                                if (!z13) {
                                                }
                                                d7i.l(d32, "The uri must be set.");
                                                v63 v63Var22 = new v63(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                pi5Var = qi5Var.b;
                                                if (pi5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + qi5Var.c;
                                                int i22 = b3.j + qi5Var.d;
                                                if (ii5Var == null) {
                                                }
                                                gn5 gn5Var22 = gn5Var;
                                                r18 r18Var22 = r18Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = qi5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) abbVar2.b;
                                                c0fVar = (c0f) sparseArray2.get(i22);
                                                if (c0fVar == null) {
                                                }
                                                xyVar.c = new ii5(gb3Var2, p63Var, v63Var22, wo4Var2, z3, p63Var2, v63Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, c0fVar, qi5Var.f, q41Var, gn5Var22, r18Var22, z2, z14, yi8Var, str2);
                                            }
                                        }
                                        yy6Var = yy6Var2;
                                    }
                                }
                            }
                            ii5Var = ii5Var3;
                            gi5Var2 = gi5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            xp5 xp5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = dj5VarArr[a].b();
                                jb3Var = (jb3) kb3Var.d.get(b42);
                                if (jb3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = xyVar.b;
                        eh2Var = (eh2) xyVar.c;
                        Uri uri = (Uri) xyVar.d;
                        if (eh2Var != null) {
                            long j28 = this.o0;
                            if (j28 != Long.MIN_VALUE && eh2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (eh2Var == null) {
                                            if (uri == null || (jb3Var2 = (jb3) ((ji5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            jb3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (eh2Var instanceof ii5) {
                                            ii5 ii5Var4 = (ii5) eh2Var;
                                            ArrayList arrayList = this.H;
                                            if (!arrayList.isEmpty()) {
                                                if (!y().h()) {
                                                    x(arrayList.size() - 1);
                                                }
                                                if (ii5Var4.H && ii5Var4.f0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((ii5) arrayList.get(size)).h;
                                                        long j30 = ii5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && j(size)) {
                                                            x(size);
                                                            ii5Var4.f0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.s0 = ii5Var4;
                                            this.Z = ii5Var4.d;
                                            this.k0 = j2;
                                            arrayList.add(ii5Var4);
                                            vp5 p = xp5.p();
                                            for (hj5 hj5Var3 : this.P) {
                                                p.c(Integer.valueOf(hj5Var3.z()));
                                            }
                                            da9 g3 = p.g();
                                            ii5Var4.X = this;
                                            ii5Var4.c0 = g3;
                                            for (hj5 hj5Var4 : this.P) {
                                                hj5Var4.getClass();
                                                hj5Var4.F = ii5Var4.w;
                                                if (ii5Var4.f0) {
                                                    hj5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.O = eh2Var;
                                        yy6Var.v0(eh2Var, this, this.r.e(eh2Var.c));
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
                ii5 ii5Var32 = ii5Var2;
                gi5Var.s.b(j10, j11, j3, list, b2);
                int m2 = gi5Var.s.m();
                if (a == m2) {
                }
                b = dj5VarArr[m2].b();
                hi5 hi5Var2 = gi5Var.h;
                if (hi5Var2 == null) {
                }
                if (kb3Var.g(b)) {
                }
                z5 = xyVar.b;
                eh2Var = (eh2) xyVar.c;
                Uri uri2 = (Uri) xyVar.d;
                if (eh2Var != null) {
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

    @Override // o7a
    public final long t() {
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.k0;
        }
        long j = this.j0;
        ii5 y = y();
        if (!y.b0) {
            ArrayList arrayList = this.H;
            y = arrayList.size() > 1 ? (ii5) b50.g(2, arrayList) : null;
        }
        if (y != null) {
            j = Math.max(j, y.n);
        }
        if (this.W) {
            for (hj5 hj5Var : this.P) {
                j = Math.max(j, hj5Var.s());
            }
        }
        return j;
    }

    @Override // o7a
    public final void u(long j) {
        yy6 yy6Var = this.s;
        if (yy6Var.S() || A()) {
            return;
        }
        boolean V = yy6Var.V();
        gi5 gi5Var = this.d;
        ArrayList arrayList = this.H;
        List list = this.I;
        if (V) {
            eh2 eh2Var = this.O;
            eh2Var.getClass();
            if (!(eh2Var instanceof ii5) || j(arrayList.size() - 1)) {
                long j2 = this.o0;
                if (j2 == Long.MIN_VALUE || eh2Var.h < j2) {
                    if (!(gi5Var.o == null ? gi5Var.s.g(j, eh2Var, list) : false)) {
                        return;
                    }
                }
                yy6Var.r();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && gi5Var.c((ii5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            x(size);
        }
        int min = Math.min(arrayList.size(), (gi5Var.o != null || gi5Var.s.length() < 2) ? list.size() : gi5Var.s.k(j, list));
        if (this.o0 != Long.MIN_VALUE) {
            while (min > 0 && ((ii5) arrayList.get(min - 1)).h >= this.o0) {
                min--;
                r2 = true;
            }
        }
        if (min < arrayList.size()) {
            x(min);
        }
        if (r2) {
            this.k0 = -9223372036854775807L;
            this.n0 = true;
        }
    }

    @Override // ub6
    public final void v(xb6 xb6Var, long j, long j2, boolean z) {
        eh2 eh2Var = (eh2) xb6Var;
        this.O = null;
        rb6 rb6Var = new rb6(eh2Var.a, eh2Var.b, j);
        wza wzaVar = eh2Var.r;
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        sb6 sb6Var = new sb6(rb6Var);
        this.r.getClass();
        this.w.y(sb6Var, eh2Var.c, this.b, eh2Var.d, eh2Var.e, eh2Var.f, eh2Var.h, eh2Var.n);
        if (z) {
            return;
        }
        if (A() || this.Y == 0) {
            E();
        }
        if (this.Y > 0) {
            this.c.n(this);
        }
    }

    public final void x(int i) {
        ArrayList arrayList;
        d7i.q(!this.s.V());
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
        long j = y().n;
        ii5 ii5Var = (ii5) arrayList.get(i);
        ojf.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(ii5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, ii5Var.h);
        } else {
            ((ii5) p1i.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.U(ii5Var.h, this.U, j);
    }

    public final ii5 y() {
        return (ii5) b50.g(1, this.H);
    }

    @Override // g84
    public final void I1(qy9 qy9Var) {
    }
}
