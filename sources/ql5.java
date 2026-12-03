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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ql5 implements le6, pe6, vda, ha4, hy9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final nl5 G;
    public final nl5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public gj2 L;
    public pl5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public ol5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public dr4 W;
    public dr4 X;
    public boolean Y;
    public s7c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final co4 c;
    public int c0;
    public final nk5 d;
    public boolean d0;
    public final o17 e;
    public boolean[] e0;
    public final dr4 f;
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
    public qk5 p0;
    public final rdf r;
    public final o17 s;
    public final wp w;
    public final boolean x;
    public final dy y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [nl5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [nl5] */
    public ql5(String str, int i, co4 co4Var, nk5 nk5Var, Map map, o17 o17Var, long j, dr4 dr4Var, qt3 qt3Var, nt3 nt3Var, rdf rdfVar, wp wpVar, int i2, bf9 bf9Var) {
        this.a = str;
        this.b = i;
        this.c = co4Var;
        this.d = nk5Var;
        this.K = map;
        this.e = o17Var;
        this.f = dr4Var;
        this.h = qt3Var;
        this.n = nt3Var;
        this.r = rdfVar;
        this.w = wpVar;
        this.x = i2;
        this.s = bf9Var != null ? new o17((Object) bf9Var, (byte) 5) : new o17("Loader:HlsSampleStreamWrapper");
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
        this.M = new pl5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: nl5
            public final /* synthetic */ ql5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ql5 ql5Var = this.b;
                switch (b2) {
                    case 0:
                        ql5Var.A();
                        break;
                    default:
                        for (pl5 pl5Var : ql5Var.M) {
                            pl5Var.K(ql5Var.l0);
                        }
                        ql5Var.T = true;
                        ql5Var.A();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: nl5
            public final /* synthetic */ ql5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                ql5 ql5Var = this.b;
                switch (b22) {
                    case 0:
                        ql5Var.A();
                        break;
                    default:
                        for (pl5 pl5Var : ql5Var.M) {
                            pl5Var.K(ql5Var.l0);
                        }
                        ql5Var.T = true;
                        ql5Var.A();
                        break;
                }
            }
        };
        this.I = hic.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static qq3 m(int i, int i2) {
        bmd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new qq3();
    }

    public static dr4 t(dr4 dr4Var, dr4 dr4Var2, boolean z) {
        String b;
        if (dr4Var == null) {
            return dr4Var2;
        }
        String str = dr4Var.l;
        String str2 = dr4Var2.t;
        int h = jk7.h(str2);
        if (hic.v(h, str) == 1) {
            b = hic.w(h, str);
            str2 = jk7.d(b);
        } else {
            b = jk7.b(str, str2);
        }
        dr4Var2.o = dr4Var.o;
        dr4Var2.p = dr4Var.p;
        dr4Var2.q = dr4Var.q;
        dr4Var2.r = dr4Var.r;
        cr4 a = dr4Var2.a();
        a.a = dr4Var.a;
        a.b = dr4Var.b;
        a.c = js5.q(dr4Var.c);
        a.d = dr4Var.d;
        a.e = dr4Var.e;
        a.f = dr4Var.f;
        a.i = z ? dr4Var.i : -1;
        a.j = z ? dr4Var.j : -1;
        a.k = b;
        a.q = dr4Var.q;
        a.o = dr4Var.p;
        a.n = dr4Var.o;
        a.p = dr4Var.r;
        if (h == 2) {
            a.z = dr4Var.A;
            a.A = dr4Var.B;
            a.a(dr4Var.F);
        }
        if (str2 != null) {
            a.s = jk7.n(str2);
        }
        int i = dr4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        ak7 ak7Var = dr4Var.m;
        if (ak7Var != null) {
            ak7 ak7Var2 = dr4Var2.m;
            if (ak7Var2 != null) {
                ak7Var = ak7Var2.b(ak7Var);
            }
            a.l = ak7Var;
        }
        return new dr4(a);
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
            for (pl5 pl5Var : this.M) {
                if (pl5Var.y() == null) {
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
                        pl5[] pl5VarArr = this.M;
                        if (i5 < pl5VarArr.length) {
                            dr4 y = pl5VarArr[i5].y();
                            y.getClass();
                            dr4 dr4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = dr4Var.t;
                            int h = jk7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == dr4Var.T) {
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
                    ((ml5) obj).b();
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
                dr4 y2 = this.M[i6].y();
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
                dr4 y3 = this.M[i12].y();
                y3.getClass();
                dr4 dr4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    dr4[] dr4VarArr = new dr4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        dr4 dr4Var3 = r7cVar.d[i13];
                        if (i8 == 1 && dr4Var2 != null) {
                            dr4Var3 = dr4Var3.d(dr4Var2);
                        }
                        dr4VarArr[i13] = i10 == 1 ? y3.d(dr4Var3) : t(dr4Var3, y3, true);
                    }
                    r7cVarArr[i12] = new r7c(str4, dr4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !jk7.i(y3.t)) {
                        dr4Var2 = null;
                    }
                    StringBuilder l = z00.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    cr4 a = t(dr4Var2, y3, false).a();
                    a.m = str4;
                    r7cVarArr[i12] = new r7c(sb, new dr4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = p(r7cVarArr);
            w2f.p(this.a0 == null ? 1 : i14);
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
        nk5 nk5Var = this.d;
        hi0 hi0Var = nk5Var.o;
        if (hi0Var != null) {
            throw hi0Var;
        }
        Uri uri = nk5Var.p;
        if (uri == null || !uri.equals(nk5Var.q)) {
            return;
        }
        nk5Var.g.i(nk5Var.p);
    }

    public final void D(r7c[] r7cVarArr, int... iArr) {
        this.Z = p(r7cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new rc5(this.c, (byte) 12));
        this.U = true;
    }

    public final void E() {
        for (pl5 pl5Var : this.M) {
            pl5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        qk5 qk5Var;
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
                qk5Var = (qk5) arrayList.get(i2);
                if (qk5Var.h == j) {
                    break;
                }
            }
        }
        qk5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                pl5 pl5Var = this.M[i];
                if (qk5Var != null) {
                    J = pl5Var.I(qk5Var.g(i));
                } else {
                    long e = e();
                    J = pl5Var.J(j, e == Long.MIN_VALUE || j < e);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        o17 o17Var = this.s;
        if (!o17Var.Z()) {
            o17Var.d = null;
            E();
            return true;
        }
        if (this.T) {
            for (pl5 pl5Var2 : this.M) {
                pl5Var2.l();
            }
        }
        o17Var.w();
        return true;
    }

    @Override // le6
    public final void R0(oe6 oe6Var, long j, long j2, int i) {
        gj2 gj2Var = (gj2) oe6Var;
        ie6 ie6Var = new ie6(gj2Var.a, gj2Var.b, j);
        if (i != 0) {
            u7b u7bVar = gj2Var.r;
            ie6Var.d = u7bVar.c;
            ie6Var.e = u7bVar.d;
            ie6Var.f = j2;
            ie6Var.g = u7bVar.b;
        }
        this.w.v(new je6(ie6Var), gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, i);
    }

    @Override // hy9
    public final void a() {
        this.I.post(this.G);
    }

    @Override // pe6
    public final void b() {
        for (pl5 pl5Var : this.M) {
            pl5Var.G(true);
            kt3 kt3Var = pl5Var.h;
            if (kt3Var != null) {
                kt3Var.c(pl5Var.e);
                pl5Var.h = null;
                pl5Var.g = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // le6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final me6 c2(oe6 oe6Var, long j, long j2, IOException iOException, int i) {
        ge6 ge6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        me6 me6Var;
        boolean a2;
        int i2;
        gj2 gj2Var = (gj2) oe6Var;
        nk5 nk5Var = this.d;
        pk5 pk5Var = nk5Var.h;
        boolean z3 = gj2Var instanceof qk5;
        if (z3 && !((qk5) gj2Var).h() && (iOException instanceof im5) && ((i2 = ((im5) iOException).c) == 410 || i2 == 404)) {
            return o17.x;
        }
        long j4 = gj2Var.r.b;
        ie6 ie6Var = new ie6(gj2Var.a, gj2Var.b, j);
        u7b u7bVar = gj2Var.r;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = j4;
        je6 je6Var = new je6(ie6Var);
        hic.i0(gj2Var.h);
        hic.i0(gj2Var.n);
        ld ldVar = new ld((Object) iOException, i, (byte) 8);
        boolean z4 = gj2Var instanceof qk5;
        if (z4) {
            ge6Var = nk5Var.a(((qk5) gj2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = nk5Var.s.length();
            boolean z5 = pk5Var != null && pk5Var.k;
            ge6Var = new ge6(z5, 1, 0, length, nk5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        he6 u3 = rdf.u3(ge6Var, ldVar);
        if (u3 != null) {
            byte b = u3.a;
            if (pk5Var == null || !pk5Var.k) {
                pk5Var = null;
            }
            int i3 = u3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (pk5Var != null) {
                    nk5Var.s.f();
                    a = pk5Var.a(j5);
                } else if (z4) {
                    ld3 ld3Var = nk5Var.g;
                    Uri uri = ((qk5) gj2Var).y;
                    kd3 kd3Var = (kd3) ld3Var.d.get(uri);
                    a = kd3Var != null ? kd3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    knb.g(dn9.k(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = nk5Var.i.a(gj2Var.d);
                if (a3 != -1 && (u = nk5Var.s.u(a3)) != -1) {
                    a = nk5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long w3 = rdf.w3(ldVar);
                me6Var = w3 != -9223372036854775807L ? new me6(0, w3) : o17.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    w2f.p(((qk5) jg4.l(1, arrayList)) == gj2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((qk5) ywe.b(arrayList)).a0 = true;
                    }
                }
                me6Var = o17.y;
            }
            me6 me6Var2 = me6Var;
            a2 = me6Var2.a();
            this.w.r(je6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    we6 we6Var = new we6();
                    we6Var.a = this.g0;
                    r(new xe6(we6Var));
                    return me6Var2;
                }
                this.c.t(this);
            }
            return me6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        me6 me6Var22 = me6Var;
        a2 = me6Var22.a();
        this.w.r(je6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return me6Var22;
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
    /* JADX WARN: Type inference failed for: r0v15, types: [pl5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [pl5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [v7c] */
    /* JADX WARN: Type inference failed for: r5v4, types: [iy9, pl5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [qq3] */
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
            w2f.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new pl5(this.e, this.h, this.n, this.K);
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
            pl5[] pl5VarArr = this.M;
            String str = hic.a;
            ?? copyOf2 = Arrays.copyOf(pl5VarArr, pl5VarArr.length + 1);
            copyOf2[pl5VarArr.length] = r5;
            this.M = (pl5[]) copyOf2;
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
        ol5 ol5Var = this.Q;
        if (ol5Var != null) {
            return ol5Var;
        }
        ol5 ol5Var2 = new ol5(r5, this.x ? 1 : 0);
        this.Q = ol5Var2;
        return ol5Var2;
    }

    @Override // vda
    public final boolean f() {
        return this.s.Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // le6
    public final void f0(oe6 oe6Var, long j, long j2) {
        gj2 gj2Var = (gj2) oe6Var;
        this.L = null;
        if (gj2Var instanceof jk5) {
            jk5 jk5Var = (jk5) gj2Var;
            byte[] bArr = jk5Var.s;
            nk5 nk5Var = this.d;
            nk5Var.n = bArr;
            gj4 gj4Var = nk5Var.k;
            Uri uri = jk5Var.b.a;
            byte[] bArr2 = jk5Var.x;
            bArr2.getClass();
            ju4 ju4Var = (ju4) gj4Var.b;
            uri.getClass();
        }
        ie6 ie6Var = new ie6(gj2Var.a, gj2Var.b, j);
        u7b u7bVar = gj2Var.r;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        this.r.getClass();
        this.w.q(je6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (this.U) {
            this.c.t(this);
            return;
        }
        we6 we6Var = new we6();
        we6Var.a = this.g0;
        r(new xe6(we6Var));
    }

    public final void g() {
        w2f.p(this.U);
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
                qk5 qk5Var = (qk5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= qk5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((qk5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    public final s7c p(r7c[] r7cVarArr) {
        for (int i = 0; i < r7cVarArr.length; i++) {
            r7c r7cVar = r7cVarArr[i];
            dr4[] dr4VarArr = new dr4[r7cVar.a];
            for (int i2 = 0; i2 < r7cVar.a; i2++) {
                dr4 dr4Var = r7cVar.d[i2];
                int x = this.h.x(dr4Var);
                cr4 a = dr4Var.a();
                a.W = x;
                dr4VarArr[i2] = new dr4(a);
            }
            r7cVarArr[i] = new r7c(r7cVar.b, dr4VarArr);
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
    public final boolean r(xe6 xe6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        xe6 xe6Var2;
        ju4 ju4Var;
        long j3;
        nk5 nk5Var;
        boolean z;
        Uri b;
        long j4;
        nk5 nk5Var2;
        qk5 qk5Var;
        long j5;
        dy dyVar;
        boolean z2;
        byte[] bArr;
        o17 o17Var;
        boolean z3;
        byte[] bArr2;
        g93 g93Var;
        xk5 xk5Var;
        ol8 ol8Var;
        m93 m93Var;
        g93 g93Var2;
        boolean z4;
        qp5 qp5Var;
        d38 d38Var;
        o41 o41Var;
        syb sybVar;
        byte[] bArr3;
        g93 g93Var3;
        String str;
        kd3 kd3Var;
        mk5 f;
        boolean z5;
        gj2 gj2Var;
        boolean z6;
        long j6;
        kd3 kd3Var2;
        if (!this.k0) {
            o17 o17Var2 = this.s;
            if (!o17Var2.Z() && !o17Var2.V()) {
                if (z()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (pl5 pl5Var : this.M) {
                        pl5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    qk5 x = x();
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
                        for (pl5 pl5Var2 : this.M) {
                            j9 = Math.max(j9, pl5Var2.t());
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
                nk5 nk5Var3 = this.d;
                ju4 ju4Var2 = (ju4) nk5Var3.k.b;
                ll5[] ll5VarArr = nk5Var3.e;
                ld3 ld3Var = nk5Var3.g;
                qk5 qk5Var2 = list.isEmpty() ? null : (qk5) ywe.b(list);
                if (qk5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    ju4Var = ju4Var2;
                    xe6Var2 = xe6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = nk5Var3.i.a(qk5Var2.d);
                    xe6Var2 = xe6Var;
                    ju4Var = ju4Var2;
                }
                long j10 = xe6Var2.a;
                long j11 = max - j10;
                long j12 = nk5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (qk5Var2 == null || nk5Var3.r) {
                    j3 = j13;
                    nk5Var = nk5Var3;
                } else {
                    nk5Var = nk5Var3;
                    j3 = j13;
                    long j14 = qk5Var2.n - qk5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                fq6[] b2 = nk5Var.b(qk5Var2, max);
                if (a != -1) {
                    f94 f94Var = nk5Var.s;
                    if (f94Var.a(f94Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        qk5 qk5Var3 = qk5Var2;
                        nk5Var.s.b(j10, j11, j3, list, b2);
                        int m = nk5Var.s.m();
                        boolean z10 = a == m;
                        b = ll5VarArr[m].b();
                        pk5 pk5Var = nk5Var.h;
                        String str2 = (pk5Var == null && pk5Var.k) ? ll5VarArr[m].d : null;
                        if (ld3Var.g(b)) {
                            dyVar2.d = b;
                            nk5Var.q = b;
                            o17Var = o17Var2;
                            dyVar = dyVar2;
                        } else {
                            al5 b3 = ld3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            nk5Var.r = b3.c;
                            nk5Var.t = b3.o ? j2 : (j16 + b3.u) - ld3Var.M;
                            long j17 = j16 - ld3Var.M;
                            ju4 ju4Var3 = ju4Var;
                            nk5 nk5Var4 = nk5Var;
                            Pair e = nk5Var4.e(qk5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || qk5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = nk5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = ll5VarArr[a].b();
                                    b3 = ld3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - ld3Var.M;
                                    Pair e2 = nk5Var4.e(qk5Var3, false, b3, j18, j15);
                                    qk5Var = qk5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    nk5Var2 = nk5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    js5 js5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = ll5VarArr[a].b();
                                        kd3Var = (kd3) ld3Var.d.get(b4);
                                        if (kd3Var != null) {
                                            HashMap hashMap = kd3Var.b;
                                            w2f.p(hashMap.containsKey(b4));
                                            jd3 jd3Var = (jd3) hashMap.get(b4);
                                            jd3Var.getClass();
                                            jd3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        nk5Var2.o = new hi0();
                                        o17Var = o17Var2;
                                        dyVar = dyVar2;
                                    } else {
                                        mk5 f2 = nk5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            dyVar = dyVar2;
                                            if (!b3.o) {
                                                dyVar.d = b;
                                                nk5Var2.q = b;
                                            } else if (z9 || js5Var.isEmpty()) {
                                                dyVar.b = true;
                                            } else {
                                                f2 = new mk5((yk5) ywe.b(js5Var), (j5 + js5Var.size()) - 1, -1);
                                            }
                                            o17Var = o17Var2;
                                        } else {
                                            dyVar = dyVar2;
                                        }
                                        boolean z13 = f2.d;
                                        yk5 yk5Var = f2.a;
                                        nk5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        xk5 xk5Var2 = yk5Var.b;
                                        long j19 = yk5Var.e;
                                        Uri d = (xk5Var2 == null || (str = xk5Var2.h) == null) ? null : a9f.d(str3, str);
                                        jk5 g = nk5Var2.g(d, m, true);
                                        dyVar.c = g;
                                        if (g == null) {
                                            String str4 = yk5Var.h;
                                            Uri d2 = str4 == null ? null : a9f.d(str3, str4);
                                            jk5 g2 = nk5Var2.g(d2, m, false);
                                            dyVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = yk5Var instanceof vk5 ? ((vk5) yk5Var).x || (f2.c == 0 && z12) : z12;
                                                if (qk5Var == null) {
                                                    AtomicInteger atomicInteger = qk5.d0;
                                                } else if (!b.equals(qk5Var.y) || !qk5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            hd3 hd3Var = nk5Var2.a;
                                                            g93 g93Var4 = nk5Var2.b;
                                                            dr4 dr4Var = nk5Var2.f[m];
                                                            List list4 = nk5Var2.j;
                                                            int o = nk5Var2.s.o();
                                                            Object r = nk5Var2.s.r();
                                                            boolean z15 = nk5Var2.m;
                                                            xw4 xw4Var = nk5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) ju4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) ju4Var3.get(d);
                                                            ol8 ol8Var2 = nk5Var2.l;
                                                            AtomicInteger atomicInteger2 = qk5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = a9f.d(str3, yk5Var.a);
                                                            o17Var = o17Var2;
                                                            long j21 = yk5Var.r;
                                                            long j22 = yk5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            w2f.l(d3, "The uri must be set.");
                                                            m93 m93Var2 = new m93(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = yk5Var.n;
                                                                str5.getClass();
                                                                bArr2 = qk5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                g93Var = new nb(g93Var4, bArr, bArr2);
                                                            } else {
                                                                g93Var = g93Var4;
                                                            }
                                                            xk5Var = yk5Var.b;
                                                            if (xk5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = xk5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = qk5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = a9f.d(str3, xk5Var.a);
                                                                ol8Var = ol8Var2;
                                                                long j23 = xk5Var.r;
                                                                long j24 = xk5Var.s;
                                                                w2f.l(d4, "The uri must be set.");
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
                                                                ol8Var = ol8Var2;
                                                                m93Var = null;
                                                                g93Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + yk5Var.c;
                                                            int i2 = b3.j + yk5Var.d;
                                                            if (qk5Var == null) {
                                                                m93 m93Var4 = qk5Var.H;
                                                                boolean z18 = m93Var == m93Var4 || (m93Var != null && m93Var4 != null && m93Var.a.equals(m93Var4.a) && m93Var.e == m93Var4.e);
                                                                boolean z19 = b.equals(qk5Var.y) && qk5Var.Y;
                                                                qp5Var = qk5Var.P;
                                                                d38Var = qk5Var.Q;
                                                                o41Var = (z18 && z19 && !qk5Var.a0 && qk5Var.x == i2) ? qk5Var.T : null;
                                                            } else {
                                                                qp5Var = new qp5(null);
                                                                d38Var = new d38(10);
                                                                o41Var = null;
                                                            }
                                                            qp5 qp5Var2 = qp5Var;
                                                            d38 d38Var2 = d38Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = yk5Var.w;
                                                            SparseArray sparseArray = xw4Var.a;
                                                            sybVar = (syb) sparseArray.get(i2);
                                                            if (sybVar == null) {
                                                                sybVar = new syb(9223372036854775806L);
                                                                sparseArray.put(i2, sybVar);
                                                            }
                                                            dyVar.c = new qk5(hd3Var, g93Var, m93Var2, dr4Var, z3, g93Var2, m93Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, sybVar, yk5Var.f, o41Var, qp5Var2, d38Var2, z2, z14, ol8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                hd3 hd3Var2 = nk5Var2.a;
                                                g93 g93Var42 = nk5Var2.b;
                                                dr4 dr4Var2 = nk5Var2.f[m];
                                                List list42 = nk5Var2.j;
                                                int o2 = nk5Var2.s.o();
                                                Object r2 = nk5Var2.s.r();
                                                boolean z152 = nk5Var2.m;
                                                xw4 xw4Var2 = nk5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                ol8 ol8Var22 = nk5Var2.l;
                                                AtomicInteger atomicInteger22 = qk5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = a9f.d(str3, yk5Var.a);
                                                o17Var = o17Var2;
                                                long j212 = yk5Var.r;
                                                long j222 = yk5Var.s;
                                                if (!z13) {
                                                }
                                                w2f.l(d32, "The uri must be set.");
                                                m93 m93Var22 = new m93(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                xk5Var = yk5Var.b;
                                                if (xk5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + yk5Var.c;
                                                int i22 = b3.j + yk5Var.d;
                                                if (qk5Var == null) {
                                                }
                                                qp5 qp5Var22 = qp5Var;
                                                d38 d38Var22 = d38Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = yk5Var.w;
                                                SparseArray sparseArray2 = xw4Var2.a;
                                                sybVar = (syb) sparseArray2.get(i22);
                                                if (sybVar == null) {
                                                }
                                                dyVar.c = new qk5(hd3Var2, g93Var, m93Var22, dr4Var2, z3, g93Var2, m93Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, sybVar, yk5Var.f, o41Var, qp5Var22, d38Var22, z2, z14, ol8Var, str2);
                                            }
                                        }
                                        o17Var = o17Var2;
                                    }
                                }
                            }
                            qk5Var = qk5Var3;
                            nk5Var2 = nk5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            js5 js5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = ll5VarArr[a].b();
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
                                            if (uri == null || (kd3Var2 = (kd3) ((rk5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            kd3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (gj2Var instanceof qk5) {
                                            qk5 qk5Var4 = (qk5) gj2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!x().h()) {
                                                    v(arrayList.size() - 1);
                                                }
                                                if (qk5Var4.E && qk5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((qk5) arrayList.get(size)).h;
                                                        long j30 = qk5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && i(size)) {
                                                            v(size);
                                                            qk5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = qk5Var4;
                                            this.W = qk5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(qk5Var4);
                                            gs5 p = js5.p();
                                            for (pl5 pl5Var3 : this.M) {
                                                p.c(Integer.valueOf(pl5Var3.z()));
                                            }
                                            te9 f3 = p.f();
                                            qk5Var4.U = this;
                                            qk5Var4.Z = f3;
                                            for (pl5 pl5Var4 : this.M) {
                                                pl5Var4.getClass();
                                                pl5Var4.F = qk5Var4.w;
                                                if (qk5Var4.c0) {
                                                    pl5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = gj2Var;
                                        o17Var.y0(gj2Var, this, this.r.v3(gj2Var.c));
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
                qk5 qk5Var32 = qk5Var2;
                nk5Var.s.b(j10, j11, j3, list, b2);
                int m2 = nk5Var.s.m();
                if (a == m2) {
                }
                b = ll5VarArr[m2].b();
                pk5 pk5Var2 = nk5Var.h;
                if (pk5Var2 == null) {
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

    @Override // vda
    public final long s() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.h0;
        }
        long j = this.g0;
        qk5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            x = arrayList.size() > 1 ? (qk5) z00.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (pl5 pl5Var : this.M) {
                j = Math.max(j, pl5Var.s());
            }
        }
        return j;
    }

    @Override // vda
    public final void u(long j) {
        o17 o17Var = this.s;
        if (o17Var.V() || z()) {
            return;
        }
        boolean Z = o17Var.Z();
        nk5 nk5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (Z) {
            gj2 gj2Var = this.L;
            gj2Var.getClass();
            if (!(gj2Var instanceof qk5) || i(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || gj2Var.h < j2) {
                    if (!(nk5Var.o == null ? nk5Var.s.g(j, gj2Var, list) : false)) {
                        return;
                    }
                }
                o17Var.w();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && nk5Var.c((qk5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            v(size);
        }
        int min = Math.min(arrayList.size(), (nk5Var.o != null || nk5Var.s.length() < 2) ? list.size() : nk5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((qk5) arrayList.get(min - 1)).h >= this.l0) {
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
        w2f.p(!this.s.Z());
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
        qk5 qk5Var = (qk5) arrayList.get(i);
        hic.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(qk5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, qk5Var.h);
        } else {
            ((qk5) ywe.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(qk5Var.h, this.R, j);
    }

    @Override // le6
    public final void w(oe6 oe6Var, long j, long j2, boolean z) {
        gj2 gj2Var = (gj2) oe6Var;
        this.L = null;
        ie6 ie6Var = new ie6(gj2Var.a, gj2Var.b, j);
        u7b u7bVar = gj2Var.r;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        this.r.getClass();
        this.w.o(je6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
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

    public final qk5 x() {
        return (qk5) z00.g(1, this.E);
    }

    public final boolean z() {
        return this.h0 != -9223372036854775807L;
    }

    @Override // ha4
    public final void m0(k4a k4aVar) {
    }
}
