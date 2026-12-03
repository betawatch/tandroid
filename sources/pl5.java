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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pl5 implements ke6, oe6, uda, ga4, gy9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final ml5 G;
    public final ml5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public gj2 L;
    public ol5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public nl5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public cr4 W;
    public cr4 X;
    public boolean Y;
    public r7c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final bo4 c;
    public int c0;
    public final mk5 d;
    public boolean d0;
    public final n17 e;
    public boolean[] e0;
    public final cr4 f;
    public boolean[] f0;
    public long g0;
    public final qt3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final nt3 n;
    public long n0;
    public it3 o0;
    public pk5 p0;
    public final qdf r;
    public final n17 s;
    public final wp w;
    public final boolean x;
    public final dy y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [ml5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [ml5] */
    public pl5(String str, int i, bo4 bo4Var, mk5 mk5Var, Map map, n17 n17Var, long j, cr4 cr4Var, qt3 qt3Var, nt3 nt3Var, qdf qdfVar, wp wpVar, int i2, af9 af9Var) {
        this.a = str;
        this.b = i;
        this.c = bo4Var;
        this.d = mk5Var;
        this.K = map;
        this.e = n17Var;
        this.f = cr4Var;
        this.h = qt3Var;
        this.n = nt3Var;
        this.r = qdfVar;
        this.w = wpVar;
        this.x = i2;
        this.s = af9Var != null ? new n17((Object) af9Var, (byte) 5) : new n17("Loader:HlsSampleStreamWrapper");
        dy dyVar = new dy();
        dyVar.c = null;
        final byte b = 0;
        dyVar.b = false;
        dyVar.d = null;
        this.y = dyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new ol5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: ml5
            public final /* synthetic */ pl5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                pl5 pl5Var = this.b;
                switch (b2) {
                    case 0:
                        pl5Var.A();
                        break;
                    default:
                        for (ol5 ol5Var : pl5Var.M) {
                            ol5Var.K(pl5Var.l0);
                        }
                        pl5Var.T = true;
                        pl5Var.A();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: ml5
            public final /* synthetic */ pl5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                pl5 pl5Var = this.b;
                switch (b22) {
                    case 0:
                        pl5Var.A();
                        break;
                    default:
                        for (ol5 ol5Var : pl5Var.M) {
                            ol5Var.K(pl5Var.l0);
                        }
                        pl5Var.T = true;
                        pl5Var.A();
                        break;
                }
            }
        };
        this.I = gic.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static qq3 m(int i, int i2) {
        amd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new qq3();
    }

    public static cr4 t(cr4 cr4Var, cr4 cr4Var2, boolean z) {
        String b;
        if (cr4Var == null) {
            return cr4Var2;
        }
        String str = cr4Var.l;
        String str2 = cr4Var2.t;
        int h = ik7.h(str2);
        if (gic.v(h, str) == 1) {
            b = gic.w(h, str);
            str2 = ik7.d(b);
        } else {
            b = ik7.b(str, str2);
        }
        cr4Var2.o = cr4Var.o;
        cr4Var2.p = cr4Var.p;
        cr4Var2.q = cr4Var.q;
        cr4Var2.r = cr4Var.r;
        br4 a = cr4Var2.a();
        a.a = cr4Var.a;
        a.b = cr4Var.b;
        a.c = is5.q(cr4Var.c);
        a.d = cr4Var.d;
        a.e = cr4Var.e;
        a.f = cr4Var.f;
        a.i = z ? cr4Var.i : -1;
        a.j = z ? cr4Var.j : -1;
        a.k = b;
        a.q = cr4Var.q;
        a.o = cr4Var.p;
        a.n = cr4Var.o;
        a.p = cr4Var.r;
        if (h == 2) {
            a.z = cr4Var.A;
            a.A = cr4Var.B;
            a.a(cr4Var.F);
        }
        if (str2 != null) {
            a.s = ik7.n(str2);
        }
        int i = cr4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        zj7 zj7Var = cr4Var.m;
        if (zj7Var != null) {
            zj7 zj7Var2 = cr4Var2.m;
            if (zj7Var2 != null) {
                zj7Var = zj7Var2.b(zj7Var);
            }
            a.l = zj7Var;
        }
        return new cr4(a);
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
            for (ol5 ol5Var : this.M) {
                if (ol5Var.y() == null) {
                    return;
                }
            }
            r7c r7cVar = this.Z;
            if (r7cVar != null) {
                int i3 = r7cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        ol5[] ol5VarArr = this.M;
                        if (i5 < ol5VarArr.length) {
                            cr4 y = ol5VarArr[i5].y();
                            y.getClass();
                            cr4 cr4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = cr4Var.t;
                            int h = ik7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == cr4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == ik7.h(str2)) {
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
                    ((ll5) obj).b();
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
                cr4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (ik7.m(str3)) {
                    i9 = 2;
                } else if (!ik7.i(str3)) {
                    i9 = ik7.l(str3) ? 3 : -2;
                }
                if (y(i9) > y(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            q7c q7cVar = this.d.i;
            int i10 = q7cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            q7c[] q7cVarArr = new q7c[length];
            int i12 = 0;
            while (i12 < length) {
                cr4 y3 = this.M[i12].y();
                y3.getClass();
                cr4 cr4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    cr4[] cr4VarArr = new cr4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        cr4 cr4Var3 = q7cVar.d[i13];
                        if (i8 == 1 && cr4Var2 != null) {
                            cr4Var3 = cr4Var3.d(cr4Var2);
                        }
                        cr4VarArr[i13] = i10 == 1 ? y3.d(cr4Var3) : t(cr4Var3, y3, true);
                    }
                    q7cVarArr[i12] = new q7c(str4, cr4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !ik7.i(y3.t)) {
                        cr4Var2 = null;
                    }
                    StringBuilder l = z00.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    br4 a = t(cr4Var2, y3, false).a();
                    a.m = str4;
                    q7cVarArr[i12] = new q7c(sb, new cr4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = p(q7cVarArr);
            v2f.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.T();
        }
    }

    @Override // ga4
    public final void B() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void C() {
        this.s.g();
        mk5 mk5Var = this.d;
        hi0 hi0Var = mk5Var.o;
        if (hi0Var != null) {
            throw hi0Var;
        }
        Uri uri = mk5Var.p;
        if (uri == null || !uri.equals(mk5Var.q)) {
            return;
        }
        mk5Var.g.i(mk5Var.p);
    }

    public final void D(q7c[] q7cVarArr, int... iArr) {
        this.Z = p(q7cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new qc5(this.c, (byte) 12));
        this.U = true;
    }

    public final void E() {
        for (ol5 ol5Var : this.M) {
            ol5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        pk5 pk5Var;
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
                pk5Var = (pk5) arrayList.get(i2);
                if (pk5Var.h == j) {
                    break;
                }
            }
        }
        pk5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                ol5 ol5Var = this.M[i];
                if (pk5Var != null) {
                    J = ol5Var.I(pk5Var.g(i));
                } else {
                    long e = e();
                    J = ol5Var.J(j, e == Long.MIN_VALUE || j < e);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        n17 n17Var = this.s;
        if (!n17Var.Z()) {
            n17Var.d = null;
            E();
            return true;
        }
        if (this.T) {
            for (ol5 ol5Var2 : this.M) {
                ol5Var2.l();
            }
        }
        n17Var.w();
        return true;
    }

    @Override // ke6
    public final void R0(ne6 ne6Var, long j, long j2, int i) {
        gj2 gj2Var = (gj2) ne6Var;
        he6 he6Var = new he6(gj2Var.a, gj2Var.b, j);
        if (i != 0) {
            t7b t7bVar = gj2Var.r;
            he6Var.d = t7bVar.c;
            he6Var.e = t7bVar.d;
            he6Var.f = j2;
            he6Var.g = t7bVar.b;
        }
        this.w.v(new ie6(he6Var), gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, i);
    }

    @Override // gy9
    public final void a() {
        this.I.post(this.G);
    }

    @Override // oe6
    public final void b() {
        for (ol5 ol5Var : this.M) {
            ol5Var.G(true);
            kt3 kt3Var = ol5Var.h;
            if (kt3Var != null) {
                kt3Var.c(ol5Var.e);
                ol5Var.h = null;
                ol5Var.g = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // ke6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final le6 c2(ne6 ne6Var, long j, long j2, IOException iOException, int i) {
        fe6 fe6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        le6 le6Var;
        boolean a2;
        int i2;
        gj2 gj2Var = (gj2) ne6Var;
        mk5 mk5Var = this.d;
        ok5 ok5Var = mk5Var.h;
        boolean z3 = gj2Var instanceof pk5;
        if (z3 && !((pk5) gj2Var).h() && (iOException instanceof hm5) && ((i2 = ((hm5) iOException).c) == 410 || i2 == 404)) {
            return n17.x;
        }
        long j4 = gj2Var.r.b;
        he6 he6Var = new he6(gj2Var.a, gj2Var.b, j);
        t7b t7bVar = gj2Var.r;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = j4;
        ie6 ie6Var = new ie6(he6Var);
        gic.i0(gj2Var.h);
        gic.i0(gj2Var.n);
        ld ldVar = new ld((Object) iOException, i, (byte) 8);
        boolean z4 = gj2Var instanceof pk5;
        if (z4) {
            fe6Var = mk5Var.a(((pk5) gj2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = mk5Var.s.length();
            boolean z5 = ok5Var != null && ok5Var.k;
            fe6Var = new fe6(z5, 1, 0, length, mk5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        ge6 u3 = qdf.u3(fe6Var, ldVar);
        if (u3 != null) {
            byte b = u3.a;
            if (ok5Var == null || !ok5Var.k) {
                ok5Var = null;
            }
            int i3 = u3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (ok5Var != null) {
                    mk5Var.s.f();
                    a = ok5Var.a(j5);
                } else if (z4) {
                    ld3 ld3Var = mk5Var.g;
                    Uri uri = ((pk5) gj2Var).y;
                    kd3 kd3Var = (kd3) ld3Var.d.get(uri);
                    a = kd3Var != null ? kd3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    jnb.g(cn9.k(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = mk5Var.i.a(gj2Var.d);
                if (a3 != -1 && (u = mk5Var.s.u(a3)) != -1) {
                    a = mk5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long w3 = qdf.w3(ldVar);
                le6Var = w3 != -9223372036854775807L ? new le6(0, w3) : n17.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    v2f.p(((pk5) ig4.l(1, arrayList)) == gj2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((pk5) xwe.b(arrayList)).a0 = true;
                    }
                }
                le6Var = n17.y;
            }
            le6 le6Var2 = le6Var;
            a2 = le6Var2.a();
            this.w.r(ie6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    ve6 ve6Var = new ve6();
                    ve6Var.a = this.g0;
                    r(new we6(ve6Var));
                    return le6Var2;
                }
                this.c.t(this);
            }
            return le6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        le6 le6Var22 = le6Var;
        a2 = le6Var22.a();
        this.w.r(ie6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return le6Var22;
    }

    @Override // uda
    public final long e() {
        if (z()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [ol5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [ol5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [u7c] */
    /* JADX WARN: Type inference failed for: r5v4, types: [hy9, ol5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [qq3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // ga4
    public final u7c e0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            v2f.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new ol5(this.e, this.h, this.n, this.K);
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
            ol5[] ol5VarArr = this.M;
            String str = gic.a;
            ?? copyOf2 = Arrays.copyOf(ol5VarArr, ol5VarArr.length + 1);
            copyOf2[ol5VarArr.length] = r5;
            this.M = (ol5[]) copyOf2;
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
        nl5 nl5Var = this.Q;
        if (nl5Var != null) {
            return nl5Var;
        }
        nl5 nl5Var2 = new nl5(r5, this.x ? 1 : 0);
        this.Q = nl5Var2;
        return nl5Var2;
    }

    @Override // uda
    public final boolean f() {
        return this.s.Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ke6
    public final void f0(ne6 ne6Var, long j, long j2) {
        gj2 gj2Var = (gj2) ne6Var;
        this.L = null;
        if (gj2Var instanceof ik5) {
            ik5 ik5Var = (ik5) gj2Var;
            byte[] bArr = ik5Var.s;
            mk5 mk5Var = this.d;
            mk5Var.n = bArr;
            fj4 fj4Var = mk5Var.k;
            Uri uri = ik5Var.b.a;
            byte[] bArr2 = ik5Var.x;
            bArr2.getClass();
            iu4 iu4Var = (iu4) fj4Var.b;
            uri.getClass();
        }
        he6 he6Var = new he6(gj2Var.a, gj2Var.b, j);
        t7b t7bVar = gj2Var.r;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        this.r.getClass();
        this.w.q(ie6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (this.U) {
            this.c.t(this);
            return;
        }
        ve6 ve6Var = new ve6();
        ve6Var.a = this.g0;
        r(new we6(ve6Var));
    }

    public final void g() {
        v2f.p(this.U);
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
                pk5 pk5Var = (pk5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= pk5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((pk5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    public final r7c p(q7c[] q7cVarArr) {
        for (int i = 0; i < q7cVarArr.length; i++) {
            q7c q7cVar = q7cVarArr[i];
            cr4[] cr4VarArr = new cr4[q7cVar.a];
            for (int i2 = 0; i2 < q7cVar.a; i2++) {
                cr4 cr4Var = q7cVar.d[i2];
                int x = this.h.x(cr4Var);
                br4 a = cr4Var.a();
                a.W = x;
                cr4VarArr[i2] = new cr4(a);
            }
            q7cVarArr[i] = new q7c(q7cVar.b, cr4VarArr);
        }
        return new r7c(q7cVarArr);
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
    @Override // uda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(we6 we6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        we6 we6Var2;
        iu4 iu4Var;
        long j3;
        mk5 mk5Var;
        boolean z;
        Uri b;
        long j4;
        mk5 mk5Var2;
        pk5 pk5Var;
        long j5;
        dy dyVar;
        boolean z2;
        byte[] bArr;
        n17 n17Var;
        boolean z3;
        byte[] bArr2;
        g93 g93Var;
        wk5 wk5Var;
        nl8 nl8Var;
        m93 m93Var;
        g93 g93Var2;
        boolean z4;
        pp5 pp5Var;
        c38 c38Var;
        o41 o41Var;
        ryb rybVar;
        byte[] bArr3;
        g93 g93Var3;
        String str;
        kd3 kd3Var;
        lk5 f;
        boolean z5;
        gj2 gj2Var;
        boolean z6;
        long j6;
        kd3 kd3Var2;
        if (!this.k0) {
            n17 n17Var2 = this.s;
            if (!n17Var2.Z() && !n17Var2.V()) {
                if (z()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (ol5 ol5Var : this.M) {
                        ol5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    pk5 x = x();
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
                        for (ol5 ol5Var2 : this.M) {
                            j9 = Math.max(j9, ol5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                dy dyVar2 = this.y;
                dyVar2.c = null;
                dyVar2.b = false;
                dyVar2.d = null;
                boolean z9 = this.U || !list.isEmpty();
                mk5 mk5Var3 = this.d;
                iu4 iu4Var2 = (iu4) mk5Var3.k.b;
                kl5[] kl5VarArr = mk5Var3.e;
                ld3 ld3Var = mk5Var3.g;
                pk5 pk5Var2 = list.isEmpty() ? null : (pk5) xwe.b(list);
                if (pk5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    iu4Var = iu4Var2;
                    we6Var2 = we6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = mk5Var3.i.a(pk5Var2.d);
                    we6Var2 = we6Var;
                    iu4Var = iu4Var2;
                }
                long j10 = we6Var2.a;
                long j11 = max - j10;
                long j12 = mk5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (pk5Var2 == null || mk5Var3.r) {
                    j3 = j13;
                    mk5Var = mk5Var3;
                } else {
                    mk5Var = mk5Var3;
                    j3 = j13;
                    long j14 = pk5Var2.n - pk5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                eq6[] b2 = mk5Var.b(pk5Var2, max);
                if (a != -1) {
                    f94 f94Var = mk5Var.s;
                    if (f94Var.a(f94Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        pk5 pk5Var3 = pk5Var2;
                        mk5Var.s.b(j10, j11, j3, list, b2);
                        int m = mk5Var.s.m();
                        boolean z10 = a == m;
                        b = kl5VarArr[m].b();
                        ok5 ok5Var = mk5Var.h;
                        String str2 = (ok5Var == null && ok5Var.k) ? kl5VarArr[m].d : null;
                        if (ld3Var.g(b)) {
                            dyVar2.d = b;
                            mk5Var.q = b;
                            n17Var = n17Var2;
                            dyVar = dyVar2;
                        } else {
                            zk5 b3 = ld3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            mk5Var.r = b3.c;
                            mk5Var.t = b3.o ? j2 : (j16 + b3.u) - ld3Var.M;
                            long j17 = j16 - ld3Var.M;
                            iu4 iu4Var3 = iu4Var;
                            mk5 mk5Var4 = mk5Var;
                            Pair e = mk5Var4.e(pk5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || pk5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = mk5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = kl5VarArr[a].b();
                                    b3 = ld3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - ld3Var.M;
                                    Pair e2 = mk5Var4.e(pk5Var3, false, b3, j18, j15);
                                    pk5Var = pk5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    mk5Var2 = mk5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    is5 is5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = kl5VarArr[a].b();
                                        kd3Var = (kd3) ld3Var.d.get(b4);
                                        if (kd3Var != null) {
                                            HashMap hashMap = kd3Var.b;
                                            v2f.p(hashMap.containsKey(b4));
                                            jd3 jd3Var = (jd3) hashMap.get(b4);
                                            jd3Var.getClass();
                                            jd3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        mk5Var2.o = new hi0();
                                        n17Var = n17Var2;
                                        dyVar = dyVar2;
                                    } else {
                                        lk5 f2 = mk5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            dyVar = dyVar2;
                                            if (!b3.o) {
                                                dyVar.d = b;
                                                mk5Var2.q = b;
                                            } else if (z9 || is5Var.isEmpty()) {
                                                dyVar.b = true;
                                            } else {
                                                f2 = new lk5((xk5) xwe.b(is5Var), (j5 + is5Var.size()) - 1, -1);
                                            }
                                            n17Var = n17Var2;
                                        } else {
                                            dyVar = dyVar2;
                                        }
                                        boolean z13 = f2.d;
                                        xk5 xk5Var = f2.a;
                                        mk5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        wk5 wk5Var2 = xk5Var.b;
                                        long j19 = xk5Var.e;
                                        Uri d = (wk5Var2 == null || (str = wk5Var2.h) == null) ? null : z8f.d(str3, str);
                                        ik5 g = mk5Var2.g(d, m, true);
                                        dyVar.c = g;
                                        if (g == null) {
                                            String str4 = xk5Var.h;
                                            Uri d2 = str4 == null ? null : z8f.d(str3, str4);
                                            ik5 g2 = mk5Var2.g(d2, m, false);
                                            dyVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = xk5Var instanceof uk5 ? ((uk5) xk5Var).x || (f2.c == 0 && z12) : z12;
                                                if (pk5Var == null) {
                                                    AtomicInteger atomicInteger = pk5.d0;
                                                } else if (!b.equals(pk5Var.y) || !pk5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            hd3 hd3Var = mk5Var2.a;
                                                            g93 g93Var4 = mk5Var2.b;
                                                            cr4 cr4Var = mk5Var2.f[m];
                                                            List list4 = mk5Var2.j;
                                                            int o = mk5Var2.s.o();
                                                            Object r = mk5Var2.s.r();
                                                            boolean z15 = mk5Var2.m;
                                                            ww4 ww4Var = mk5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) iu4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) iu4Var3.get(d);
                                                            nl8 nl8Var2 = mk5Var2.l;
                                                            AtomicInteger atomicInteger2 = pk5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = z8f.d(str3, xk5Var.a);
                                                            n17Var = n17Var2;
                                                            long j21 = xk5Var.r;
                                                            long j22 = xk5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            v2f.l(d3, "The uri must be set.");
                                                            m93 m93Var2 = new m93(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = xk5Var.n;
                                                                str5.getClass();
                                                                bArr2 = pk5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                g93Var = new nb(g93Var4, bArr, bArr2);
                                                            } else {
                                                                g93Var = g93Var4;
                                                            }
                                                            wk5Var = xk5Var.b;
                                                            if (wk5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = wk5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = pk5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = z8f.d(str3, wk5Var.a);
                                                                nl8Var = nl8Var2;
                                                                long j23 = wk5Var.r;
                                                                long j24 = wk5Var.s;
                                                                v2f.l(d4, "The uri must be set.");
                                                                m93 m93Var3 = new m93(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    g93Var3 = new nb(g93Var4, bArr4, bArr3);
                                                                } else {
                                                                    g93Var3 = g93Var4;
                                                                }
                                                                g93Var2 = g93Var3;
                                                                z4 = z17;
                                                                m93Var = m93Var3;
                                                            } else {
                                                                nl8Var = nl8Var2;
                                                                m93Var = null;
                                                                g93Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + xk5Var.c;
                                                            int i2 = b3.j + xk5Var.d;
                                                            if (pk5Var == null) {
                                                                m93 m93Var4 = pk5Var.H;
                                                                boolean z18 = m93Var == m93Var4 || (m93Var != null && m93Var4 != null && m93Var.a.equals(m93Var4.a) && m93Var.e == m93Var4.e);
                                                                boolean z19 = b.equals(pk5Var.y) && pk5Var.Y;
                                                                pp5Var = pk5Var.P;
                                                                c38Var = pk5Var.Q;
                                                                o41Var = (z18 && z19 && !pk5Var.a0 && pk5Var.x == i2) ? pk5Var.T : null;
                                                            } else {
                                                                pp5Var = new pp5(null);
                                                                c38Var = new c38(10);
                                                                o41Var = null;
                                                            }
                                                            pp5 pp5Var2 = pp5Var;
                                                            c38 c38Var2 = c38Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = xk5Var.w;
                                                            SparseArray sparseArray = ww4Var.a;
                                                            rybVar = (ryb) sparseArray.get(i2);
                                                            if (rybVar == null) {
                                                                rybVar = new ryb(9223372036854775806L);
                                                                sparseArray.put(i2, rybVar);
                                                            }
                                                            dyVar.c = new pk5(hd3Var, g93Var, m93Var2, cr4Var, z3, g93Var2, m93Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, rybVar, xk5Var.f, o41Var, pp5Var2, c38Var2, z2, z14, nl8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                hd3 hd3Var2 = mk5Var2.a;
                                                g93 g93Var42 = mk5Var2.b;
                                                cr4 cr4Var2 = mk5Var2.f[m];
                                                List list42 = mk5Var2.j;
                                                int o2 = mk5Var2.s.o();
                                                Object r2 = mk5Var2.s.r();
                                                boolean z152 = mk5Var2.m;
                                                ww4 ww4Var2 = mk5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                nl8 nl8Var22 = mk5Var2.l;
                                                AtomicInteger atomicInteger22 = pk5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = z8f.d(str3, xk5Var.a);
                                                n17Var = n17Var2;
                                                long j212 = xk5Var.r;
                                                long j222 = xk5Var.s;
                                                if (!z13) {
                                                }
                                                v2f.l(d32, "The uri must be set.");
                                                m93 m93Var22 = new m93(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                wk5Var = xk5Var.b;
                                                if (wk5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + xk5Var.c;
                                                int i22 = b3.j + xk5Var.d;
                                                if (pk5Var == null) {
                                                }
                                                pp5 pp5Var22 = pp5Var;
                                                c38 c38Var22 = c38Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = xk5Var.w;
                                                SparseArray sparseArray2 = ww4Var2.a;
                                                rybVar = (ryb) sparseArray2.get(i22);
                                                if (rybVar == null) {
                                                }
                                                dyVar.c = new pk5(hd3Var2, g93Var, m93Var22, cr4Var2, z3, g93Var2, m93Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, rybVar, xk5Var.f, o41Var, pp5Var22, c38Var22, z2, z14, nl8Var, str2);
                                            }
                                        }
                                        n17Var = n17Var2;
                                    }
                                }
                            }
                            pk5Var = pk5Var3;
                            mk5Var2 = mk5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            is5 is5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = kl5VarArr[a].b();
                                kd3Var = (kd3) ld3Var.d.get(b42);
                                if (kd3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = dyVar.b;
                        gj2Var = (gj2) dyVar.c;
                        Uri uri = (Uri) dyVar.d;
                        if (gj2Var != null) {
                            long j28 = this.l0;
                            if (j28 != Long.MIN_VALUE && gj2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (gj2Var == null) {
                                            if (uri == null || (kd3Var2 = (kd3) ((qk5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            kd3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (gj2Var instanceof pk5) {
                                            pk5 pk5Var4 = (pk5) gj2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!x().h()) {
                                                    v(arrayList.size() - 1);
                                                }
                                                if (pk5Var4.E && pk5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((pk5) arrayList.get(size)).h;
                                                        long j30 = pk5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && i(size)) {
                                                            v(size);
                                                            pk5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = pk5Var4;
                                            this.W = pk5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(pk5Var4);
                                            fs5 p = is5.p();
                                            for (ol5 ol5Var3 : this.M) {
                                                p.c(Integer.valueOf(ol5Var3.z()));
                                            }
                                            se9 f3 = p.f();
                                            pk5Var4.U = this;
                                            pk5Var4.Z = f3;
                                            for (ol5 ol5Var4 : this.M) {
                                                ol5Var4.getClass();
                                                ol5Var4.F = pk5Var4.w;
                                                if (pk5Var4.c0) {
                                                    ol5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = gj2Var;
                                        n17Var.y0(gj2Var, this, this.r.v3(gj2Var.c));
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
                pk5 pk5Var32 = pk5Var2;
                mk5Var.s.b(j10, j11, j3, list, b2);
                int m2 = mk5Var.s.m();
                if (a == m2) {
                }
                b = kl5VarArr[m2].b();
                ok5 ok5Var2 = mk5Var.h;
                if (ok5Var2 == null) {
                }
                if (ld3Var.g(b)) {
                }
                z5 = dyVar.b;
                gj2Var = (gj2) dyVar.c;
                Uri uri2 = (Uri) dyVar.d;
                if (gj2Var != null) {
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

    @Override // uda
    public final long s() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.h0;
        }
        long j = this.g0;
        pk5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            x = arrayList.size() > 1 ? (pk5) z00.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (ol5 ol5Var : this.M) {
                j = Math.max(j, ol5Var.s());
            }
        }
        return j;
    }

    @Override // uda
    public final void u(long j) {
        n17 n17Var = this.s;
        if (n17Var.V() || z()) {
            return;
        }
        boolean Z = n17Var.Z();
        mk5 mk5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (Z) {
            gj2 gj2Var = this.L;
            gj2Var.getClass();
            if (!(gj2Var instanceof pk5) || i(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || gj2Var.h < j2) {
                    if (!(mk5Var.o == null ? mk5Var.s.g(j, gj2Var, list) : false)) {
                        return;
                    }
                }
                n17Var.w();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && mk5Var.c((pk5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            v(size);
        }
        int min = Math.min(arrayList.size(), (mk5Var.o != null || mk5Var.s.length() < 2) ? list.size() : mk5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((pk5) arrayList.get(min - 1)).h >= this.l0) {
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
        v2f.p(!this.s.Z());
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
        pk5 pk5Var = (pk5) arrayList.get(i);
        gic.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(pk5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, pk5Var.h);
        } else {
            ((pk5) xwe.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(pk5Var.h, this.R, j);
    }

    @Override // ke6
    public final void w(ne6 ne6Var, long j, long j2, boolean z) {
        gj2 gj2Var = (gj2) ne6Var;
        this.L = null;
        he6 he6Var = new he6(gj2Var.a, gj2Var.b, j);
        t7b t7bVar = gj2Var.r;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        this.r.getClass();
        this.w.o(ie6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (z) {
            return;
        }
        if (z() || this.V == 0) {
            E();
        }
        if (this.V > 0) {
            this.c.t(this);
        }
    }

    public final pk5 x() {
        return (pk5) z00.g(1, this.E);
    }

    public final boolean z() {
        return this.h0 != -9223372036854775807L;
    }

    @Override // ga4
    public final void m0(j4a j4aVar) {
    }
}
