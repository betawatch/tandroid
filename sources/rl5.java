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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class rl5 implements me6, qe6, vda, ha4, hy9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final ol5 G;
    public final ol5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public hj2 L;
    public ql5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public pl5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public er4 W;
    public er4 X;
    public boolean Y;
    public s7c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final do4 c;
    public int c0;
    public final ok5 d;
    public boolean d0;
    public final p17 e;
    public boolean[] e0;
    public final er4 f;
    public boolean[] f0;
    public long g0;
    public final rt3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final ot3 n;
    public long n0;
    public jt3 o0;
    public rk5 p0;
    public final qdf r;
    public final p17 s;
    public final xp w;
    public final boolean x;
    public final ey y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [ol5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [ol5] */
    public rl5(String str, int i, do4 do4Var, ok5 ok5Var, Map map, p17 p17Var, long j, er4 er4Var, rt3 rt3Var, ot3 ot3Var, qdf qdfVar, xp xpVar, int i2, bf9 bf9Var) {
        this.a = str;
        this.b = i;
        this.c = do4Var;
        this.d = ok5Var;
        this.K = map;
        this.e = p17Var;
        this.f = er4Var;
        this.h = rt3Var;
        this.n = ot3Var;
        this.r = qdfVar;
        this.w = xpVar;
        this.x = i2;
        this.s = bf9Var != null ? new p17((Object) bf9Var, (byte) 5) : new p17("Loader:HlsSampleStreamWrapper");
        ey eyVar = new ey();
        eyVar.c = null;
        final byte b = 0;
        eyVar.b = false;
        eyVar.d = null;
        this.y = eyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new ql5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: ol5
            public final /* synthetic */ rl5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                rl5 rl5Var = this.b;
                switch (b2) {
                    case 0:
                        rl5Var.A();
                        break;
                    default:
                        for (ql5 ql5Var : rl5Var.M) {
                            ql5Var.K(rl5Var.l0);
                        }
                        rl5Var.T = true;
                        rl5Var.A();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: ol5
            public final /* synthetic */ rl5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                rl5 rl5Var = this.b;
                switch (b22) {
                    case 0:
                        rl5Var.A();
                        break;
                    default:
                        for (ql5 ql5Var : rl5Var.M) {
                            ql5Var.K(rl5Var.l0);
                        }
                        rl5Var.T = true;
                        rl5Var.A();
                        break;
                }
            }
        };
        this.I = hic.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static rq3 m(int i, int i2) {
        amd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new rq3();
    }

    public static er4 t(er4 er4Var, er4 er4Var2, boolean z) {
        String b;
        if (er4Var == null) {
            return er4Var2;
        }
        String str = er4Var.l;
        String str2 = er4Var2.t;
        int h = jk7.h(str2);
        if (hic.v(h, str) == 1) {
            b = hic.w(h, str);
            str2 = jk7.d(b);
        } else {
            b = jk7.b(str, str2);
        }
        er4Var2.o = er4Var.o;
        er4Var2.p = er4Var.p;
        er4Var2.q = er4Var.q;
        er4Var2.r = er4Var.r;
        dr4 a = er4Var2.a();
        a.a = er4Var.a;
        a.b = er4Var.b;
        a.c = ks5.q(er4Var.c);
        a.d = er4Var.d;
        a.e = er4Var.e;
        a.f = er4Var.f;
        a.i = z ? er4Var.i : -1;
        a.j = z ? er4Var.j : -1;
        a.k = b;
        a.q = er4Var.q;
        a.o = er4Var.p;
        a.n = er4Var.o;
        a.p = er4Var.r;
        if (h == 2) {
            a.z = er4Var.A;
            a.A = er4Var.B;
            a.a(er4Var.F);
        }
        if (str2 != null) {
            a.s = jk7.n(str2);
        }
        int i = er4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        ak7 ak7Var = er4Var.m;
        if (ak7Var != null) {
            ak7 ak7Var2 = er4Var2.m;
            if (ak7Var2 != null) {
                ak7Var = ak7Var2.b(ak7Var);
            }
            a.l = ak7Var;
        }
        return new er4(a);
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
            for (ql5 ql5Var : this.M) {
                if (ql5Var.y() == null) {
                    return;
                }
            }
            s7c s7cVar = this.Z;
            if (s7cVar != null) {
                int i3 = s7cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        ql5[] ql5VarArr = this.M;
                        if (i5 < ql5VarArr.length) {
                            er4 y = ql5VarArr[i5].y();
                            y.getClass();
                            er4 er4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = er4Var.t;
                            int h = jk7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == er4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == jk7.h(str2)) {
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
                    ((nl5) obj).b();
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
                er4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (jk7.m(str3)) {
                    i9 = 2;
                } else if (!jk7.i(str3)) {
                    i9 = jk7.l(str3) ? 3 : -2;
                }
                if (y(i9) > y(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            r7c r7cVar = this.d.i;
            int i10 = r7cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            r7c[] r7cVarArr = new r7c[length];
            int i12 = 0;
            while (i12 < length) {
                er4 y3 = this.M[i12].y();
                y3.getClass();
                er4 er4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    er4[] er4VarArr = new er4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        er4 er4Var3 = r7cVar.d[i13];
                        if (i8 == 1 && er4Var2 != null) {
                            er4Var3 = er4Var3.d(er4Var2);
                        }
                        er4VarArr[i13] = i10 == 1 ? y3.d(er4Var3) : t(er4Var3, y3, true);
                    }
                    r7cVarArr[i12] = new r7c(str4, er4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !jk7.i(y3.t)) {
                        er4Var2 = null;
                    }
                    StringBuilder l = a10.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    dr4 a = t(er4Var2, y3, false).a();
                    a.m = str4;
                    r7cVarArr[i12] = new r7c(sb, new er4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = p(r7cVarArr);
            v2f.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.T();
        }
    }

    @Override // ha4
    public final void B() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void C() {
        this.s.g();
        ok5 ok5Var = this.d;
        ii0 ii0Var = ok5Var.o;
        if (ii0Var != null) {
            throw ii0Var;
        }
        Uri uri = ok5Var.p;
        if (uri == null || !uri.equals(ok5Var.q)) {
            return;
        }
        ok5Var.g.i(ok5Var.p);
    }

    public final void D(r7c[] r7cVarArr, int... iArr) {
        this.Z = p(r7cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new sc5(this.c, (byte) 12));
        this.U = true;
    }

    public final void E() {
        for (ql5 ql5Var : this.M) {
            ql5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        rk5 rk5Var;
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
                rk5Var = (rk5) arrayList.get(i2);
                if (rk5Var.h == j) {
                    break;
                }
            }
        }
        rk5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                ql5 ql5Var = this.M[i];
                if (rk5Var != null) {
                    J = ql5Var.I(rk5Var.g(i));
                } else {
                    long e = e();
                    J = ql5Var.J(j, e == Long.MIN_VALUE || j < e);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        p17 p17Var = this.s;
        if (!p17Var.Z()) {
            p17Var.d = null;
            E();
            return true;
        }
        if (this.T) {
            for (ql5 ql5Var2 : this.M) {
                ql5Var2.l();
            }
        }
        p17Var.w();
        return true;
    }

    @Override // me6
    public final void R0(pe6 pe6Var, long j, long j2, int i) {
        hj2 hj2Var = (hj2) pe6Var;
        je6 je6Var = new je6(hj2Var.a, hj2Var.b, j);
        if (i != 0) {
            u7b u7bVar = hj2Var.r;
            je6Var.d = u7bVar.c;
            je6Var.e = u7bVar.d;
            je6Var.f = j2;
            je6Var.g = u7bVar.b;
        }
        this.w.v(new ke6(je6Var), hj2Var.c, this.b, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n, i);
    }

    @Override // hy9
    public final void a() {
        this.I.post(this.G);
    }

    @Override // qe6
    public final void b() {
        for (ql5 ql5Var : this.M) {
            ql5Var.G(true);
            lt3 lt3Var = ql5Var.h;
            if (lt3Var != null) {
                lt3Var.c(ql5Var.e);
                ql5Var.h = null;
                ql5Var.g = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // me6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ne6 c2(pe6 pe6Var, long j, long j2, IOException iOException, int i) {
        he6 he6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        ne6 ne6Var;
        boolean a2;
        int i2;
        hj2 hj2Var = (hj2) pe6Var;
        ok5 ok5Var = this.d;
        qk5 qk5Var = ok5Var.h;
        boolean z3 = hj2Var instanceof rk5;
        if (z3 && !((rk5) hj2Var).h() && (iOException instanceof jm5) && ((i2 = ((jm5) iOException).c) == 410 || i2 == 404)) {
            return p17.x;
        }
        long j4 = hj2Var.r.b;
        je6 je6Var = new je6(hj2Var.a, hj2Var.b, j);
        u7b u7bVar = hj2Var.r;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = j4;
        ke6 ke6Var = new ke6(je6Var);
        hic.i0(hj2Var.h);
        hic.i0(hj2Var.n);
        md mdVar = new md((Object) iOException, i, (byte) 8);
        boolean z4 = hj2Var instanceof rk5;
        if (z4) {
            he6Var = ok5Var.a(((rk5) hj2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = ok5Var.s.length();
            boolean z5 = qk5Var != null && qk5Var.k;
            he6Var = new he6(z5, 1, 0, length, ok5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        ie6 u3 = qdf.u3(he6Var, mdVar);
        if (u3 != null) {
            byte b = u3.a;
            if (qk5Var == null || !qk5Var.k) {
                qk5Var = null;
            }
            int i3 = u3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (qk5Var != null) {
                    ok5Var.s.f();
                    a = qk5Var.a(j5);
                } else if (z4) {
                    md3 md3Var = ok5Var.g;
                    Uri uri = ((rk5) hj2Var).y;
                    ld3 ld3Var = (ld3) md3Var.d.get(uri);
                    a = ld3Var != null ? ld3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    knb.g(ep9.j(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = ok5Var.i.a(hj2Var.d);
                if (a3 != -1 && (u = ok5Var.s.u(a3)) != -1) {
                    a = ok5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long w3 = qdf.w3(mdVar);
                ne6Var = w3 != -9223372036854775807L ? new ne6(0, w3) : p17.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    v2f.p(((rk5) en4.l(1, arrayList)) == hj2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((rk5) xwe.b(arrayList)).a0 = true;
                    }
                }
                ne6Var = p17.y;
            }
            ne6 ne6Var2 = ne6Var;
            a2 = ne6Var2.a();
            this.w.r(ke6Var, hj2Var.c, this.b, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    xe6 xe6Var = new xe6();
                    xe6Var.a = this.g0;
                    r(new ye6(xe6Var));
                    return ne6Var2;
                }
                this.c.t(this);
            }
            return ne6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        ne6 ne6Var22 = ne6Var;
        a2 = ne6Var22.a();
        this.w.r(ke6Var, hj2Var.c, this.b, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return ne6Var22;
    }

    @Override // vda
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
    /* JADX WARN: Type inference failed for: r0v15, types: [ql5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [ql5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [v7c] */
    /* JADX WARN: Type inference failed for: r5v4, types: [iy9, ql5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [rq3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // ha4
    public final v7c e0(int i, int i2) {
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
            r5 = new ql5(this.e, this.h, this.n, this.K);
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
            ql5[] ql5VarArr = this.M;
            String str = hic.a;
            ?? copyOf2 = Arrays.copyOf(ql5VarArr, ql5VarArr.length + 1);
            copyOf2[ql5VarArr.length] = r5;
            this.M = (ql5[]) copyOf2;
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
        pl5 pl5Var = this.Q;
        if (pl5Var != null) {
            return pl5Var;
        }
        pl5 pl5Var2 = new pl5(r5, this.x ? 1 : 0);
        this.Q = pl5Var2;
        return pl5Var2;
    }

    @Override // vda
    public final boolean f() {
        return this.s.Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // me6
    public final void f0(pe6 pe6Var, long j, long j2) {
        hj2 hj2Var = (hj2) pe6Var;
        this.L = null;
        if (hj2Var instanceof kk5) {
            kk5 kk5Var = (kk5) hj2Var;
            byte[] bArr = kk5Var.s;
            ok5 ok5Var = this.d;
            ok5Var.n = bArr;
            gj4 gj4Var = ok5Var.k;
            Uri uri = kk5Var.b.a;
            byte[] bArr2 = kk5Var.x;
            bArr2.getClass();
            ku4 ku4Var = (ku4) gj4Var.b;
            uri.getClass();
        }
        je6 je6Var = new je6(hj2Var.a, hj2Var.b, j);
        u7b u7bVar = hj2Var.r;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        this.r.getClass();
        this.w.q(ke6Var, hj2Var.c, this.b, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n);
        if (this.U) {
            this.c.t(this);
            return;
        }
        xe6 xe6Var = new xe6();
        xe6Var.a = this.g0;
        r(new ye6(xe6Var));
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
                rk5 rk5Var = (rk5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= rk5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((rk5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    public final s7c p(r7c[] r7cVarArr) {
        for (int i = 0; i < r7cVarArr.length; i++) {
            r7c r7cVar = r7cVarArr[i];
            er4[] er4VarArr = new er4[r7cVar.a];
            for (int i2 = 0; i2 < r7cVar.a; i2++) {
                er4 er4Var = r7cVar.d[i2];
                int x = this.h.x(er4Var);
                dr4 a = er4Var.a();
                a.W = x;
                er4VarArr[i2] = new er4(a);
            }
            r7cVarArr[i] = new r7c(r7cVar.b, er4VarArr);
        }
        return new s7c(r7cVarArr);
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
    @Override // vda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(ye6 ye6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        ye6 ye6Var2;
        ku4 ku4Var;
        long j3;
        ok5 ok5Var;
        boolean z;
        Uri b;
        long j4;
        ok5 ok5Var2;
        rk5 rk5Var;
        long j5;
        ey eyVar;
        boolean z2;
        byte[] bArr;
        p17 p17Var;
        boolean z3;
        byte[] bArr2;
        h93 h93Var;
        yk5 yk5Var;
        ol8 ol8Var;
        n93 n93Var;
        h93 h93Var2;
        boolean z4;
        rp5 rp5Var;
        d38 d38Var;
        p41 p41Var;
        ryb rybVar;
        byte[] bArr3;
        h93 h93Var3;
        String str;
        ld3 ld3Var;
        nk5 f;
        boolean z5;
        hj2 hj2Var;
        boolean z6;
        long j6;
        ld3 ld3Var2;
        if (!this.k0) {
            p17 p17Var2 = this.s;
            if (!p17Var2.Z() && !p17Var2.V()) {
                if (z()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (ql5 ql5Var : this.M) {
                        ql5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    rk5 x = x();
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
                        for (ql5 ql5Var2 : this.M) {
                            j9 = Math.max(j9, ql5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                ey eyVar2 = this.y;
                eyVar2.c = null;
                eyVar2.b = false;
                eyVar2.d = null;
                boolean z9 = this.U || !list.isEmpty();
                ok5 ok5Var3 = this.d;
                ku4 ku4Var2 = (ku4) ok5Var3.k.b;
                ml5[] ml5VarArr = ok5Var3.e;
                md3 md3Var = ok5Var3.g;
                rk5 rk5Var2 = list.isEmpty() ? null : (rk5) xwe.b(list);
                if (rk5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    ku4Var = ku4Var2;
                    ye6Var2 = ye6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = ok5Var3.i.a(rk5Var2.d);
                    ye6Var2 = ye6Var;
                    ku4Var = ku4Var2;
                }
                long j10 = ye6Var2.a;
                long j11 = max - j10;
                long j12 = ok5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (rk5Var2 == null || ok5Var3.r) {
                    j3 = j13;
                    ok5Var = ok5Var3;
                } else {
                    ok5Var = ok5Var3;
                    j3 = j13;
                    long j14 = rk5Var2.n - rk5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                gq6[] b2 = ok5Var.b(rk5Var2, max);
                if (a != -1) {
                    g94 g94Var = ok5Var.s;
                    if (g94Var.a(g94Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        rk5 rk5Var3 = rk5Var2;
                        ok5Var.s.b(j10, j11, j3, list, b2);
                        int m = ok5Var.s.m();
                        boolean z10 = a == m;
                        b = ml5VarArr[m].b();
                        qk5 qk5Var = ok5Var.h;
                        String str2 = (qk5Var == null && qk5Var.k) ? ml5VarArr[m].d : null;
                        if (md3Var.g(b)) {
                            eyVar2.d = b;
                            ok5Var.q = b;
                            p17Var = p17Var2;
                            eyVar = eyVar2;
                        } else {
                            bl5 b3 = md3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            ok5Var.r = b3.c;
                            ok5Var.t = b3.o ? j2 : (j16 + b3.u) - md3Var.M;
                            long j17 = j16 - md3Var.M;
                            ku4 ku4Var3 = ku4Var;
                            ok5 ok5Var4 = ok5Var;
                            Pair e = ok5Var4.e(rk5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || rk5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = ok5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = ml5VarArr[a].b();
                                    b3 = md3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - md3Var.M;
                                    Pair e2 = ok5Var4.e(rk5Var3, false, b3, j18, j15);
                                    rk5Var = rk5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    ok5Var2 = ok5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    ks5 ks5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = ml5VarArr[a].b();
                                        ld3Var = (ld3) md3Var.d.get(b4);
                                        if (ld3Var != null) {
                                            HashMap hashMap = ld3Var.b;
                                            v2f.p(hashMap.containsKey(b4));
                                            kd3 kd3Var = (kd3) hashMap.get(b4);
                                            kd3Var.getClass();
                                            kd3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        ok5Var2.o = new ii0();
                                        p17Var = p17Var2;
                                        eyVar = eyVar2;
                                    } else {
                                        nk5 f2 = ok5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            eyVar = eyVar2;
                                            if (!b3.o) {
                                                eyVar.d = b;
                                                ok5Var2.q = b;
                                            } else if (z9 || ks5Var.isEmpty()) {
                                                eyVar.b = true;
                                            } else {
                                                f2 = new nk5((zk5) xwe.b(ks5Var), (j5 + ks5Var.size()) - 1, -1);
                                            }
                                            p17Var = p17Var2;
                                        } else {
                                            eyVar = eyVar2;
                                        }
                                        boolean z13 = f2.d;
                                        zk5 zk5Var = f2.a;
                                        ok5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        yk5 yk5Var2 = zk5Var.b;
                                        long j19 = zk5Var.e;
                                        Uri d = (yk5Var2 == null || (str = yk5Var2.h) == null) ? null : z8f.d(str3, str);
                                        kk5 g = ok5Var2.g(d, m, true);
                                        eyVar.c = g;
                                        if (g == null) {
                                            String str4 = zk5Var.h;
                                            Uri d2 = str4 == null ? null : z8f.d(str3, str4);
                                            kk5 g2 = ok5Var2.g(d2, m, false);
                                            eyVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = zk5Var instanceof wk5 ? ((wk5) zk5Var).x || (f2.c == 0 && z12) : z12;
                                                if (rk5Var == null) {
                                                    AtomicInteger atomicInteger = rk5.d0;
                                                } else if (!b.equals(rk5Var.y) || !rk5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            id3 id3Var = ok5Var2.a;
                                                            h93 h93Var4 = ok5Var2.b;
                                                            er4 er4Var = ok5Var2.f[m];
                                                            List list4 = ok5Var2.j;
                                                            int o = ok5Var2.s.o();
                                                            Object r = ok5Var2.s.r();
                                                            boolean z15 = ok5Var2.m;
                                                            yw4 yw4Var = ok5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) ku4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) ku4Var3.get(d);
                                                            ol8 ol8Var2 = ok5Var2.l;
                                                            AtomicInteger atomicInteger2 = rk5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = z8f.d(str3, zk5Var.a);
                                                            p17Var = p17Var2;
                                                            long j21 = zk5Var.r;
                                                            long j22 = zk5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            v2f.l(d3, "The uri must be set.");
                                                            n93 n93Var2 = new n93(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = zk5Var.n;
                                                                str5.getClass();
                                                                bArr2 = rk5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                h93Var = new nb(h93Var4, bArr, bArr2);
                                                            } else {
                                                                h93Var = h93Var4;
                                                            }
                                                            yk5Var = zk5Var.b;
                                                            if (yk5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = yk5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = rk5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = z8f.d(str3, yk5Var.a);
                                                                ol8Var = ol8Var2;
                                                                long j23 = yk5Var.r;
                                                                long j24 = yk5Var.s;
                                                                v2f.l(d4, "The uri must be set.");
                                                                n93 n93Var3 = new n93(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    h93Var3 = new nb(h93Var4, bArr4, bArr3);
                                                                } else {
                                                                    h93Var3 = h93Var4;
                                                                }
                                                                h93Var2 = h93Var3;
                                                                z4 = z17;
                                                                n93Var = n93Var3;
                                                            } else {
                                                                ol8Var = ol8Var2;
                                                                n93Var = null;
                                                                h93Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + zk5Var.c;
                                                            int i2 = b3.j + zk5Var.d;
                                                            if (rk5Var == null) {
                                                                n93 n93Var4 = rk5Var.H;
                                                                boolean z18 = n93Var == n93Var4 || (n93Var != null && n93Var4 != null && n93Var.a.equals(n93Var4.a) && n93Var.e == n93Var4.e);
                                                                boolean z19 = b.equals(rk5Var.y) && rk5Var.Y;
                                                                rp5Var = rk5Var.P;
                                                                d38Var = rk5Var.Q;
                                                                p41Var = (z18 && z19 && !rk5Var.a0 && rk5Var.x == i2) ? rk5Var.T : null;
                                                            } else {
                                                                rp5Var = new rp5(null);
                                                                d38Var = new d38(10);
                                                                p41Var = null;
                                                            }
                                                            rp5 rp5Var2 = rp5Var;
                                                            d38 d38Var2 = d38Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = zk5Var.w;
                                                            SparseArray sparseArray = yw4Var.a;
                                                            rybVar = (ryb) sparseArray.get(i2);
                                                            if (rybVar == null) {
                                                                rybVar = new ryb(9223372036854775806L);
                                                                sparseArray.put(i2, rybVar);
                                                            }
                                                            eyVar.c = new rk5(id3Var, h93Var, n93Var2, er4Var, z3, h93Var2, n93Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, rybVar, zk5Var.f, p41Var, rp5Var2, d38Var2, z2, z14, ol8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                id3 id3Var2 = ok5Var2.a;
                                                h93 h93Var42 = ok5Var2.b;
                                                er4 er4Var2 = ok5Var2.f[m];
                                                List list42 = ok5Var2.j;
                                                int o2 = ok5Var2.s.o();
                                                Object r2 = ok5Var2.s.r();
                                                boolean z152 = ok5Var2.m;
                                                yw4 yw4Var2 = ok5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                ol8 ol8Var22 = ok5Var2.l;
                                                AtomicInteger atomicInteger22 = rk5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = z8f.d(str3, zk5Var.a);
                                                p17Var = p17Var2;
                                                long j212 = zk5Var.r;
                                                long j222 = zk5Var.s;
                                                if (!z13) {
                                                }
                                                v2f.l(d32, "The uri must be set.");
                                                n93 n93Var22 = new n93(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                yk5Var = zk5Var.b;
                                                if (yk5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + zk5Var.c;
                                                int i22 = b3.j + zk5Var.d;
                                                if (rk5Var == null) {
                                                }
                                                rp5 rp5Var22 = rp5Var;
                                                d38 d38Var22 = d38Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = zk5Var.w;
                                                SparseArray sparseArray2 = yw4Var2.a;
                                                rybVar = (ryb) sparseArray2.get(i22);
                                                if (rybVar == null) {
                                                }
                                                eyVar.c = new rk5(id3Var2, h93Var, n93Var22, er4Var2, z3, h93Var2, n93Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, rybVar, zk5Var.f, p41Var, rp5Var22, d38Var22, z2, z14, ol8Var, str2);
                                            }
                                        }
                                        p17Var = p17Var2;
                                    }
                                }
                            }
                            rk5Var = rk5Var3;
                            ok5Var2 = ok5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            ks5 ks5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = ml5VarArr[a].b();
                                ld3Var = (ld3) md3Var.d.get(b42);
                                if (ld3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = eyVar.b;
                        hj2Var = (hj2) eyVar.c;
                        Uri uri = (Uri) eyVar.d;
                        if (hj2Var != null) {
                            long j28 = this.l0;
                            if (j28 != Long.MIN_VALUE && hj2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (hj2Var == null) {
                                            if (uri == null || (ld3Var2 = (ld3) ((sk5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            ld3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (hj2Var instanceof rk5) {
                                            rk5 rk5Var4 = (rk5) hj2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!x().h()) {
                                                    v(arrayList.size() - 1);
                                                }
                                                if (rk5Var4.E && rk5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((rk5) arrayList.get(size)).h;
                                                        long j30 = rk5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && i(size)) {
                                                            v(size);
                                                            rk5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = rk5Var4;
                                            this.W = rk5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(rk5Var4);
                                            hs5 p = ks5.p();
                                            for (ql5 ql5Var3 : this.M) {
                                                p.c(Integer.valueOf(ql5Var3.z()));
                                            }
                                            te9 f3 = p.f();
                                            rk5Var4.U = this;
                                            rk5Var4.Z = f3;
                                            for (ql5 ql5Var4 : this.M) {
                                                ql5Var4.getClass();
                                                ql5Var4.F = rk5Var4.w;
                                                if (rk5Var4.c0) {
                                                    ql5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = hj2Var;
                                        p17Var.y0(hj2Var, this, this.r.v3(hj2Var.c));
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
                rk5 rk5Var32 = rk5Var2;
                ok5Var.s.b(j10, j11, j3, list, b2);
                int m2 = ok5Var.s.m();
                if (a == m2) {
                }
                b = ml5VarArr[m2].b();
                qk5 qk5Var2 = ok5Var.h;
                if (qk5Var2 == null) {
                }
                if (md3Var.g(b)) {
                }
                z5 = eyVar.b;
                hj2Var = (hj2) eyVar.c;
                Uri uri2 = (Uri) eyVar.d;
                if (hj2Var != null) {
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

    @Override // vda
    public final long s() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.h0;
        }
        long j = this.g0;
        rk5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            x = arrayList.size() > 1 ? (rk5) a10.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (ql5 ql5Var : this.M) {
                j = Math.max(j, ql5Var.s());
            }
        }
        return j;
    }

    @Override // vda
    public final void u(long j) {
        p17 p17Var = this.s;
        if (p17Var.V() || z()) {
            return;
        }
        boolean Z = p17Var.Z();
        ok5 ok5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (Z) {
            hj2 hj2Var = this.L;
            hj2Var.getClass();
            if (!(hj2Var instanceof rk5) || i(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || hj2Var.h < j2) {
                    if (!(ok5Var.o == null ? ok5Var.s.g(j, hj2Var, list) : false)) {
                        return;
                    }
                }
                p17Var.w();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && ok5Var.c((rk5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            v(size);
        }
        int min = Math.min(arrayList.size(), (ok5Var.o != null || ok5Var.s.length() < 2) ? list.size() : ok5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((rk5) arrayList.get(min - 1)).h >= this.l0) {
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
        rk5 rk5Var = (rk5) arrayList.get(i);
        hic.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(rk5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, rk5Var.h);
        } else {
            ((rk5) xwe.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(rk5Var.h, this.R, j);
    }

    @Override // me6
    public final void w(pe6 pe6Var, long j, long j2, boolean z) {
        hj2 hj2Var = (hj2) pe6Var;
        this.L = null;
        je6 je6Var = new je6(hj2Var.a, hj2Var.b, j);
        u7b u7bVar = hj2Var.r;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        this.r.getClass();
        this.w.o(ke6Var, hj2Var.c, this.b, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n);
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

    public final rk5 x() {
        return (rk5) a10.g(1, this.E);
    }

    public final boolean z() {
        return this.h0 != -9223372036854775807L;
    }

    @Override // ha4
    public final void m0(k4a k4aVar) {
    }
}
