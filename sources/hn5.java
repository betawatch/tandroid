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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hn5 implements fg6, jg6, aga, na4, l0a {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final en5 G;
    public final en5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public pj2 L;
    public gn5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public fn5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public sr4 W;
    public sr4 X;
    public boolean Y;
    public aac Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final dd3 c;
    public int c0;
    public final fm5 d;
    public boolean d0;
    public final x27 e;
    public boolean[] e0;
    public final sr4 f;
    public boolean[] f0;
    public long g0;
    public final yt3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final vt3 n;
    public long n0;
    public qt3 o0;
    public hm5 p0;
    public final wff r;
    public final x27 s;
    public final jq w;
    public final boolean x;
    public final ny y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [en5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [en5] */
    public hn5(String str, int i, dd3 dd3Var, fm5 fm5Var, Map map, x27 x27Var, long j, sr4 sr4Var, yt3 yt3Var, vt3 vt3Var, wff wffVar, jq jqVar, int i2, lh9 lh9Var) {
        this.a = str;
        this.b = i;
        this.c = dd3Var;
        this.d = fm5Var;
        this.K = map;
        this.e = x27Var;
        this.f = sr4Var;
        this.h = yt3Var;
        this.n = vt3Var;
        this.r = wffVar;
        this.w = jqVar;
        this.x = i2;
        this.s = lh9Var != null ? new x27((Object) lh9Var, (byte) 5) : new x27("Loader:HlsSampleStreamWrapper");
        ny nyVar = new ny();
        nyVar.c = null;
        final byte b = 0;
        nyVar.b = false;
        nyVar.d = null;
        this.y = nyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new gn5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: en5
            public final /* synthetic */ hn5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                hn5 hn5Var = this.b;
                switch (b2) {
                    case 0:
                        hn5Var.A();
                        break;
                    default:
                        for (gn5 gn5Var : hn5Var.M) {
                            gn5Var.K(hn5Var.l0);
                        }
                        hn5Var.T = true;
                        hn5Var.A();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: en5
            public final /* synthetic */ hn5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                hn5 hn5Var = this.b;
                switch (b22) {
                    case 0:
                        hn5Var.A();
                        break;
                    default:
                        for (gn5 gn5Var : hn5Var.M) {
                            gn5Var.K(hn5Var.l0);
                        }
                        hn5Var.T = true;
                        hn5Var.A();
                        break;
                }
            }
        };
        this.I = nkc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static yq3 n(int i, int i2) {
        hod.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new yq3();
    }

    public static sr4 v(sr4 sr4Var, sr4 sr4Var2, boolean z) {
        String b;
        if (sr4Var == null) {
            return sr4Var2;
        }
        String str = sr4Var.l;
        String str2 = sr4Var2.t;
        int h = tl7.h(str2);
        if (nkc.v(h, str) == 1) {
            b = nkc.w(h, str);
            str2 = tl7.d(b);
        } else {
            b = tl7.b(str, str2);
        }
        sr4Var2.o = sr4Var.o;
        sr4Var2.p = sr4Var.p;
        sr4Var2.q = sr4Var.q;
        sr4Var2.r = sr4Var.r;
        rr4 a = sr4Var2.a();
        a.a = sr4Var.a;
        a.b = sr4Var.b;
        a.c = bu5.q(sr4Var.c);
        a.d = sr4Var.d;
        a.e = sr4Var.e;
        a.f = sr4Var.f;
        a.i = z ? sr4Var.i : -1;
        a.j = z ? sr4Var.j : -1;
        a.k = b;
        a.q = sr4Var.q;
        a.o = sr4Var.p;
        a.n = sr4Var.o;
        a.p = sr4Var.r;
        if (h == 2) {
            a.z = sr4Var.A;
            a.A = sr4Var.B;
            a.a(sr4Var.F);
        }
        if (str2 != null) {
            a.s = tl7.n(str2);
        }
        int i = sr4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        kl7 kl7Var = sr4Var.m;
        if (kl7Var != null) {
            kl7 kl7Var2 = sr4Var2.m;
            if (kl7Var2 != null) {
                kl7Var = kl7Var2.b(kl7Var);
            }
            a.l = kl7Var;
        }
        return new sr4(a);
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
            for (gn5 gn5Var : this.M) {
                if (gn5Var.y() == null) {
                    return;
                }
            }
            aac aacVar = this.Z;
            if (aacVar != null) {
                int i3 = aacVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        gn5[] gn5VarArr = this.M;
                        if (i5 < gn5VarArr.length) {
                            sr4 y = gn5VarArr[i5].y();
                            y.getClass();
                            sr4 sr4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = sr4Var.t;
                            int h = tl7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == sr4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == tl7.h(str2)) {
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
                    ((dn5) obj).b();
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
                sr4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (tl7.m(str3)) {
                    i9 = 2;
                } else if (!tl7.i(str3)) {
                    i9 = tl7.l(str3) ? 3 : -2;
                }
                if (y(i9) > y(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            z9c z9cVar = this.d.i;
            int i10 = z9cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            z9c[] z9cVarArr = new z9c[length];
            int i12 = 0;
            while (i12 < length) {
                sr4 y3 = this.M[i12].y();
                y3.getClass();
                sr4 sr4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    sr4[] sr4VarArr = new sr4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        sr4 sr4Var3 = z9cVar.d[i13];
                        if (i8 == 1 && sr4Var2 != null) {
                            sr4Var3 = sr4Var3.d(sr4Var2);
                        }
                        sr4VarArr[i13] = i10 == 1 ? y3.d(sr4Var3) : v(sr4Var3, y3, true);
                    }
                    z9cVarArr[i12] = new z9c(str4, sr4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !tl7.i(y3.t)) {
                        sr4Var2 = null;
                    }
                    StringBuilder l = j10.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    rr4 a = v(sr4Var2, y3, false).a();
                    a.m = str4;
                    z9cVarArr[i12] = new z9c(sb, new sr4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = r(z9cVarArr);
            g5f.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.u();
        }
    }

    @Override // na4
    public final void B() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void C() {
        this.s.f();
        fm5 fm5Var = this.d;
        ti0 ti0Var = fm5Var.o;
        if (ti0Var != null) {
            throw ti0Var;
        }
        Uri uri = fm5Var.p;
        if (uri == null || !uri.equals(fm5Var.q)) {
            return;
        }
        fm5Var.g.j(fm5Var.p);
    }

    public final void D(z9c[] z9cVarArr, int... iArr) {
        this.Z = r(z9cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new cb5(this.c, (byte) 14));
        this.U = true;
    }

    public final void E() {
        for (gn5 gn5Var : this.M) {
            gn5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        hm5 hm5Var;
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
                hm5Var = (hm5) arrayList.get(i2);
                if (hm5Var.h == j) {
                    break;
                }
            }
        }
        hm5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                gn5 gn5Var = this.M[i];
                if (hm5Var != null) {
                    J = gn5Var.I(hm5Var.g(i));
                } else {
                    long e = e();
                    J = gn5Var.J(j, e == Long.MIN_VALUE || j < e);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        x27 x27Var = this.s;
        if (!x27Var.Y()) {
            x27Var.d = null;
            E();
            return true;
        }
        if (this.T) {
            for (gn5 gn5Var2 : this.M) {
                gn5Var2.l();
            }
        }
        x27Var.v();
        return true;
    }

    @Override // fg6
    public final void J0(ig6 ig6Var, long j, long j2, int i) {
        pj2 pj2Var = (pj2) ig6Var;
        cg6 cg6Var = new cg6(pj2Var.a, pj2Var.b, j);
        if (i != 0) {
            hab habVar = pj2Var.r;
            cg6Var.d = habVar.c;
            cg6Var.e = habVar.d;
            cg6Var.f = j2;
            cg6Var.g = habVar.b;
        }
        this.w.u(new dg6(cg6Var), pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, i);
    }

    @Override // l0a
    public final void a() {
        this.I.post(this.G);
    }

    @Override // jg6
    public final void b() {
        for (gn5 gn5Var : this.M) {
            gn5Var.G(true);
            st3 st3Var = gn5Var.h;
            if (st3Var != null) {
                st3Var.c(gn5Var.e);
                gn5Var.h = null;
                gn5Var.g = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // fg6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gg6 c2(ig6 ig6Var, long j, long j2, IOException iOException, int i) {
        ag6 ag6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        gg6 gg6Var;
        boolean a2;
        int i2;
        pj2 pj2Var = (pj2) ig6Var;
        fm5 fm5Var = this.d;
        gm5 gm5Var = fm5Var.h;
        boolean z3 = pj2Var instanceof hm5;
        if (z3 && !((hm5) pj2Var).h() && (iOException instanceof zn5) && ((i2 = ((zn5) iOException).c) == 410 || i2 == 404)) {
            return x27.x;
        }
        long j4 = pj2Var.r.b;
        cg6 cg6Var = new cg6(pj2Var.a, pj2Var.b, j);
        hab habVar = pj2Var.r;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = j4;
        dg6 dg6Var = new dg6(cg6Var);
        nkc.i0(pj2Var.h);
        nkc.i0(pj2Var.n);
        pd pdVar = new pd((Object) iOException, i, (byte) 8);
        boolean z4 = pj2Var instanceof hm5;
        if (z4) {
            ag6Var = fm5Var.a(((hm5) pj2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = fm5Var.s.length();
            boolean z5 = gm5Var != null && gm5Var.k;
            ag6Var = new ag6(z5, 1, 0, length, fm5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        bg6 u3 = wff.u3(ag6Var, pdVar);
        if (u3 != null) {
            byte b = u3.a;
            if (gm5Var == null || !gm5Var.k) {
                gm5Var = null;
            }
            int i3 = u3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (gm5Var != null) {
                    fm5Var.s.f();
                    a = gm5Var.a(j5);
                } else if (z4) {
                    ud3 ud3Var = fm5Var.g;
                    Uri uri = ((hm5) pj2Var).y;
                    td3 td3Var = (td3) ud3Var.d.get(uri);
                    a = td3Var != null ? td3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    xpb.d(gp9.k(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = fm5Var.i.a(pj2Var.d);
                if (a3 != -1 && (u = fm5Var.s.u(a3)) != -1) {
                    a = fm5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long w3 = wff.w3(pdVar);
                gg6Var = w3 != -9223372036854775807L ? new gg6(0, w3) : x27.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    g5f.p(((hm5) ah4.l(1, arrayList)) == pj2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((hm5) eze.b(arrayList)).a0 = true;
                    }
                }
                gg6Var = x27.y;
            }
            gg6 gg6Var2 = gg6Var;
            a2 = gg6Var2.a();
            this.w.r(dg6Var, pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    qg6 qg6Var = new qg6();
                    qg6Var.a = this.g0;
                    s(new rg6(qg6Var));
                    return gg6Var2;
                }
                this.c.f(this);
            }
            return gg6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        gg6 gg6Var22 = gg6Var;
        a2 = gg6Var22.a();
        this.w.r(dg6Var, pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return gg6Var22;
    }

    @Override // aga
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
    @Override // fg6
    public final void e0(ig6 ig6Var, long j, long j2) {
        pj2 pj2Var = (pj2) ig6Var;
        this.L = null;
        if (pj2Var instanceof bm5) {
            bm5 bm5Var = (bm5) pj2Var;
            byte[] bArr = bm5Var.s;
            fm5 fm5Var = this.d;
            fm5Var.n = bArr;
            av4 av4Var = fm5Var.k;
            Uri uri = bm5Var.b.a;
            byte[] bArr2 = bm5Var.x;
            bArr2.getClass();
            zu4 zu4Var = (zu4) av4Var.a;
            uri.getClass();
        }
        cg6 cg6Var = new cg6(pj2Var.a, pj2Var.b, j);
        hab habVar = pj2Var.r;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        this.r.getClass();
        this.w.q(dg6Var, pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        if (this.U) {
            this.c.f(this);
            return;
        }
        qg6 qg6Var = new qg6();
        qg6Var.a = this.g0;
        s(new rg6(qg6Var));
    }

    public final void f() {
        g5f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override // aga
    public final boolean g() {
        return this.s.Y();
    }

    @Override // fg6
    public final void h(ig6 ig6Var, long j, long j2, boolean z) {
        pj2 pj2Var = (pj2) ig6Var;
        this.L = null;
        cg6 cg6Var = new cg6(pj2Var.a, pj2Var.b, j);
        hab habVar = pj2Var.r;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        this.r.getClass();
        this.w.o(dg6Var, pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        if (z) {
            return;
        }
        if (z() || this.V == 0) {
            E();
        }
        if (this.V > 0) {
            this.c.f(this);
        }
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
                hm5 hm5Var = (hm5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= hm5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((hm5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [gn5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [gn5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [dac] */
    /* JADX WARN: Type inference failed for: r5v4, types: [gn5, m0a] */
    /* JADX WARN: Type inference failed for: r5v6, types: [yq3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // na4
    public final dac o0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            g5f.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.N[i3] = i;
                }
                r5 = this.N[i3] == i ? this.M[i3] : n(i, i2);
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
                return n(i, i2);
            }
            int length = this.M.length;
            boolean z = i2 == 1 || i2 == 2;
            r5 = new gn5(this.e, this.h, this.n, this.K);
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
            gn5[] gn5VarArr = this.M;
            String str = nkc.a;
            ?? copyOf2 = Arrays.copyOf(gn5VarArr, gn5VarArr.length + 1);
            copyOf2[gn5VarArr.length] = r5;
            this.M = (gn5[]) copyOf2;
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
        fn5 fn5Var = this.Q;
        if (fn5Var != null) {
            return fn5Var;
        }
        fn5 fn5Var2 = new fn5(r5, this.x ? 1 : 0);
        this.Q = fn5Var2;
        return fn5Var2;
    }

    public final aac r(z9c[] z9cVarArr) {
        for (int i = 0; i < z9cVarArr.length; i++) {
            z9c z9cVar = z9cVarArr[i];
            sr4[] sr4VarArr = new sr4[z9cVar.a];
            for (int i2 = 0; i2 < z9cVar.a; i2++) {
                sr4 sr4Var = z9cVar.d[i2];
                int x = this.h.x(sr4Var);
                rr4 a = sr4Var.a();
                a.W = x;
                sr4VarArr[i2] = new sr4(a);
            }
            z9cVarArr[i] = new z9c(z9cVar.b, sr4VarArr);
        }
        return new aac(z9cVarArr);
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
    @Override // aga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(rg6 rg6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        rg6 rg6Var2;
        zu4 zu4Var;
        long j3;
        fm5 fm5Var;
        boolean z;
        Uri b;
        long j4;
        fm5 fm5Var2;
        hm5 hm5Var;
        long j5;
        ny nyVar;
        boolean z2;
        byte[] bArr;
        x27 x27Var;
        boolean z3;
        byte[] bArr2;
        o93 o93Var;
        om5 om5Var;
        zn8 zn8Var;
        u93 u93Var;
        o93 o93Var2;
        boolean z4;
        ir5 ir5Var;
        o58 o58Var;
        z41 z41Var;
        d1c d1cVar;
        byte[] bArr3;
        o93 o93Var3;
        String str;
        td3 td3Var;
        em5 f;
        boolean z5;
        pj2 pj2Var;
        boolean z6;
        long j6;
        td3 td3Var2;
        if (!this.k0) {
            x27 x27Var2 = this.s;
            if (!x27Var2.Y() && !x27Var2.U()) {
                if (z()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (gn5 gn5Var : this.M) {
                        gn5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    hm5 x = x();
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
                        for (gn5 gn5Var2 : this.M) {
                            j9 = Math.max(j9, gn5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                ny nyVar2 = this.y;
                nyVar2.c = null;
                nyVar2.b = false;
                nyVar2.d = null;
                boolean z9 = this.U || !list.isEmpty();
                fm5 fm5Var3 = this.d;
                zu4 zu4Var2 = (zu4) fm5Var3.k.a;
                cn5[] cn5VarArr = fm5Var3.e;
                ud3 ud3Var = fm5Var3.g;
                hm5 hm5Var2 = list.isEmpty() ? null : (hm5) eze.b(list);
                if (hm5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    zu4Var = zu4Var2;
                    rg6Var2 = rg6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = fm5Var3.i.a(hm5Var2.d);
                    rg6Var2 = rg6Var;
                    zu4Var = zu4Var2;
                }
                long j10 = rg6Var2.a;
                long j11 = max - j10;
                long j12 = fm5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (hm5Var2 == null || fm5Var3.r) {
                    j3 = j13;
                    fm5Var = fm5Var3;
                } else {
                    fm5Var = fm5Var3;
                    j3 = j13;
                    long j14 = hm5Var2.n - hm5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                bs6[] b2 = fm5Var.b(hm5Var2, max);
                if (a != -1) {
                    m94 m94Var = fm5Var.s;
                    if (m94Var.a(m94Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        hm5 hm5Var3 = hm5Var2;
                        fm5Var.s.b(j10, j11, j3, list, b2);
                        int m = fm5Var.s.m();
                        boolean z10 = a == m;
                        b = cn5VarArr[m].b();
                        gm5 gm5Var = fm5Var.h;
                        String str2 = (gm5Var == null && gm5Var.k) ? cn5VarArr[m].d : null;
                        if (ud3Var.g(b)) {
                            nyVar2.d = b;
                            fm5Var.q = b;
                            x27Var = x27Var2;
                            nyVar = nyVar2;
                        } else {
                            rm5 b3 = ud3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            fm5Var.r = b3.c;
                            fm5Var.t = b3.o ? j2 : (j16 + b3.u) - ud3Var.M;
                            long j17 = j16 - ud3Var.M;
                            zu4 zu4Var3 = zu4Var;
                            fm5 fm5Var4 = fm5Var;
                            Pair e = fm5Var4.e(hm5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || hm5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = fm5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = cn5VarArr[a].b();
                                    b3 = ud3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - ud3Var.M;
                                    Pair e2 = fm5Var4.e(hm5Var3, false, b3, j18, j15);
                                    hm5Var = hm5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    fm5Var2 = fm5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    bu5 bu5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = cn5VarArr[a].b();
                                        td3Var = (td3) ud3Var.d.get(b4);
                                        if (td3Var != null) {
                                            HashMap hashMap = td3Var.b;
                                            g5f.p(hashMap.containsKey(b4));
                                            sd3 sd3Var = (sd3) hashMap.get(b4);
                                            sd3Var.getClass();
                                            sd3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        fm5Var2.o = new ti0();
                                        x27Var = x27Var2;
                                        nyVar = nyVar2;
                                    } else {
                                        em5 f2 = fm5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            nyVar = nyVar2;
                                            if (!b3.o) {
                                                nyVar.d = b;
                                                fm5Var2.q = b;
                                            } else if (z9 || bu5Var.isEmpty()) {
                                                nyVar.b = true;
                                            } else {
                                                f2 = new em5((pm5) eze.b(bu5Var), (j5 + bu5Var.size()) - 1, -1);
                                            }
                                            x27Var = x27Var2;
                                        } else {
                                            nyVar = nyVar2;
                                        }
                                        boolean z13 = f2.d;
                                        pm5 pm5Var = f2.a;
                                        fm5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        om5 om5Var2 = pm5Var.b;
                                        long j19 = pm5Var.e;
                                        Uri d = (om5Var2 == null || (str = om5Var2.h) == null) ? null : lbf.d(str3, str);
                                        bm5 g = fm5Var2.g(d, m, true);
                                        nyVar.c = g;
                                        if (g == null) {
                                            String str4 = pm5Var.h;
                                            Uri d2 = str4 == null ? null : lbf.d(str3, str4);
                                            bm5 g2 = fm5Var2.g(d2, m, false);
                                            nyVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = pm5Var instanceof mm5 ? ((mm5) pm5Var).x || (f2.c == 0 && z12) : z12;
                                                if (hm5Var == null) {
                                                    AtomicInteger atomicInteger = hm5.d0;
                                                } else if (!b.equals(hm5Var.y) || !hm5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            qd3 qd3Var = fm5Var2.a;
                                                            o93 o93Var4 = fm5Var2.b;
                                                            sr4 sr4Var = fm5Var2.f[m];
                                                            List list4 = fm5Var2.j;
                                                            int o = fm5Var2.s.o();
                                                            Object r = fm5Var2.s.r();
                                                            boolean z15 = fm5Var2.m;
                                                            uj9 uj9Var = fm5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) zu4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) zu4Var3.get(d);
                                                            zn8 zn8Var2 = fm5Var2.l;
                                                            AtomicInteger atomicInteger2 = hm5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = lbf.d(str3, pm5Var.a);
                                                            x27Var = x27Var2;
                                                            long j21 = pm5Var.r;
                                                            long j22 = pm5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            g5f.l(d3, "The uri must be set.");
                                                            u93 u93Var2 = new u93(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = pm5Var.n;
                                                                str5.getClass();
                                                                bArr2 = hm5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                o93Var = new pb(o93Var4, bArr, bArr2);
                                                            } else {
                                                                o93Var = o93Var4;
                                                            }
                                                            om5Var = pm5Var.b;
                                                            if (om5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = om5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = hm5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = lbf.d(str3, om5Var.a);
                                                                zn8Var = zn8Var2;
                                                                long j23 = om5Var.r;
                                                                long j24 = om5Var.s;
                                                                g5f.l(d4, "The uri must be set.");
                                                                u93 u93Var3 = new u93(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    o93Var3 = new pb(o93Var4, bArr4, bArr3);
                                                                } else {
                                                                    o93Var3 = o93Var4;
                                                                }
                                                                o93Var2 = o93Var3;
                                                                z4 = z17;
                                                                u93Var = u93Var3;
                                                            } else {
                                                                zn8Var = zn8Var2;
                                                                u93Var = null;
                                                                o93Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + pm5Var.c;
                                                            int i2 = b3.j + pm5Var.d;
                                                            if (hm5Var == null) {
                                                                u93 u93Var4 = hm5Var.H;
                                                                boolean z18 = u93Var == u93Var4 || (u93Var != null && u93Var4 != null && u93Var.a.equals(u93Var4.a) && u93Var.e == u93Var4.e);
                                                                boolean z19 = b.equals(hm5Var.y) && hm5Var.Y;
                                                                ir5Var = hm5Var.P;
                                                                o58Var = hm5Var.Q;
                                                                z41Var = (z18 && z19 && !hm5Var.a0 && hm5Var.x == i2) ? hm5Var.T : null;
                                                            } else {
                                                                ir5Var = new ir5(null);
                                                                o58Var = new o58(10);
                                                                z41Var = null;
                                                            }
                                                            ir5 ir5Var2 = ir5Var;
                                                            o58 o58Var2 = o58Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = pm5Var.w;
                                                            SparseArray sparseArray = (SparseArray) uj9Var.b;
                                                            d1cVar = (d1c) sparseArray.get(i2);
                                                            if (d1cVar == null) {
                                                                d1cVar = new d1c(9223372036854775806L);
                                                                sparseArray.put(i2, d1cVar);
                                                            }
                                                            nyVar.c = new hm5(qd3Var, o93Var, u93Var2, sr4Var, z3, o93Var2, u93Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, d1cVar, pm5Var.f, z41Var, ir5Var2, o58Var2, z2, z14, zn8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                qd3 qd3Var2 = fm5Var2.a;
                                                o93 o93Var42 = fm5Var2.b;
                                                sr4 sr4Var2 = fm5Var2.f[m];
                                                List list42 = fm5Var2.j;
                                                int o2 = fm5Var2.s.o();
                                                Object r2 = fm5Var2.s.r();
                                                boolean z152 = fm5Var2.m;
                                                uj9 uj9Var2 = fm5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                zn8 zn8Var22 = fm5Var2.l;
                                                AtomicInteger atomicInteger22 = hm5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = lbf.d(str3, pm5Var.a);
                                                x27Var = x27Var2;
                                                long j212 = pm5Var.r;
                                                long j222 = pm5Var.s;
                                                if (!z13) {
                                                }
                                                g5f.l(d32, "The uri must be set.");
                                                u93 u93Var22 = new u93(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                om5Var = pm5Var.b;
                                                if (om5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + pm5Var.c;
                                                int i22 = b3.j + pm5Var.d;
                                                if (hm5Var == null) {
                                                }
                                                ir5 ir5Var22 = ir5Var;
                                                o58 o58Var22 = o58Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = pm5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) uj9Var2.b;
                                                d1cVar = (d1c) sparseArray2.get(i22);
                                                if (d1cVar == null) {
                                                }
                                                nyVar.c = new hm5(qd3Var2, o93Var, u93Var22, sr4Var2, z3, o93Var2, u93Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, d1cVar, pm5Var.f, z41Var, ir5Var22, o58Var22, z2, z14, zn8Var, str2);
                                            }
                                        }
                                        x27Var = x27Var2;
                                    }
                                }
                            }
                            hm5Var = hm5Var3;
                            fm5Var2 = fm5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            bu5 bu5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = cn5VarArr[a].b();
                                td3Var = (td3) ud3Var.d.get(b42);
                                if (td3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = nyVar.b;
                        pj2Var = (pj2) nyVar.c;
                        Uri uri = (Uri) nyVar.d;
                        if (pj2Var != null) {
                            long j28 = this.l0;
                            if (j28 != Long.MIN_VALUE && pj2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (pj2Var == null) {
                                            if (uri == null || (td3Var2 = (td3) ((im5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            td3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (pj2Var instanceof hm5) {
                                            hm5 hm5Var4 = (hm5) pj2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!x().h()) {
                                                    w(arrayList.size() - 1);
                                                }
                                                if (hm5Var4.E && hm5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((hm5) arrayList.get(size)).h;
                                                        long j30 = hm5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && j(size)) {
                                                            w(size);
                                                            hm5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = hm5Var4;
                                            this.W = hm5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(hm5Var4);
                                            yt5 p = bu5.p();
                                            for (gn5 gn5Var3 : this.M) {
                                                p.c(Integer.valueOf(gn5Var3.z()));
                                            }
                                            dh9 f3 = p.f();
                                            hm5Var4.U = this;
                                            hm5Var4.Z = f3;
                                            for (gn5 gn5Var4 : this.M) {
                                                gn5Var4.getClass();
                                                gn5Var4.F = hm5Var4.w;
                                                if (hm5Var4.c0) {
                                                    gn5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = pj2Var;
                                        x27Var.v0(pj2Var, this, this.r.v3(pj2Var.c));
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
                hm5 hm5Var32 = hm5Var2;
                fm5Var.s.b(j10, j11, j3, list, b2);
                int m2 = fm5Var.s.m();
                if (a == m2) {
                }
                b = cn5VarArr[m2].b();
                gm5 gm5Var2 = fm5Var.h;
                if (gm5Var2 == null) {
                }
                if (ud3Var.g(b)) {
                }
                z5 = nyVar.b;
                pj2Var = (pj2) nyVar.c;
                Uri uri2 = (Uri) nyVar.d;
                if (pj2Var != null) {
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

    @Override // aga
    public final long t() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.h0;
        }
        long j = this.g0;
        hm5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            x = arrayList.size() > 1 ? (hm5) j10.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (gn5 gn5Var : this.M) {
                j = Math.max(j, gn5Var.s());
            }
        }
        return j;
    }

    @Override // aga
    public final void u(long j) {
        x27 x27Var = this.s;
        if (x27Var.U() || z()) {
            return;
        }
        boolean Y = x27Var.Y();
        fm5 fm5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (Y) {
            pj2 pj2Var = this.L;
            pj2Var.getClass();
            if (!(pj2Var instanceof hm5) || j(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || pj2Var.h < j2) {
                    if (!(fm5Var.o == null ? fm5Var.s.g(j, pj2Var, list) : false)) {
                        return;
                    }
                }
                x27Var.v();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && fm5Var.c((hm5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            w(size);
        }
        int min = Math.min(arrayList.size(), (fm5Var.o != null || fm5Var.s.length() < 2) ? list.size() : fm5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((hm5) arrayList.get(min - 1)).h >= this.l0) {
                min--;
                r2 = true;
            }
        }
        if (min < arrayList.size()) {
            w(min);
        }
        if (r2) {
            this.h0 = -9223372036854775807L;
            this.k0 = true;
        }
    }

    public final void w(int i) {
        ArrayList arrayList;
        g5f.p(!this.s.Y());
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
        long j = x().n;
        hm5 hm5Var = (hm5) arrayList.get(i);
        nkc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(hm5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, hm5Var.h);
        } else {
            ((hm5) eze.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(hm5Var.h, this.R, j);
    }

    public final hm5 x() {
        return (hm5) j10.g(1, this.E);
    }

    public final boolean z() {
        return this.h0 != -9223372036854775807L;
    }

    @Override // na4
    public final void Q0(q6a q6aVar) {
    }
}
