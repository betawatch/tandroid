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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class em5 implements bf6, ff6, nfa, ka4, zz9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final bm5 G;
    public final bm5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public lj2 L;
    public dm5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public cm5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public or4 W;
    public or4 X;
    public boolean Y;
    public m9c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final kt4 c;
    public int c0;
    public final cl5 d;
    public boolean d0;
    public final f27 e;
    public boolean[] e0;
    public final or4 f;
    public boolean[] f0;
    public long g0;
    public final wt3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final tt3 n;
    public long n0;
    public ot3 o0;
    public el5 p0;
    public final lff r;
    public final f27 s;
    public final cq w;
    public final boolean x;
    public final jy y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [bm5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [bm5] */
    public em5(String str, int i, kt4 kt4Var, cl5 cl5Var, Map map, f27 f27Var, long j, or4 or4Var, wt3 wt3Var, tt3 tt3Var, lff lffVar, cq cqVar, int i2, qg9 qg9Var) {
        this.a = str;
        this.b = i;
        this.c = kt4Var;
        this.d = cl5Var;
        this.K = map;
        this.e = f27Var;
        this.f = or4Var;
        this.h = wt3Var;
        this.n = tt3Var;
        this.r = lffVar;
        this.w = cqVar;
        this.x = i2;
        this.s = qg9Var != null ? new f27((Object) qg9Var, (byte) 5) : new f27("Loader:HlsSampleStreamWrapper");
        jy jyVar = new jy();
        jyVar.c = null;
        final byte b = 0;
        jyVar.b = false;
        jyVar.d = null;
        this.y = jyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new dm5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: bm5
            public final /* synthetic */ em5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                em5 em5Var = this.b;
                switch (b2) {
                    case 0:
                        em5Var.A();
                        break;
                    default:
                        for (dm5 dm5Var : em5Var.M) {
                            dm5Var.K(em5Var.l0);
                        }
                        em5Var.T = true;
                        em5Var.A();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: bm5
            public final /* synthetic */ em5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                em5 em5Var = this.b;
                switch (b22) {
                    case 0:
                        em5Var.A();
                        break;
                    default:
                        for (dm5 dm5Var : em5Var.M) {
                            dm5Var.K(em5Var.l0);
                        }
                        em5Var.T = true;
                        em5Var.A();
                        break;
                }
            }
        };
        this.I = dkc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static wq3 m(int i, int i2) {
        vnd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new wq3();
    }

    public static or4 u(or4 or4Var, or4 or4Var2, boolean z) {
        String b;
        if (or4Var == null) {
            return or4Var2;
        }
        String str = or4Var.l;
        String str2 = or4Var2.t;
        int h = al7.h(str2);
        if (dkc.v(h, str) == 1) {
            b = dkc.w(h, str);
            str2 = al7.d(b);
        } else {
            b = al7.b(str, str2);
        }
        or4Var2.o = or4Var.o;
        or4Var2.p = or4Var.p;
        or4Var2.q = or4Var.q;
        or4Var2.r = or4Var.r;
        nr4 a = or4Var2.a();
        a.a = or4Var.a;
        a.b = or4Var.b;
        a.c = ys5.q(or4Var.c);
        a.d = or4Var.d;
        a.e = or4Var.e;
        a.f = or4Var.f;
        a.i = z ? or4Var.i : -1;
        a.j = z ? or4Var.j : -1;
        a.k = b;
        a.q = or4Var.q;
        a.o = or4Var.p;
        a.n = or4Var.o;
        a.p = or4Var.r;
        if (h == 2) {
            a.z = or4Var.A;
            a.A = or4Var.B;
            a.a(or4Var.F);
        }
        if (str2 != null) {
            a.s = al7.n(str2);
        }
        int i = or4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        rk7 rk7Var = or4Var.m;
        if (rk7Var != null) {
            rk7 rk7Var2 = or4Var2.m;
            if (rk7Var2 != null) {
                rk7Var = rk7Var2.b(rk7Var);
            }
            a.l = rk7Var;
        }
        return new or4(a);
    }

    public static int y(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A() {
        int i;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (dm5 dm5Var : this.M) {
                if (dm5Var.y() == null) {
                    return;
                }
            }
            m9c m9cVar = this.Z;
            if (m9cVar != null) {
                int i3 = m9cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        dm5[] dm5VarArr = this.M;
                        if (i5 < dm5VarArr.length) {
                            or4 y = dm5VarArr[i5].y();
                            y.getClass();
                            or4 or4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = or4Var.t;
                            int h = al7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == or4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == al7.h(str2)) {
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
                    ((am5) obj).b();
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
                or4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (al7.m(str3)) {
                    i9 = 2;
                } else if (!al7.i(str3)) {
                    i9 = al7.l(str3) ? 3 : -2;
                }
                if (y(i9) > y(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            l9c l9cVar = this.d.i;
            int i10 = l9cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            l9c[] l9cVarArr = new l9c[length];
            int i12 = 0;
            while (i12 < length) {
                or4 y3 = this.M[i12].y();
                y3.getClass();
                or4 or4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    or4[] or4VarArr = new or4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        or4 or4Var3 = l9cVar.d[i13];
                        if (i8 == 1 && or4Var2 != null) {
                            or4Var3 = or4Var3.d(or4Var2);
                        }
                        or4VarArr[i13] = i10 == 1 ? y3.d(or4Var3) : u(or4Var3, y3, true);
                    }
                    l9cVarArr[i12] = new l9c(str4, or4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !al7.i(y3.t)) {
                        or4Var2 = null;
                    }
                    StringBuilder l = f10.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    nr4 a = u(or4Var2, y3, false).a();
                    a.m = str4;
                    l9cVarArr[i12] = new l9c(sb, new or4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = q(l9cVarArr);
            u4f.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.F();
        }
    }

    @Override // ka4
    public final void B() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void C() {
        this.s.f();
        cl5 cl5Var = this.d;
        ni0 ni0Var = cl5Var.o;
        if (ni0Var != null) {
            throw ni0Var;
        }
        Uri uri = cl5Var.p;
        if (uri == null || !uri.equals(cl5Var.q)) {
            return;
        }
        cl5Var.g.i(cl5Var.p);
    }

    public final void D(l9c[] l9cVarArr, int... iArr) {
        this.Z = q(l9cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new dd5(this.c, (byte) 13));
        this.U = true;
    }

    public final void E() {
        for (dm5 dm5Var : this.M) {
            dm5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        el5 el5Var;
        int i;
        boolean J;
        this.g0 = j;
        if (z()) {
            this.h0 = j;
            return true;
        }
        boolean z2 = this.d.r;
        ArrayList arrayList = this.E;
        if (z2) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                el5Var = (el5) arrayList.get(i2);
                if (el5Var.h == j) {
                    break;
                }
            }
        }
        el5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                dm5 dm5Var = this.M[i];
                if (el5Var != null) {
                    J = dm5Var.I(el5Var.g(i));
                } else {
                    long g = g();
                    J = dm5Var.J(j, g == Long.MIN_VALUE || j < g);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        f27 f27Var = this.s;
        if (!f27Var.Z()) {
            f27Var.d = null;
            E();
            return true;
        }
        if (this.T) {
            for (dm5 dm5Var2 : this.M) {
                dm5Var2.l();
            }
        }
        f27Var.t();
        return true;
    }

    @Override // bf6
    public final void K0(ef6 ef6Var, long j, long j2, int i) {
        lj2 lj2Var = (lj2) ef6Var;
        ye6 ye6Var = new ye6(lj2Var.a, lj2Var.b, j);
        if (i != 0) {
            q9b q9bVar = lj2Var.r;
            ye6Var.d = q9bVar.c;
            ye6Var.e = q9bVar.d;
            ye6Var.f = j2;
            ye6Var.g = q9bVar.b;
        }
        this.w.v(new ze6(ye6Var), lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, i);
    }

    @Override // zz9
    public final void a() {
        this.I.post(this.G);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [dm5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [dm5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [p9c] */
    /* JADX WARN: Type inference failed for: r5v4, types: [a0a, dm5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [wq3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // ka4
    public final p9c a0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            u4f.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.N[i3] = i;
                }
                r5 = this.N[i3] == i ? this.M[i3] : m(i, i2);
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
                return m(i, i2);
            }
            int length = this.M.length;
            boolean z = i2 == 1 || i2 == 2;
            r5 = new dm5(this.e, this.h, this.n, this.K);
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
            dm5[] dm5VarArr = this.M;
            String str = dkc.a;
            ?? copyOf2 = Arrays.copyOf(dm5VarArr, dm5VarArr.length + 1);
            copyOf2[dm5VarArr.length] = r5;
            this.M = (dm5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.f0, i5);
            this.f0 = copyOf3;
            copyOf3[length] = z;
            this.d0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (y(i2) > y(this.R)) {
                this.S = length;
                this.R = i2;
            }
            this.e0 = Arrays.copyOf(this.e0, i5);
        }
        if (i2 != 5) {
            return r5;
        }
        cm5 cm5Var = this.Q;
        if (cm5Var != null) {
            return cm5Var;
        }
        cm5 cm5Var2 = new cm5(r5, this.x ? 1 : 0);
        this.Q = cm5Var2;
        return cm5Var2;
    }

    @Override // ff6
    public final void b() {
        for (dm5 dm5Var : this.M) {
            dm5Var.G(true);
            qt3 qt3Var = dm5Var.h;
            if (qt3Var != null) {
                qt3Var.c(dm5Var.e);
                dm5Var.h = null;
                dm5Var.g = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // bf6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cf6 b2(ef6 ef6Var, long j, long j2, IOException iOException, int i) {
        we6 we6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        cf6 cf6Var;
        boolean a2;
        int i2;
        lj2 lj2Var = (lj2) ef6Var;
        cl5 cl5Var = this.d;
        dl5 dl5Var = cl5Var.h;
        boolean z3 = lj2Var instanceof el5;
        if (z3 && !((el5) lj2Var).h() && (iOException instanceof wm5) && ((i2 = ((wm5) iOException).c) == 410 || i2 == 404)) {
            return f27.x;
        }
        long j4 = lj2Var.r.b;
        ye6 ye6Var = new ye6(lj2Var.a, lj2Var.b, j);
        q9b q9bVar = lj2Var.r;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = j4;
        ze6 ze6Var = new ze6(ye6Var);
        dkc.i0(lj2Var.h);
        dkc.i0(lj2Var.n);
        rd rdVar = new rd((Object) iOException, i, (byte) 8);
        boolean z4 = lj2Var instanceof el5;
        if (z4) {
            we6Var = cl5Var.a(((el5) lj2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = cl5Var.s.length();
            boolean z5 = dl5Var != null && dl5Var.k;
            we6Var = new we6(z5, 1, 0, length, cl5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        xe6 t3 = lff.t3(we6Var, rdVar);
        if (t3 != null) {
            byte b = t3.a;
            if (dl5Var == null || !dl5Var.k) {
                dl5Var = null;
            }
            int i3 = t3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (dl5Var != null) {
                    cl5Var.s.f();
                    a = dl5Var.a(j5);
                } else if (z4) {
                    rd3 rd3Var = cl5Var.g;
                    Uri uri = ((el5) lj2Var).y;
                    qd3 qd3Var = (qd3) rd3Var.d.get(uri);
                    a = qd3Var != null ? qd3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    fpb.c(to9.k(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = cl5Var.i.a(lj2Var.d);
                if (a3 != -1 && (u = cl5Var.s.u(a3)) != -1) {
                    a = cl5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long v3 = lff.v3(rdVar);
                cf6Var = v3 != -9223372036854775807L ? new cf6(0, v3) : f27.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    u4f.p(((el5) xg4.l(1, arrayList)) == lj2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((el5) sye.b(arrayList)).a0 = true;
                    }
                }
                cf6Var = f27.y;
            }
            cf6 cf6Var2 = cf6Var;
            a2 = cf6Var2.a();
            this.w.r(ze6Var, lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    mf6 mf6Var = new mf6();
                    mf6Var.a = this.g0;
                    r(new nf6(mf6Var));
                    return cf6Var2;
                }
                this.c.q(this);
            }
            return cf6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        cf6 cf6Var22 = cf6Var;
        a2 = cf6Var22.a();
        this.w.r(ze6Var, lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return cf6Var22;
    }

    @Override // nfa
    public final boolean e() {
        return this.s.Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bf6
    public final void e0(ef6 ef6Var, long j, long j2) {
        lj2 lj2Var = (lj2) ef6Var;
        this.L = null;
        if (lj2Var instanceof yk5) {
            yk5 yk5Var = (yk5) lj2Var;
            byte[] bArr = yk5Var.s;
            cl5 cl5Var = this.d;
            cl5Var.n = bArr;
            xu4 xu4Var = cl5Var.k;
            Uri uri = yk5Var.b.a;
            byte[] bArr2 = yk5Var.x;
            bArr2.getClass();
            wu4 wu4Var = (wu4) xu4Var.b;
            uri.getClass();
        }
        ye6 ye6Var = new ye6(lj2Var.a, lj2Var.b, j);
        q9b q9bVar = lj2Var.r;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        this.r.getClass();
        this.w.q(ze6Var, lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
        if (this.U) {
            this.c.q(this);
            return;
        }
        mf6 mf6Var = new mf6();
        mf6Var.a = this.g0;
        r(new nf6(mf6Var));
    }

    public final void f() {
        u4f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override // nfa
    public final long g() {
        if (z()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(int i) {
        int i2 = i;
        while (true) {
            ArrayList arrayList = this.E;
            if (i2 >= arrayList.size()) {
                el5 el5Var = (el5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= el5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((el5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    public final m9c q(l9c[] l9cVarArr) {
        for (int i = 0; i < l9cVarArr.length; i++) {
            l9c l9cVar = l9cVarArr[i];
            or4[] or4VarArr = new or4[l9cVar.a];
            for (int i2 = 0; i2 < l9cVar.a; i2++) {
                or4 or4Var = l9cVar.d[i2];
                int w = this.h.w(or4Var);
                nr4 a = or4Var.a();
                a.W = w;
                or4VarArr[i2] = new or4(a);
            }
            l9cVarArr[i] = new l9c(l9cVar.b, or4VarArr);
        }
        return new m9c(l9cVarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0572  */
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
    /* JADX WARN: Removed duplicated region for block: B:230:0x0452  */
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
    /* JADX WARN: Removed duplicated region for block: B:54:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x049b  */
    @Override // nfa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(nf6 nf6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        nf6 nf6Var2;
        wu4 wu4Var;
        long j3;
        cl5 cl5Var;
        boolean z;
        Uri b;
        long j4;
        cl5 cl5Var2;
        el5 el5Var;
        long j5;
        jy jyVar;
        boolean z2;
        byte[] bArr;
        f27 f27Var;
        boolean z3;
        byte[] bArr2;
        l93 l93Var;
        ll5 ll5Var;
        cn8 cn8Var;
        r93 r93Var;
        l93 l93Var2;
        boolean z4;
        fq5 fq5Var;
        r48 r48Var;
        u41 u41Var;
        o0c o0cVar;
        byte[] bArr3;
        l93 l93Var3;
        String str;
        qd3 qd3Var;
        bl5 f;
        boolean z5;
        lj2 lj2Var;
        boolean z6;
        long j6;
        qd3 qd3Var2;
        if (!this.k0) {
            f27 f27Var2 = this.s;
            if (!f27Var2.Z() && !f27Var2.V()) {
                if (z()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (dm5 dm5Var : this.M) {
                        dm5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    el5 x = x();
                    boolean z7 = x.Y;
                    long j7 = x.h;
                    if (z7 && x.h()) {
                        long j8 = x.b0;
                        max = j8 != -9223372036854775807L ? j7 + j8 : -9223372036854775807L;
                    } else {
                        max = Math.max(this.g0, j7);
                    }
                    long j9 = this.g0;
                    boolean z8 = this.T;
                    List list3 = this.F;
                    if (z8) {
                        for (dm5 dm5Var2 : this.M) {
                            j9 = Math.max(j9, dm5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                jy jyVar2 = this.y;
                jyVar2.c = null;
                jyVar2.b = false;
                jyVar2.d = null;
                boolean z9 = this.U || !list.isEmpty();
                cl5 cl5Var3 = this.d;
                wu4 wu4Var2 = (wu4) cl5Var3.k.b;
                zl5[] zl5VarArr = cl5Var3.e;
                rd3 rd3Var = cl5Var3.g;
                el5 el5Var2 = list.isEmpty() ? null : (el5) sye.b(list);
                if (el5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    wu4Var = wu4Var2;
                    nf6Var2 = nf6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = cl5Var3.i.a(el5Var2.d);
                    nf6Var2 = nf6Var;
                    wu4Var = wu4Var2;
                }
                long j10 = nf6Var2.a;
                long j11 = max - j10;
                long j12 = cl5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (el5Var2 == null || cl5Var3.r) {
                    j3 = j13;
                    cl5Var = cl5Var3;
                } else {
                    cl5Var = cl5Var3;
                    j3 = j13;
                    long j14 = el5Var2.n - el5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                xq6[] b2 = cl5Var.b(el5Var2, max);
                if (a != -1) {
                    j94 j94Var = cl5Var.s;
                    if (j94Var.a(j94Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        el5 el5Var3 = el5Var2;
                        cl5Var.s.b(j10, j11, j3, list, b2);
                        int m = cl5Var.s.m();
                        boolean z10 = a == m;
                        b = zl5VarArr[m].b();
                        dl5 dl5Var = cl5Var.h;
                        String str2 = (dl5Var == null && dl5Var.k) ? zl5VarArr[m].d : null;
                        if (rd3Var.g(b)) {
                            jyVar2.d = b;
                            cl5Var.q = b;
                            f27Var = f27Var2;
                            jyVar = jyVar2;
                        } else {
                            ol5 b3 = rd3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            cl5Var.r = b3.c;
                            cl5Var.t = b3.o ? j2 : (j16 + b3.u) - rd3Var.M;
                            long j17 = j16 - rd3Var.M;
                            wu4 wu4Var3 = wu4Var;
                            cl5 cl5Var4 = cl5Var;
                            Pair e = cl5Var4.e(el5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || el5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = cl5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = zl5VarArr[a].b();
                                    b3 = rd3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - rd3Var.M;
                                    Pair e2 = cl5Var4.e(el5Var3, false, b3, j18, j15);
                                    el5Var = el5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    cl5Var2 = cl5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    ys5 ys5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = zl5VarArr[a].b();
                                        qd3Var = (qd3) rd3Var.d.get(b4);
                                        if (qd3Var != null) {
                                            HashMap hashMap = qd3Var.b;
                                            u4f.p(hashMap.containsKey(b4));
                                            pd3 pd3Var = (pd3) hashMap.get(b4);
                                            pd3Var.getClass();
                                            pd3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        cl5Var2.o = new ni0();
                                        f27Var = f27Var2;
                                        jyVar = jyVar2;
                                    } else {
                                        bl5 f2 = cl5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            jyVar = jyVar2;
                                            if (!b3.o) {
                                                jyVar.d = b;
                                                cl5Var2.q = b;
                                            } else if (z9 || ys5Var.isEmpty()) {
                                                jyVar.b = true;
                                            } else {
                                                f2 = new bl5((ml5) sye.b(ys5Var), (j5 + ys5Var.size()) - 1, -1);
                                            }
                                            f27Var = f27Var2;
                                        } else {
                                            jyVar = jyVar2;
                                        }
                                        boolean z13 = f2.d;
                                        ml5 ml5Var = f2.a;
                                        cl5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        ll5 ll5Var2 = ml5Var.b;
                                        long j19 = ml5Var.e;
                                        Uri d = (ll5Var2 == null || (str = ll5Var2.h) == null) ? null : yaf.d(str3, str);
                                        yk5 g = cl5Var2.g(d, m, true);
                                        jyVar.c = g;
                                        if (g == null) {
                                            String str4 = ml5Var.h;
                                            Uri d2 = str4 == null ? null : yaf.d(str3, str4);
                                            yk5 g2 = cl5Var2.g(d2, m, false);
                                            jyVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = ml5Var instanceof jl5 ? ((jl5) ml5Var).x || (f2.c == 0 && z12) : z12;
                                                if (el5Var == null) {
                                                    AtomicInteger atomicInteger = el5.d0;
                                                } else if (!b.equals(el5Var.y) || !el5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            nd3 nd3Var = cl5Var2.a;
                                                            l93 l93Var4 = cl5Var2.b;
                                                            or4 or4Var = cl5Var2.f[m];
                                                            List list4 = cl5Var2.j;
                                                            int o = cl5Var2.s.o();
                                                            Object r = cl5Var2.s.r();
                                                            boolean z15 = cl5Var2.m;
                                                            mx4 mx4Var = cl5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) wu4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) wu4Var3.get(d);
                                                            cn8 cn8Var2 = cl5Var2.l;
                                                            AtomicInteger atomicInteger2 = el5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = yaf.d(str3, ml5Var.a);
                                                            f27Var = f27Var2;
                                                            long j21 = ml5Var.r;
                                                            long j22 = ml5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            u4f.l(d3, "The uri must be set.");
                                                            r93 r93Var2 = new r93(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = ml5Var.n;
                                                                str5.getClass();
                                                                bArr2 = el5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                l93Var = new pb(l93Var4, bArr, bArr2);
                                                            } else {
                                                                l93Var = l93Var4;
                                                            }
                                                            ll5Var = ml5Var.b;
                                                            if (ll5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = ll5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = el5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = yaf.d(str3, ll5Var.a);
                                                                cn8Var = cn8Var2;
                                                                long j23 = ll5Var.r;
                                                                long j24 = ll5Var.s;
                                                                u4f.l(d4, "The uri must be set.");
                                                                r93 r93Var3 = new r93(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    l93Var3 = new pb(l93Var4, bArr4, bArr3);
                                                                } else {
                                                                    l93Var3 = l93Var4;
                                                                }
                                                                l93Var2 = l93Var3;
                                                                z4 = z17;
                                                                r93Var = r93Var3;
                                                            } else {
                                                                cn8Var = cn8Var2;
                                                                r93Var = null;
                                                                l93Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + ml5Var.c;
                                                            int i2 = b3.j + ml5Var.d;
                                                            if (el5Var == null) {
                                                                r93 r93Var4 = el5Var.H;
                                                                boolean z18 = r93Var == r93Var4 || (r93Var != null && r93Var4 != null && r93Var.a.equals(r93Var4.a) && r93Var.e == r93Var4.e);
                                                                boolean z19 = b.equals(el5Var.y) && el5Var.Y;
                                                                fq5Var = el5Var.P;
                                                                r48Var = el5Var.Q;
                                                                u41Var = (z18 && z19 && !el5Var.a0 && el5Var.x == i2) ? el5Var.T : null;
                                                            } else {
                                                                fq5Var = new fq5(null);
                                                                r48Var = new r48(10);
                                                                u41Var = null;
                                                            }
                                                            fq5 fq5Var2 = fq5Var;
                                                            r48 r48Var2 = r48Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = ml5Var.w;
                                                            SparseArray sparseArray = mx4Var.a;
                                                            o0cVar = (o0c) sparseArray.get(i2);
                                                            if (o0cVar == null) {
                                                                o0cVar = new o0c(9223372036854775806L);
                                                                sparseArray.put(i2, o0cVar);
                                                            }
                                                            jyVar.c = new el5(nd3Var, l93Var, r93Var2, or4Var, z3, l93Var2, r93Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, o0cVar, ml5Var.f, u41Var, fq5Var2, r48Var2, z2, z14, cn8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                nd3 nd3Var2 = cl5Var2.a;
                                                l93 l93Var42 = cl5Var2.b;
                                                or4 or4Var2 = cl5Var2.f[m];
                                                List list42 = cl5Var2.j;
                                                int o2 = cl5Var2.s.o();
                                                Object r2 = cl5Var2.s.r();
                                                boolean z152 = cl5Var2.m;
                                                mx4 mx4Var2 = cl5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                cn8 cn8Var22 = cl5Var2.l;
                                                AtomicInteger atomicInteger22 = el5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = yaf.d(str3, ml5Var.a);
                                                f27Var = f27Var2;
                                                long j212 = ml5Var.r;
                                                long j222 = ml5Var.s;
                                                if (!z13) {
                                                }
                                                u4f.l(d32, "The uri must be set.");
                                                r93 r93Var22 = new r93(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                ll5Var = ml5Var.b;
                                                if (ll5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + ml5Var.c;
                                                int i22 = b3.j + ml5Var.d;
                                                if (el5Var == null) {
                                                }
                                                fq5 fq5Var22 = fq5Var;
                                                r48 r48Var22 = r48Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = ml5Var.w;
                                                SparseArray sparseArray2 = mx4Var2.a;
                                                o0cVar = (o0c) sparseArray2.get(i22);
                                                if (o0cVar == null) {
                                                }
                                                jyVar.c = new el5(nd3Var2, l93Var, r93Var22, or4Var2, z3, l93Var2, r93Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, o0cVar, ml5Var.f, u41Var, fq5Var22, r48Var22, z2, z14, cn8Var, str2);
                                            }
                                        }
                                        f27Var = f27Var2;
                                    }
                                }
                            }
                            el5Var = el5Var3;
                            cl5Var2 = cl5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            ys5 ys5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = zl5VarArr[a].b();
                                qd3Var = (qd3) rd3Var.d.get(b42);
                                if (qd3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = jyVar.b;
                        lj2Var = (lj2) jyVar.c;
                        Uri uri = (Uri) jyVar.d;
                        if (lj2Var != null) {
                            long j28 = this.l0;
                            if (j28 != Long.MIN_VALUE && lj2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (lj2Var == null) {
                                            if (uri == null || (qd3Var2 = (qd3) ((fl5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            qd3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (lj2Var instanceof el5) {
                                            el5 el5Var4 = (el5) lj2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!x().h()) {
                                                    v(arrayList.size() - 1);
                                                }
                                                if (el5Var4.E && el5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((el5) arrayList.get(size)).h;
                                                        long j30 = el5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && i(size)) {
                                                            v(size);
                                                            el5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = el5Var4;
                                            this.W = el5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(el5Var4);
                                            vs5 p = ys5.p();
                                            for (dm5 dm5Var3 : this.M) {
                                                p.c(Integer.valueOf(dm5Var3.z()));
                                            }
                                            ig9 f3 = p.f();
                                            el5Var4.U = this;
                                            el5Var4.Z = f3;
                                            for (dm5 dm5Var4 : this.M) {
                                                dm5Var4.getClass();
                                                dm5Var4.F = el5Var4.w;
                                                if (el5Var4.c0) {
                                                    dm5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = lj2Var;
                                        f27Var.w0(lj2Var, this, this.r.u3(lj2Var.c));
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
                el5 el5Var32 = el5Var2;
                cl5Var.s.b(j10, j11, j3, list, b2);
                int m2 = cl5Var.s.m();
                if (a == m2) {
                }
                b = zl5VarArr[m2].b();
                dl5 dl5Var2 = cl5Var.h;
                if (dl5Var2 == null) {
                }
                if (rd3Var.g(b)) {
                }
                z5 = jyVar.b;
                lj2Var = (lj2) jyVar.c;
                Uri uri2 = (Uri) jyVar.d;
                if (lj2Var != null) {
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

    @Override // nfa
    public final long s() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.h0;
        }
        long j = this.g0;
        el5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            x = arrayList.size() > 1 ? (el5) f10.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (dm5 dm5Var : this.M) {
                j = Math.max(j, dm5Var.s());
            }
        }
        return j;
    }

    @Override // nfa
    public final void t(long j) {
        f27 f27Var = this.s;
        if (f27Var.V() || z()) {
            return;
        }
        boolean Z = f27Var.Z();
        cl5 cl5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (Z) {
            lj2 lj2Var = this.L;
            lj2Var.getClass();
            if (!(lj2Var instanceof el5) || i(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || lj2Var.h < j2) {
                    if (!(cl5Var.o == null ? cl5Var.s.g(j, lj2Var, list) : false)) {
                        return;
                    }
                }
                f27Var.t();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && cl5Var.c((el5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            v(size);
        }
        int min = Math.min(arrayList.size(), (cl5Var.o != null || cl5Var.s.length() < 2) ? list.size() : cl5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((el5) arrayList.get(min - 1)).h >= this.l0) {
                min--;
                r2 = true;
            }
        }
        if (min < arrayList.size()) {
            v(min);
        }
        if (r2) {
            this.h0 = -9223372036854775807L;
            this.k0 = true;
        }
    }

    public final void v(int i) {
        ArrayList arrayList;
        u4f.p(!this.s.Z());
        while (true) {
            arrayList = this.E;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (i(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = x().n;
        el5 el5Var = (el5) arrayList.get(i);
        dkc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(el5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, el5Var.h);
        } else {
            ((el5) sye.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.C(el5Var.h, this.R, j);
    }

    @Override // bf6
    public final void w(ef6 ef6Var, long j, long j2, boolean z) {
        lj2 lj2Var = (lj2) ef6Var;
        this.L = null;
        ye6 ye6Var = new ye6(lj2Var.a, lj2Var.b, j);
        q9b q9bVar = lj2Var.r;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        this.r.getClass();
        this.w.o(ze6Var, lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
        if (z) {
            return;
        }
        if (z() || this.V == 0) {
            E();
        }
        if (this.V > 0) {
            this.c.q(this);
        }
    }

    public final el5 x() {
        return (el5) f10.g(1, this.E);
    }

    public final boolean z() {
        return this.h0 != -9223372036854775807L;
    }

    @Override // ka4
    public final void l0(c6a c6aVar) {
    }
}
