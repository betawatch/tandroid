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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class in5 implements gg6, kg6, iga, oa4, u0a {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final fn5 G;
    public final fn5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public pj2 L;
    public hn5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public gn5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public ur4 W;
    public ur4 X;
    public boolean Y;
    public gac Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final wr3 c;
    public int c0;
    public final gm5 d;
    public boolean d0;
    public final j37 e;
    public boolean[] e0;
    public final ur4 f;
    public boolean[] f0;
    public long g0;
    public final au3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final xt3 n;
    public long n0;
    public st3 o0;
    public im5 p0;
    public final egf r;
    public final j37 s;
    public final jq w;
    public final boolean x;
    public final oy y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [fn5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [fn5] */
    public in5(String str, int i, wr3 wr3Var, gm5 gm5Var, Map map, j37 j37Var, long j, ur4 ur4Var, au3 au3Var, xt3 xt3Var, egf egfVar, jq jqVar, int i2, uh9 uh9Var) {
        this.a = str;
        this.b = i;
        this.c = wr3Var;
        this.d = gm5Var;
        this.K = map;
        this.e = j37Var;
        this.f = ur4Var;
        this.h = au3Var;
        this.n = xt3Var;
        this.r = egfVar;
        this.w = jqVar;
        this.x = i2;
        this.s = uh9Var != null ? new j37((Object) uh9Var, (byte) 5) : new j37("Loader:HlsSampleStreamWrapper");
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
        this.M = new hn5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: fn5
            public final /* synthetic */ in5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                in5 in5Var = this.b;
                switch (b2) {
                    case 0:
                        in5Var.B();
                        break;
                    default:
                        for (hn5 hn5Var : in5Var.M) {
                            hn5Var.K(in5Var.l0);
                        }
                        in5Var.T = true;
                        in5Var.B();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: fn5
            public final /* synthetic */ in5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                in5 in5Var = this.b;
                switch (b22) {
                    case 0:
                        in5Var.B();
                        break;
                    default:
                        for (hn5 hn5Var : in5Var.M) {
                            hn5Var.K(in5Var.l0);
                        }
                        in5Var.T = true;
                        in5Var.B();
                        break;
                }
            }
        };
        this.I = wkc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static zq3 n(int i, int i2) {
        ood.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new zq3();
    }

    public static ur4 v(ur4 ur4Var, ur4 ur4Var2, boolean z) {
        String b;
        if (ur4Var == null) {
            return ur4Var2;
        }
        String str = ur4Var.l;
        String str2 = ur4Var2.t;
        int h = gm7.h(str2);
        if (wkc.v(h, str) == 1) {
            b = wkc.w(h, str);
            str2 = gm7.d(b);
        } else {
            b = gm7.b(str, str2);
        }
        ur4Var2.o = ur4Var.o;
        ur4Var2.p = ur4Var.p;
        ur4Var2.q = ur4Var.q;
        ur4Var2.r = ur4Var.r;
        tr4 a = ur4Var2.a();
        a.a = ur4Var.a;
        a.b = ur4Var.b;
        a.c = cu5.q(ur4Var.c);
        a.d = ur4Var.d;
        a.e = ur4Var.e;
        a.f = ur4Var.f;
        a.i = z ? ur4Var.i : -1;
        a.j = z ? ur4Var.j : -1;
        a.k = b;
        a.q = ur4Var.q;
        a.o = ur4Var.p;
        a.n = ur4Var.o;
        a.p = ur4Var.r;
        if (h == 2) {
            a.z = ur4Var.A;
            a.A = ur4Var.B;
            a.a(ur4Var.F);
        }
        if (str2 != null) {
            a.s = gm7.n(str2);
        }
        int i = ur4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        xl7 xl7Var = ur4Var.m;
        if (xl7Var != null) {
            xl7 xl7Var2 = ur4Var2.m;
            if (xl7Var2 != null) {
                xl7Var = xl7Var2.b(xl7Var);
            }
            a.l = xl7Var;
        }
        return new ur4(a);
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

    @Override // oa4
    public final void A() {
        this.m0 = true;
        this.I.post(this.H);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B() {
        int i;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (hn5 hn5Var : this.M) {
                if (hn5Var.y() == null) {
                    return;
                }
            }
            gac gacVar = this.Z;
            if (gacVar != null) {
                int i3 = gacVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        hn5[] hn5VarArr = this.M;
                        if (i5 < hn5VarArr.length) {
                            ur4 y = hn5VarArr[i5].y();
                            y.getClass();
                            ur4 ur4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = ur4Var.t;
                            int h = gm7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == ur4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == gm7.h(str2)) {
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
                    ((en5) obj).b();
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
                ur4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (gm7.m(str3)) {
                    i9 = 2;
                } else if (!gm7.i(str3)) {
                    i9 = gm7.l(str3) ? 3 : -2;
                }
                if (y(i9) > y(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            fac facVar = this.d.i;
            int i10 = facVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            fac[] facVarArr = new fac[length];
            int i12 = 0;
            while (i12 < length) {
                ur4 y3 = this.M[i12].y();
                y3.getClass();
                ur4 ur4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    ur4[] ur4VarArr = new ur4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        ur4 ur4Var3 = facVar.d[i13];
                        if (i8 == 1 && ur4Var2 != null) {
                            ur4Var3 = ur4Var3.d(ur4Var2);
                        }
                        ur4VarArr[i13] = i10 == 1 ? y3.d(ur4Var3) : v(ur4Var3, y3, true);
                    }
                    facVarArr[i12] = new fac(str4, ur4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !gm7.i(y3.t)) {
                        ur4Var2 = null;
                    }
                    StringBuilder l = k10.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    tr4 a = v(ur4Var2, y3, false).a();
                    a.m = str4;
                    facVarArr[i12] = new fac(sb, new ur4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = o(facVarArr);
            p5f.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.A();
        }
    }

    public final void C() {
        this.s.f();
        gm5 gm5Var = this.d;
        si0 si0Var = gm5Var.o;
        if (si0Var != null) {
            throw si0Var;
        }
        Uri uri = gm5Var.p;
        if (uri == null || !uri.equals(gm5Var.q)) {
            return;
        }
        gm5Var.g.j(gm5Var.p);
    }

    public final void D(fac[] facVarArr, int... iArr) {
        this.Z = o(facVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new k75(this.c, (byte) 17));
        this.U = true;
    }

    public final void E() {
        for (hn5 hn5Var : this.M) {
            hn5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        im5 im5Var;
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
                im5Var = (im5) arrayList.get(i2);
                if (im5Var.h == j) {
                    break;
                }
            }
        }
        im5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                hn5 hn5Var = this.M[i];
                if (im5Var != null) {
                    J = hn5Var.I(im5Var.g(i));
                } else {
                    long g = g();
                    J = hn5Var.J(j, g == Long.MIN_VALUE || j < g);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        j37 j37Var = this.s;
        if (!j37Var.c0()) {
            j37Var.d = null;
            E();
            return true;
        }
        if (this.T) {
            for (hn5 hn5Var2 : this.M) {
                hn5Var2.l();
            }
        }
        j37Var.u();
        return true;
    }

    @Override // gg6
    public final void Q0(jg6 jg6Var, long j, long j2, int i) {
        pj2 pj2Var = (pj2) jg6Var;
        dg6 dg6Var = new dg6(pj2Var.a, pj2Var.b, j);
        if (i != 0) {
            mab mabVar = pj2Var.r;
            dg6Var.d = mabVar.c;
            dg6Var.e = mabVar.d;
            dg6Var.f = j2;
            dg6Var.g = mabVar.b;
        }
        this.w.v(new eg6(dg6Var), pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, i);
    }

    @Override // u0a
    public final void a() {
        this.I.post(this.G);
    }

    @Override // kg6
    public final void b() {
        for (hn5 hn5Var : this.M) {
            hn5Var.G(true);
            ut3 ut3Var = hn5Var.h;
            if (ut3Var != null) {
                ut3Var.c(hn5Var.e);
                hn5Var.h = null;
                hn5Var.g = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // gg6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hg6 d2(jg6 jg6Var, long j, long j2, IOException iOException, int i) {
        bg6 bg6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        hg6 hg6Var;
        boolean a2;
        int i2;
        pj2 pj2Var = (pj2) jg6Var;
        gm5 gm5Var = this.d;
        hm5 hm5Var = gm5Var.h;
        boolean z3 = pj2Var instanceof im5;
        if (z3 && !((im5) pj2Var).h() && (iOException instanceof ao5) && ((i2 = ((ao5) iOException).c) == 410 || i2 == 404)) {
            return j37.x;
        }
        long j4 = pj2Var.r.b;
        dg6 dg6Var = new dg6(pj2Var.a, pj2Var.b, j);
        mab mabVar = pj2Var.r;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = j4;
        eg6 eg6Var = new eg6(dg6Var);
        wkc.i0(pj2Var.h);
        wkc.i0(pj2Var.n);
        qd qdVar = new qd((Object) iOException, i, (byte) 8);
        boolean z4 = pj2Var instanceof im5;
        if (z4) {
            bg6Var = gm5Var.a(((im5) pj2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = gm5Var.s.length();
            boolean z5 = hm5Var != null && hm5Var.k;
            bg6Var = new bg6(z5, 1, 0, length, gm5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        cg6 t3 = egf.t3(bg6Var, qdVar);
        if (t3 != null) {
            byte b = t3.a;
            if (hm5Var == null || !hm5Var.k) {
                hm5Var = null;
            }
            int i3 = t3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (hm5Var != null) {
                    gm5Var.s.f();
                    a = hm5Var.a(j5);
                } else if (z4) {
                    wd3 wd3Var = gm5Var.g;
                    Uri uri = ((im5) pj2Var).y;
                    vd3 vd3Var = (vd3) wd3Var.d.get(uri);
                    a = vd3Var != null ? vd3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    bqb.d(op9.k(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = gm5Var.i.a(pj2Var.d);
                if (a3 != -1 && (u = gm5Var.s.u(a3)) != -1) {
                    a = gm5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long v3 = egf.v3(qdVar);
                hg6Var = v3 != -9223372036854775807L ? new hg6(0, v3) : j37.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    p5f.p(((im5) bh4.l(1, arrayList)) == pj2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((im5) nze.b(arrayList)).a0 = true;
                    }
                }
                hg6Var = j37.y;
            }
            hg6 hg6Var2 = hg6Var;
            a2 = hg6Var2.a();
            this.w.r(eg6Var, pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    rg6 rg6Var = new rg6();
                    rg6Var.a = this.g0;
                    s(new sg6(rg6Var));
                    return hg6Var2;
                }
                this.c.o(this);
            }
            return hg6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        hg6 hg6Var22 = hg6Var;
        a2 = hg6Var22.a();
        this.w.r(eg6Var, pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return hg6Var22;
    }

    @Override // iga
    public final boolean e() {
        return this.s.c0();
    }

    public final void f() {
        p5f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gg6
    public final void f0(jg6 jg6Var, long j, long j2) {
        pj2 pj2Var = (pj2) jg6Var;
        this.L = null;
        if (pj2Var instanceof cm5) {
            cm5 cm5Var = (cm5) pj2Var;
            byte[] bArr = cm5Var.s;
            gm5 gm5Var = this.d;
            gm5Var.n = bArr;
            cv4 cv4Var = gm5Var.k;
            Uri uri = cm5Var.b.a;
            byte[] bArr2 = cm5Var.x;
            bArr2.getClass();
            bv4 bv4Var = (bv4) cv4Var.a;
            uri.getClass();
        }
        dg6 dg6Var = new dg6(pj2Var.a, pj2Var.b, j);
        mab mabVar = pj2Var.r;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        this.r.getClass();
        this.w.q(eg6Var, pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        if (this.U) {
            this.c.o(this);
            return;
        }
        rg6 rg6Var = new rg6();
        rg6Var.a = this.g0;
        s(new sg6(rg6Var));
    }

    @Override // iga
    public final long g() {
        if (z()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    @Override // gg6
    public final void h(jg6 jg6Var, long j, long j2, boolean z) {
        pj2 pj2Var = (pj2) jg6Var;
        this.L = null;
        dg6 dg6Var = new dg6(pj2Var.a, pj2Var.b, j);
        mab mabVar = pj2Var.r;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        this.r.getClass();
        this.w.o(eg6Var, pj2Var.c, this.b, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        if (z) {
            return;
        }
        if (z() || this.V == 0) {
            E();
        }
        if (this.V > 0) {
            this.c.o(this);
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
                im5 im5Var = (im5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= im5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((im5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [hn5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [hn5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [jac] */
    /* JADX WARN: Type inference failed for: r5v4, types: [hn5, v0a] */
    /* JADX WARN: Type inference failed for: r5v6, types: [zq3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // oa4
    public final jac m0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            p5f.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new hn5(this.e, this.h, this.n, this.K);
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
            hn5[] hn5VarArr = this.M;
            String str = wkc.a;
            ?? copyOf2 = Arrays.copyOf(hn5VarArr, hn5VarArr.length + 1);
            copyOf2[hn5VarArr.length] = r5;
            this.M = (hn5[]) copyOf2;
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
        gn5 gn5Var = this.Q;
        if (gn5Var != null) {
            return gn5Var;
        }
        gn5 gn5Var2 = new gn5(r5, this.x ? 1 : 0);
        this.Q = gn5Var2;
        return gn5Var2;
    }

    public final gac o(fac[] facVarArr) {
        for (int i = 0; i < facVarArr.length; i++) {
            fac facVar = facVarArr[i];
            ur4[] ur4VarArr = new ur4[facVar.a];
            for (int i2 = 0; i2 < facVar.a; i2++) {
                ur4 ur4Var = facVar.d[i2];
                int x = this.h.x(ur4Var);
                tr4 a = ur4Var.a();
                a.W = x;
                ur4VarArr[i2] = new ur4(a);
            }
            facVarArr[i] = new fac(facVar.b, ur4VarArr);
        }
        return new gac(facVarArr);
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
    @Override // iga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(sg6 sg6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        sg6 sg6Var2;
        bv4 bv4Var;
        long j3;
        gm5 gm5Var;
        boolean z;
        Uri b;
        long j4;
        gm5 gm5Var2;
        im5 im5Var;
        long j5;
        oy oyVar;
        boolean z2;
        byte[] bArr;
        j37 j37Var;
        boolean z3;
        byte[] bArr2;
        q93 q93Var;
        pm5 pm5Var;
        jo8 jo8Var;
        w93 w93Var;
        q93 q93Var2;
        boolean z4;
        jr5 jr5Var;
        z58 z58Var;
        z41 z41Var;
        i1c i1cVar;
        byte[] bArr3;
        q93 q93Var3;
        String str;
        vd3 vd3Var;
        fm5 f;
        boolean z5;
        pj2 pj2Var;
        boolean z6;
        long j6;
        vd3 vd3Var2;
        if (!this.k0) {
            j37 j37Var2 = this.s;
            if (!j37Var2.c0() && !j37Var2.X()) {
                if (z()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (hn5 hn5Var : this.M) {
                        hn5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    im5 x = x();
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
                        for (hn5 hn5Var2 : this.M) {
                            j9 = Math.max(j9, hn5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                oy oyVar2 = this.y;
                oyVar2.c = null;
                oyVar2.b = false;
                oyVar2.d = null;
                boolean z9 = this.U || !list.isEmpty();
                gm5 gm5Var3 = this.d;
                bv4 bv4Var2 = (bv4) gm5Var3.k.a;
                dn5[] dn5VarArr = gm5Var3.e;
                wd3 wd3Var = gm5Var3.g;
                im5 im5Var2 = list.isEmpty() ? null : (im5) nze.b(list);
                if (im5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    bv4Var = bv4Var2;
                    sg6Var2 = sg6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = gm5Var3.i.a(im5Var2.d);
                    sg6Var2 = sg6Var;
                    bv4Var = bv4Var2;
                }
                long j10 = sg6Var2.a;
                long j11 = max - j10;
                long j12 = gm5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (im5Var2 == null || gm5Var3.r) {
                    j3 = j13;
                    gm5Var = gm5Var3;
                } else {
                    gm5Var = gm5Var3;
                    j3 = j13;
                    long j14 = im5Var2.n - im5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                cs6[] b2 = gm5Var.b(im5Var2, max);
                if (a != -1) {
                    n94 n94Var = gm5Var.s;
                    if (n94Var.a(n94Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        im5 im5Var3 = im5Var2;
                        gm5Var.s.b(j10, j11, j3, list, b2);
                        int m = gm5Var.s.m();
                        boolean z10 = a == m;
                        b = dn5VarArr[m].b();
                        hm5 hm5Var = gm5Var.h;
                        String str2 = (hm5Var == null && hm5Var.k) ? dn5VarArr[m].d : null;
                        if (wd3Var.g(b)) {
                            oyVar2.d = b;
                            gm5Var.q = b;
                            j37Var = j37Var2;
                            oyVar = oyVar2;
                        } else {
                            sm5 b3 = wd3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            gm5Var.r = b3.c;
                            gm5Var.t = b3.o ? j2 : (j16 + b3.u) - wd3Var.M;
                            long j17 = j16 - wd3Var.M;
                            bv4 bv4Var3 = bv4Var;
                            gm5 gm5Var4 = gm5Var;
                            Pair e = gm5Var4.e(im5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || im5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = gm5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = dn5VarArr[a].b();
                                    b3 = wd3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - wd3Var.M;
                                    Pair e2 = gm5Var4.e(im5Var3, false, b3, j18, j15);
                                    im5Var = im5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    gm5Var2 = gm5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    cu5 cu5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = dn5VarArr[a].b();
                                        vd3Var = (vd3) wd3Var.d.get(b4);
                                        if (vd3Var != null) {
                                            HashMap hashMap = vd3Var.b;
                                            p5f.p(hashMap.containsKey(b4));
                                            ud3 ud3Var = (ud3) hashMap.get(b4);
                                            ud3Var.getClass();
                                            ud3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        gm5Var2.o = new si0();
                                        j37Var = j37Var2;
                                        oyVar = oyVar2;
                                    } else {
                                        fm5 f2 = gm5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            oyVar = oyVar2;
                                            if (!b3.o) {
                                                oyVar.d = b;
                                                gm5Var2.q = b;
                                            } else if (z9 || cu5Var.isEmpty()) {
                                                oyVar.b = true;
                                            } else {
                                                f2 = new fm5((qm5) nze.b(cu5Var), (j5 + cu5Var.size()) - 1, -1);
                                            }
                                            j37Var = j37Var2;
                                        } else {
                                            oyVar = oyVar2;
                                        }
                                        boolean z13 = f2.d;
                                        qm5 qm5Var = f2.a;
                                        gm5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        pm5 pm5Var2 = qm5Var.b;
                                        long j19 = qm5Var.e;
                                        Uri d = (pm5Var2 == null || (str = pm5Var2.h) == null) ? null : tbf.d(str3, str);
                                        cm5 g = gm5Var2.g(d, m, true);
                                        oyVar.c = g;
                                        if (g == null) {
                                            String str4 = qm5Var.h;
                                            Uri d2 = str4 == null ? null : tbf.d(str3, str4);
                                            cm5 g2 = gm5Var2.g(d2, m, false);
                                            oyVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = qm5Var instanceof nm5 ? ((nm5) qm5Var).x || (f2.c == 0 && z12) : z12;
                                                if (im5Var == null) {
                                                    AtomicInteger atomicInteger = im5.d0;
                                                } else if (!b.equals(im5Var.y) || !im5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            sd3 sd3Var = gm5Var2.a;
                                                            q93 q93Var4 = gm5Var2.b;
                                                            ur4 ur4Var = gm5Var2.f[m];
                                                            List list4 = gm5Var2.j;
                                                            int o = gm5Var2.s.o();
                                                            Object r = gm5Var2.s.r();
                                                            boolean z15 = gm5Var2.m;
                                                            dk9 dk9Var = gm5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) bv4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) bv4Var3.get(d);
                                                            jo8 jo8Var2 = gm5Var2.l;
                                                            AtomicInteger atomicInteger2 = im5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = tbf.d(str3, qm5Var.a);
                                                            j37Var = j37Var2;
                                                            long j21 = qm5Var.r;
                                                            long j22 = qm5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            p5f.l(d3, "The uri must be set.");
                                                            w93 w93Var2 = new w93(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = qm5Var.n;
                                                                str5.getClass();
                                                                bArr2 = im5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                q93Var = new qb(q93Var4, bArr, bArr2);
                                                            } else {
                                                                q93Var = q93Var4;
                                                            }
                                                            pm5Var = qm5Var.b;
                                                            if (pm5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = pm5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = im5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = tbf.d(str3, pm5Var.a);
                                                                jo8Var = jo8Var2;
                                                                long j23 = pm5Var.r;
                                                                long j24 = pm5Var.s;
                                                                p5f.l(d4, "The uri must be set.");
                                                                w93 w93Var3 = new w93(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    q93Var3 = new qb(q93Var4, bArr4, bArr3);
                                                                } else {
                                                                    q93Var3 = q93Var4;
                                                                }
                                                                q93Var2 = q93Var3;
                                                                z4 = z17;
                                                                w93Var = w93Var3;
                                                            } else {
                                                                jo8Var = jo8Var2;
                                                                w93Var = null;
                                                                q93Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + qm5Var.c;
                                                            int i2 = b3.j + qm5Var.d;
                                                            if (im5Var == null) {
                                                                w93 w93Var4 = im5Var.H;
                                                                boolean z18 = w93Var == w93Var4 || (w93Var != null && w93Var4 != null && w93Var.a.equals(w93Var4.a) && w93Var.e == w93Var4.e);
                                                                boolean z19 = b.equals(im5Var.y) && im5Var.Y;
                                                                jr5Var = im5Var.P;
                                                                z58Var = im5Var.Q;
                                                                z41Var = (z18 && z19 && !im5Var.a0 && im5Var.x == i2) ? im5Var.T : null;
                                                            } else {
                                                                jr5Var = new jr5(null);
                                                                z58Var = new z58(10);
                                                                z41Var = null;
                                                            }
                                                            jr5 jr5Var2 = jr5Var;
                                                            z58 z58Var2 = z58Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = qm5Var.w;
                                                            SparseArray sparseArray = (SparseArray) dk9Var.b;
                                                            i1cVar = (i1c) sparseArray.get(i2);
                                                            if (i1cVar == null) {
                                                                i1cVar = new i1c(9223372036854775806L);
                                                                sparseArray.put(i2, i1cVar);
                                                            }
                                                            oyVar.c = new im5(sd3Var, q93Var, w93Var2, ur4Var, z3, q93Var2, w93Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, i1cVar, qm5Var.f, z41Var, jr5Var2, z58Var2, z2, z14, jo8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                sd3 sd3Var2 = gm5Var2.a;
                                                q93 q93Var42 = gm5Var2.b;
                                                ur4 ur4Var2 = gm5Var2.f[m];
                                                List list42 = gm5Var2.j;
                                                int o2 = gm5Var2.s.o();
                                                Object r2 = gm5Var2.s.r();
                                                boolean z152 = gm5Var2.m;
                                                dk9 dk9Var2 = gm5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                jo8 jo8Var22 = gm5Var2.l;
                                                AtomicInteger atomicInteger22 = im5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = tbf.d(str3, qm5Var.a);
                                                j37Var = j37Var2;
                                                long j212 = qm5Var.r;
                                                long j222 = qm5Var.s;
                                                if (!z13) {
                                                }
                                                p5f.l(d32, "The uri must be set.");
                                                w93 w93Var22 = new w93(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                pm5Var = qm5Var.b;
                                                if (pm5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + qm5Var.c;
                                                int i22 = b3.j + qm5Var.d;
                                                if (im5Var == null) {
                                                }
                                                jr5 jr5Var22 = jr5Var;
                                                z58 z58Var22 = z58Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = qm5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) dk9Var2.b;
                                                i1cVar = (i1c) sparseArray2.get(i22);
                                                if (i1cVar == null) {
                                                }
                                                oyVar.c = new im5(sd3Var2, q93Var, w93Var22, ur4Var2, z3, q93Var2, w93Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, i1cVar, qm5Var.f, z41Var, jr5Var22, z58Var22, z2, z14, jo8Var, str2);
                                            }
                                        }
                                        j37Var = j37Var2;
                                    }
                                }
                            }
                            im5Var = im5Var3;
                            gm5Var2 = gm5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            cu5 cu5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = dn5VarArr[a].b();
                                vd3Var = (vd3) wd3Var.d.get(b42);
                                if (vd3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = oyVar.b;
                        pj2Var = (pj2) oyVar.c;
                        Uri uri = (Uri) oyVar.d;
                        if (pj2Var != null) {
                            long j28 = this.l0;
                            if (j28 != Long.MIN_VALUE && pj2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (pj2Var == null) {
                                            if (uri == null || (vd3Var2 = (vd3) ((jm5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            vd3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (pj2Var instanceof im5) {
                                            im5 im5Var4 = (im5) pj2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!x().h()) {
                                                    w(arrayList.size() - 1);
                                                }
                                                if (im5Var4.E && im5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((im5) arrayList.get(size)).h;
                                                        long j30 = im5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && j(size)) {
                                                            w(size);
                                                            im5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = im5Var4;
                                            this.W = im5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(im5Var4);
                                            zt5 p = cu5.p();
                                            for (hn5 hn5Var3 : this.M) {
                                                p.c(Integer.valueOf(hn5Var3.z()));
                                            }
                                            mh9 f3 = p.f();
                                            im5Var4.U = this;
                                            im5Var4.Z = f3;
                                            for (hn5 hn5Var4 : this.M) {
                                                hn5Var4.getClass();
                                                hn5Var4.F = im5Var4.w;
                                                if (im5Var4.c0) {
                                                    hn5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = pj2Var;
                                        j37Var.y0(pj2Var, this, this.r.u3(pj2Var.c));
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
                im5 im5Var32 = im5Var2;
                gm5Var.s.b(j10, j11, j3, list, b2);
                int m2 = gm5Var.s.m();
                if (a == m2) {
                }
                b = dn5VarArr[m2].b();
                hm5 hm5Var2 = gm5Var.h;
                if (hm5Var2 == null) {
                }
                if (wd3Var.g(b)) {
                }
                z5 = oyVar.b;
                pj2Var = (pj2) oyVar.c;
                Uri uri2 = (Uri) oyVar.d;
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

    @Override // iga
    public final long t() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.h0;
        }
        long j = this.g0;
        im5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            x = arrayList.size() > 1 ? (im5) k10.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (hn5 hn5Var : this.M) {
                j = Math.max(j, hn5Var.s());
            }
        }
        return j;
    }

    @Override // iga
    public final void u(long j) {
        j37 j37Var = this.s;
        if (j37Var.X() || z()) {
            return;
        }
        boolean c0 = j37Var.c0();
        gm5 gm5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (c0) {
            pj2 pj2Var = this.L;
            pj2Var.getClass();
            if (!(pj2Var instanceof im5) || j(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || pj2Var.h < j2) {
                    if (!(gm5Var.o == null ? gm5Var.s.g(j, pj2Var, list) : false)) {
                        return;
                    }
                }
                j37Var.u();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && gm5Var.c((im5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            w(size);
        }
        int min = Math.min(arrayList.size(), (gm5Var.o != null || gm5Var.s.length() < 2) ? list.size() : gm5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((im5) arrayList.get(min - 1)).h >= this.l0) {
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
        p5f.p(!this.s.c0());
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
        im5 im5Var = (im5) arrayList.get(i);
        wkc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(im5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, im5Var.h);
        } else {
            ((im5) nze.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(im5Var.h, this.R, j);
    }

    public final im5 x() {
        return (im5) k10.g(1, this.E);
    }

    public final boolean z() {
        return this.h0 != -9223372036854775807L;
    }

    @Override // oa4
    public final void x0(w6a w6aVar) {
    }
}
