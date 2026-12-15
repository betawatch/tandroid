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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class eo5 implements dh6, hh6, iha, db4, u1a {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final bo5 G;
    public final bo5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public bk2 L;
    public do5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public co5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public hs4 W;
    public hs4 X;
    public boolean Y;
    public acc Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final wl4 c;
    public int c0;
    public final cn5 d;
    public boolean d0;
    public final v37 e;
    public boolean[] e0;
    public final hs4 f;
    public boolean[] f0;
    public long g0;
    public final ou3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final lu3 n;
    public long n0;
    public gu3 o0;
    public en5 p0;
    public final yhf r;
    public final v37 s;
    public final kq w;
    public final boolean x;
    public final oy y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [bo5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [bo5] */
    public eo5(String str, int i, wl4 wl4Var, cn5 cn5Var, Map map, v37 v37Var, long j, hs4 hs4Var, ou3 ou3Var, lu3 lu3Var, yhf yhfVar, kq kqVar, int i2, qi9 qi9Var) {
        this.a = str;
        this.b = i;
        this.c = wl4Var;
        this.d = cn5Var;
        this.K = map;
        this.e = v37Var;
        this.f = hs4Var;
        this.h = ou3Var;
        this.n = lu3Var;
        this.r = yhfVar;
        this.w = kqVar;
        this.x = i2;
        this.s = qi9Var != null ? new v37((Object) qi9Var, (byte) 5) : new v37("Loader:HlsSampleStreamWrapper");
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
        this.M = new do5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: bo5
            public final /* synthetic */ eo5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                eo5 eo5Var = this.b;
                switch (b2) {
                    case 0:
                        eo5Var.E();
                        break;
                    default:
                        for (do5 do5Var : eo5Var.M) {
                            do5Var.K(eo5Var.l0);
                        }
                        eo5Var.T = true;
                        eo5Var.E();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: bo5
            public final /* synthetic */ eo5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                eo5 eo5Var = this.b;
                switch (b22) {
                    case 0:
                        eo5Var.E();
                        break;
                    default:
                        for (do5 do5Var : eo5Var.M) {
                            do5Var.K(eo5Var.l0);
                        }
                        eo5Var.T = true;
                        eo5Var.E();
                        break;
                }
            }
        };
        this.I = nmc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static int B(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public static or3 o(int i, int i2) {
        jqd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new or3();
    }

    public static hs4 x(hs4 hs4Var, hs4 hs4Var2, boolean z) {
        String b;
        if (hs4Var == null) {
            return hs4Var2;
        }
        String str = hs4Var.l;
        String str2 = hs4Var2.t;
        int h = tm7.h(str2);
        if (nmc.v(h, str) == 1) {
            b = nmc.w(h, str);
            str2 = tm7.d(b);
        } else {
            b = tm7.b(str, str2);
        }
        hs4Var2.o = hs4Var.o;
        hs4Var2.p = hs4Var.p;
        hs4Var2.q = hs4Var.q;
        hs4Var2.r = hs4Var.r;
        gs4 a = hs4Var2.a();
        a.a = hs4Var.a;
        a.b = hs4Var.b;
        a.c = yu5.q(hs4Var.c);
        a.d = hs4Var.d;
        a.e = hs4Var.e;
        a.f = hs4Var.f;
        a.i = z ? hs4Var.i : -1;
        a.j = z ? hs4Var.j : -1;
        a.k = b;
        a.q = hs4Var.q;
        a.o = hs4Var.p;
        a.n = hs4Var.o;
        a.p = hs4Var.r;
        if (h == 2) {
            a.z = hs4Var.A;
            a.A = hs4Var.B;
            a.a(hs4Var.F);
        }
        if (str2 != null) {
            a.s = tm7.n(str2);
        }
        int i = hs4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        km7 km7Var = hs4Var.m;
        if (km7Var != null) {
            km7 km7Var2 = hs4Var2.m;
            if (km7Var2 != null) {
                km7Var = km7Var2.b(km7Var);
            }
            a.l = km7Var;
        }
        return new hs4(a);
    }

    public final en5 A() {
        return (en5) o40.h(1, this.E);
    }

    @Override // db4
    public final void C() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final boolean D() {
        return this.h0 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E() {
        int i;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (do5 do5Var : this.M) {
                if (do5Var.y() == null) {
                    return;
                }
            }
            acc accVar = this.Z;
            if (accVar != null) {
                int i3 = accVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        do5[] do5VarArr = this.M;
                        if (i5 < do5VarArr.length) {
                            hs4 y = do5VarArr[i5].y();
                            y.getClass();
                            hs4 hs4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = hs4Var.t;
                            int h = tm7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == hs4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == tm7.h(str2)) {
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
                    ((ao5) obj).c();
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
                hs4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (tm7.m(str3)) {
                    i9 = 2;
                } else if (!tm7.i(str3)) {
                    i9 = tm7.l(str3) ? 3 : -2;
                }
                if (B(i9) > B(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            zbc zbcVar = this.d.i;
            int i10 = zbcVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            zbc[] zbcVarArr = new zbc[length];
            int i12 = 0;
            while (i12 < length) {
                hs4 y3 = this.M[i12].y();
                y3.getClass();
                hs4 hs4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    hs4[] hs4VarArr = new hs4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        hs4 hs4Var3 = zbcVar.d[i13];
                        if (i8 == 1 && hs4Var2 != null) {
                            hs4Var3 = hs4Var3.d(hs4Var2);
                        }
                        hs4VarArr[i13] = i10 == 1 ? y3.d(hs4Var3) : x(hs4Var3, y3, true);
                    }
                    zbcVarArr[i12] = new zbc(str4, hs4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !tm7.i(y3.t)) {
                        hs4Var2 = null;
                    }
                    StringBuilder m = o40.m(str4, ":muxed:");
                    m.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = m.toString();
                    i = 0;
                    gs4 a = x(hs4Var2, y3, false).a();
                    a.m = str4;
                    zbcVarArr[i12] = new zbc(sb, new hs4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = t(zbcVarArr);
            k7f.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.w();
        }
    }

    public final void F() {
        this.s.b();
        cn5 cn5Var = this.d;
        ti0 ti0Var = cn5Var.o;
        if (ti0Var != null) {
            throw ti0Var;
        }
        Uri uri = cn5Var.p;
        if (uri == null || !uri.equals(cn5Var.q)) {
            return;
        }
        cn5Var.g.j(cn5Var.p);
    }

    public final void G(zbc[] zbcVarArr, int... iArr) {
        this.Z = t(zbcVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new wb5(this.c, (byte) 15));
        this.U = true;
    }

    public final void H() {
        for (do5 do5Var : this.M) {
            do5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean I(long j, boolean z) {
        en5 en5Var;
        int i;
        boolean J;
        this.g0 = j;
        if (D()) {
            this.h0 = j;
            return true;
        }
        boolean z2 = this.d.r;
        ArrayList arrayList = this.E;
        if (z2) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                en5Var = (en5) arrayList.get(i2);
                if (en5Var.h == j) {
                    break;
                }
            }
        }
        en5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                do5 do5Var = this.M[i];
                if (en5Var != null) {
                    J = do5Var.I(en5Var.g(i));
                } else {
                    long g = g();
                    J = do5Var.J(j, g == Long.MIN_VALUE || j < g);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        v37 v37Var = this.s;
        if (!v37Var.Y()) {
            v37Var.d = null;
            H();
            return true;
        }
        if (this.T) {
            for (do5 do5Var2 : this.M) {
                do5Var2.l();
            }
        }
        v37Var.s();
        return true;
    }

    @Override // u1a
    public final void a() {
        this.I.post(this.G);
    }

    public final void b() {
        k7f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override // hh6
    public final void c() {
        for (do5 do5Var : this.M) {
            do5Var.G(true);
            iu3 iu3Var = do5Var.h;
            if (iu3Var != null) {
                iu3Var.c(do5Var.e);
                do5Var.h = null;
                do5Var.g = null;
            }
        }
    }

    @Override // iha
    public final boolean d() {
        return this.s.Y();
    }

    @Override // iha
    public final long g() {
        if (D()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return A().n;
    }

    @Override // dh6
    public final void i(gh6 gh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) gh6Var;
        this.L = null;
        ah6 ah6Var = new ah6(bk2Var.a, bk2Var.b, j);
        xbb xbbVar = bk2Var.r;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        this.r.getClass();
        this.w.o(bh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (z) {
            return;
        }
        if (D() || this.V == 0) {
            H();
        }
        if (this.V > 0) {
            this.c.c(this);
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
                en5 en5Var = (en5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= en5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((en5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dh6
    public final void l(gh6 gh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) gh6Var;
        this.L = null;
        if (bk2Var instanceof ym5) {
            ym5 ym5Var = (ym5) bk2Var;
            byte[] bArr = ym5Var.s;
            cn5 cn5Var = this.d;
            cn5Var.n = bArr;
            v64 v64Var = cn5Var.k;
            Uri uri = ym5Var.b.a;
            byte[] bArr2 = ym5Var.x;
            bArr2.getClass();
            pv4 pv4Var = (pv4) v64Var.a;
            uri.getClass();
        }
        ah6 ah6Var = new ah6(bk2Var.a, bk2Var.b, j);
        xbb xbbVar = bk2Var.r;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        this.r.getClass();
        this.w.q(bh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (this.U) {
            this.c.c(this);
            return;
        }
        oh6 oh6Var = new oh6();
        oh6Var.a = this.g0;
        u(new ph6(oh6Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [do5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [do5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [dcc] */
    /* JADX WARN: Type inference failed for: r5v4, types: [do5, v1a] */
    /* JADX WARN: Type inference failed for: r5v6, types: [or3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // db4
    public final dcc m0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            k7f.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.N[i3] = i;
                }
                r5 = this.N[i3] == i ? this.M[i3] : o(i, i2);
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
                return o(i, i2);
            }
            int length = this.M.length;
            boolean z = i2 == 1 || i2 == 2;
            r5 = new do5(this.e, this.h, this.n, this.K);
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
            do5[] do5VarArr = this.M;
            String str = nmc.a;
            ?? copyOf2 = Arrays.copyOf(do5VarArr, do5VarArr.length + 1);
            copyOf2[do5VarArr.length] = r5;
            this.M = (do5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.f0, i5);
            this.f0 = copyOf3;
            copyOf3[length] = z;
            this.d0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (B(i2) > B(this.R)) {
                this.S = length;
                this.R = i2;
            }
            this.e0 = Arrays.copyOf(this.e0, i5);
        }
        if (i2 != 5) {
            return r5;
        }
        co5 co5Var = this.Q;
        if (co5Var != null) {
            return co5Var;
        }
        co5 co5Var2 = new co5(r5, this.x ? 1 : 0);
        this.Q = co5Var2;
        return co5Var2;
    }

    @Override // dh6
    public final void r(gh6 gh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) gh6Var;
        ah6 ah6Var = new ah6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            xbb xbbVar = bk2Var.r;
            ah6Var.d = xbbVar.c;
            ah6Var.e = xbbVar.d;
            ah6Var.f = j2;
            ah6Var.g = xbbVar.b;
        }
        this.w.u(new bh6(ah6Var), bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
    }

    public final acc t(zbc[] zbcVarArr) {
        for (int i = 0; i < zbcVarArr.length; i++) {
            zbc zbcVar = zbcVarArr[i];
            hs4[] hs4VarArr = new hs4[zbcVar.a];
            for (int i2 = 0; i2 < zbcVar.a; i2++) {
                hs4 hs4Var = zbcVar.d[i2];
                int o = this.h.o(hs4Var);
                gs4 a = hs4Var.a();
                a.W = o;
                hs4VarArr[i2] = new hs4(a);
            }
            zbcVarArr[i] = new zbc(zbcVar.b, hs4VarArr);
        }
        return new acc(zbcVarArr);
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
    @Override // iha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(ph6 ph6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        ph6 ph6Var2;
        pv4 pv4Var;
        long j3;
        cn5 cn5Var;
        boolean z;
        Uri b;
        long j4;
        cn5 cn5Var2;
        en5 en5Var;
        long j5;
        oy oyVar;
        boolean z2;
        byte[] bArr;
        v37 v37Var;
        boolean z3;
        byte[] bArr2;
        ca3 ca3Var;
        ln5 ln5Var;
        cp8 cp8Var;
        ia3 ia3Var;
        ca3 ca3Var2;
        boolean z4;
        fs5 fs5Var;
        s68 s68Var;
        z41 z41Var;
        c3c c3cVar;
        byte[] bArr3;
        ca3 ca3Var3;
        String str;
        he3 he3Var;
        bn5 f;
        boolean z5;
        bk2 bk2Var;
        boolean z6;
        long j6;
        he3 he3Var2;
        if (!this.k0) {
            v37 v37Var2 = this.s;
            if (!v37Var2.Y() && !v37Var2.T()) {
                if (D()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (do5 do5Var : this.M) {
                        do5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    en5 A = A();
                    boolean z7 = A.Y;
                    long j7 = A.h;
                    if (z7 && A.h()) {
                        long j8 = A.b0;
                        max = j8 != -9223372036854775807L ? j7 + j8 : -9223372036854775807L;
                    } else {
                        max = Math.max(this.g0, j7);
                    }
                    long j9 = this.g0;
                    boolean z8 = this.T;
                    List list3 = this.F;
                    if (z8) {
                        for (do5 do5Var2 : this.M) {
                            j9 = Math.max(j9, do5Var2.t());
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
                cn5 cn5Var3 = this.d;
                pv4 pv4Var2 = (pv4) cn5Var3.k.a;
                zn5[] zn5VarArr = cn5Var3.e;
                ie3 ie3Var = cn5Var3.g;
                en5 en5Var2 = list.isEmpty() ? null : (en5) l1f.b(list);
                if (en5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    pv4Var = pv4Var2;
                    ph6Var2 = ph6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = cn5Var3.i.a(en5Var2.d);
                    ph6Var2 = ph6Var;
                    pv4Var = pv4Var2;
                }
                long j10 = ph6Var2.a;
                long j11 = max - j10;
                long j12 = cn5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (en5Var2 == null || cn5Var3.r) {
                    j3 = j13;
                    cn5Var = cn5Var3;
                } else {
                    cn5Var = cn5Var3;
                    j3 = j13;
                    long j14 = en5Var2.n - en5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                ys6[] b2 = cn5Var.b(en5Var2, max);
                if (a != -1) {
                    ca4 ca4Var = cn5Var.s;
                    if (ca4Var.a(ca4Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        en5 en5Var3 = en5Var2;
                        cn5Var.s.b(j10, j11, j3, list, b2);
                        int m = cn5Var.s.m();
                        boolean z10 = a == m;
                        b = zn5VarArr[m].b();
                        dn5 dn5Var = cn5Var.h;
                        String str2 = (dn5Var == null && dn5Var.k) ? zn5VarArr[m].d : null;
                        if (ie3Var.g(b)) {
                            oyVar2.d = b;
                            cn5Var.q = b;
                            v37Var = v37Var2;
                            oyVar = oyVar2;
                        } else {
                            on5 b3 = ie3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            cn5Var.r = b3.c;
                            cn5Var.t = b3.o ? j2 : (j16 + b3.u) - ie3Var.M;
                            long j17 = j16 - ie3Var.M;
                            pv4 pv4Var3 = pv4Var;
                            cn5 cn5Var4 = cn5Var;
                            Pair e = cn5Var4.e(en5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || en5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = cn5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = zn5VarArr[a].b();
                                    b3 = ie3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - ie3Var.M;
                                    Pair e2 = cn5Var4.e(en5Var3, false, b3, j18, j15);
                                    en5Var = en5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    cn5Var2 = cn5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    yu5 yu5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = zn5VarArr[a].b();
                                        he3Var = (he3) ie3Var.d.get(b4);
                                        if (he3Var != null) {
                                            HashMap hashMap = he3Var.b;
                                            k7f.p(hashMap.containsKey(b4));
                                            ge3 ge3Var = (ge3) hashMap.get(b4);
                                            ge3Var.getClass();
                                            ge3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        cn5Var2.o = new ti0();
                                        v37Var = v37Var2;
                                        oyVar = oyVar2;
                                    } else {
                                        bn5 f2 = cn5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            oyVar = oyVar2;
                                            if (!b3.o) {
                                                oyVar.d = b;
                                                cn5Var2.q = b;
                                            } else if (z9 || yu5Var.isEmpty()) {
                                                oyVar.b = true;
                                            } else {
                                                f2 = new bn5((mn5) l1f.b(yu5Var), (j5 + yu5Var.size()) - 1, -1);
                                            }
                                            v37Var = v37Var2;
                                        } else {
                                            oyVar = oyVar2;
                                        }
                                        boolean z13 = f2.d;
                                        mn5 mn5Var = f2.a;
                                        cn5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        ln5 ln5Var2 = mn5Var.b;
                                        long j19 = mn5Var.e;
                                        Uri d = (ln5Var2 == null || (str = ln5Var2.h) == null) ? null : odf.d(str3, str);
                                        ym5 g = cn5Var2.g(d, m, true);
                                        oyVar.c = g;
                                        if (g == null) {
                                            String str4 = mn5Var.h;
                                            Uri d2 = str4 == null ? null : odf.d(str3, str4);
                                            ym5 g2 = cn5Var2.g(d2, m, false);
                                            oyVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = mn5Var instanceof jn5 ? ((jn5) mn5Var).x || (f2.c == 0 && z12) : z12;
                                                if (en5Var == null) {
                                                    AtomicInteger atomicInteger = en5.d0;
                                                } else if (!b.equals(en5Var.y) || !en5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            ee3 ee3Var = cn5Var2.a;
                                                            ca3 ca3Var4 = cn5Var2.b;
                                                            hs4 hs4Var = cn5Var2.f[m];
                                                            List list4 = cn5Var2.j;
                                                            int o = cn5Var2.s.o();
                                                            Object r = cn5Var2.s.r();
                                                            boolean z15 = cn5Var2.m;
                                                            kx8 kx8Var = cn5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) pv4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) pv4Var3.get(d);
                                                            cp8 cp8Var2 = cn5Var2.l;
                                                            AtomicInteger atomicInteger2 = en5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = odf.d(str3, mn5Var.a);
                                                            v37Var = v37Var2;
                                                            long j21 = mn5Var.r;
                                                            long j22 = mn5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            k7f.l(d3, "The uri must be set.");
                                                            ia3 ia3Var2 = new ia3(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = mn5Var.n;
                                                                str5.getClass();
                                                                bArr2 = en5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                ca3Var = new qb(ca3Var4, bArr, bArr2);
                                                            } else {
                                                                ca3Var = ca3Var4;
                                                            }
                                                            ln5Var = mn5Var.b;
                                                            if (ln5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = ln5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = en5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = odf.d(str3, ln5Var.a);
                                                                cp8Var = cp8Var2;
                                                                long j23 = ln5Var.r;
                                                                long j24 = ln5Var.s;
                                                                k7f.l(d4, "The uri must be set.");
                                                                ia3 ia3Var3 = new ia3(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    ca3Var3 = new qb(ca3Var4, bArr4, bArr3);
                                                                } else {
                                                                    ca3Var3 = ca3Var4;
                                                                }
                                                                ca3Var2 = ca3Var3;
                                                                z4 = z17;
                                                                ia3Var = ia3Var3;
                                                            } else {
                                                                cp8Var = cp8Var2;
                                                                ia3Var = null;
                                                                ca3Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + mn5Var.c;
                                                            int i2 = b3.j + mn5Var.d;
                                                            if (en5Var == null) {
                                                                ia3 ia3Var4 = en5Var.H;
                                                                boolean z18 = ia3Var == ia3Var4 || (ia3Var != null && ia3Var4 != null && ia3Var.a.equals(ia3Var4.a) && ia3Var.e == ia3Var4.e);
                                                                boolean z19 = b.equals(en5Var.y) && en5Var.Y;
                                                                fs5Var = en5Var.P;
                                                                s68Var = en5Var.Q;
                                                                z41Var = (z18 && z19 && !en5Var.a0 && en5Var.x == i2) ? en5Var.T : null;
                                                            } else {
                                                                fs5Var = new fs5(null);
                                                                s68Var = new s68(10);
                                                                z41Var = null;
                                                            }
                                                            fs5 fs5Var2 = fs5Var;
                                                            s68 s68Var2 = s68Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = mn5Var.w;
                                                            SparseArray sparseArray = (SparseArray) kx8Var.b;
                                                            c3cVar = (c3c) sparseArray.get(i2);
                                                            if (c3cVar == null) {
                                                                c3cVar = new c3c(9223372036854775806L);
                                                                sparseArray.put(i2, c3cVar);
                                                            }
                                                            oyVar.c = new en5(ee3Var, ca3Var, ia3Var2, hs4Var, z3, ca3Var2, ia3Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, c3cVar, mn5Var.f, z41Var, fs5Var2, s68Var2, z2, z14, cp8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                ee3 ee3Var2 = cn5Var2.a;
                                                ca3 ca3Var42 = cn5Var2.b;
                                                hs4 hs4Var2 = cn5Var2.f[m];
                                                List list42 = cn5Var2.j;
                                                int o2 = cn5Var2.s.o();
                                                Object r2 = cn5Var2.s.r();
                                                boolean z152 = cn5Var2.m;
                                                kx8 kx8Var2 = cn5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                cp8 cp8Var22 = cn5Var2.l;
                                                AtomicInteger atomicInteger22 = en5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = odf.d(str3, mn5Var.a);
                                                v37Var = v37Var2;
                                                long j212 = mn5Var.r;
                                                long j222 = mn5Var.s;
                                                if (!z13) {
                                                }
                                                k7f.l(d32, "The uri must be set.");
                                                ia3 ia3Var22 = new ia3(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                ln5Var = mn5Var.b;
                                                if (ln5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + mn5Var.c;
                                                int i22 = b3.j + mn5Var.d;
                                                if (en5Var == null) {
                                                }
                                                fs5 fs5Var22 = fs5Var;
                                                s68 s68Var22 = s68Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = mn5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) kx8Var2.b;
                                                c3cVar = (c3c) sparseArray2.get(i22);
                                                if (c3cVar == null) {
                                                }
                                                oyVar.c = new en5(ee3Var2, ca3Var, ia3Var22, hs4Var2, z3, ca3Var2, ia3Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, c3cVar, mn5Var.f, z41Var, fs5Var22, s68Var22, z2, z14, cp8Var, str2);
                                            }
                                        }
                                        v37Var = v37Var2;
                                    }
                                }
                            }
                            en5Var = en5Var3;
                            cn5Var2 = cn5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            yu5 yu5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = zn5VarArr[a].b();
                                he3Var = (he3) ie3Var.d.get(b42);
                                if (he3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = oyVar.b;
                        bk2Var = (bk2) oyVar.c;
                        Uri uri = (Uri) oyVar.d;
                        if (bk2Var != null) {
                            long j28 = this.l0;
                            if (j28 != Long.MIN_VALUE && bk2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (bk2Var == null) {
                                            if (uri == null || (he3Var2 = (he3) ((fn5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            he3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (bk2Var instanceof en5) {
                                            en5 en5Var4 = (en5) bk2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!A().h()) {
                                                    y(arrayList.size() - 1);
                                                }
                                                if (en5Var4.E && en5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((en5) arrayList.get(size)).h;
                                                        long j30 = en5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && j(size)) {
                                                            y(size);
                                                            en5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = en5Var4;
                                            this.W = en5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(en5Var4);
                                            vu5 p = yu5.p();
                                            for (do5 do5Var3 : this.M) {
                                                p.c(Integer.valueOf(do5Var3.z()));
                                            }
                                            ii9 f3 = p.f();
                                            en5Var4.U = this;
                                            en5Var4.Z = f3;
                                            for (do5 do5Var4 : this.M) {
                                                do5Var4.getClass();
                                                do5Var4.F = en5Var4.w;
                                                if (en5Var4.c0) {
                                                    do5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = bk2Var;
                                        v37Var.s0(bk2Var, this, this.r.v3(bk2Var.c));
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
                en5 en5Var32 = en5Var2;
                cn5Var.s.b(j10, j11, j3, list, b2);
                int m2 = cn5Var.s.m();
                if (a == m2) {
                }
                b = zn5VarArr[m2].b();
                dn5 dn5Var2 = cn5Var.h;
                if (dn5Var2 == null) {
                }
                if (ie3Var.g(b)) {
                }
                z5 = oyVar.b;
                bk2Var = (bk2) oyVar.c;
                Uri uri2 = (Uri) oyVar.d;
                if (bk2Var != null) {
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

    @Override // iha
    public final long v() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (D()) {
            return this.h0;
        }
        long j = this.g0;
        en5 A = A();
        if (!A.Y) {
            ArrayList arrayList = this.E;
            A = arrayList.size() > 1 ? (en5) o40.h(2, arrayList) : null;
        }
        if (A != null) {
            j = Math.max(j, A.n);
        }
        if (this.T) {
            for (do5 do5Var : this.M) {
                j = Math.max(j, do5Var.s());
            }
        }
        return j;
    }

    @Override // iha
    public final void w(long j) {
        v37 v37Var = this.s;
        if (v37Var.T() || D()) {
            return;
        }
        boolean Y = v37Var.Y();
        cn5 cn5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (Y) {
            bk2 bk2Var = this.L;
            bk2Var.getClass();
            if (!(bk2Var instanceof en5) || j(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || bk2Var.h < j2) {
                    if (!(cn5Var.o == null ? cn5Var.s.g(j, bk2Var, list) : false)) {
                        return;
                    }
                }
                v37Var.s();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && cn5Var.c((en5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            y(size);
        }
        int min = Math.min(arrayList.size(), (cn5Var.o != null || cn5Var.s.length() < 2) ? list.size() : cn5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((en5) arrayList.get(min - 1)).h >= this.l0) {
                min--;
                r2 = true;
            }
        }
        if (min < arrayList.size()) {
            y(min);
        }
        if (r2) {
            this.h0 = -9223372036854775807L;
            this.k0 = true;
        }
    }

    public final void y(int i) {
        ArrayList arrayList;
        k7f.p(!this.s.Y());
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
        long j = A().n;
        en5 en5Var = (en5) arrayList.get(i);
        nmc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(en5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, en5Var.h);
        } else {
            ((en5) l1f.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.A(en5Var.h, this.R, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // dh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eh6 z(gh6 gh6Var, long j, long j2, IOException iOException, int i) {
        yg6 yg6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        eh6 eh6Var;
        boolean a2;
        int i2;
        bk2 bk2Var = (bk2) gh6Var;
        cn5 cn5Var = this.d;
        dn5 dn5Var = cn5Var.h;
        boolean z3 = bk2Var instanceof en5;
        if (z3 && !((en5) bk2Var).h() && (iOException instanceof wo5) && ((i2 = ((wo5) iOException).c) == 410 || i2 == 404)) {
            return v37.x;
        }
        long j4 = bk2Var.r.b;
        ah6 ah6Var = new ah6(bk2Var.a, bk2Var.b, j);
        xbb xbbVar = bk2Var.r;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = j4;
        bh6 bh6Var = new bh6(ah6Var);
        nmc.i0(bk2Var.h);
        nmc.i0(bk2Var.n);
        qd qdVar = new qd((Object) iOException, i, (byte) 8);
        boolean z4 = bk2Var instanceof en5;
        if (z4) {
            yg6Var = cn5Var.a(((en5) bk2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = cn5Var.s.length();
            boolean z5 = dn5Var != null && dn5Var.k;
            yg6Var = new yg6(z5, 1, 0, length, cn5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        zg6 u3 = yhf.u3(yg6Var, qdVar);
        if (u3 != null) {
            byte b = u3.a;
            if (dn5Var == null || !dn5Var.k) {
                dn5Var = null;
            }
            int i3 = u3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (dn5Var != null) {
                    cn5Var.s.f();
                    a = dn5Var.a(j5);
                } else if (z4) {
                    ie3 ie3Var = cn5Var.g;
                    Uri uri = ((en5) bk2Var).y;
                    he3 he3Var = (he3) ie3Var.d.get(uri);
                    a = he3Var != null ? he3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    prb.b(ps9.j(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = cn5Var.i.a(bk2Var.d);
                if (a3 != -1 && (u = cn5Var.s.u(a3)) != -1) {
                    a = cn5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long w3 = yhf.w3(qdVar);
                eh6Var = w3 != -9223372036854775807L ? new eh6(0, w3) : v37.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    k7f.p(((en5) io4.l(1, arrayList)) == bk2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((en5) l1f.b(arrayList)).a0 = true;
                    }
                }
                eh6Var = v37.y;
            }
            eh6 eh6Var2 = eh6Var;
            a2 = eh6Var2.a();
            this.w.r(bh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    oh6 oh6Var = new oh6();
                    oh6Var.a = this.g0;
                    u(new ph6(oh6Var));
                    return eh6Var2;
                }
                this.c.c(this);
            }
            return eh6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        eh6 eh6Var22 = eh6Var;
        a2 = eh6Var22.a();
        this.w.r(bh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return eh6Var22;
    }

    @Override // db4
    public final void w0(x7a x7aVar) {
    }
}
