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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class io5 implements gh6, kh6, oga, yb4, c1a {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final fo5 J;
    public final fo5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public lj2 O;
    public ho5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public go5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public dt4 Z;
    public final String a;
    public dt4 a0;
    public final byte b;
    public boolean b0;
    public final ae3 c;
    public xwe c0;
    public final gn5 d;
    public Set d0;
    public final bl2 e;
    public int[] e0;
    public final dt4 f;
    public int f0;
    public boolean g0;
    public final ev3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final bv3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final k4i r;
    public wu3 r0;
    public final w37 s;
    public in5 s0;
    public final wq w;
    public final boolean x;
    public final cz y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [fo5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [fo5] */
    public io5(String str, int i, ae3 ae3Var, gn5 gn5Var, Map map, bl2 bl2Var, long j, dt4 dt4Var, ev3 ev3Var, bv3 bv3Var, k4i k4iVar, wq wqVar, int i2, wh9 wh9Var) {
        this.a = str;
        this.b = i;
        this.c = ae3Var;
        this.d = gn5Var;
        this.N = map;
        this.e = bl2Var;
        this.f = dt4Var;
        this.h = ev3Var;
        this.n = bv3Var;
        this.r = k4iVar;
        this.w = wqVar;
        this.x = i2;
        this.s = wh9Var != null ? new w37((Object) wh9Var, (byte) 5) : new w37("Loader:HlsSampleStreamWrapper");
        cz czVar = new cz();
        czVar.c = null;
        final byte b = 0;
        czVar.b = false;
        czVar.d = null;
        this.y = czVar;
        this.Q = new int[0];
        Set set = t0;
        this.R = new HashSet(set.size());
        this.S = new SparseIntArray(set.size());
        this.P = new ho5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) { // from class: fo5
            public final /* synthetic */ io5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                io5 io5Var = this.b;
                switch (b2) {
                    case 0:
                        io5Var.B();
                        break;
                    default:
                        for (ho5 ho5Var : io5Var.P) {
                            ho5Var.K(io5Var.o0);
                        }
                        io5Var.W = true;
                        io5Var.B();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new Runnable(this) { // from class: fo5
            public final /* synthetic */ io5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                io5 io5Var = this.b;
                switch (b22) {
                    case 0:
                        io5Var.B();
                        break;
                    default:
                        for (ho5 ho5Var : io5Var.P) {
                            ho5Var.K(io5Var.o0);
                        }
                        io5Var.W = true;
                        io5Var.B();
                        break;
                }
            }
        };
        this.L = t7f.r(null);
        this.j0 = j;
        this.k0 = j;
        this.o0 = Long.MIN_VALUE;
    }

    public static es3 o(int i, int i2) {
        cdg.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new es3();
    }

    public static dt4 w(dt4 dt4Var, dt4 dt4Var2, boolean z) {
        String b;
        if (dt4Var == null) {
            return dt4Var2;
        }
        String str = dt4Var.l;
        String str2 = dt4Var2.t;
        int h = sm7.h(str2);
        if (t7f.x(h, str) == 1) {
            b = t7f.y(h, str);
            str2 = sm7.d(b);
        } else {
            b = sm7.b(str, str2);
        }
        dt4Var2.o = dt4Var.o;
        dt4Var2.p = dt4Var.p;
        dt4Var2.q = dt4Var.q;
        dt4Var2.r = dt4Var.r;
        ct4 a = dt4Var2.a();
        a.a = dt4Var.a;
        a.b = dt4Var.b;
        a.c = dv5.q(dt4Var.c);
        a.d = dt4Var.d;
        a.e = dt4Var.e;
        a.f = dt4Var.f;
        a.i = z ? dt4Var.i : -1;
        a.j = z ? dt4Var.j : -1;
        a.k = b;
        a.q = dt4Var.q;
        a.o = dt4Var.p;
        a.n = dt4Var.o;
        a.p = dt4Var.r;
        if (h == 2) {
            a.z = dt4Var.A;
            a.A = dt4Var.B;
            a.a(dt4Var.F);
        }
        if (str2 != null) {
            a.s = sm7.n(str2);
        }
        int i = dt4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        jm7 jm7Var = dt4Var.m;
        if (jm7Var != null) {
            jm7 jm7Var2 = dt4Var2.m;
            if (jm7Var2 != null) {
                jm7Var = jm7Var2.b(jm7Var);
            }
            a.l = jm7Var;
        }
        return new dt4(a);
    }

    public static int z(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public final boolean A() {
        return this.k0 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B() {
        int i;
        if (!this.b0 && this.e0 == null && this.W) {
            int i2 = 0;
            for (ho5 ho5Var : this.P) {
                if (ho5Var.y() == null) {
                    return;
                }
            }
            xwe xweVar = this.c0;
            if (xweVar != null) {
                int i3 = xweVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        ho5[] ho5VarArr = this.P;
                        if (i5 < ho5VarArr.length) {
                            dt4 y = ho5VarArr[i5].y();
                            y.getClass();
                            dt4 dt4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = dt4Var.t;
                            int h = sm7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == dt4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == sm7.h(str2)) {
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
                    ((eo5) obj).b();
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
                dt4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (sm7.m(str3)) {
                    i9 = 2;
                } else if (!sm7.i(str3)) {
                    i9 = sm7.l(str3) ? 3 : -2;
                }
                if (z(i9) > z(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            wwe wweVar = this.d.i;
            int i10 = wweVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            wwe[] wweVarArr = new wwe[length];
            int i12 = 0;
            while (i12 < length) {
                dt4 y3 = this.P[i12].y();
                y3.getClass();
                dt4 dt4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    dt4[] dt4VarArr = new dt4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        dt4 dt4Var3 = wweVar.d[i13];
                        if (i8 == 1 && dt4Var2 != null) {
                            dt4Var3 = dt4Var3.e(dt4Var2);
                        }
                        dt4VarArr[i13] = i10 == 1 ? y3.e(dt4Var3) : w(dt4Var3, y3, true);
                    }
                    wweVarArr[i12] = new wwe(str4, dt4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !sm7.i(y3.t)) {
                        dt4Var2 = null;
                    }
                    StringBuilder l = h50.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    ct4 a = w(dt4Var2, y3, false).a();
                    a.m = str4;
                    wweVarArr[i12] = new wwe(sb, new dt4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = p(wweVarArr);
            evh.q(this.d0 == null ? 1 : i14);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.F();
        }
    }

    public final void C() {
        this.s.e();
        gn5 gn5Var = this.d;
        jj0 jj0Var = gn5Var.o;
        if (jj0Var != null) {
            throw jj0Var;
        }
        Uri uri = gn5Var.p;
        if (uri == null || !uri.equals(gn5Var.q)) {
            return;
        }
        gn5Var.g.j(gn5Var.p);
    }

    public final void D(wwe[] wweVarArr, int... iArr) {
        this.c0 = p(wweVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new r45(this.c, (byte) 24));
        this.X = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gh6
    public final void E(jh6 jh6Var, long j, long j2) {
        lj2 lj2Var = (lj2) jh6Var;
        this.O = null;
        if (lj2Var instanceof cn5) {
            cn5 cn5Var = (cn5) lj2Var;
            byte[] bArr = cn5Var.s;
            gn5 gn5Var = this.d;
            gn5Var.n = bArr;
            ae3 ae3Var = gn5Var.k;
            Uri uri = cn5Var.b.a;
            byte[] bArr2 = cn5Var.x;
            bArr2.getClass();
            tw4 tw4Var = (tw4) ae3Var.b;
            uri.getClass();
        }
        dh6 dh6Var = new dh6(lj2Var.a, lj2Var.b, j);
        cab cabVar = lj2Var.r;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.r.getClass();
        this.w.r(eh6Var, lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
        if (this.X) {
            this.c.p(this);
            return;
        }
        rh6 rh6Var = new rh6();
        rh6Var.a = this.j0;
        t(new sh6(rh6Var));
    }

    public final void F() {
        for (ho5 ho5Var : this.P) {
            ho5Var.G(this.l0);
        }
        this.l0 = false;
    }

    public final boolean G(long j, boolean z) {
        in5 in5Var;
        int i;
        boolean J;
        this.j0 = j;
        if (A()) {
            this.k0 = j;
            return true;
        }
        boolean z2 = this.d.r;
        ArrayList arrayList = this.H;
        if (z2) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                in5Var = (in5) arrayList.get(i2);
                if (in5Var.h == j) {
                    break;
                }
            }
        }
        in5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (0; i < length; i + 1) {
                ho5 ho5Var = this.P[i];
                if (in5Var != null) {
                    J = ho5Var.I(in5Var.g(i));
                } else {
                    long j2 = j();
                    J = ho5Var.J(j, j2 == Long.MIN_VALUE || j < j2);
                }
                i = (J || (!this.i0[i] && this.g0)) ? i + 1 : 0;
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        w37 w37Var = this.s;
        if (!w37Var.T()) {
            w37Var.d = null;
            F();
            return true;
        }
        if (this.W) {
            for (ho5 ho5Var2 : this.P) {
                ho5Var2.l();
            }
        }
        w37Var.v();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(long j) {
        boolean z;
        if (this.n0) {
            long j2 = this.o0;
            if (j2 != Long.MIN_VALUE && (j == Long.MIN_VALUE || j > j2)) {
                z = true;
                this.o0 = j;
                if (this.W) {
                    for (ho5 ho5Var : this.P) {
                        ho5Var.K(j);
                    }
                }
                if (z) {
                    return;
                }
                this.n0 = false;
                this.c.p(this);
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

    @Override // gh6
    public final void R(jh6 jh6Var, long j, long j2, int i) {
        lj2 lj2Var = (lj2) jh6Var;
        dh6 dh6Var = new dh6(lj2Var.a, lj2Var.b, j);
        if (i != 0) {
            cab cabVar = lj2Var.r;
            dh6Var.d = cabVar.c;
            dh6Var.e = cabVar.d;
            dh6Var.f = j2;
            dh6Var.g = cabVar.b;
        }
        this.w.v(new eh6(dh6Var), lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [ho5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [ho5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [axe] */
    /* JADX WARN: Type inference failed for: r5v4, types: [d1a, ho5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [es3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // yb4
    public final axe X0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            evh.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new ho5(this.e, this.h, this.n, this.N);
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
            ho5[] ho5VarArr = this.P;
            String str = t7f.a;
            ?? copyOf2 = Arrays.copyOf(ho5VarArr, ho5VarArr.length + 1);
            copyOf2[ho5VarArr.length] = r5;
            this.P = (ho5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.i0, i5);
            this.i0 = copyOf3;
            copyOf3[length] = z;
            this.g0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (z(i2) > z(this.U)) {
                this.V = length;
                this.U = i2;
            }
            this.h0 = Arrays.copyOf(this.h0, i5);
        }
        if (i2 != 5) {
            return r5;
        }
        go5 go5Var = this.T;
        if (go5Var != null) {
            return go5Var;
        }
        go5 go5Var2 = new go5(r5, this.x ? 1 : 0);
        this.T = go5Var2;
        return go5Var2;
    }

    @Override // c1a
    public final void a() {
        this.L.post(this.J);
    }

    @Override // kh6
    public final void c() {
        for (ho5 ho5Var : this.P) {
            ho5Var.G(true);
            yu3 yu3Var = ho5Var.h;
            if (yu3Var != null) {
                yu3Var.c(ho5Var.e);
                ho5Var.h = null;
                ho5Var.g = null;
            }
        }
    }

    public final void d() {
        evh.q(this.X);
        this.c0.getClass();
        this.d0.getClass();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(int i) {
        int i2 = i;
        while (true) {
            ArrayList arrayList = this.H;
            if (i2 >= arrayList.size()) {
                in5 in5Var = (in5) arrayList.get(i);
                for (int i3 = 0; i3 < this.P.length; i3++) {
                    if (this.P[i3].v() <= in5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((in5) arrayList.get(i2)).f0) {
                break;
            }
            i2++;
        }
    }

    @Override // oga
    public final boolean f() {
        return this.s.T();
    }

    @Override // gh6
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        lj2 lj2Var = (lj2) jh6Var;
        this.O = null;
        dh6 dh6Var = new dh6(lj2Var.a, lj2Var.b, j);
        cab cabVar = lj2Var.r;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.r.getClass();
        this.w.o(eh6Var, lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
        if (z) {
            return;
        }
        if (A() || this.Y == 0) {
            F();
        }
        if (this.Y > 0) {
            this.c.p(this);
        }
    }

    @Override // oga
    public final long j() {
        if (A()) {
            return this.k0;
        }
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    @Override // yb4
    public final void n0() {
        this.p0 = true;
        this.L.post(this.K);
    }

    public final xwe p(wwe[] wweVarArr) {
        for (int i = 0; i < wweVarArr.length; i++) {
            wwe wweVar = wweVarArr[i];
            dt4[] dt4VarArr = new dt4[wweVar.a];
            for (int i2 = 0; i2 < wweVar.a; i2++) {
                dt4 dt4Var = wweVar.d[i2];
                int v = this.h.v(dt4Var);
                ct4 a = dt4Var.a();
                a.W = v;
                dt4VarArr[i2] = new dt4(a);
            }
            wweVarArr[i] = new wwe(wweVar.b, dt4VarArr);
        }
        return new xwe(wweVarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013a  */
    @Override // gh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hh6 p0(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        bh6 bh6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        hh6 hh6Var;
        boolean a2;
        int i2;
        lj2 lj2Var = (lj2) jh6Var;
        gn5 gn5Var = this.d;
        hn5 hn5Var = gn5Var.h;
        boolean z3 = lj2Var instanceof in5;
        if (z3 && !((in5) lj2Var).h() && (iOException instanceof ap5) && ((i2 = ((ap5) iOException).c) == 410 || i2 == 404)) {
            return w37.x;
        }
        long j4 = lj2Var.r.b;
        dh6 dh6Var = new dh6(lj2Var.a, lj2Var.b, j);
        cab cabVar = lj2Var.r;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = j4;
        eh6 eh6Var = new eh6(dh6Var);
        t7f.n0(lj2Var.h);
        t7f.n0(lj2Var.n);
        ne neVar = new ne((Object) iOException, i, (byte) 7);
        boolean z4 = lj2Var instanceof in5;
        if (z4) {
            bh6Var = gn5Var.a(((in5) lj2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = gn5Var.s.length();
            boolean z5 = hn5Var != null && hn5Var.k;
            bh6Var = new bh6(z5, 1, 0, length, gn5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        ch6 e = k4i.e(bh6Var, neVar);
        if (e != null) {
            byte b = e.a;
            if (hn5Var == null || !hn5Var.k) {
                hn5Var = null;
            }
            int i3 = e.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (hn5Var != null) {
                    gn5Var.s.f();
                    a = hn5Var.a(j5);
                } else if (z4) {
                    ee3 ee3Var = gn5Var.g;
                    Uri uri = ((in5) lj2Var).y;
                    de3 de3Var = (de3) ee3Var.d.get(uri);
                    a = de3Var != null ? de3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    vce.b(emb.j(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = gn5Var.i.a(lj2Var.d);
                if (a3 != -1 && (u = gn5Var.s.u(a3)) != -1) {
                    a = gn5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long g = k4i.g(neVar);
                hh6Var = g != -9223372036854775807L ? new hh6(0, g) : w37.H;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.H;
                    evh.q(((in5) rh4.n(1, arrayList)) == lj2Var);
                    if (arrayList.isEmpty()) {
                        this.k0 = this.j0;
                    } else {
                        ((in5) pph.c(arrayList)).d0 = true;
                    }
                }
                hh6Var = w37.y;
            }
            hh6 hh6Var2 = hh6Var;
            a2 = hh6Var2.a();
            this.w.s(eh6Var, lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a2);
            if (!a2) {
                this.O = null;
            }
            if (z2) {
                if (!this.X) {
                    rh6 rh6Var = new rh6();
                    rh6Var.a = this.j0;
                    t(new sh6(rh6Var));
                    return hh6Var2;
                }
                this.c.p(this);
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
        this.w.s(eh6Var, lj2Var.c, this.b, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return hh6Var22;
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
    @Override // oga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(sh6 sh6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        sh6 sh6Var2;
        tw4 tw4Var;
        long j3;
        gn5 gn5Var;
        boolean z;
        Uri b;
        long j4;
        gn5 gn5Var2;
        in5 in5Var;
        long j5;
        cz czVar;
        boolean z2;
        byte[] bArr;
        w37 w37Var;
        boolean z3;
        byte[] bArr2;
        h93 h93Var;
        pn5 pn5Var;
        uo8 uo8Var;
        n93 n93Var;
        h93 h93Var2;
        boolean z4;
        js5 js5Var;
        z68 z68Var;
        h51 h51Var;
        aoe aoeVar;
        byte[] bArr3;
        h93 h93Var3;
        String str;
        de3 de3Var;
        fn5 f;
        boolean z5;
        lj2 lj2Var;
        boolean z6;
        long j6;
        de3 de3Var2;
        if (!this.n0) {
            w37 w37Var2 = this.s;
            if (!w37Var2.T() && !w37Var2.Q()) {
                if (A()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.k0;
                    for (ho5 ho5Var : this.P) {
                        ho5Var.t = this.k0;
                    }
                    list = list2;
                    j = max;
                } else {
                    in5 y = y();
                    boolean z7 = y.b0;
                    long j7 = y.h;
                    if (z7 && y.h()) {
                        long j8 = y.e0;
                        max = j8 != -9223372036854775807L ? j7 + j8 : -9223372036854775807L;
                    } else {
                        max = Math.max(this.j0, j7);
                    }
                    long j9 = this.j0;
                    boolean z8 = this.W;
                    List list3 = this.I;
                    if (z8) {
                        for (ho5 ho5Var2 : this.P) {
                            j9 = Math.max(j9, ho5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                cz czVar2 = this.y;
                czVar2.c = null;
                czVar2.b = false;
                czVar2.d = null;
                boolean z9 = this.X || !list.isEmpty();
                gn5 gn5Var3 = this.d;
                tw4 tw4Var2 = (tw4) gn5Var3.k.b;
                do5[] do5VarArr = gn5Var3.e;
                ee3 ee3Var = gn5Var3.g;
                in5 in5Var2 = list.isEmpty() ? null : (in5) pph.c(list);
                if (in5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    tw4Var = tw4Var2;
                    sh6Var2 = sh6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = gn5Var3.i.a(in5Var2.d);
                    sh6Var2 = sh6Var;
                    tw4Var = tw4Var2;
                }
                long j10 = sh6Var2.a;
                long j11 = max - j10;
                long j12 = gn5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (in5Var2 == null || gn5Var3.r) {
                    j3 = j13;
                    gn5Var = gn5Var3;
                } else {
                    gn5Var = gn5Var3;
                    j3 = j13;
                    long j14 = in5Var2.n - in5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                bt6[] b2 = gn5Var.b(in5Var2, max);
                if (a != -1) {
                    ra4 ra4Var = gn5Var.s;
                    if (ra4Var.a(ra4Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        in5 in5Var3 = in5Var2;
                        gn5Var.s.b(j10, j11, j3, list, b2);
                        int m = gn5Var.s.m();
                        boolean z10 = a == m;
                        b = do5VarArr[m].b();
                        hn5 hn5Var = gn5Var.h;
                        String str2 = (hn5Var == null && hn5Var.k) ? do5VarArr[m].d : null;
                        if (ee3Var.g(b)) {
                            czVar2.d = b;
                            gn5Var.q = b;
                            w37Var = w37Var2;
                            czVar = czVar2;
                        } else {
                            sn5 b3 = ee3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            gn5Var.r = b3.c;
                            gn5Var.t = b3.o ? j2 : (j16 + b3.u) - ee3Var.P;
                            long j17 = j16 - ee3Var.P;
                            tw4 tw4Var3 = tw4Var;
                            gn5 gn5Var4 = gn5Var;
                            Pair e = gn5Var4.e(in5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || in5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = gn5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = do5VarArr[a].b();
                                    b3 = ee3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - ee3Var.P;
                                    Pair e2 = gn5Var4.e(in5Var3, false, b3, j18, j15);
                                    in5Var = in5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    gn5Var2 = gn5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    dv5 dv5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = do5VarArr[a].b();
                                        de3Var = (de3) ee3Var.d.get(b4);
                                        if (de3Var != null) {
                                            HashMap hashMap = de3Var.b;
                                            evh.q(hashMap.containsKey(b4));
                                            ce3 ce3Var = (ce3) hashMap.get(b4);
                                            ce3Var.getClass();
                                            ce3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        gn5Var2.o = new jj0();
                                        w37Var = w37Var2;
                                        czVar = czVar2;
                                    } else {
                                        fn5 f2 = gn5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            czVar = czVar2;
                                            if (!b3.o) {
                                                czVar.d = b;
                                                gn5Var2.q = b;
                                            } else if (z9 || dv5Var.isEmpty()) {
                                                czVar.b = true;
                                            } else {
                                                f2 = new fn5((qn5) pph.c(dv5Var), (j5 + dv5Var.size()) - 1, -1);
                                            }
                                            w37Var = w37Var2;
                                        } else {
                                            czVar = czVar2;
                                        }
                                        boolean z13 = f2.d;
                                        qn5 qn5Var = f2.a;
                                        gn5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        pn5 pn5Var2 = qn5Var.b;
                                        long j19 = qn5Var.e;
                                        Uri d = (pn5Var2 == null || (str = pn5Var2.h) == null) ? null : m1i.d(str3, str);
                                        cn5 g = gn5Var2.g(d, m, true);
                                        czVar.c = g;
                                        if (g == null) {
                                            String str4 = qn5Var.h;
                                            Uri d2 = str4 == null ? null : m1i.d(str3, str4);
                                            cn5 g2 = gn5Var2.g(d2, m, false);
                                            czVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = qn5Var instanceof nn5 ? ((nn5) qn5Var).x || (f2.c == 0 && z12) : z12;
                                                if (in5Var == null) {
                                                    AtomicInteger atomicInteger = in5.g0;
                                                } else if (!b.equals(in5Var.y) || !in5Var.b0) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            zd3 zd3Var = gn5Var2.a;
                                                            h93 h93Var4 = gn5Var2.b;
                                                            dt4 dt4Var = gn5Var2.f[m];
                                                            List list4 = gn5Var2.j;
                                                            int o = gn5Var2.s.o();
                                                            Object r = gn5Var2.s.r();
                                                            boolean z15 = gn5Var2.m;
                                                            afe afeVar = gn5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) tw4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) tw4Var3.get(d);
                                                            uo8 uo8Var2 = gn5Var2.l;
                                                            AtomicInteger atomicInteger2 = in5.g0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = m1i.d(str3, qn5Var.a);
                                                            w37Var = w37Var2;
                                                            long j21 = qn5Var.r;
                                                            long j22 = qn5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            evh.l(d3, "The uri must be set.");
                                                            n93 n93Var2 = new n93(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = qn5Var.n;
                                                                str5.getClass();
                                                                bArr2 = in5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                h93Var = new ob(h93Var4, bArr, bArr2);
                                                            } else {
                                                                h93Var = h93Var4;
                                                            }
                                                            pn5Var = qn5Var.b;
                                                            if (pn5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = pn5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = in5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = m1i.d(str3, pn5Var.a);
                                                                uo8Var = uo8Var2;
                                                                long j23 = pn5Var.r;
                                                                long j24 = pn5Var.s;
                                                                evh.l(d4, "The uri must be set.");
                                                                n93 n93Var3 = new n93(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    h93Var3 = new ob(h93Var4, bArr4, bArr3);
                                                                } else {
                                                                    h93Var3 = h93Var4;
                                                                }
                                                                h93Var2 = h93Var3;
                                                                z4 = z17;
                                                                n93Var = n93Var3;
                                                            } else {
                                                                uo8Var = uo8Var2;
                                                                n93Var = null;
                                                                h93Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + qn5Var.c;
                                                            int i2 = b3.j + qn5Var.d;
                                                            if (in5Var == null) {
                                                                n93 n93Var4 = in5Var.K;
                                                                boolean z18 = n93Var == n93Var4 || (n93Var != null && n93Var4 != null && n93Var.a.equals(n93Var4.a) && n93Var.e == n93Var4.e);
                                                                boolean z19 = b.equals(in5Var.y) && in5Var.b0;
                                                                js5Var = in5Var.S;
                                                                z68Var = in5Var.T;
                                                                h51Var = (z18 && z19 && !in5Var.d0 && in5Var.x == i2) ? in5Var.W : null;
                                                            } else {
                                                                js5Var = new js5(null);
                                                                z68Var = new z68(10);
                                                                h51Var = null;
                                                            }
                                                            js5 js5Var2 = js5Var;
                                                            z68 z68Var2 = z68Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = qn5Var.w;
                                                            SparseArray sparseArray = (SparseArray) afeVar.b;
                                                            aoeVar = (aoe) sparseArray.get(i2);
                                                            if (aoeVar == null) {
                                                                aoeVar = new aoe(9223372036854775806L);
                                                                sparseArray.put(i2, aoeVar);
                                                            }
                                                            czVar.c = new in5(zd3Var, h93Var, n93Var2, dt4Var, z3, h93Var2, n93Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, aoeVar, qn5Var.f, h51Var, js5Var2, z68Var2, z2, z14, uo8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                zd3 zd3Var2 = gn5Var2.a;
                                                h93 h93Var42 = gn5Var2.b;
                                                dt4 dt4Var2 = gn5Var2.f[m];
                                                List list42 = gn5Var2.j;
                                                int o2 = gn5Var2.s.o();
                                                Object r2 = gn5Var2.s.r();
                                                boolean z152 = gn5Var2.m;
                                                afe afeVar2 = gn5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                uo8 uo8Var22 = gn5Var2.l;
                                                AtomicInteger atomicInteger22 = in5.g0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = m1i.d(str3, qn5Var.a);
                                                w37Var = w37Var2;
                                                long j212 = qn5Var.r;
                                                long j222 = qn5Var.s;
                                                if (!z13) {
                                                }
                                                evh.l(d32, "The uri must be set.");
                                                n93 n93Var22 = new n93(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                pn5Var = qn5Var.b;
                                                if (pn5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + qn5Var.c;
                                                int i22 = b3.j + qn5Var.d;
                                                if (in5Var == null) {
                                                }
                                                js5 js5Var22 = js5Var;
                                                z68 z68Var22 = z68Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = qn5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) afeVar2.b;
                                                aoeVar = (aoe) sparseArray2.get(i22);
                                                if (aoeVar == null) {
                                                }
                                                czVar.c = new in5(zd3Var2, h93Var, n93Var22, dt4Var2, z3, h93Var2, n93Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, aoeVar, qn5Var.f, h51Var, js5Var22, z68Var22, z2, z14, uo8Var, str2);
                                            }
                                        }
                                        w37Var = w37Var2;
                                    }
                                }
                            }
                            in5Var = in5Var3;
                            gn5Var2 = gn5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            dv5 dv5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = do5VarArr[a].b();
                                de3Var = (de3) ee3Var.d.get(b42);
                                if (de3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = czVar.b;
                        lj2Var = (lj2) czVar.c;
                        Uri uri = (Uri) czVar.d;
                        if (lj2Var != null) {
                            long j28 = this.o0;
                            if (j28 != Long.MIN_VALUE && lj2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (lj2Var == null) {
                                            if (uri == null || (de3Var2 = (de3) ((jn5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            de3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (lj2Var instanceof in5) {
                                            in5 in5Var4 = (in5) lj2Var;
                                            ArrayList arrayList = this.H;
                                            if (!arrayList.isEmpty()) {
                                                if (!y().h()) {
                                                    x(arrayList.size() - 1);
                                                }
                                                if (in5Var4.H && in5Var4.f0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((in5) arrayList.get(size)).h;
                                                        long j30 = in5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && e(size)) {
                                                            x(size);
                                                            in5Var4.f0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.s0 = in5Var4;
                                            this.Z = in5Var4.d;
                                            this.k0 = j2;
                                            arrayList.add(in5Var4);
                                            bv5 p = dv5.p();
                                            for (ho5 ho5Var3 : this.P) {
                                                p.c(Integer.valueOf(ho5Var3.z()));
                                            }
                                            oh9 g3 = p.g();
                                            in5Var4.X = this;
                                            in5Var4.c0 = g3;
                                            for (ho5 ho5Var4 : this.P) {
                                                ho5Var4.getClass();
                                                ho5Var4.F = in5Var4.w;
                                                if (in5Var4.f0) {
                                                    ho5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.O = lj2Var;
                                        w37Var.q0(lj2Var, this, this.r.f(lj2Var.c));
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
                in5 in5Var32 = in5Var2;
                gn5Var.s.b(j10, j11, j3, list, b2);
                int m2 = gn5Var.s.m();
                if (a == m2) {
                }
                b = do5VarArr[m2].b();
                hn5 hn5Var2 = gn5Var.h;
                if (hn5Var2 == null) {
                }
                if (ee3Var.g(b)) {
                }
                z5 = czVar.b;
                lj2Var = (lj2) czVar.c;
                Uri uri2 = (Uri) czVar.d;
                if (lj2Var != null) {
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

    @Override // oga
    public final long u() {
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.k0;
        }
        long j = this.j0;
        in5 y = y();
        if (!y.b0) {
            ArrayList arrayList = this.H;
            y = arrayList.size() > 1 ? (in5) h50.g(2, arrayList) : null;
        }
        if (y != null) {
            j = Math.max(j, y.n);
        }
        if (this.W) {
            for (ho5 ho5Var : this.P) {
                j = Math.max(j, ho5Var.s());
            }
        }
        return j;
    }

    @Override // oga
    public final void v(long j) {
        w37 w37Var = this.s;
        if (w37Var.Q() || A()) {
            return;
        }
        boolean T = w37Var.T();
        gn5 gn5Var = this.d;
        ArrayList arrayList = this.H;
        List list = this.I;
        if (T) {
            lj2 lj2Var = this.O;
            lj2Var.getClass();
            if (!(lj2Var instanceof in5) || e(arrayList.size() - 1)) {
                long j2 = this.o0;
                if (j2 == Long.MIN_VALUE || lj2Var.h < j2) {
                    if (!(gn5Var.o == null ? gn5Var.s.g(j, lj2Var, list) : false)) {
                        return;
                    }
                }
                w37Var.v();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && gn5Var.c((in5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            x(size);
        }
        int min = Math.min(arrayList.size(), (gn5Var.o != null || gn5Var.s.length() < 2) ? list.size() : gn5Var.s.k(j, list));
        if (this.o0 != Long.MIN_VALUE) {
            while (min > 0 && ((in5) arrayList.get(min - 1)).h >= this.o0) {
                min--;
                r2 = true;
            }
        }
        if (min < arrayList.size()) {
            x(min);
        }
        if (r2) {
            this.k0 = -9223372036854775807L;
            this.n0 = true;
        }
    }

    public final void x(int i) {
        ArrayList arrayList;
        evh.q(!this.s.T());
        while (true) {
            arrayList = this.H;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (e(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = y().n;
        in5 in5Var = (in5) arrayList.get(i);
        t7f.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(in5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, in5Var.h);
        } else {
            ((in5) pph.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.B(in5Var.h, this.U, j);
    }

    public final in5 y() {
        return (in5) h50.g(1, this.H);
    }

    @Override // yb4
    public final void Z0(f7a f7aVar) {
    }
}
