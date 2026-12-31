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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gl5 implements wd6, ae6, bca, y94, xw9 {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final dl5 J;
    public final dl5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public ai2 O;
    public fl5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public el5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public qq4 Z;
    public final String a;
    public qq4 a0;
    public final byte b;
    public boolean b0;
    public final ej4 c;
    public j8f c0;
    public final ek5 d;
    public Set d0;
    public final oh2 e;
    public int[] e0;
    public final qq4 f;
    public int f0;
    public boolean g0;
    public final pt3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final mt3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final rfi r;
    public ht3 r0;
    public final f17 s;
    public gk5 s0;
    public final yq w;
    public final boolean x;
    public final yy y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [dl5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [dl5] */
    public gl5(String str, int i, ej4 ej4Var, ek5 ek5Var, Map map, oh2 oh2Var, long j, qq4 qq4Var, pt3 pt3Var, mt3 mt3Var, rfi rfiVar, yq yqVar, int i2, ee9 ee9Var) {
        this.a = str;
        this.b = i;
        this.c = ej4Var;
        this.d = ek5Var;
        this.N = map;
        this.e = oh2Var;
        this.f = qq4Var;
        this.h = pt3Var;
        this.n = mt3Var;
        this.r = rfiVar;
        this.w = yqVar;
        this.x = i2;
        this.s = ee9Var != null ? new f17((Object) ee9Var, (byte) 5) : new f17("Loader:HlsSampleStreamWrapper");
        yy yyVar = new yy();
        yyVar.c = null;
        final byte b = 0;
        yyVar.b = false;
        yyVar.d = null;
        this.y = yyVar;
        this.Q = new int[0];
        Set set = t0;
        this.R = new HashSet(set.size());
        this.S = new SparseIntArray(set.size());
        this.P = new fl5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) { // from class: dl5
            public final /* synthetic */ gl5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                gl5 gl5Var = this.b;
                switch (b2) {
                    case 0:
                        gl5Var.C();
                        break;
                    default:
                        for (fl5 fl5Var : gl5Var.P) {
                            fl5Var.K(gl5Var.o0);
                        }
                        gl5Var.W = true;
                        gl5Var.C();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new Runnable(this) { // from class: dl5
            public final /* synthetic */ gl5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                gl5 gl5Var = this.b;
                switch (b22) {
                    case 0:
                        gl5Var.C();
                        break;
                    default:
                        for (fl5 fl5Var : gl5Var.P) {
                            fl5Var.K(gl5Var.o0);
                        }
                        gl5Var.W = true;
                        gl5Var.C();
                        break;
                }
            }
        };
        this.L = pjf.r(null);
        this.j0 = j;
        this.k0 = j;
        this.o0 = Long.MIN_VALUE;
    }

    public static pq3 n(int i, int i2) {
        log.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new pq3();
    }

    public static qq4 r(qq4 qq4Var, qq4 qq4Var2, boolean z) {
        String b;
        if (qq4Var == null) {
            return qq4Var2;
        }
        String str = qq4Var.l;
        String str2 = qq4Var2.t;
        int h = rj7.h(str2);
        if (pjf.x(h, str) == 1) {
            b = pjf.y(h, str);
            str2 = rj7.d(b);
        } else {
            b = rj7.b(str, str2);
        }
        qq4Var2.o = qq4Var.o;
        qq4Var2.p = qq4Var.p;
        qq4Var2.q = qq4Var.q;
        qq4Var2.r = qq4Var.r;
        pq4 a = qq4Var2.a();
        a.a = qq4Var.a;
        a.b = qq4Var.b;
        a.c = vr5.q(qq4Var.c);
        a.d = qq4Var.d;
        a.e = qq4Var.e;
        a.f = qq4Var.f;
        a.i = z ? qq4Var.i : -1;
        a.j = z ? qq4Var.j : -1;
        a.k = b;
        a.q = qq4Var.q;
        a.o = qq4Var.p;
        a.n = qq4Var.o;
        a.p = qq4Var.r;
        if (h == 2) {
            a.z = qq4Var.A;
            a.A = qq4Var.B;
            a.a(qq4Var.F);
        }
        if (str2 != null) {
            a.s = rj7.n(str2);
        }
        int i = qq4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        ij7 ij7Var = qq4Var.m;
        if (ij7Var != null) {
            ij7 ij7Var2 = qq4Var2.m;
            if (ij7Var2 != null) {
                ij7Var = ij7Var2.b(ij7Var);
            }
            a.l = ij7Var;
        }
        return new qq4(a);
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wd6
    public final void A(zd6 zd6Var, long j, long j2) {
        ai2 ai2Var = (ai2) zd6Var;
        this.O = null;
        if (ai2Var instanceof ak5) {
            ak5 ak5Var = (ak5) ai2Var;
            byte[] bArr = ak5Var.s;
            ek5 ek5Var = this.d;
            ek5Var.n = bArr;
            ej4 ej4Var = ek5Var.k;
            Uri uri = ak5Var.b.a;
            byte[] bArr2 = ak5Var.x;
            bArr2.getClass();
            eu4 eu4Var = (eu4) ej4Var.b;
            uri.getClass();
        }
        td6 td6Var = new td6(ai2Var.a, ai2Var.b, j);
        w4b w4bVar = ai2Var.r;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        this.r.getClass();
        this.w.s(ud6Var, ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        if (this.X) {
            this.c.r(this);
            return;
        }
        he6 he6Var = new he6();
        he6Var.a = this.j0;
        u(new ie6(he6Var));
    }

    public final boolean B() {
        return this.k0 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() {
        int i;
        if (!this.b0 && this.e0 == null && this.W) {
            int i2 = 0;
            for (fl5 fl5Var : this.P) {
                if (fl5Var.y() == null) {
                    return;
                }
            }
            j8f j8fVar = this.c0;
            if (j8fVar != null) {
                int i3 = j8fVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        fl5[] fl5VarArr = this.P;
                        if (i5 < fl5VarArr.length) {
                            qq4 y = fl5VarArr[i5].y();
                            y.getClass();
                            qq4 qq4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = qq4Var.t;
                            int h = rj7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == qq4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == rj7.h(str2)) {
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
                    ((cl5) obj).b();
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
                qq4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (rj7.m(str3)) {
                    i9 = 2;
                } else if (!rj7.i(str3)) {
                    i9 = rj7.l(str3) ? 3 : -2;
                }
                if (z(i9) > z(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            i8f i8fVar = this.d.i;
            int i10 = i8fVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            i8f[] i8fVarArr = new i8f[length];
            int i12 = 0;
            while (i12 < length) {
                qq4 y3 = this.P[i12].y();
                y3.getClass();
                qq4 qq4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    qq4[] qq4VarArr = new qq4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        qq4 qq4Var3 = i8fVar.d[i13];
                        if (i8 == 1 && qq4Var2 != null) {
                            qq4Var3 = qq4Var3.e(qq4Var2);
                        }
                        qq4VarArr[i13] = i10 == 1 ? y3.e(qq4Var3) : r(qq4Var3, y3, true);
                    }
                    i8fVarArr[i12] = new i8f(str4, qq4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !rj7.i(y3.t)) {
                        qq4Var2 = null;
                    }
                    StringBuilder l = c50.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    pq4 a = r(qq4Var2, y3, false).a();
                    a.m = str4;
                    i8fVarArr[i12] = new i8f(sb, new qq4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = p(i8fVarArr);
            a7i.q(this.d0 == null ? 1 : i14);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.f2();
        }
    }

    public final void D() {
        this.s.c();
        ek5 ek5Var = this.d;
        dj0 dj0Var = ek5Var.o;
        if (dj0Var != null) {
            throw dj0Var;
        }
        Uri uri = ek5Var.p;
        if (uri == null || !uri.equals(ek5Var.q)) {
            return;
        }
        ek5Var.g.i(ek5Var.p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [fl5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [fl5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [m8f] */
    /* JADX WARN: Type inference failed for: r5v4, types: [fl5, yw9] */
    /* JADX WARN: Type inference failed for: r5v6, types: [pq3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // y94
    public final m8f D1(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            a7i.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new fl5(this.e, this.h, this.n, this.N);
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
            fl5[] fl5VarArr = this.P;
            String str = pjf.a;
            ?? copyOf2 = Arrays.copyOf(fl5VarArr, fl5VarArr.length + 1);
            copyOf2[fl5VarArr.length] = r5;
            this.P = (fl5[]) copyOf2;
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
        el5 el5Var = this.T;
        if (el5Var != null) {
            return el5Var;
        }
        el5 el5Var2 = new el5(r5, this.x ? 1 : 0);
        this.T = el5Var2;
        return el5Var2;
    }

    public final void E(i8f[] i8fVarArr, int... iArr) {
        this.c0 = p(i8fVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new u65(this.c, (byte) 21));
        this.X = true;
    }

    public final void F() {
        for (fl5 fl5Var : this.P) {
            fl5Var.G(this.l0);
        }
        this.l0 = false;
    }

    public final boolean G(long j, boolean z) {
        gk5 gk5Var;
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
                gk5Var = (gk5) arrayList.get(i2);
                if (gk5Var.h == j) {
                    break;
                }
            }
        }
        gk5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (0; i < length; i + 1) {
                fl5 fl5Var = this.P[i];
                if (gk5Var != null) {
                    J = fl5Var.I(gk5Var.g(i));
                } else {
                    long h = h();
                    J = fl5Var.J(j, h == Long.MIN_VALUE || j < h);
                }
                i = (J || (!this.i0[i] && this.g0)) ? i + 1 : 0;
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        f17 f17Var = this.s;
        if (!f17Var.R()) {
            f17Var.d = null;
            F();
            return true;
        }
        if (this.W) {
            for (fl5 fl5Var2 : this.P) {
                fl5Var2.l();
            }
        }
        f17Var.o();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(long j) {
        boolean z;
        if (this.n0) {
            long j2 = this.o0;
            if (j2 != Long.MIN_VALUE && (j == Long.MIN_VALUE || j > j2)) {
                z = true;
                this.o0 = j;
                if (this.W) {
                    for (fl5 fl5Var : this.P) {
                        fl5Var.K(j);
                    }
                }
                if (z) {
                    return;
                }
                this.n0 = false;
                this.c.r(this);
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

    @Override // y94
    public final void O0() {
        this.p0 = true;
        this.L.post(this.K);
    }

    @Override // wd6
    public final void Q(zd6 zd6Var, long j, long j2, int i) {
        ai2 ai2Var = (ai2) zd6Var;
        td6 td6Var = new td6(ai2Var.a, ai2Var.b, j);
        if (i != 0) {
            w4b w4bVar = ai2Var.r;
            td6Var.d = w4bVar.c;
            td6Var.e = w4bVar.d;
            td6Var.f = j2;
            td6Var.g = w4bVar.b;
        }
        this.w.w(new ud6(td6Var), ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, i);
    }

    @Override // xw9
    public final void a() {
        this.L.post(this.J);
    }

    public final void c() {
        a7i.q(this.X);
        this.c0.getClass();
        this.d0.getClass();
    }

    @Override // bca
    public final boolean d() {
        return this.s.R();
    }

    @Override // ae6
    public final void e() {
        for (fl5 fl5Var : this.P) {
            fl5Var.G(true);
            jt3 jt3Var = fl5Var.h;
            if (jt3Var != null) {
                jt3Var.c(fl5Var.e);
                fl5Var.h = null;
                fl5Var.g = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // wd6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xd6 g0(zd6 zd6Var, long j, long j2, IOException iOException, int i) {
        rd6 rd6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        xd6 xd6Var;
        boolean a2;
        int i2;
        ai2 ai2Var = (ai2) zd6Var;
        ek5 ek5Var = this.d;
        fk5 fk5Var = ek5Var.h;
        boolean z3 = ai2Var instanceof gk5;
        if (z3 && !((gk5) ai2Var).h() && (iOException instanceof yl5) && ((i2 = ((yl5) iOException).c) == 410 || i2 == 404)) {
            return f17.x;
        }
        long j4 = ai2Var.r.b;
        td6 td6Var = new td6(ai2Var.a, ai2Var.b, j);
        w4b w4bVar = ai2Var.r;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = j4;
        ud6 ud6Var = new ud6(td6Var);
        pjf.n0(ai2Var.h);
        pjf.n0(ai2Var.n);
        pe peVar = new pe((Object) iOException, i, (byte) 8);
        boolean z4 = ai2Var instanceof gk5;
        if (z4) {
            rd6Var = ek5Var.a(((gk5) ai2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = ek5Var.s.length();
            boolean z5 = fk5Var != null && fk5Var.k;
            rd6Var = new rd6(z5, 1, 0, length, ek5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        sd6 d = rfi.d(rd6Var, peVar);
        if (d != null) {
            byte b = d.a;
            if (fk5Var == null || !fk5Var.k) {
                fk5Var = null;
            }
            int i3 = d.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (fk5Var != null) {
                    ek5Var.s.f();
                    a = fk5Var.a(j5);
                } else if (z4) {
                    oc3 oc3Var = ek5Var.g;
                    Uri uri = ((gk5) ai2Var).y;
                    nc3 nc3Var = (nc3) oc3Var.d.get(uri);
                    a = nc3Var != null ? nc3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    une.b(loa.k(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = ek5Var.i.a(ai2Var.d);
                if (a3 != -1 && (u = ek5Var.s.u(a3)) != -1) {
                    a = ek5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long f = rfi.f(peVar);
                xd6Var = f != -9223372036854775807L ? new xd6(0, f) : f17.H;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.H;
                    a7i.q(((gk5) of4.o(1, arrayList)) == ai2Var);
                    if (arrayList.isEmpty()) {
                        this.k0 = this.j0;
                    } else {
                        ((gk5) m1i.c(arrayList)).d0 = true;
                    }
                }
                xd6Var = f17.y;
            }
            xd6 xd6Var2 = xd6Var;
            a2 = xd6Var2.a();
            this.w.t(ud6Var, ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a2);
            if (!a2) {
                this.O = null;
            }
            if (z2) {
                if (!this.X) {
                    he6 he6Var = new he6();
                    he6Var.a = this.j0;
                    u(new ie6(he6Var));
                    return xd6Var2;
                }
                this.c.r(this);
            }
            return xd6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        xd6 xd6Var22 = xd6Var;
        a2 = xd6Var22.a();
        this.w.t(ud6Var, ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return xd6Var22;
    }

    @Override // bca
    public final long h() {
        if (B()) {
            return this.k0;
        }
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        return y().n;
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
                gk5 gk5Var = (gk5) arrayList.get(i);
                for (int i3 = 0; i3 < this.P.length; i3++) {
                    if (this.P[i3].v() <= gk5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((gk5) arrayList.get(i2)).f0) {
                break;
            }
            i2++;
        }
    }

    public final j8f p(i8f[] i8fVarArr) {
        for (int i = 0; i < i8fVarArr.length; i++) {
            i8f i8fVar = i8fVarArr[i];
            qq4[] qq4VarArr = new qq4[i8fVar.a];
            for (int i2 = 0; i2 < i8fVar.a; i2++) {
                qq4 qq4Var = i8fVar.d[i2];
                int z = this.h.z(qq4Var);
                pq4 a = qq4Var.a();
                a.W = z;
                qq4VarArr[i2] = new qq4(a);
            }
            i8fVarArr[i] = new i8f(i8fVar.b, qq4VarArr);
        }
        return new j8f(i8fVarArr);
    }

    @Override // wd6
    public final void t(zd6 zd6Var, long j, long j2, boolean z) {
        ai2 ai2Var = (ai2) zd6Var;
        this.O = null;
        td6 td6Var = new td6(ai2Var.a, ai2Var.b, j);
        w4b w4bVar = ai2Var.r;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        this.r.getClass();
        this.w.q(ud6Var, ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        if (z) {
            return;
        }
        if (B() || this.Y == 0) {
            F();
        }
        if (this.Y > 0) {
            this.c.r(this);
        }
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
    @Override // bca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(ie6 ie6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        ie6 ie6Var2;
        eu4 eu4Var;
        long j3;
        ek5 ek5Var;
        boolean z;
        Uri b;
        long j4;
        ek5 ek5Var2;
        gk5 gk5Var;
        long j5;
        yy yyVar;
        boolean z2;
        byte[] bArr;
        f17 f17Var;
        boolean z3;
        byte[] bArr2;
        t73 t73Var;
        nk5 nk5Var;
        sl8 sl8Var;
        z73 z73Var;
        t73 t73Var2;
        boolean z4;
        ep5 ep5Var;
        h48 h48Var;
        w41 w41Var;
        yze yzeVar;
        byte[] bArr3;
        t73 t73Var3;
        String str;
        nc3 nc3Var;
        dk5 f;
        boolean z5;
        ai2 ai2Var;
        boolean z6;
        long j6;
        nc3 nc3Var2;
        if (!this.n0) {
            f17 f17Var2 = this.s;
            if (!f17Var2.R() && !f17Var2.O()) {
                if (B()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.k0;
                    for (fl5 fl5Var : this.P) {
                        fl5Var.t = this.k0;
                    }
                    list = list2;
                    j = max;
                } else {
                    gk5 y = y();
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
                        for (fl5 fl5Var2 : this.P) {
                            j9 = Math.max(j9, fl5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                yy yyVar2 = this.y;
                yyVar2.c = null;
                yyVar2.b = false;
                yyVar2.d = null;
                boolean z9 = this.X || !list.isEmpty();
                ek5 ek5Var3 = this.d;
                eu4 eu4Var2 = (eu4) ek5Var3.k.b;
                bl5[] bl5VarArr = ek5Var3.e;
                oc3 oc3Var = ek5Var3.g;
                gk5 gk5Var2 = list.isEmpty() ? null : (gk5) m1i.c(list);
                if (gk5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    eu4Var = eu4Var2;
                    ie6Var2 = ie6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = ek5Var3.i.a(gk5Var2.d);
                    ie6Var2 = ie6Var;
                    eu4Var = eu4Var2;
                }
                long j10 = ie6Var2.a;
                long j11 = max - j10;
                long j12 = ek5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (gk5Var2 == null || ek5Var3.r) {
                    j3 = j13;
                    ek5Var = ek5Var3;
                } else {
                    ek5Var = ek5Var3;
                    j3 = j13;
                    long j14 = gk5Var2.n - gk5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                lq6[] b2 = ek5Var.b(gk5Var2, max);
                if (a != -1) {
                    r84 r84Var = ek5Var.s;
                    if (r84Var.a(r84Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        gk5 gk5Var3 = gk5Var2;
                        ek5Var.s.b(j10, j11, j3, list, b2);
                        int m = ek5Var.s.m();
                        boolean z10 = a == m;
                        b = bl5VarArr[m].b();
                        fk5 fk5Var = ek5Var.h;
                        String str2 = (fk5Var == null && fk5Var.k) ? bl5VarArr[m].d : null;
                        if (oc3Var.g(b)) {
                            yyVar2.d = b;
                            ek5Var.q = b;
                            f17Var = f17Var2;
                            yyVar = yyVar2;
                        } else {
                            qk5 b3 = oc3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            ek5Var.r = b3.c;
                            ek5Var.t = b3.o ? j2 : (j16 + b3.u) - oc3Var.P;
                            long j17 = j16 - oc3Var.P;
                            eu4 eu4Var3 = eu4Var;
                            ek5 ek5Var4 = ek5Var;
                            Pair e = ek5Var4.e(gk5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || gk5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = ek5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = bl5VarArr[a].b();
                                    b3 = oc3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - oc3Var.P;
                                    Pair e2 = ek5Var4.e(gk5Var3, false, b3, j18, j15);
                                    gk5Var = gk5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    ek5Var2 = ek5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    vr5 vr5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = bl5VarArr[a].b();
                                        nc3Var = (nc3) oc3Var.d.get(b4);
                                        if (nc3Var != null) {
                                            HashMap hashMap = nc3Var.b;
                                            a7i.q(hashMap.containsKey(b4));
                                            mc3 mc3Var = (mc3) hashMap.get(b4);
                                            mc3Var.getClass();
                                            mc3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        ek5Var2.o = new dj0();
                                        f17Var = f17Var2;
                                        yyVar = yyVar2;
                                    } else {
                                        dk5 f2 = ek5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            yyVar = yyVar2;
                                            if (!b3.o) {
                                                yyVar.d = b;
                                                ek5Var2.q = b;
                                            } else if (z9 || vr5Var.isEmpty()) {
                                                yyVar.b = true;
                                            } else {
                                                f2 = new dk5((ok5) m1i.c(vr5Var), (j5 + vr5Var.size()) - 1, -1);
                                            }
                                            f17Var = f17Var2;
                                        } else {
                                            yyVar = yyVar2;
                                        }
                                        boolean z13 = f2.d;
                                        ok5 ok5Var = f2.a;
                                        ek5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        nk5 nk5Var2 = ok5Var.b;
                                        long j19 = ok5Var.e;
                                        Uri d = (nk5Var2 == null || (str = nk5Var2.h) == null) ? null : eei.d(str3, str);
                                        ak5 g = ek5Var2.g(d, m, true);
                                        yyVar.c = g;
                                        if (g == null) {
                                            String str4 = ok5Var.h;
                                            Uri d2 = str4 == null ? null : eei.d(str3, str4);
                                            ak5 g2 = ek5Var2.g(d2, m, false);
                                            yyVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = ok5Var instanceof lk5 ? ((lk5) ok5Var).x || (f2.c == 0 && z12) : z12;
                                                if (gk5Var == null) {
                                                    AtomicInteger atomicInteger = gk5.g0;
                                                } else if (!b.equals(gk5Var.y) || !gk5Var.b0) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            kc3 kc3Var = ek5Var2.a;
                                                            t73 t73Var4 = ek5Var2.b;
                                                            qq4 qq4Var = ek5Var2.f[m];
                                                            List list4 = ek5Var2.j;
                                                            int o = ek5Var2.s.o();
                                                            Object r = ek5Var2.s.r();
                                                            boolean z15 = ek5Var2.m;
                                                            m59 m59Var = ek5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) eu4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) eu4Var3.get(d);
                                                            sl8 sl8Var2 = ek5Var2.l;
                                                            AtomicInteger atomicInteger2 = gk5.g0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = eei.d(str3, ok5Var.a);
                                                            f17Var = f17Var2;
                                                            long j21 = ok5Var.r;
                                                            long j22 = ok5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            a7i.l(d3, "The uri must be set.");
                                                            z73 z73Var2 = new z73(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = ok5Var.n;
                                                                str5.getClass();
                                                                bArr2 = gk5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                t73Var = new qb(t73Var4, bArr, bArr2);
                                                            } else {
                                                                t73Var = t73Var4;
                                                            }
                                                            nk5Var = ok5Var.b;
                                                            if (nk5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = nk5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = gk5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = eei.d(str3, nk5Var.a);
                                                                sl8Var = sl8Var2;
                                                                long j23 = nk5Var.r;
                                                                long j24 = nk5Var.s;
                                                                a7i.l(d4, "The uri must be set.");
                                                                z73 z73Var3 = new z73(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    t73Var3 = new qb(t73Var4, bArr4, bArr3);
                                                                } else {
                                                                    t73Var3 = t73Var4;
                                                                }
                                                                t73Var2 = t73Var3;
                                                                z4 = z17;
                                                                z73Var = z73Var3;
                                                            } else {
                                                                sl8Var = sl8Var2;
                                                                z73Var = null;
                                                                t73Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + ok5Var.c;
                                                            int i2 = b3.j + ok5Var.d;
                                                            if (gk5Var == null) {
                                                                z73 z73Var4 = gk5Var.K;
                                                                boolean z18 = z73Var == z73Var4 || (z73Var != null && z73Var4 != null && z73Var.a.equals(z73Var4.a) && z73Var.e == z73Var4.e);
                                                                boolean z19 = b.equals(gk5Var.y) && gk5Var.b0;
                                                                ep5Var = gk5Var.S;
                                                                h48Var = gk5Var.T;
                                                                w41Var = (z18 && z19 && !gk5Var.d0 && gk5Var.x == i2) ? gk5Var.W : null;
                                                            } else {
                                                                ep5Var = new ep5(null);
                                                                h48Var = new h48(10);
                                                                w41Var = null;
                                                            }
                                                            ep5 ep5Var2 = ep5Var;
                                                            h48 h48Var2 = h48Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = ok5Var.w;
                                                            SparseArray sparseArray = (SparseArray) m59Var.b;
                                                            yzeVar = (yze) sparseArray.get(i2);
                                                            if (yzeVar == null) {
                                                                yzeVar = new yze(9223372036854775806L);
                                                                sparseArray.put(i2, yzeVar);
                                                            }
                                                            yyVar.c = new gk5(kc3Var, t73Var, z73Var2, qq4Var, z3, t73Var2, z73Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, yzeVar, ok5Var.f, w41Var, ep5Var2, h48Var2, z2, z14, sl8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                kc3 kc3Var2 = ek5Var2.a;
                                                t73 t73Var42 = ek5Var2.b;
                                                qq4 qq4Var2 = ek5Var2.f[m];
                                                List list42 = ek5Var2.j;
                                                int o2 = ek5Var2.s.o();
                                                Object r2 = ek5Var2.s.r();
                                                boolean z152 = ek5Var2.m;
                                                m59 m59Var2 = ek5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                sl8 sl8Var22 = ek5Var2.l;
                                                AtomicInteger atomicInteger22 = gk5.g0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = eei.d(str3, ok5Var.a);
                                                f17Var = f17Var2;
                                                long j212 = ok5Var.r;
                                                long j222 = ok5Var.s;
                                                if (!z13) {
                                                }
                                                a7i.l(d32, "The uri must be set.");
                                                z73 z73Var22 = new z73(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                nk5Var = ok5Var.b;
                                                if (nk5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + ok5Var.c;
                                                int i22 = b3.j + ok5Var.d;
                                                if (gk5Var == null) {
                                                }
                                                ep5 ep5Var22 = ep5Var;
                                                h48 h48Var22 = h48Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = ok5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) m59Var2.b;
                                                yzeVar = (yze) sparseArray2.get(i22);
                                                if (yzeVar == null) {
                                                }
                                                yyVar.c = new gk5(kc3Var2, t73Var, z73Var22, qq4Var2, z3, t73Var2, z73Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, yzeVar, ok5Var.f, w41Var, ep5Var22, h48Var22, z2, z14, sl8Var, str2);
                                            }
                                        }
                                        f17Var = f17Var2;
                                    }
                                }
                            }
                            gk5Var = gk5Var3;
                            ek5Var2 = ek5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            vr5 vr5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = bl5VarArr[a].b();
                                nc3Var = (nc3) oc3Var.d.get(b42);
                                if (nc3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = yyVar.b;
                        ai2Var = (ai2) yyVar.c;
                        Uri uri = (Uri) yyVar.d;
                        if (ai2Var != null) {
                            long j28 = this.o0;
                            if (j28 != Long.MIN_VALUE && ai2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (ai2Var == null) {
                                            if (uri == null || (nc3Var2 = (nc3) ((hk5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            nc3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (ai2Var instanceof gk5) {
                                            gk5 gk5Var4 = (gk5) ai2Var;
                                            ArrayList arrayList = this.H;
                                            if (!arrayList.isEmpty()) {
                                                if (!y().h()) {
                                                    x(arrayList.size() - 1);
                                                }
                                                if (gk5Var4.H && gk5Var4.f0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((gk5) arrayList.get(size)).h;
                                                        long j30 = gk5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && j(size)) {
                                                            x(size);
                                                            gk5Var4.f0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.s0 = gk5Var4;
                                            this.Z = gk5Var4.d;
                                            this.k0 = j2;
                                            arrayList.add(gk5Var4);
                                            tr5 p = vr5.p();
                                            for (fl5 fl5Var3 : this.P) {
                                                p.c(Integer.valueOf(fl5Var3.z()));
                                            }
                                            wd9 g3 = p.g();
                                            gk5Var4.X = this;
                                            gk5Var4.c0 = g3;
                                            for (fl5 fl5Var4 : this.P) {
                                                fl5Var4.getClass();
                                                fl5Var4.F = gk5Var4.w;
                                                if (gk5Var4.f0) {
                                                    fl5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.O = ai2Var;
                                        f17Var.w0(ai2Var, this, this.r.e(ai2Var.c));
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
                gk5 gk5Var32 = gk5Var2;
                ek5Var.s.b(j10, j11, j3, list, b2);
                int m2 = ek5Var.s.m();
                if (a == m2) {
                }
                b = bl5VarArr[m2].b();
                fk5 fk5Var2 = ek5Var.h;
                if (fk5Var2 == null) {
                }
                if (oc3Var.g(b)) {
                }
                z5 = yyVar.b;
                ai2Var = (ai2) yyVar.c;
                Uri uri2 = (Uri) yyVar.d;
                if (ai2Var != null) {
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

    @Override // bca
    public final long v() {
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.k0;
        }
        long j = this.j0;
        gk5 y = y();
        if (!y.b0) {
            ArrayList arrayList = this.H;
            y = arrayList.size() > 1 ? (gk5) c50.g(2, arrayList) : null;
        }
        if (y != null) {
            j = Math.max(j, y.n);
        }
        if (this.W) {
            for (fl5 fl5Var : this.P) {
                j = Math.max(j, fl5Var.s());
            }
        }
        return j;
    }

    @Override // bca
    public final void w(long j) {
        f17 f17Var = this.s;
        if (f17Var.O() || B()) {
            return;
        }
        boolean R = f17Var.R();
        ek5 ek5Var = this.d;
        ArrayList arrayList = this.H;
        List list = this.I;
        if (R) {
            ai2 ai2Var = this.O;
            ai2Var.getClass();
            if (!(ai2Var instanceof gk5) || j(arrayList.size() - 1)) {
                long j2 = this.o0;
                if (j2 == Long.MIN_VALUE || ai2Var.h < j2) {
                    if (!(ek5Var.o == null ? ek5Var.s.g(j, ai2Var, list) : false)) {
                        return;
                    }
                }
                f17Var.o();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && ek5Var.c((gk5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            x(size);
        }
        int min = Math.min(arrayList.size(), (ek5Var.o != null || ek5Var.s.length() < 2) ? list.size() : ek5Var.s.k(j, list));
        if (this.o0 != Long.MIN_VALUE) {
            while (min > 0 && ((gk5) arrayList.get(min - 1)).h >= this.o0) {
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

    public final void x(int i) {
        ArrayList arrayList;
        a7i.q(!this.s.R());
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
        gk5 gk5Var = (gk5) arrayList.get(i);
        pjf.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(gk5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, gk5Var.h);
        } else {
            ((gk5) m1i.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.E(gk5Var.h, this.U, j);
    }

    public final gk5 y() {
        return (gk5) c50.g(1, this.H);
    }

    @Override // y94
    public final void S1(a3a a3aVar) {
    }
}
