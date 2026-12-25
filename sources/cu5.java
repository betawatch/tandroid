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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cu5 implements qn6, un6, zpa, tf4, z9a {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final zt5 J;
    public final zt5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public fm2 O;
    public bu5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public au5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public gx4 Z;
    public final String a;
    public gx4 a0;
    public final byte b;
    public boolean b0;
    public final jo4 c;
    public ilc c0;
    public final at5 d;
    public Set d0;
    public final z63 e;
    public int[] e0;
    public final gx4 f;
    public int f0;
    public boolean g0;
    public final jy3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final gy3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final jxe r;
    public by3 r0;
    public final ma7 s;
    public ct5 s0;
    public final lr w;
    public final boolean x;
    public final tz y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [zt5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [zt5] */
    public cu5(String str, int i, jo4 jo4Var, at5 at5Var, Map map, z63 z63Var, long j, gx4 gx4Var, jy3 jy3Var, gy3 gy3Var, jxe jxeVar, lr lrVar, int i2, hq9 hq9Var) {
        this.a = str;
        this.b = i;
        this.c = jo4Var;
        this.d = at5Var;
        this.N = map;
        this.e = z63Var;
        this.f = gx4Var;
        this.h = jy3Var;
        this.n = gy3Var;
        this.r = jxeVar;
        this.w = lrVar;
        this.x = i2;
        this.s = hq9Var != null ? new ma7((Object) hq9Var, (byte) 5) : new ma7("Loader:HlsSampleStreamWrapper");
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
        this.P = new bu5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) { // from class: zt5
            public final /* synthetic */ cu5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                cu5 cu5Var = this.b;
                switch (b2) {
                    case 0:
                        cu5Var.C();
                        break;
                    default:
                        for (bu5 bu5Var : cu5Var.P) {
                            bu5Var.K(cu5Var.o0);
                        }
                        cu5Var.W = true;
                        cu5Var.C();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new Runnable(this) { // from class: zt5
            public final /* synthetic */ cu5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                cu5 cu5Var = this.b;
                switch (b22) {
                    case 0:
                        cu5Var.C();
                        break;
                    default:
                        for (bu5 bu5Var : cu5Var.P) {
                            bu5Var.K(cu5Var.o0);
                        }
                        cu5Var.W = true;
                        cu5Var.C();
                        break;
                }
            }
        };
        this.L = swc.r(null);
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

    public static jv3 o(int i, int i2) {
        b2e.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new jv3();
    }

    public static gx4 x(gx4 gx4Var, gx4 gx4Var2, boolean z) {
        String b;
        if (gx4Var == null) {
            return gx4Var2;
        }
        String str = gx4Var.l;
        String str2 = gx4Var2.t;
        int h = lt7.h(str2);
        if (swc.x(h, str) == 1) {
            b = swc.y(h, str);
            str2 = lt7.d(b);
        } else {
            b = lt7.b(str, str2);
        }
        gx4Var2.o = gx4Var.o;
        gx4Var2.p = gx4Var.p;
        gx4Var2.q = gx4Var.q;
        gx4Var2.r = gx4Var.r;
        fx4 a = gx4Var2.a();
        a.a = gx4Var.a;
        a.b = gx4Var.b;
        a.c = x06.q(gx4Var.c);
        a.d = gx4Var.d;
        a.e = gx4Var.e;
        a.f = gx4Var.f;
        a.i = z ? gx4Var.i : -1;
        a.j = z ? gx4Var.j : -1;
        a.k = b;
        a.q = gx4Var.q;
        a.o = gx4Var.p;
        a.n = gx4Var.o;
        a.p = gx4Var.r;
        if (h == 2) {
            a.z = gx4Var.A;
            a.A = gx4Var.B;
            a.a(gx4Var.F);
        }
        if (str2 != null) {
            a.s = lt7.n(str2);
        }
        int i = gx4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        ct7 ct7Var = gx4Var.m;
        if (ct7Var != null) {
            ct7 ct7Var2 = gx4Var2.m;
            if (ct7Var2 != null) {
                ct7Var = ct7Var2.b(ct7Var);
            }
            a.l = ct7Var;
        }
        return new gx4(a);
    }

    public final boolean B() {
        return this.k0 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() {
        int i;
        if (!this.b0 && this.e0 == null && this.W) {
            int i2 = 0;
            for (bu5 bu5Var : this.P) {
                if (bu5Var.y() == null) {
                    return;
                }
            }
            ilc ilcVar = this.c0;
            if (ilcVar != null) {
                int i3 = ilcVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        bu5[] bu5VarArr = this.P;
                        if (i5 < bu5VarArr.length) {
                            gx4 y = bu5VarArr[i5].y();
                            y.getClass();
                            gx4 gx4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = gx4Var.t;
                            int h = lt7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == gx4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == lt7.h(str2)) {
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
                    ((yt5) obj).b();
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
                gx4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (lt7.m(str3)) {
                    i9 = 2;
                } else if (!lt7.i(str3)) {
                    i9 = lt7.l(str3) ? 3 : -2;
                }
                if (A(i9) > A(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            hlc hlcVar = this.d.i;
            int i10 = hlcVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            hlc[] hlcVarArr = new hlc[length];
            int i12 = 0;
            while (i12 < length) {
                gx4 y3 = this.P[i12].y();
                y3.getClass();
                gx4 gx4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    gx4[] gx4VarArr = new gx4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        gx4 gx4Var3 = hlcVar.d[i13];
                        if (i8 == 1 && gx4Var2 != null) {
                            gx4Var3 = gx4Var3.e(gx4Var2);
                        }
                        gx4VarArr[i13] = i10 == 1 ? y3.e(gx4Var3) : x(gx4Var3, y3, true);
                    }
                    hlcVarArr[i12] = new hlc(str4, gx4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !lt7.i(y3.t)) {
                        gx4Var2 = null;
                    }
                    StringBuilder l = y50.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    fx4 a = x(gx4Var2, y3, false).a();
                    a.m = str4;
                    hlcVarArr[i12] = new hlc(sb, new gx4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = r(hlcVarArr);
            tjf.q(this.d0 == null ? 1 : i14);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.O0();
        }
    }

    public final void D() {
        this.s.g();
        at5 at5Var = this.d;
        fk0 fk0Var = at5Var.o;
        if (fk0Var != null) {
            throw fk0Var;
        }
        Uri uri = at5Var.p;
        if (uri == null || !uri.equals(at5Var.q)) {
            return;
        }
        at5Var.g.i(at5Var.p);
    }

    public final void E(hlc[] hlcVarArr, int... iArr) {
        this.c0 = r(hlcVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new w85(this.c, (byte) 24));
        this.X = true;
    }

    @Override // qn6
    public final void F(tn6 tn6Var, long j, long j2, int i) {
        fm2 fm2Var = (fm2) tn6Var;
        nn6 nn6Var = new nn6(fm2Var.a, fm2Var.b, j);
        if (i != 0) {
            rkb rkbVar = fm2Var.r;
            nn6Var.d = rkbVar.c;
            nn6Var.e = rkbVar.d;
            nn6Var.f = j2;
            nn6Var.g = rkbVar.b;
        }
        this.w.v(new on6(nn6Var), fm2Var.c, this.b, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n, i);
    }

    public final void G() {
        for (bu5 bu5Var : this.P) {
            bu5Var.G(this.l0);
        }
        this.l0 = false;
    }

    public final boolean H(long j, boolean z) {
        ct5 ct5Var;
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
                ct5Var = (ct5) arrayList.get(i2);
                if (ct5Var.h == j) {
                    break;
                }
            }
        }
        ct5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (0; i < length; i + 1) {
                bu5 bu5Var = this.P[i];
                if (ct5Var != null) {
                    J = bu5Var.I(ct5Var.f(i));
                } else {
                    long h = h();
                    J = bu5Var.J(j, h == Long.MIN_VALUE || j < h);
                }
                i = (J || (!this.i0[i] && this.g0)) ? i + 1 : 0;
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        ma7 ma7Var = this.s;
        if (!ma7Var.d0()) {
            ma7Var.d = null;
            G();
            return true;
        }
        if (this.W) {
            for (bu5 bu5Var2 : this.P) {
                bu5Var2.l();
            }
        }
        ma7Var.p();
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
                    for (bu5 bu5Var : this.P) {
                        bu5Var.K(j);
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
    @Override // qn6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rn6 V(tn6 tn6Var, long j, long j2, IOException iOException, int i) {
        ln6 ln6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        rn6 rn6Var;
        boolean a2;
        int i2;
        fm2 fm2Var = (fm2) tn6Var;
        at5 at5Var = this.d;
        bt5 bt5Var = at5Var.h;
        boolean z3 = fm2Var instanceof ct5;
        if (z3 && !((ct5) fm2Var).g() && (iOException instanceof uu5) && ((i2 = ((uu5) iOException).c) == 410 || i2 == 404)) {
            return ma7.x;
        }
        long j4 = fm2Var.r.b;
        nn6 nn6Var = new nn6(fm2Var.a, fm2Var.b, j);
        rkb rkbVar = fm2Var.r;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = j4;
        on6 on6Var = new on6(nn6Var);
        swc.n0(fm2Var.h);
        swc.n0(fm2Var.n);
        re reVar = new re((Object) iOException, i, (byte) 6);
        boolean z4 = fm2Var instanceof ct5;
        if (z4) {
            ln6Var = at5Var.a(((ct5) fm2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = at5Var.s.length();
            boolean z5 = bt5Var != null && bt5Var.k;
            ln6Var = new ln6(z5, 1, 0, length, at5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        mn6 e = jxe.e(ln6Var, reVar);
        if (e != null) {
            byte b = e.a;
            if (bt5Var == null || !bt5Var.k) {
                bt5Var = null;
            }
            int i3 = e.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (bt5Var != null) {
                    at5Var.s.f();
                    a = bt5Var.a(j5);
                } else if (z4) {
                    fh3 fh3Var = at5Var.g;
                    Uri uri = ((ct5) fm2Var).y;
                    eh3 eh3Var = (eh3) fh3Var.d.get(uri);
                    a = eh3Var != null ? eh3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    qac.g(bxb.i(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = at5Var.i.a(fm2Var.d);
                if (a3 != -1 && (u = at5Var.s.u(a3)) != -1) {
                    a = at5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long i4 = jxe.i(reVar);
                rn6Var = i4 != -9223372036854775807L ? new rn6(0, i4) : ma7.H;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.H;
                    tjf.q(((ct5) pl4.n(1, arrayList)) == fm2Var);
                    if (arrayList.isEmpty()) {
                        this.k0 = this.j0;
                    } else {
                        ((ct5) sdf.c(arrayList)).d0 = true;
                    }
                }
                rn6Var = ma7.y;
            }
            rn6 rn6Var2 = rn6Var;
            a2 = rn6Var2.a();
            this.w.s(on6Var, fm2Var.c, this.b, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n, iOException, !a2);
            if (!a2) {
                this.O = null;
            }
            if (z2) {
                if (!this.X) {
                    bo6 bo6Var = new bo6();
                    bo6Var.a = this.j0;
                    t(new co6(bo6Var));
                    return rn6Var2;
                }
                this.c.R(this);
            }
            return rn6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        rn6 rn6Var22 = rn6Var;
        a2 = rn6Var22.a();
        this.w.s(on6Var, fm2Var.c, this.b, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return rn6Var22;
    }

    @Override // tf4
    public final void Z() {
        this.p0 = true;
        this.L.post(this.K);
    }

    @Override // z9a
    public final void a() {
        this.L.post(this.J);
    }

    @Override // un6
    public final void c() {
        for (bu5 bu5Var : this.P) {
            bu5Var.G(true);
            dy3 dy3Var = bu5Var.h;
            if (dy3Var != null) {
                dy3Var.c(bu5Var.e);
                bu5Var.h = null;
                bu5Var.g = null;
            }
        }
    }

    @Override // zpa
    public final boolean f() {
        return this.s.d0();
    }

    public final void g() {
        tjf.q(this.X);
        this.c0.getClass();
        this.d0.getClass();
    }

    @Override // zpa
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
                ct5 ct5Var = (ct5) arrayList.get(i);
                for (int i3 = 0; i3 < this.P.length; i3++) {
                    if (this.P[i3].v() <= ct5Var.f(i3)) {
                    }
                }
                return true;
            }
            if (((ct5) arrayList.get(i2)).f0) {
                break;
            }
            i2++;
        }
    }

    @Override // qn6
    public final void l(tn6 tn6Var, long j, long j2, boolean z) {
        fm2 fm2Var = (fm2) tn6Var;
        this.O = null;
        nn6 nn6Var = new nn6(fm2Var.a, fm2Var.b, j);
        rkb rkbVar = fm2Var.r;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        this.r.getClass();
        this.w.p(on6Var, fm2Var.c, this.b, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n);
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
    /* JADX WARN: Type inference failed for: r0v15, types: [bu5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [bu5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [llc] */
    /* JADX WARN: Type inference failed for: r5v4, types: [aaa, bu5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [jv3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // tf4
    public final llc m1(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            tjf.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new bu5(this.e, this.h, this.n, this.N);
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
            bu5[] bu5VarArr = this.P;
            String str = swc.a;
            ?? copyOf2 = Arrays.copyOf(bu5VarArr, bu5VarArr.length + 1);
            copyOf2[bu5VarArr.length] = r5;
            this.P = (bu5[]) copyOf2;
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
        au5 au5Var = this.T;
        if (au5Var != null) {
            return au5Var;
        }
        au5 au5Var2 = new au5(r5, this.x ? 1 : 0);
        this.T = au5Var2;
        return au5Var2;
    }

    public final ilc r(hlc[] hlcVarArr) {
        for (int i = 0; i < hlcVarArr.length; i++) {
            hlc hlcVar = hlcVarArr[i];
            gx4[] gx4VarArr = new gx4[hlcVar.a];
            for (int i2 = 0; i2 < hlcVar.a; i2++) {
                gx4 gx4Var = hlcVar.d[i2];
                int D0 = this.h.D0(gx4Var);
                fx4 a = gx4Var.a();
                a.W = D0;
                gx4VarArr[i2] = new gx4(a);
            }
            hlcVarArr[i] = new hlc(hlcVar.b, gx4VarArr);
        }
        return new ilc(hlcVarArr);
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
    @Override // zpa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(co6 co6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        co6 co6Var2;
        x05 x05Var;
        long j3;
        at5 at5Var;
        boolean z;
        Uri b;
        long j4;
        at5 at5Var2;
        ct5 ct5Var;
        long j5;
        tz tzVar;
        boolean z2;
        byte[] bArr;
        ma7 ma7Var;
        boolean z3;
        byte[] bArr2;
        kc3 kc3Var;
        jt5 jt5Var;
        jw8 jw8Var;
        qc3 qc3Var;
        kc3 kc3Var2;
        boolean z4;
        dy5 dy5Var;
        yd8 yd8Var;
        o61 o61Var;
        kcc kccVar;
        byte[] bArr3;
        kc3 kc3Var3;
        String str;
        eh3 eh3Var;
        zs5 f;
        boolean z5;
        fm2 fm2Var;
        boolean z6;
        long j6;
        eh3 eh3Var2;
        if (!this.n0) {
            ma7 ma7Var2 = this.s;
            if (!ma7Var2.d0() && !ma7Var2.Z()) {
                if (B()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.k0;
                    for (bu5 bu5Var : this.P) {
                        bu5Var.t = this.k0;
                    }
                    list = list2;
                    j = max;
                } else {
                    ct5 z7 = z();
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
                        for (bu5 bu5Var2 : this.P) {
                            j9 = Math.max(j9, bu5Var2.t());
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
                at5 at5Var3 = this.d;
                x05 x05Var2 = (x05) at5Var3.k.a;
                xt5[] xt5VarArr = at5Var3.e;
                fh3 fh3Var = at5Var3.g;
                ct5 ct5Var2 = list.isEmpty() ? null : (ct5) sdf.c(list);
                if (ct5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    x05Var = x05Var2;
                    co6Var2 = co6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = at5Var3.i.a(ct5Var2.d);
                    co6Var2 = co6Var;
                    x05Var = x05Var2;
                }
                long j10 = co6Var2.a;
                long j11 = max - j10;
                long j12 = at5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (ct5Var2 == null || at5Var3.r) {
                    j3 = j13;
                    at5Var = at5Var3;
                } else {
                    at5Var = at5Var3;
                    j3 = j13;
                    long j14 = ct5Var2.n - ct5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                sz6[] b2 = at5Var.b(ct5Var2, max);
                if (a != -1) {
                    le4 le4Var = at5Var.s;
                    if (le4Var.a(le4Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        ct5 ct5Var3 = ct5Var2;
                        at5Var.s.b(j10, j11, j3, list, b2);
                        int m = at5Var.s.m();
                        boolean z11 = a == m;
                        b = xt5VarArr[m].b();
                        bt5 bt5Var = at5Var.h;
                        String str2 = (bt5Var == null && bt5Var.k) ? xt5VarArr[m].d : null;
                        if (fh3Var.g(b)) {
                            tzVar2.d = b;
                            at5Var.q = b;
                            ma7Var = ma7Var2;
                            tzVar = tzVar2;
                        } else {
                            mt5 b3 = fh3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            at5Var.r = b3.c;
                            at5Var.t = b3.o ? j2 : (j16 + b3.u) - fh3Var.P;
                            long j17 = j16 - fh3Var.P;
                            x05 x05Var3 = x05Var;
                            at5 at5Var4 = at5Var;
                            Pair e = at5Var4.e(ct5Var3, z11, b3, j17, j15);
                            boolean z12 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z11 || z12 || ct5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = at5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = xt5VarArr[a].b();
                                    b3 = fh3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - fh3Var.P;
                                    Pair e2 = at5Var4.e(ct5Var3, false, b3, j18, j15);
                                    ct5Var = ct5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    at5Var2 = at5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z13 = b3.c;
                                    j5 = b3.k;
                                    x06 x06Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = xt5VarArr[a].b();
                                        eh3Var = (eh3) fh3Var.d.get(b4);
                                        if (eh3Var != null) {
                                            HashMap hashMap = eh3Var.b;
                                            tjf.q(hashMap.containsKey(b4));
                                            dh3 dh3Var = (dh3) hashMap.get(b4);
                                            dh3Var.getClass();
                                            dh3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        at5Var2.o = new fk0();
                                        ma7Var = ma7Var2;
                                        tzVar = tzVar2;
                                    } else {
                                        zs5 f2 = at5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            tzVar = tzVar2;
                                            if (!b3.o) {
                                                tzVar.d = b;
                                                at5Var2.q = b;
                                            } else if (z10 || x06Var.isEmpty()) {
                                                tzVar.b = true;
                                            } else {
                                                f2 = new zs5((kt5) sdf.c(x06Var), (j5 + x06Var.size()) - 1, -1);
                                            }
                                            ma7Var = ma7Var2;
                                        } else {
                                            tzVar = tzVar2;
                                        }
                                        boolean z14 = f2.d;
                                        kt5 kt5Var = f2.a;
                                        at5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        jt5 jt5Var2 = kt5Var.b;
                                        long j19 = kt5Var.e;
                                        Uri d = (jt5Var2 == null || (str = jt5Var2.h) == null) ? null : tpf.d(str3, str);
                                        ws5 g = at5Var2.g(d, m, true);
                                        tzVar.c = g;
                                        if (g == null) {
                                            String str4 = kt5Var.h;
                                            Uri d2 = str4 == null ? null : tpf.d(str3, str4);
                                            ws5 g2 = at5Var2.g(d2, m, false);
                                            tzVar.c = g2;
                                            if (g2 == null) {
                                                boolean z15 = kt5Var instanceof ht5 ? ((ht5) kt5Var).x || (f2.c == 0 && z13) : z13;
                                                if (ct5Var == null) {
                                                    AtomicInteger atomicInteger = ct5.g0;
                                                } else if (!b.equals(ct5Var.y) || !ct5Var.b0) {
                                                    long j20 = j4 + j19;
                                                    if (!z15 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z14) {
                                                            bh3 bh3Var = at5Var2.a;
                                                            kc3 kc3Var4 = at5Var2.b;
                                                            gx4 gx4Var = at5Var2.f[m];
                                                            List list4 = at5Var2.j;
                                                            int o = at5Var2.s.o();
                                                            Object r = at5Var2.s.r();
                                                            boolean z16 = at5Var2.m;
                                                            ef9 ef9Var = at5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) x05Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) x05Var3.get(d);
                                                            jw8 jw8Var2 = at5Var2.l;
                                                            AtomicInteger atomicInteger2 = ct5.g0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = tpf.d(str3, kt5Var.a);
                                                            ma7Var = ma7Var2;
                                                            long j21 = kt5Var.r;
                                                            long j22 = kt5Var.s;
                                                            int i = !z14 ? 8 : 0;
                                                            tjf.l(d3, "The uri must be set.");
                                                            qc3 qc3Var2 = new qc3(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = kt5Var.n;
                                                                str5.getClass();
                                                                bArr2 = ct5.e(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                kc3Var = new qb(kc3Var4, bArr, bArr2);
                                                            } else {
                                                                kc3Var = kc3Var4;
                                                            }
                                                            jt5Var = kt5Var.b;
                                                            if (jt5Var == null) {
                                                                boolean z17 = bArr4 != null;
                                                                if (z17) {
                                                                    String str6 = jt5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = ct5.e(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z18 = z17;
                                                                Uri d4 = tpf.d(str3, jt5Var.a);
                                                                jw8Var = jw8Var2;
                                                                long j23 = jt5Var.r;
                                                                long j24 = jt5Var.s;
                                                                tjf.l(d4, "The uri must be set.");
                                                                qc3 qc3Var3 = new qc3(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    kc3Var3 = new qb(kc3Var4, bArr4, bArr3);
                                                                } else {
                                                                    kc3Var3 = kc3Var4;
                                                                }
                                                                kc3Var2 = kc3Var3;
                                                                z4 = z18;
                                                                qc3Var = qc3Var3;
                                                            } else {
                                                                jw8Var = jw8Var2;
                                                                qc3Var = null;
                                                                kc3Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + kt5Var.c;
                                                            int i2 = b3.j + kt5Var.d;
                                                            if (ct5Var == null) {
                                                                qc3 qc3Var4 = ct5Var.K;
                                                                boolean z19 = qc3Var == qc3Var4 || (qc3Var != null && qc3Var4 != null && qc3Var.a.equals(qc3Var4.a) && qc3Var.e == qc3Var4.e);
                                                                boolean z20 = b.equals(ct5Var.y) && ct5Var.b0;
                                                                dy5Var = ct5Var.S;
                                                                yd8Var = ct5Var.T;
                                                                o61Var = (z19 && z20 && !ct5Var.d0 && ct5Var.x == i2) ? ct5Var.W : null;
                                                            } else {
                                                                dy5Var = new dy5(null);
                                                                yd8Var = new yd8(10);
                                                                o61Var = null;
                                                            }
                                                            dy5 dy5Var2 = dy5Var;
                                                            yd8 yd8Var2 = yd8Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z21 = !z14;
                                                            boolean z22 = kt5Var.w;
                                                            SparseArray sparseArray = (SparseArray) ef9Var.b;
                                                            kccVar = (kcc) sparseArray.get(i2);
                                                            if (kccVar == null) {
                                                                kccVar = new kcc(9223372036854775806L);
                                                                sparseArray.put(i2, kccVar);
                                                            }
                                                            tzVar.c = new ct5(bh3Var, kc3Var, qc3Var2, gx4Var, z3, kc3Var2, qc3Var, z4, b, list4, o, r, j25, j26, j27, i3, z21, i2, z22, z16, kccVar, kt5Var.f, o61Var, dy5Var2, yd8Var2, z2, z15, jw8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                bh3 bh3Var2 = at5Var2.a;
                                                kc3 kc3Var42 = at5Var2.b;
                                                gx4 gx4Var2 = at5Var2.f[m];
                                                List list42 = at5Var2.j;
                                                int o2 = at5Var2.s.o();
                                                Object r2 = at5Var2.s.r();
                                                boolean z162 = at5Var2.m;
                                                ef9 ef9Var2 = at5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                jw8 jw8Var22 = at5Var2.l;
                                                AtomicInteger atomicInteger22 = ct5.g0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = tpf.d(str3, kt5Var.a);
                                                ma7Var = ma7Var2;
                                                long j212 = kt5Var.r;
                                                long j222 = kt5Var.s;
                                                if (!z14) {
                                                }
                                                tjf.l(d32, "The uri must be set.");
                                                qc3 qc3Var22 = new qc3(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                jt5Var = kt5Var.b;
                                                if (jt5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + kt5Var.c;
                                                int i22 = b3.j + kt5Var.d;
                                                if (ct5Var == null) {
                                                }
                                                dy5 dy5Var22 = dy5Var;
                                                yd8 yd8Var22 = yd8Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z212 = !z14;
                                                boolean z222 = kt5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) ef9Var2.b;
                                                kccVar = (kcc) sparseArray2.get(i22);
                                                if (kccVar == null) {
                                                }
                                                tzVar.c = new ct5(bh3Var2, kc3Var, qc3Var22, gx4Var2, z3, kc3Var2, qc3Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z212, i22, z222, z162, kccVar, kt5Var.f, o61Var, dy5Var22, yd8Var22, z2, z15, jw8Var, str2);
                                            }
                                        }
                                        ma7Var = ma7Var2;
                                    }
                                }
                            }
                            ct5Var = ct5Var3;
                            at5Var2 = at5Var4;
                            String str32 = b3.a;
                            boolean z132 = b3.c;
                            j5 = b3.k;
                            x06 x06Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = xt5VarArr[a].b();
                                eh3Var = (eh3) fh3Var.d.get(b42);
                                if (eh3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = tzVar.b;
                        fm2Var = (fm2) tzVar.c;
                        Uri uri = (Uri) tzVar.d;
                        if (fm2Var != null) {
                            long j28 = this.o0;
                            if (j28 != Long.MIN_VALUE && fm2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (fm2Var == null) {
                                            if (uri == null || (eh3Var2 = (eh3) ((dt5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            eh3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (fm2Var instanceof ct5) {
                                            ct5 ct5Var4 = (ct5) fm2Var;
                                            ArrayList arrayList = this.H;
                                            if (!arrayList.isEmpty()) {
                                                if (!z().g()) {
                                                    y(arrayList.size() - 1);
                                                }
                                                if (ct5Var4.H && ct5Var4.f0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((ct5) arrayList.get(size)).h;
                                                        long j30 = ct5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && j(size)) {
                                                            y(size);
                                                            ct5Var4.f0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.s0 = ct5Var4;
                                            this.Z = ct5Var4.d;
                                            this.k0 = j2;
                                            arrayList.add(ct5Var4);
                                            v06 p = x06.p();
                                            for (bu5 bu5Var3 : this.P) {
                                                p.c(Integer.valueOf(bu5Var3.z()));
                                            }
                                            zp9 g3 = p.g();
                                            ct5Var4.X = this;
                                            ct5Var4.c0 = g3;
                                            for (bu5 bu5Var4 : this.P) {
                                                bu5Var4.getClass();
                                                bu5Var4.F = ct5Var4.w;
                                                if (ct5Var4.f0) {
                                                    bu5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.O = fm2Var;
                                        ma7Var.C0(fm2Var, this, this.r.g(fm2Var.c));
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
                ct5 ct5Var32 = ct5Var2;
                at5Var.s.b(j10, j11, j3, list, b2);
                int m2 = at5Var.s.m();
                if (a == m2) {
                }
                b = xt5VarArr[m2].b();
                bt5 bt5Var2 = at5Var.h;
                if (bt5Var2 == null) {
                }
                if (fh3Var.g(b)) {
                }
                z5 = tzVar.b;
                fm2Var = (fm2) tzVar.c;
                Uri uri2 = (Uri) tzVar.d;
                if (fm2Var != null) {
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
    @Override // qn6
    public final void u(tn6 tn6Var, long j, long j2) {
        fm2 fm2Var = (fm2) tn6Var;
        this.O = null;
        if (fm2Var instanceof ws5) {
            ws5 ws5Var = (ws5) fm2Var;
            byte[] bArr = ws5Var.s;
            at5 at5Var = this.d;
            at5Var.n = bArr;
            ci3 ci3Var = at5Var.k;
            Uri uri = ws5Var.b.a;
            byte[] bArr2 = ws5Var.x;
            bArr2.getClass();
            x05 x05Var = (x05) ci3Var.a;
            uri.getClass();
        }
        nn6 nn6Var = new nn6(fm2Var.a, fm2Var.b, j);
        rkb rkbVar = fm2Var.r;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        this.r.getClass();
        this.w.r(on6Var, fm2Var.c, this.b, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n);
        if (this.X) {
            this.c.R(this);
            return;
        }
        bo6 bo6Var = new bo6();
        bo6Var.a = this.j0;
        t(new co6(bo6Var));
    }

    @Override // zpa
    public final long v() {
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.k0;
        }
        long j = this.j0;
        ct5 z = z();
        if (!z.b0) {
            ArrayList arrayList = this.H;
            z = arrayList.size() > 1 ? (ct5) y50.g(2, arrayList) : null;
        }
        if (z != null) {
            j = Math.max(j, z.n);
        }
        if (this.W) {
            for (bu5 bu5Var : this.P) {
                j = Math.max(j, bu5Var.s());
            }
        }
        return j;
    }

    @Override // zpa
    public final void w(long j) {
        ma7 ma7Var = this.s;
        if (ma7Var.Z() || B()) {
            return;
        }
        boolean d0 = ma7Var.d0();
        at5 at5Var = this.d;
        ArrayList arrayList = this.H;
        List list = this.I;
        if (d0) {
            fm2 fm2Var = this.O;
            fm2Var.getClass();
            if (!(fm2Var instanceof ct5) || j(arrayList.size() - 1)) {
                long j2 = this.o0;
                if (j2 == Long.MIN_VALUE || fm2Var.h < j2) {
                    if (!(at5Var.o == null ? at5Var.s.g(j, fm2Var, list) : false)) {
                        return;
                    }
                }
                ma7Var.p();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && at5Var.c((ct5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            y(size);
        }
        int min = Math.min(arrayList.size(), (at5Var.o != null || at5Var.s.length() < 2) ? list.size() : at5Var.s.k(j, list));
        if (this.o0 != Long.MIN_VALUE) {
            while (min > 0 && ((ct5) arrayList.get(min - 1)).h >= this.o0) {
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
        tjf.q(!this.s.d0());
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
        ct5 ct5Var = (ct5) arrayList.get(i);
        swc.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(ct5Var.f(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, ct5Var.h);
        } else {
            ((ct5) sdf.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.B(ct5Var.h, this.U, j);
    }

    public final ct5 z() {
        return (ct5) y50.g(1, this.H);
    }

    @Override // tf4
    public final void z1(iga igaVar) {
    }
}
