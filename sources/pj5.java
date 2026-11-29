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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pj5 implements kc6, oc6, bba, j94, qv9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final mj5 G;
    public final mj5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public yi2 L;
    public oj5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public nj5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public np4 W;
    public np4 X;
    public boolean Y;
    public v4c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final dj4 c;
    public int c0;
    public final ni5 d;
    public boolean d0;
    public final oz6 e;
    public boolean[] e0;
    public final np4 f;
    public boolean[] f0;
    public long g0;
    public final xs3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final us3 n;
    public long n0;
    public ps3 o0;
    public pi5 p0;
    public final iaf r;
    public final oz6 s;
    public final kq w;
    public final boolean x;
    public final ry y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [mj5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [mj5] */
    public pj5(String str, int i, dj4 dj4Var, ni5 ni5Var, Map map, oz6 oz6Var, long j, np4 np4Var, xs3 xs3Var, us3 us3Var, iaf iafVar, kq kqVar, int i2, jc9 jc9Var) {
        this.a = str;
        this.b = i;
        this.c = dj4Var;
        this.d = ni5Var;
        this.K = map;
        this.e = oz6Var;
        this.f = np4Var;
        this.h = xs3Var;
        this.n = us3Var;
        this.r = iafVar;
        this.w = kqVar;
        this.x = i2;
        this.s = jc9Var != null ? new oz6((Object) jc9Var, (byte) 5) : new oz6("Loader:HlsSampleStreamWrapper");
        ry ryVar = new ry();
        ryVar.c = null;
        final byte b = 0;
        ryVar.b = false;
        ryVar.d = null;
        this.y = ryVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new oj5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: mj5
            public final /* synthetic */ pj5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                pj5 pj5Var = this.b;
                switch (b2) {
                    case 0:
                        pj5Var.A();
                        break;
                    default:
                        for (oj5 oj5Var : pj5Var.M) {
                            oj5Var.K(pj5Var.l0);
                        }
                        pj5Var.T = true;
                        pj5Var.A();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: mj5
            public final /* synthetic */ pj5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                pj5 pj5Var = this.b;
                switch (b22) {
                    case 0:
                        pj5Var.A();
                        break;
                    default:
                        for (oj5 oj5Var : pj5Var.M) {
                            oj5Var.K(pj5Var.l0);
                        }
                        pj5Var.T = true;
                        pj5Var.A();
                        break;
                }
            }
        };
        this.I = ifc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static wp3 m(int i, int i2) {
        rid.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new wp3();
    }

    public static np4 r(np4 np4Var, np4 np4Var2, boolean z) {
        String b;
        if (np4Var == null) {
            return np4Var2;
        }
        String str = np4Var.l;
        String str2 = np4Var2.t;
        int h = hi7.h(str2);
        if (ifc.v(h, str) == 1) {
            b = ifc.w(h, str);
            str2 = hi7.d(b);
        } else {
            b = hi7.b(str, str2);
        }
        np4Var2.o = np4Var.o;
        np4Var2.p = np4Var.p;
        np4Var2.q = np4Var.q;
        np4Var2.r = np4Var.r;
        mp4 a = np4Var2.a();
        a.a = np4Var.a;
        a.b = np4Var.b;
        a.c = kq5.q(np4Var.c);
        a.d = np4Var.d;
        a.e = np4Var.e;
        a.f = np4Var.f;
        a.i = z ? np4Var.i : -1;
        a.j = z ? np4Var.j : -1;
        a.k = b;
        a.q = np4Var.q;
        a.o = np4Var.p;
        a.n = np4Var.o;
        a.p = np4Var.r;
        if (h == 2) {
            a.z = np4Var.A;
            a.A = np4Var.B;
            a.a(np4Var.F);
        }
        if (str2 != null) {
            a.s = hi7.n(str2);
        }
        int i = np4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        yh7 yh7Var = np4Var.m;
        if (yh7Var != null) {
            yh7 yh7Var2 = np4Var2.m;
            if (yh7Var2 != null) {
                yh7Var = yh7Var2.b(yh7Var);
            }
            a.l = yh7Var;
        }
        return new np4(a);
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
            for (oj5 oj5Var : this.M) {
                if (oj5Var.y() == null) {
                    return;
                }
            }
            v4c v4cVar = this.Z;
            if (v4cVar != null) {
                int i3 = v4cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        oj5[] oj5VarArr = this.M;
                        if (i5 < oj5VarArr.length) {
                            np4 y = oj5VarArr[i5].y();
                            y.getClass();
                            np4 np4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = np4Var.t;
                            int h = hi7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == np4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == hi7.h(str2)) {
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
                    ((lj5) obj).b();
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
                np4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (hi7.m(str3)) {
                    i9 = 2;
                } else if (!hi7.i(str3)) {
                    i9 = hi7.l(str3) ? 3 : -2;
                }
                if (y(i9) > y(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            u4c u4cVar = this.d.i;
            int i10 = u4cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            u4c[] u4cVarArr = new u4c[length];
            int i12 = 0;
            while (i12 < length) {
                np4 y3 = this.M[i12].y();
                y3.getClass();
                np4 np4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    np4[] np4VarArr = new np4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        np4 np4Var3 = u4cVar.d[i13];
                        if (i8 == 1 && np4Var2 != null) {
                            np4Var3 = np4Var3.d(np4Var2);
                        }
                        np4VarArr[i13] = i10 == 1 ? y3.d(np4Var3) : r(np4Var3, y3, true);
                    }
                    u4cVarArr[i12] = new u4c(str4, np4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !hi7.i(y3.t)) {
                        np4Var2 = null;
                    }
                    StringBuilder l = b10.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    mp4 a = r(np4Var2, y3, false).a();
                    a.m = str4;
                    u4cVarArr[i12] = new u4c(sb, new np4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = p(u4cVarArr);
            kze.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.W();
        }
    }

    @Override // j94
    public final void B() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void C() {
        this.s.g();
        ni5 ni5Var = this.d;
        ki0 ki0Var = ni5Var.o;
        if (ki0Var != null) {
            throw ki0Var;
        }
        Uri uri = ni5Var.p;
        if (uri == null || !uri.equals(ni5Var.q)) {
            return;
        }
        ni5Var.g.i(ni5Var.p);
    }

    public final void D(u4c[] u4cVarArr, int... iArr) {
        this.Z = p(u4cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new na5(this.c, (byte) 13));
        this.U = true;
    }

    public final void E() {
        for (oj5 oj5Var : this.M) {
            oj5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        pi5 pi5Var;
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
                pi5Var = (pi5) arrayList.get(i2);
                if (pi5Var.h == j) {
                    break;
                }
            }
        }
        pi5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                oj5 oj5Var = this.M[i];
                if (pi5Var != null) {
                    J = oj5Var.I(pi5Var.g(i));
                } else {
                    long f = f();
                    J = oj5Var.J(j, f == Long.MIN_VALUE || j < f);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        oz6 oz6Var = this.s;
        if (!oz6Var.X()) {
            oz6Var.d = null;
            E();
            return true;
        }
        if (this.T) {
            for (oj5 oj5Var2 : this.M) {
                oj5Var2.l();
            }
        }
        oz6Var.v();
        return true;
    }

    @Override // kc6
    public final void R0(nc6 nc6Var, long j, long j2, int i) {
        yi2 yi2Var = (yi2) nc6Var;
        hc6 hc6Var = new hc6(yi2Var.a, yi2Var.b, j);
        if (i != 0) {
            v4b v4bVar = yi2Var.r;
            hc6Var.d = v4bVar.c;
            hc6Var.e = v4bVar.d;
            hc6Var.f = j2;
            hc6Var.g = v4bVar.b;
        }
        this.w.v(new ic6(hc6Var), yi2Var.c, this.b, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n, i);
    }

    @Override // qv9
    public final void a() {
        this.I.post(this.G);
    }

    @Override // oc6
    public final void b() {
        for (oj5 oj5Var : this.M) {
            oj5Var.G(true);
            rs3 rs3Var = oj5Var.h;
            if (rs3Var != null) {
                rs3Var.c(oj5Var.e);
                oj5Var.h = null;
                oj5Var.g = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // kc6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lc6 c2(nc6 nc6Var, long j, long j2, IOException iOException, int i) {
        fc6 fc6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        lc6 lc6Var;
        boolean a2;
        int i2;
        yi2 yi2Var = (yi2) nc6Var;
        ni5 ni5Var = this.d;
        oi5 oi5Var = ni5Var.h;
        boolean z3 = yi2Var instanceof pi5;
        if (z3 && !((pi5) yi2Var).h() && (iOException instanceof hk5) && ((i2 = ((hk5) iOException).c) == 410 || i2 == 404)) {
            return oz6.x;
        }
        long j4 = yi2Var.r.b;
        hc6 hc6Var = new hc6(yi2Var.a, yi2Var.b, j);
        v4b v4bVar = yi2Var.r;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = j4;
        ic6 ic6Var = new ic6(hc6Var);
        ifc.i0(yi2Var.h);
        ifc.i0(yi2Var.n);
        ee eeVar = new ee((Object) iOException, i, (byte) 8);
        boolean z4 = yi2Var instanceof pi5;
        if (z4) {
            fc6Var = ni5Var.a(((pi5) yi2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = ni5Var.s.length();
            boolean z5 = oi5Var != null && oi5Var.k;
            fc6Var = new fc6(z5, 1, 0, length, ni5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        gc6 u3 = iaf.u3(fc6Var, eeVar);
        if (u3 != null) {
            byte b = u3.a;
            if (oi5Var == null || !oi5Var.k) {
                oi5Var = null;
            }
            int i3 = u3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (oi5Var != null) {
                    ni5Var.s.f();
                    a = oi5Var.a(j5);
                } else if (z4) {
                    uc3 uc3Var = ni5Var.g;
                    Uri uri = ((pi5) yi2Var).y;
                    tc3 tc3Var = (tc3) uc3Var.d.get(uri);
                    a = tc3Var != null ? tc3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    okb.g(mk9.k(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = ni5Var.i.a(yi2Var.d);
                if (a3 != -1 && (u = ni5Var.s.u(a3)) != -1) {
                    a = ni5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long w3 = iaf.w3(eeVar);
                lc6Var = w3 != -9223372036854775807L ? new lc6(0, w3) : oz6.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    kze.p(((pi5) te4.l(1, arrayList)) == yi2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((pi5) nte.b(arrayList)).a0 = true;
                    }
                }
                lc6Var = oz6.y;
            }
            lc6 lc6Var2 = lc6Var;
            a2 = lc6Var2.a();
            this.w.r(ic6Var, yi2Var.c, this.b, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    vc6 vc6Var = new vc6();
                    vc6Var.a = this.g0;
                    s(new wc6(vc6Var));
                    return lc6Var2;
                }
                this.c.r(this);
            }
            return lc6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        lc6 lc6Var22 = lc6Var;
        a2 = lc6Var22.a();
        this.w.r(ic6Var, yi2Var.c, this.b, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return lc6Var22;
    }

    @Override // bba
    public final boolean e() {
        return this.s.X();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [oj5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [oj5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [y4c] */
    /* JADX WARN: Type inference failed for: r5v4, types: [oj5, rv9] */
    /* JADX WARN: Type inference failed for: r5v6, types: [wp3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // j94
    public final y4c e0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            kze.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new oj5(this.e, this.h, this.n, this.K);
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
            oj5[] oj5VarArr = this.M;
            String str = ifc.a;
            ?? copyOf2 = Arrays.copyOf(oj5VarArr, oj5VarArr.length + 1);
            copyOf2[oj5VarArr.length] = r5;
            this.M = (oj5[]) copyOf2;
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
        nj5 nj5Var = this.Q;
        if (nj5Var != null) {
            return nj5Var;
        }
        nj5 nj5Var2 = new nj5(r5, this.x ? 1 : 0);
        this.Q = nj5Var2;
        return nj5Var2;
    }

    @Override // bba
    public final long f() {
        if (z()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kc6
    public final void f0(nc6 nc6Var, long j, long j2) {
        yi2 yi2Var = (yi2) nc6Var;
        this.L = null;
        if (yi2Var instanceof ji5) {
            ji5 ji5Var = (ji5) yi2Var;
            byte[] bArr = ji5Var.s;
            ni5 ni5Var = this.d;
            ni5Var.n = bArr;
            a54 a54Var = ni5Var.k;
            Uri uri = ji5Var.b.a;
            byte[] bArr2 = ji5Var.x;
            bArr2.getClass();
            ts4 ts4Var = (ts4) a54Var.b;
            uri.getClass();
        }
        hc6 hc6Var = new hc6(yi2Var.a, yi2Var.b, j);
        v4b v4bVar = yi2Var.r;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        this.r.getClass();
        this.w.q(ic6Var, yi2Var.c, this.b, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n);
        if (this.U) {
            this.c.r(this);
            return;
        }
        vc6 vc6Var = new vc6();
        vc6Var.a = this.g0;
        s(new wc6(vc6Var));
    }

    public final void g() {
        kze.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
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
                pi5 pi5Var = (pi5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= pi5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((pi5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    public final v4c p(u4c[] u4cVarArr) {
        for (int i = 0; i < u4cVarArr.length; i++) {
            u4c u4cVar = u4cVarArr[i];
            np4[] np4VarArr = new np4[u4cVar.a];
            for (int i2 = 0; i2 < u4cVar.a; i2++) {
                np4 np4Var = u4cVar.d[i2];
                int x = this.h.x(np4Var);
                mp4 a = np4Var.a();
                a.W = x;
                np4VarArr[i2] = new np4(a);
            }
            u4cVarArr[i] = new u4c(u4cVar.b, np4VarArr);
        }
        return new v4c(u4cVarArr);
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
    @Override // bba
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(wc6 wc6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        wc6 wc6Var2;
        ts4 ts4Var;
        long j3;
        ni5 ni5Var;
        boolean z;
        Uri b;
        long j4;
        ni5 ni5Var2;
        pi5 pi5Var;
        long j5;
        ry ryVar;
        boolean z2;
        byte[] bArr;
        oz6 oz6Var;
        boolean z3;
        byte[] bArr2;
        p83 p83Var;
        wi5 wi5Var;
        ti8 ti8Var;
        v83 v83Var;
        p83 p83Var2;
        boolean z4;
        pn5 pn5Var;
        n08 n08Var;
        q41 q41Var;
        wvb wvbVar;
        byte[] bArr3;
        p83 p83Var3;
        String str;
        tc3 tc3Var;
        mi5 f;
        boolean z5;
        yi2 yi2Var;
        boolean z6;
        long j6;
        tc3 tc3Var2;
        if (!this.k0) {
            oz6 oz6Var2 = this.s;
            if (!oz6Var2.X() && !oz6Var2.T()) {
                if (z()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (oj5 oj5Var : this.M) {
                        oj5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    pi5 x = x();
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
                        for (oj5 oj5Var2 : this.M) {
                            j9 = Math.max(j9, oj5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                ry ryVar2 = this.y;
                ryVar2.c = null;
                ryVar2.b = false;
                ryVar2.d = null;
                boolean z9 = this.U || !list.isEmpty();
                ni5 ni5Var3 = this.d;
                ts4 ts4Var2 = (ts4) ni5Var3.k.b;
                kj5[] kj5VarArr = ni5Var3.e;
                uc3 uc3Var = ni5Var3.g;
                pi5 pi5Var2 = list.isEmpty() ? null : (pi5) nte.b(list);
                if (pi5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    ts4Var = ts4Var2;
                    wc6Var2 = wc6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = ni5Var3.i.a(pi5Var2.d);
                    wc6Var2 = wc6Var;
                    ts4Var = ts4Var2;
                }
                long j10 = wc6Var2.a;
                long j11 = max - j10;
                long j12 = ni5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (pi5Var2 == null || ni5Var3.r) {
                    j3 = j13;
                    ni5Var = ni5Var3;
                } else {
                    ni5Var = ni5Var3;
                    j3 = j13;
                    long j14 = pi5Var2.n - pi5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                eo6[] b2 = ni5Var.b(pi5Var2, max);
                if (a != -1) {
                    h84 h84Var = ni5Var.s;
                    if (h84Var.a(h84Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        pi5 pi5Var3 = pi5Var2;
                        ni5Var.s.b(j10, j11, j3, list, b2);
                        int m = ni5Var.s.m();
                        boolean z10 = a == m;
                        b = kj5VarArr[m].b();
                        oi5 oi5Var = ni5Var.h;
                        String str2 = (oi5Var == null && oi5Var.k) ? kj5VarArr[m].d : null;
                        if (uc3Var.g(b)) {
                            ryVar2.d = b;
                            ni5Var.q = b;
                            oz6Var = oz6Var2;
                            ryVar = ryVar2;
                        } else {
                            zi5 b3 = uc3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            ni5Var.r = b3.c;
                            ni5Var.t = b3.o ? j2 : (j16 + b3.u) - uc3Var.M;
                            long j17 = j16 - uc3Var.M;
                            ts4 ts4Var3 = ts4Var;
                            ni5 ni5Var4 = ni5Var;
                            Pair e = ni5Var4.e(pi5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || pi5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = ni5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = kj5VarArr[a].b();
                                    b3 = uc3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - uc3Var.M;
                                    Pair e2 = ni5Var4.e(pi5Var3, false, b3, j18, j15);
                                    pi5Var = pi5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    ni5Var2 = ni5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    kq5 kq5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = kj5VarArr[a].b();
                                        tc3Var = (tc3) uc3Var.d.get(b4);
                                        if (tc3Var != null) {
                                            HashMap hashMap = tc3Var.b;
                                            kze.p(hashMap.containsKey(b4));
                                            sc3 sc3Var = (sc3) hashMap.get(b4);
                                            sc3Var.getClass();
                                            sc3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        ni5Var2.o = new ki0();
                                        oz6Var = oz6Var2;
                                        ryVar = ryVar2;
                                    } else {
                                        mi5 f2 = ni5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            ryVar = ryVar2;
                                            if (!b3.o) {
                                                ryVar.d = b;
                                                ni5Var2.q = b;
                                            } else if (z9 || kq5Var.isEmpty()) {
                                                ryVar.b = true;
                                            } else {
                                                f2 = new mi5((xi5) nte.b(kq5Var), (j5 + kq5Var.size()) - 1, -1);
                                            }
                                            oz6Var = oz6Var2;
                                        } else {
                                            ryVar = ryVar2;
                                        }
                                        boolean z13 = f2.d;
                                        xi5 xi5Var = f2.a;
                                        ni5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        wi5 wi5Var2 = xi5Var.b;
                                        long j19 = xi5Var.e;
                                        Uri d = (wi5Var2 == null || (str = wi5Var2.h) == null) ? null : n5f.d(str3, str);
                                        ji5 g = ni5Var2.g(d, m, true);
                                        ryVar.c = g;
                                        if (g == null) {
                                            String str4 = xi5Var.h;
                                            Uri d2 = str4 == null ? null : n5f.d(str3, str4);
                                            ji5 g2 = ni5Var2.g(d2, m, false);
                                            ryVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = xi5Var instanceof ui5 ? ((ui5) xi5Var).x || (f2.c == 0 && z12) : z12;
                                                if (pi5Var == null) {
                                                    AtomicInteger atomicInteger = pi5.d0;
                                                } else if (!b.equals(pi5Var.y) || !pi5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            qc3 qc3Var = ni5Var2.a;
                                                            p83 p83Var4 = ni5Var2.b;
                                                            np4 np4Var = ni5Var2.f[m];
                                                            List list4 = ni5Var2.j;
                                                            int o = ni5Var2.s.o();
                                                            Object r = ni5Var2.s.r();
                                                            boolean z15 = ni5Var2.m;
                                                            et8 et8Var = ni5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) ts4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) ts4Var3.get(d);
                                                            ti8 ti8Var2 = ni5Var2.l;
                                                            AtomicInteger atomicInteger2 = pi5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = n5f.d(str3, xi5Var.a);
                                                            oz6Var = oz6Var2;
                                                            long j21 = xi5Var.r;
                                                            long j22 = xi5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            kze.l(d3, "The uri must be set.");
                                                            v83 v83Var2 = new v83(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = xi5Var.n;
                                                                str5.getClass();
                                                                bArr2 = pi5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                p83Var = new nb(p83Var4, bArr, bArr2);
                                                            } else {
                                                                p83Var = p83Var4;
                                                            }
                                                            wi5Var = xi5Var.b;
                                                            if (wi5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = wi5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = pi5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = n5f.d(str3, wi5Var.a);
                                                                ti8Var = ti8Var2;
                                                                long j23 = wi5Var.r;
                                                                long j24 = wi5Var.s;
                                                                kze.l(d4, "The uri must be set.");
                                                                v83 v83Var3 = new v83(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    p83Var3 = new nb(p83Var4, bArr4, bArr3);
                                                                } else {
                                                                    p83Var3 = p83Var4;
                                                                }
                                                                p83Var2 = p83Var3;
                                                                z4 = z17;
                                                                v83Var = v83Var3;
                                                            } else {
                                                                ti8Var = ti8Var2;
                                                                v83Var = null;
                                                                p83Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + xi5Var.c;
                                                            int i2 = b3.j + xi5Var.d;
                                                            if (pi5Var == null) {
                                                                v83 v83Var4 = pi5Var.H;
                                                                boolean z18 = v83Var == v83Var4 || (v83Var != null && v83Var4 != null && v83Var.a.equals(v83Var4.a) && v83Var.e == v83Var4.e);
                                                                boolean z19 = b.equals(pi5Var.y) && pi5Var.Y;
                                                                pn5Var = pi5Var.P;
                                                                n08Var = pi5Var.Q;
                                                                q41Var = (z18 && z19 && !pi5Var.a0 && pi5Var.x == i2) ? pi5Var.T : null;
                                                            } else {
                                                                pn5Var = new pn5(null);
                                                                n08Var = new n08(10);
                                                                q41Var = null;
                                                            }
                                                            pn5 pn5Var2 = pn5Var;
                                                            n08 n08Var2 = n08Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = xi5Var.w;
                                                            SparseArray sparseArray = (SparseArray) et8Var.b;
                                                            wvbVar = (wvb) sparseArray.get(i2);
                                                            if (wvbVar == null) {
                                                                wvbVar = new wvb(9223372036854775806L);
                                                                sparseArray.put(i2, wvbVar);
                                                            }
                                                            ryVar.c = new pi5(qc3Var, p83Var, v83Var2, np4Var, z3, p83Var2, v83Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, wvbVar, xi5Var.f, q41Var, pn5Var2, n08Var2, z2, z14, ti8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                qc3 qc3Var2 = ni5Var2.a;
                                                p83 p83Var42 = ni5Var2.b;
                                                np4 np4Var2 = ni5Var2.f[m];
                                                List list42 = ni5Var2.j;
                                                int o2 = ni5Var2.s.o();
                                                Object r2 = ni5Var2.s.r();
                                                boolean z152 = ni5Var2.m;
                                                et8 et8Var2 = ni5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                ti8 ti8Var22 = ni5Var2.l;
                                                AtomicInteger atomicInteger22 = pi5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = n5f.d(str3, xi5Var.a);
                                                oz6Var = oz6Var2;
                                                long j212 = xi5Var.r;
                                                long j222 = xi5Var.s;
                                                if (!z13) {
                                                }
                                                kze.l(d32, "The uri must be set.");
                                                v83 v83Var22 = new v83(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                wi5Var = xi5Var.b;
                                                if (wi5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + xi5Var.c;
                                                int i22 = b3.j + xi5Var.d;
                                                if (pi5Var == null) {
                                                }
                                                pn5 pn5Var22 = pn5Var;
                                                n08 n08Var22 = n08Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = xi5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) et8Var2.b;
                                                wvbVar = (wvb) sparseArray2.get(i22);
                                                if (wvbVar == null) {
                                                }
                                                ryVar.c = new pi5(qc3Var2, p83Var, v83Var22, np4Var2, z3, p83Var2, v83Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, wvbVar, xi5Var.f, q41Var, pn5Var22, n08Var22, z2, z14, ti8Var, str2);
                                            }
                                        }
                                        oz6Var = oz6Var2;
                                    }
                                }
                            }
                            pi5Var = pi5Var3;
                            ni5Var2 = ni5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            kq5 kq5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = kj5VarArr[a].b();
                                tc3Var = (tc3) uc3Var.d.get(b42);
                                if (tc3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = ryVar.b;
                        yi2Var = (yi2) ryVar.c;
                        Uri uri = (Uri) ryVar.d;
                        if (yi2Var != null) {
                            long j28 = this.l0;
                            if (j28 != Long.MIN_VALUE && yi2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (yi2Var == null) {
                                            if (uri == null || (tc3Var2 = (tc3) ((qi5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            tc3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (yi2Var instanceof pi5) {
                                            pi5 pi5Var4 = (pi5) yi2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!x().h()) {
                                                    v(arrayList.size() - 1);
                                                }
                                                if (pi5Var4.E && pi5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((pi5) arrayList.get(size)).h;
                                                        long j30 = pi5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && i(size)) {
                                                            v(size);
                                                            pi5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = pi5Var4;
                                            this.W = pi5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(pi5Var4);
                                            hq5 p = kq5.p();
                                            for (oj5 oj5Var3 : this.M) {
                                                p.c(Integer.valueOf(oj5Var3.z()));
                                            }
                                            bc9 f3 = p.f();
                                            pi5Var4.U = this;
                                            pi5Var4.Z = f3;
                                            for (oj5 oj5Var4 : this.M) {
                                                oj5Var4.getClass();
                                                oj5Var4.F = pi5Var4.w;
                                                if (pi5Var4.c0) {
                                                    oj5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = yi2Var;
                                        oz6Var.t0(yi2Var, this, this.r.v3(yi2Var.c));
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
                pi5 pi5Var32 = pi5Var2;
                ni5Var.s.b(j10, j11, j3, list, b2);
                int m2 = ni5Var.s.m();
                if (a == m2) {
                }
                b = kj5VarArr[m2].b();
                oi5 oi5Var2 = ni5Var.h;
                if (oi5Var2 == null) {
                }
                if (uc3Var.g(b)) {
                }
                z5 = ryVar.b;
                yi2Var = (yi2) ryVar.c;
                Uri uri2 = (Uri) ryVar.d;
                if (yi2Var != null) {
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

    @Override // bba
    public final long t() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.h0;
        }
        long j = this.g0;
        pi5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            x = arrayList.size() > 1 ? (pi5) b10.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (oj5 oj5Var : this.M) {
                j = Math.max(j, oj5Var.s());
            }
        }
        return j;
    }

    @Override // bba
    public final void u(long j) {
        oz6 oz6Var = this.s;
        if (oz6Var.T() || z()) {
            return;
        }
        boolean X = oz6Var.X();
        ni5 ni5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (X) {
            yi2 yi2Var = this.L;
            yi2Var.getClass();
            if (!(yi2Var instanceof pi5) || i(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || yi2Var.h < j2) {
                    if (!(ni5Var.o == null ? ni5Var.s.g(j, yi2Var, list) : false)) {
                        return;
                    }
                }
                oz6Var.v();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && ni5Var.c((pi5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            v(size);
        }
        int min = Math.min(arrayList.size(), (ni5Var.o != null || ni5Var.s.length() < 2) ? list.size() : ni5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((pi5) arrayList.get(min - 1)).h >= this.l0) {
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
        kze.p(!this.s.X());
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
        pi5 pi5Var = (pi5) arrayList.get(i);
        ifc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(pi5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, pi5Var.h);
        } else {
            ((pi5) nte.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.C(pi5Var.h, this.R, j);
    }

    @Override // kc6
    public final void w(nc6 nc6Var, long j, long j2, boolean z) {
        yi2 yi2Var = (yi2) nc6Var;
        this.L = null;
        hc6 hc6Var = new hc6(yi2Var.a, yi2Var.b, j);
        v4b v4bVar = yi2Var.r;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        this.r.getClass();
        this.w.o(ic6Var, yi2Var.c, this.b, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n);
        if (z) {
            return;
        }
        if (z() || this.V == 0) {
            E();
        }
        if (this.V > 0) {
            this.c.r(this);
        }
    }

    public final pi5 x() {
        return (pi5) b10.g(1, this.E);
    }

    public final boolean z() {
        return this.h0 != -9223372036854775807L;
    }

    @Override // j94
    public final void m0(s1a s1aVar) {
    }
}
