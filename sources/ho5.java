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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ho5 implements gh6, kh6, lha, eb4, x1a {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final eo5 G;
    public final eo5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public bk2 L;
    public go5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public fo5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public is4 W;
    public is4 X;
    public boolean Y;
    public ecc Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final xl4 c;
    public int c0;
    public final fn5 d;
    public boolean d0;
    public final y37 e;
    public boolean[] e0;
    public final is4 f;
    public boolean[] f0;
    public long g0;
    public final pu3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final mu3 n;
    public long n0;
    public hu3 o0;
    public hn5 p0;
    public final cif r;
    public final y37 s;
    public final kq w;
    public final boolean x;
    public final oy y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [eo5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [eo5] */
    public ho5(String str, int i, xl4 xl4Var, fn5 fn5Var, Map map, y37 y37Var, long j, is4 is4Var, pu3 pu3Var, mu3 mu3Var, cif cifVar, kq kqVar, int i2, ti9 ti9Var) {
        this.a = str;
        this.b = i;
        this.c = xl4Var;
        this.d = fn5Var;
        this.K = map;
        this.e = y37Var;
        this.f = is4Var;
        this.h = pu3Var;
        this.n = mu3Var;
        this.r = cifVar;
        this.w = kqVar;
        this.x = i2;
        this.s = ti9Var != null ? new y37((Object) ti9Var, (byte) 5) : new y37("Loader:HlsSampleStreamWrapper");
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
        this.M = new go5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: eo5
            public final /* synthetic */ ho5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ho5 ho5Var = this.b;
                switch (b2) {
                    case 0:
                        ho5Var.E();
                        break;
                    default:
                        for (go5 go5Var : ho5Var.M) {
                            go5Var.K(ho5Var.l0);
                        }
                        ho5Var.T = true;
                        ho5Var.E();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: eo5
            public final /* synthetic */ ho5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                ho5 ho5Var = this.b;
                switch (b22) {
                    case 0:
                        ho5Var.E();
                        break;
                    default:
                        for (go5 go5Var : ho5Var.M) {
                            go5Var.K(ho5Var.l0);
                        }
                        ho5Var.T = true;
                        ho5Var.E();
                        break;
                }
            }
        };
        this.I = smc.q(null);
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

    public static pr3 o(int i, int i2) {
        nqd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new pr3();
    }

    public static is4 x(is4 is4Var, is4 is4Var2, boolean z) {
        String b;
        if (is4Var == null) {
            return is4Var2;
        }
        String str = is4Var.l;
        String str2 = is4Var2.t;
        int h = wm7.h(str2);
        if (smc.v(h, str) == 1) {
            b = smc.w(h, str);
            str2 = wm7.d(b);
        } else {
            b = wm7.b(str, str2);
        }
        is4Var2.o = is4Var.o;
        is4Var2.p = is4Var.p;
        is4Var2.q = is4Var.q;
        is4Var2.r = is4Var.r;
        hs4 a = is4Var2.a();
        a.a = is4Var.a;
        a.b = is4Var.b;
        a.c = bv5.q(is4Var.c);
        a.d = is4Var.d;
        a.e = is4Var.e;
        a.f = is4Var.f;
        a.i = z ? is4Var.i : -1;
        a.j = z ? is4Var.j : -1;
        a.k = b;
        a.q = is4Var.q;
        a.o = is4Var.p;
        a.n = is4Var.o;
        a.p = is4Var.r;
        if (h == 2) {
            a.z = is4Var.A;
            a.A = is4Var.B;
            a.a(is4Var.F);
        }
        if (str2 != null) {
            a.s = wm7.n(str2);
        }
        int i = is4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        nm7 nm7Var = is4Var.m;
        if (nm7Var != null) {
            nm7 nm7Var2 = is4Var2.m;
            if (nm7Var2 != null) {
                nm7Var = nm7Var2.b(nm7Var);
            }
            a.l = nm7Var;
        }
        return new is4(a);
    }

    public final hn5 A() {
        return (hn5) o40.h(1, this.E);
    }

    @Override // eb4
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
            for (go5 go5Var : this.M) {
                if (go5Var.y() == null) {
                    return;
                }
            }
            ecc eccVar = this.Z;
            if (eccVar != null) {
                int i3 = eccVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        go5[] go5VarArr = this.M;
                        if (i5 < go5VarArr.length) {
                            is4 y = go5VarArr[i5].y();
                            y.getClass();
                            is4 is4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = is4Var.t;
                            int h = wm7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == is4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == wm7.h(str2)) {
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
                    ((do5) obj).c();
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
                is4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (wm7.m(str3)) {
                    i9 = 2;
                } else if (!wm7.i(str3)) {
                    i9 = wm7.l(str3) ? 3 : -2;
                }
                if (B(i9) > B(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            dcc dccVar = this.d.i;
            int i10 = dccVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            dcc[] dccVarArr = new dcc[length];
            int i12 = 0;
            while (i12 < length) {
                is4 y3 = this.M[i12].y();
                y3.getClass();
                is4 is4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    is4[] is4VarArr = new is4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        is4 is4Var3 = dccVar.d[i13];
                        if (i8 == 1 && is4Var2 != null) {
                            is4Var3 = is4Var3.d(is4Var2);
                        }
                        is4VarArr[i13] = i10 == 1 ? y3.d(is4Var3) : x(is4Var3, y3, true);
                    }
                    dccVarArr[i12] = new dcc(str4, is4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !wm7.i(y3.t)) {
                        is4Var2 = null;
                    }
                    StringBuilder m = o40.m(str4, ":muxed:");
                    m.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = m.toString();
                    i = 0;
                    hs4 a = x(is4Var2, y3, false).a();
                    a.m = str4;
                    dccVarArr[i12] = new dcc(sb, new is4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = t(dccVarArr);
            o7f.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.w();
        }
    }

    public final void F() {
        this.s.b();
        fn5 fn5Var = this.d;
        ti0 ti0Var = fn5Var.o;
        if (ti0Var != null) {
            throw ti0Var;
        }
        Uri uri = fn5Var.p;
        if (uri == null || !uri.equals(fn5Var.q)) {
            return;
        }
        fn5Var.g.j(fn5Var.p);
    }

    public final void G(dcc[] dccVarArr, int... iArr) {
        this.Z = t(dccVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new ra5(this.c, (byte) 16));
        this.U = true;
    }

    public final void H() {
        for (go5 go5Var : this.M) {
            go5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean I(long j, boolean z) {
        hn5 hn5Var;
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
                hn5Var = (hn5) arrayList.get(i2);
                if (hn5Var.h == j) {
                    break;
                }
            }
        }
        hn5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                go5 go5Var = this.M[i];
                if (hn5Var != null) {
                    J = go5Var.I(hn5Var.g(i));
                } else {
                    long g = g();
                    J = go5Var.J(j, g == Long.MIN_VALUE || j < g);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        y37 y37Var = this.s;
        if (!y37Var.Y()) {
            y37Var.d = null;
            H();
            return true;
        }
        if (this.T) {
            for (go5 go5Var2 : this.M) {
                go5Var2.l();
            }
        }
        y37Var.s();
        return true;
    }

    @Override // x1a
    public final void a() {
        this.I.post(this.G);
    }

    public final void b() {
        o7f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override // kh6
    public final void c() {
        for (go5 go5Var : this.M) {
            go5Var.G(true);
            ju3 ju3Var = go5Var.h;
            if (ju3Var != null) {
                ju3Var.c(go5Var.e);
                go5Var.h = null;
                go5Var.g = null;
            }
        }
    }

    @Override // lha
    public final boolean d() {
        return this.s.Y();
    }

    @Override // lha
    public final long g() {
        if (D()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return A().n;
    }

    @Override // gh6
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) jh6Var;
        this.L = null;
        dh6 dh6Var = new dh6(bk2Var.a, bk2Var.b, j);
        acb acbVar = bk2Var.r;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.r.getClass();
        this.w.o(eh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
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
                hn5 hn5Var = (hn5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= hn5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((hn5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gh6
    public final void l(jh6 jh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) jh6Var;
        this.L = null;
        if (bk2Var instanceof bn5) {
            bn5 bn5Var = (bn5) bk2Var;
            byte[] bArr = bn5Var.s;
            fn5 fn5Var = this.d;
            fn5Var.n = bArr;
            w64 w64Var = fn5Var.k;
            Uri uri = bn5Var.b.a;
            byte[] bArr2 = bn5Var.x;
            bArr2.getClass();
            sv4 sv4Var = (sv4) w64Var.a;
            uri.getClass();
        }
        dh6 dh6Var = new dh6(bk2Var.a, bk2Var.b, j);
        acb acbVar = bk2Var.r;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.r.getClass();
        this.w.q(eh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (this.U) {
            this.c.c(this);
            return;
        }
        rh6 rh6Var = new rh6();
        rh6Var.a = this.g0;
        u(new sh6(rh6Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [go5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [go5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [hcc] */
    /* JADX WARN: Type inference failed for: r5v4, types: [go5, y1a] */
    /* JADX WARN: Type inference failed for: r5v6, types: [pr3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // eb4
    public final hcc m0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            o7f.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new go5(this.e, this.h, this.n, this.K);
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
            go5[] go5VarArr = this.M;
            String str = smc.a;
            ?? copyOf2 = Arrays.copyOf(go5VarArr, go5VarArr.length + 1);
            copyOf2[go5VarArr.length] = r5;
            this.M = (go5[]) copyOf2;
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
        fo5 fo5Var = this.Q;
        if (fo5Var != null) {
            return fo5Var;
        }
        fo5 fo5Var2 = new fo5(r5, this.x ? 1 : 0);
        this.Q = fo5Var2;
        return fo5Var2;
    }

    @Override // gh6
    public final void r(jh6 jh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) jh6Var;
        dh6 dh6Var = new dh6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            acb acbVar = bk2Var.r;
            dh6Var.d = acbVar.c;
            dh6Var.e = acbVar.d;
            dh6Var.f = j2;
            dh6Var.g = acbVar.b;
        }
        this.w.u(new eh6(dh6Var), bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
    }

    public final ecc t(dcc[] dccVarArr) {
        for (int i = 0; i < dccVarArr.length; i++) {
            dcc dccVar = dccVarArr[i];
            is4[] is4VarArr = new is4[dccVar.a];
            for (int i2 = 0; i2 < dccVar.a; i2++) {
                is4 is4Var = dccVar.d[i2];
                int o = this.h.o(is4Var);
                hs4 a = is4Var.a();
                a.W = o;
                is4VarArr[i2] = new is4(a);
            }
            dccVarArr[i] = new dcc(dccVar.b, is4VarArr);
        }
        return new ecc(dccVarArr);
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
    @Override // lha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(sh6 sh6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        sh6 sh6Var2;
        sv4 sv4Var;
        long j3;
        fn5 fn5Var;
        boolean z;
        Uri b;
        long j4;
        fn5 fn5Var2;
        hn5 hn5Var;
        long j5;
        oy oyVar;
        boolean z2;
        byte[] bArr;
        y37 y37Var;
        boolean z3;
        byte[] bArr2;
        ca3 ca3Var;
        on5 on5Var;
        fp8 fp8Var;
        ia3 ia3Var;
        ca3 ca3Var2;
        boolean z4;
        is5 is5Var;
        v68 v68Var;
        z41 z41Var;
        g3c g3cVar;
        byte[] bArr3;
        ca3 ca3Var3;
        String str;
        he3 he3Var;
        en5 f;
        boolean z5;
        bk2 bk2Var;
        boolean z6;
        long j6;
        he3 he3Var2;
        if (!this.k0) {
            y37 y37Var2 = this.s;
            if (!y37Var2.Y() && !y37Var2.T()) {
                if (D()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (go5 go5Var : this.M) {
                        go5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    hn5 A = A();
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
                        for (go5 go5Var2 : this.M) {
                            j9 = Math.max(j9, go5Var2.t());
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
                fn5 fn5Var3 = this.d;
                sv4 sv4Var2 = (sv4) fn5Var3.k.a;
                co5[] co5VarArr = fn5Var3.e;
                ie3 ie3Var = fn5Var3.g;
                hn5 hn5Var2 = list.isEmpty() ? null : (hn5) p1f.b(list);
                if (hn5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    sv4Var = sv4Var2;
                    sh6Var2 = sh6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = fn5Var3.i.a(hn5Var2.d);
                    sh6Var2 = sh6Var;
                    sv4Var = sv4Var2;
                }
                long j10 = sh6Var2.a;
                long j11 = max - j10;
                long j12 = fn5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (hn5Var2 == null || fn5Var3.r) {
                    j3 = j13;
                    fn5Var = fn5Var3;
                } else {
                    fn5Var = fn5Var3;
                    j3 = j13;
                    long j14 = hn5Var2.n - hn5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                bt6[] b2 = fn5Var.b(hn5Var2, max);
                if (a != -1) {
                    da4 da4Var = fn5Var.s;
                    if (da4Var.a(da4Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        hn5 hn5Var3 = hn5Var2;
                        fn5Var.s.b(j10, j11, j3, list, b2);
                        int m = fn5Var.s.m();
                        boolean z10 = a == m;
                        b = co5VarArr[m].b();
                        gn5 gn5Var = fn5Var.h;
                        String str2 = (gn5Var == null && gn5Var.k) ? co5VarArr[m].d : null;
                        if (ie3Var.g(b)) {
                            oyVar2.d = b;
                            fn5Var.q = b;
                            y37Var = y37Var2;
                            oyVar = oyVar2;
                        } else {
                            rn5 b3 = ie3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            fn5Var.r = b3.c;
                            fn5Var.t = b3.o ? j2 : (j16 + b3.u) - ie3Var.M;
                            long j17 = j16 - ie3Var.M;
                            sv4 sv4Var3 = sv4Var;
                            fn5 fn5Var4 = fn5Var;
                            Pair e = fn5Var4.e(hn5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || hn5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = fn5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = co5VarArr[a].b();
                                    b3 = ie3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - ie3Var.M;
                                    Pair e2 = fn5Var4.e(hn5Var3, false, b3, j18, j15);
                                    hn5Var = hn5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    fn5Var2 = fn5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    bv5 bv5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = co5VarArr[a].b();
                                        he3Var = (he3) ie3Var.d.get(b4);
                                        if (he3Var != null) {
                                            HashMap hashMap = he3Var.b;
                                            o7f.p(hashMap.containsKey(b4));
                                            ge3 ge3Var = (ge3) hashMap.get(b4);
                                            ge3Var.getClass();
                                            ge3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        fn5Var2.o = new ti0();
                                        y37Var = y37Var2;
                                        oyVar = oyVar2;
                                    } else {
                                        en5 f2 = fn5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            oyVar = oyVar2;
                                            if (!b3.o) {
                                                oyVar.d = b;
                                                fn5Var2.q = b;
                                            } else if (z9 || bv5Var.isEmpty()) {
                                                oyVar.b = true;
                                            } else {
                                                f2 = new en5((pn5) p1f.b(bv5Var), (j5 + bv5Var.size()) - 1, -1);
                                            }
                                            y37Var = y37Var2;
                                        } else {
                                            oyVar = oyVar2;
                                        }
                                        boolean z13 = f2.d;
                                        pn5 pn5Var = f2.a;
                                        fn5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        on5 on5Var2 = pn5Var.b;
                                        long j19 = pn5Var.e;
                                        Uri d = (on5Var2 == null || (str = on5Var2.h) == null) ? null : sdf.d(str3, str);
                                        bn5 g = fn5Var2.g(d, m, true);
                                        oyVar.c = g;
                                        if (g == null) {
                                            String str4 = pn5Var.h;
                                            Uri d2 = str4 == null ? null : sdf.d(str3, str4);
                                            bn5 g2 = fn5Var2.g(d2, m, false);
                                            oyVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = pn5Var instanceof mn5 ? ((mn5) pn5Var).x || (f2.c == 0 && z12) : z12;
                                                if (hn5Var == null) {
                                                    AtomicInteger atomicInteger = hn5.d0;
                                                } else if (!b.equals(hn5Var.y) || !hn5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            ee3 ee3Var = fn5Var2.a;
                                                            ca3 ca3Var4 = fn5Var2.b;
                                                            is4 is4Var = fn5Var2.f[m];
                                                            List list4 = fn5Var2.j;
                                                            int o = fn5Var2.s.o();
                                                            Object r = fn5Var2.s.r();
                                                            boolean z15 = fn5Var2.m;
                                                            nx8 nx8Var = fn5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) sv4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) sv4Var3.get(d);
                                                            fp8 fp8Var2 = fn5Var2.l;
                                                            AtomicInteger atomicInteger2 = hn5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = sdf.d(str3, pn5Var.a);
                                                            y37Var = y37Var2;
                                                            long j21 = pn5Var.r;
                                                            long j22 = pn5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            o7f.l(d3, "The uri must be set.");
                                                            ia3 ia3Var2 = new ia3(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = pn5Var.n;
                                                                str5.getClass();
                                                                bArr2 = hn5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                ca3Var = new qb(ca3Var4, bArr, bArr2);
                                                            } else {
                                                                ca3Var = ca3Var4;
                                                            }
                                                            on5Var = pn5Var.b;
                                                            if (on5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = on5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = hn5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = sdf.d(str3, on5Var.a);
                                                                fp8Var = fp8Var2;
                                                                long j23 = on5Var.r;
                                                                long j24 = on5Var.s;
                                                                o7f.l(d4, "The uri must be set.");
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
                                                                fp8Var = fp8Var2;
                                                                ia3Var = null;
                                                                ca3Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + pn5Var.c;
                                                            int i2 = b3.j + pn5Var.d;
                                                            if (hn5Var == null) {
                                                                ia3 ia3Var4 = hn5Var.H;
                                                                boolean z18 = ia3Var == ia3Var4 || (ia3Var != null && ia3Var4 != null && ia3Var.a.equals(ia3Var4.a) && ia3Var.e == ia3Var4.e);
                                                                boolean z19 = b.equals(hn5Var.y) && hn5Var.Y;
                                                                is5Var = hn5Var.P;
                                                                v68Var = hn5Var.Q;
                                                                z41Var = (z18 && z19 && !hn5Var.a0 && hn5Var.x == i2) ? hn5Var.T : null;
                                                            } else {
                                                                is5Var = new is5(null);
                                                                v68Var = new v68(10);
                                                                z41Var = null;
                                                            }
                                                            is5 is5Var2 = is5Var;
                                                            v68 v68Var2 = v68Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = pn5Var.w;
                                                            SparseArray sparseArray = (SparseArray) nx8Var.b;
                                                            g3cVar = (g3c) sparseArray.get(i2);
                                                            if (g3cVar == null) {
                                                                g3cVar = new g3c(9223372036854775806L);
                                                                sparseArray.put(i2, g3cVar);
                                                            }
                                                            oyVar.c = new hn5(ee3Var, ca3Var, ia3Var2, is4Var, z3, ca3Var2, ia3Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, g3cVar, pn5Var.f, z41Var, is5Var2, v68Var2, z2, z14, fp8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                ee3 ee3Var2 = fn5Var2.a;
                                                ca3 ca3Var42 = fn5Var2.b;
                                                is4 is4Var2 = fn5Var2.f[m];
                                                List list42 = fn5Var2.j;
                                                int o2 = fn5Var2.s.o();
                                                Object r2 = fn5Var2.s.r();
                                                boolean z152 = fn5Var2.m;
                                                nx8 nx8Var2 = fn5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                fp8 fp8Var22 = fn5Var2.l;
                                                AtomicInteger atomicInteger22 = hn5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = sdf.d(str3, pn5Var.a);
                                                y37Var = y37Var2;
                                                long j212 = pn5Var.r;
                                                long j222 = pn5Var.s;
                                                if (!z13) {
                                                }
                                                o7f.l(d32, "The uri must be set.");
                                                ia3 ia3Var22 = new ia3(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                on5Var = pn5Var.b;
                                                if (on5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + pn5Var.c;
                                                int i22 = b3.j + pn5Var.d;
                                                if (hn5Var == null) {
                                                }
                                                is5 is5Var22 = is5Var;
                                                v68 v68Var22 = v68Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = pn5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) nx8Var2.b;
                                                g3cVar = (g3c) sparseArray2.get(i22);
                                                if (g3cVar == null) {
                                                }
                                                oyVar.c = new hn5(ee3Var2, ca3Var, ia3Var22, is4Var2, z3, ca3Var2, ia3Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, g3cVar, pn5Var.f, z41Var, is5Var22, v68Var22, z2, z14, fp8Var, str2);
                                            }
                                        }
                                        y37Var = y37Var2;
                                    }
                                }
                            }
                            hn5Var = hn5Var3;
                            fn5Var2 = fn5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            bv5 bv5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = co5VarArr[a].b();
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
                                            if (uri == null || (he3Var2 = (he3) ((in5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            he3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (bk2Var instanceof hn5) {
                                            hn5 hn5Var4 = (hn5) bk2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!A().h()) {
                                                    y(arrayList.size() - 1);
                                                }
                                                if (hn5Var4.E && hn5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((hn5) arrayList.get(size)).h;
                                                        long j30 = hn5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && j(size)) {
                                                            y(size);
                                                            hn5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = hn5Var4;
                                            this.W = hn5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(hn5Var4);
                                            yu5 p = bv5.p();
                                            for (go5 go5Var3 : this.M) {
                                                p.c(Integer.valueOf(go5Var3.z()));
                                            }
                                            li9 f3 = p.f();
                                            hn5Var4.U = this;
                                            hn5Var4.Z = f3;
                                            for (go5 go5Var4 : this.M) {
                                                go5Var4.getClass();
                                                go5Var4.F = hn5Var4.w;
                                                if (hn5Var4.c0) {
                                                    go5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = bk2Var;
                                        y37Var.s0(bk2Var, this, this.r.v3(bk2Var.c));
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
                hn5 hn5Var32 = hn5Var2;
                fn5Var.s.b(j10, j11, j3, list, b2);
                int m2 = fn5Var.s.m();
                if (a == m2) {
                }
                b = co5VarArr[m2].b();
                gn5 gn5Var2 = fn5Var.h;
                if (gn5Var2 == null) {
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

    @Override // lha
    public final long v() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (D()) {
            return this.h0;
        }
        long j = this.g0;
        hn5 A = A();
        if (!A.Y) {
            ArrayList arrayList = this.E;
            A = arrayList.size() > 1 ? (hn5) o40.h(2, arrayList) : null;
        }
        if (A != null) {
            j = Math.max(j, A.n);
        }
        if (this.T) {
            for (go5 go5Var : this.M) {
                j = Math.max(j, go5Var.s());
            }
        }
        return j;
    }

    @Override // lha
    public final void w(long j) {
        y37 y37Var = this.s;
        if (y37Var.T() || D()) {
            return;
        }
        boolean Y = y37Var.Y();
        fn5 fn5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (Y) {
            bk2 bk2Var = this.L;
            bk2Var.getClass();
            if (!(bk2Var instanceof hn5) || j(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || bk2Var.h < j2) {
                    if (!(fn5Var.o == null ? fn5Var.s.g(j, bk2Var, list) : false)) {
                        return;
                    }
                }
                y37Var.s();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && fn5Var.c((hn5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            y(size);
        }
        int min = Math.min(arrayList.size(), (fn5Var.o != null || fn5Var.s.length() < 2) ? list.size() : fn5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((hn5) arrayList.get(min - 1)).h >= this.l0) {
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
        o7f.p(!this.s.Y());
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
        hn5 hn5Var = (hn5) arrayList.get(i);
        smc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(hn5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, hn5Var.h);
        } else {
            ((hn5) p1f.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.A(hn5Var.h, this.R, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // gh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hh6 z(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        bh6 bh6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        hh6 hh6Var;
        boolean a2;
        int i2;
        bk2 bk2Var = (bk2) jh6Var;
        fn5 fn5Var = this.d;
        gn5 gn5Var = fn5Var.h;
        boolean z3 = bk2Var instanceof hn5;
        if (z3 && !((hn5) bk2Var).h() && (iOException instanceof zo5) && ((i2 = ((zo5) iOException).c) == 410 || i2 == 404)) {
            return y37.x;
        }
        long j4 = bk2Var.r.b;
        dh6 dh6Var = new dh6(bk2Var.a, bk2Var.b, j);
        acb acbVar = bk2Var.r;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = j4;
        eh6 eh6Var = new eh6(dh6Var);
        smc.i0(bk2Var.h);
        smc.i0(bk2Var.n);
        qd qdVar = new qd((Object) iOException, i, (byte) 8);
        boolean z4 = bk2Var instanceof hn5;
        if (z4) {
            bh6Var = fn5Var.a(((hn5) bk2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = fn5Var.s.length();
            boolean z5 = gn5Var != null && gn5Var.k;
            bh6Var = new bh6(z5, 1, 0, length, fn5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        ch6 u3 = cif.u3(bh6Var, qdVar);
        if (u3 != null) {
            byte b = u3.a;
            if (gn5Var == null || !gn5Var.k) {
                gn5Var = null;
            }
            int i3 = u3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (gn5Var != null) {
                    fn5Var.s.f();
                    a = gn5Var.a(j5);
                } else if (z4) {
                    ie3 ie3Var = fn5Var.g;
                    Uri uri = ((hn5) bk2Var).y;
                    he3 he3Var = (he3) ie3Var.d.get(uri);
                    a = he3Var != null ? he3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    vrb.b(ss9.j(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = fn5Var.i.a(bk2Var.d);
                if (a3 != -1 && (u = fn5Var.s.u(a3)) != -1) {
                    a = fn5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long w3 = cif.w3(qdVar);
                hh6Var = w3 != -9223372036854775807L ? new hh6(0, w3) : y37.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    o7f.p(((hn5) jo4.l(1, arrayList)) == bk2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((hn5) p1f.b(arrayList)).a0 = true;
                    }
                }
                hh6Var = y37.y;
            }
            hh6 hh6Var2 = hh6Var;
            a2 = hh6Var2.a();
            this.w.r(eh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    rh6 rh6Var = new rh6();
                    rh6Var.a = this.g0;
                    u(new sh6(rh6Var));
                    return hh6Var2;
                }
                this.c.c(this);
            }
            return hh6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        hh6 hh6Var22 = hh6Var;
        a2 = hh6Var22.a();
        this.w.r(eh6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return hh6Var22;
    }

    @Override // eb4
    public final void w0(a8a a8aVar) {
    }
}
