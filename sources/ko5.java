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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ko5 implements kh6, oh6, iia, zb4, v2a {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final ho5 J;
    public final ho5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public mj2 O;
    public jo5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public io5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public et4 Z;
    public final String a;
    public et4 a0;
    public final byte b;
    public boolean b0;
    public final be3 c;
    public b0f c0;
    public final in5 d;
    public Set d0;
    public final cl2 e;
    public int[] e0;
    public final et4 f;
    public int f0;
    public boolean g0;
    public final fv3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final cv3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final d8i r;
    public xu3 r0;
    public final d57 s;
    public kn5 s0;
    public final wq w;
    public final boolean x;
    public final cz y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [ho5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [ho5] */
    public ko5(String str, int i, be3 be3Var, in5 in5Var, Map map, cl2 cl2Var, long j, et4 et4Var, fv3 fv3Var, cv3 cv3Var, d8i d8iVar, wq wqVar, int i2, oj9 oj9Var) {
        this.a = str;
        this.b = i;
        this.c = be3Var;
        this.d = in5Var;
        this.N = map;
        this.e = cl2Var;
        this.f = et4Var;
        this.h = fv3Var;
        this.n = cv3Var;
        this.r = d8iVar;
        this.w = wqVar;
        this.x = i2;
        this.s = oj9Var != null ? new d57((Object) oj9Var, (byte) 5) : new d57("Loader:HlsSampleStreamWrapper");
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
        this.P = new jo5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) { // from class: ho5
            public final /* synthetic */ ko5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ko5 ko5Var = this.b;
                switch (b2) {
                    case 0:
                        ko5Var.B();
                        break;
                    default:
                        for (jo5 jo5Var : ko5Var.P) {
                            jo5Var.K(ko5Var.o0);
                        }
                        ko5Var.W = true;
                        ko5Var.B();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new Runnable(this) { // from class: ho5
            public final /* synthetic */ ko5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                ko5 ko5Var = this.b;
                switch (b22) {
                    case 0:
                        ko5Var.B();
                        break;
                    default:
                        for (jo5 jo5Var : ko5Var.P) {
                            jo5Var.K(ko5Var.o0);
                        }
                        ko5Var.W = true;
                        ko5Var.B();
                        break;
                }
            }
        };
        this.L = lbf.r(null);
        this.j0 = j;
        this.k0 = j;
        this.o0 = Long.MIN_VALUE;
    }

    public static fs3 o(int i, int i2) {
        tgg.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new fs3();
    }

    public static et4 w(et4 et4Var, et4 et4Var2, boolean z) {
        String b;
        if (et4Var == null) {
            return et4Var2;
        }
        String str = et4Var.l;
        String str2 = et4Var2.t;
        int h = xn7.h(str2);
        if (lbf.x(h, str) == 1) {
            b = lbf.y(h, str);
            str2 = xn7.d(b);
        } else {
            b = xn7.b(str, str2);
        }
        et4Var2.o = et4Var.o;
        et4Var2.p = et4Var.p;
        et4Var2.q = et4Var.q;
        et4Var2.r = et4Var.r;
        dt4 a = et4Var2.a();
        a.a = et4Var.a;
        a.b = et4Var.b;
        a.c = fv5.q(et4Var.c);
        a.d = et4Var.d;
        a.e = et4Var.e;
        a.f = et4Var.f;
        a.i = z ? et4Var.i : -1;
        a.j = z ? et4Var.j : -1;
        a.k = b;
        a.q = et4Var.q;
        a.o = et4Var.p;
        a.n = et4Var.o;
        a.p = et4Var.r;
        if (h == 2) {
            a.z = et4Var.A;
            a.A = et4Var.B;
            a.a(et4Var.F);
        }
        if (str2 != null) {
            a.s = xn7.n(str2);
        }
        int i = et4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        on7 on7Var = et4Var.m;
        if (on7Var != null) {
            on7 on7Var2 = et4Var2.m;
            if (on7Var2 != null) {
                on7Var = on7Var2.b(on7Var);
            }
            a.l = on7Var;
        }
        return new et4(a);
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
            for (jo5 jo5Var : this.P) {
                if (jo5Var.y() == null) {
                    return;
                }
            }
            b0f b0fVar = this.c0;
            if (b0fVar != null) {
                int i3 = b0fVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        jo5[] jo5VarArr = this.P;
                        if (i5 < jo5VarArr.length) {
                            et4 y = jo5VarArr[i5].y();
                            y.getClass();
                            et4 et4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = et4Var.t;
                            int h = xn7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == et4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == xn7.h(str2)) {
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
                    ((go5) obj).b();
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
                et4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (xn7.m(str3)) {
                    i9 = 2;
                } else if (!xn7.i(str3)) {
                    i9 = xn7.l(str3) ? 3 : -2;
                }
                if (z(i9) > z(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            a0f a0fVar = this.d.i;
            int i10 = a0fVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            a0f[] a0fVarArr = new a0f[length];
            int i12 = 0;
            while (i12 < length) {
                et4 y3 = this.P[i12].y();
                y3.getClass();
                et4 et4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    et4[] et4VarArr = new et4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        et4 et4Var3 = a0fVar.d[i13];
                        if (i8 == 1 && et4Var2 != null) {
                            et4Var3 = et4Var3.e(et4Var2);
                        }
                        et4VarArr[i13] = i10 == 1 ? y3.e(et4Var3) : w(et4Var3, y3, true);
                    }
                    a0fVarArr[i12] = new a0f(str4, et4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !xn7.i(y3.t)) {
                        et4Var2 = null;
                    }
                    StringBuilder l = h50.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    dt4 a = w(et4Var2, y3, false).a();
                    a.m = str4;
                    a0fVarArr[i12] = new a0f(sb, new et4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = p(a0fVarArr);
            wyh.q(this.d0 == null ? 1 : i14);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.F();
        }
    }

    public final void C() {
        this.s.e();
        in5 in5Var = this.d;
        jj0 jj0Var = in5Var.o;
        if (jj0Var != null) {
            throw jj0Var;
        }
        Uri uri = in5Var.p;
        if (uri == null || !uri.equals(in5Var.q)) {
            return;
        }
        in5Var.g.j(in5Var.p);
    }

    public final void D(a0f[] a0fVarArr, int... iArr) {
        this.c0 = p(a0fVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new s45(this.c, (byte) 24));
        this.X = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kh6
    public final void E(nh6 nh6Var, long j, long j2) {
        mj2 mj2Var = (mj2) nh6Var;
        this.O = null;
        if (mj2Var instanceof en5) {
            en5 en5Var = (en5) mj2Var;
            byte[] bArr = en5Var.s;
            in5 in5Var = this.d;
            in5Var.n = bArr;
            be3 be3Var = in5Var.k;
            Uri uri = en5Var.b.a;
            byte[] bArr2 = en5Var.x;
            bArr2.getClass();
            uw4 uw4Var = (uw4) be3Var.b;
            uri.getClass();
        }
        hh6 hh6Var = new hh6(mj2Var.a, mj2Var.b, j);
        vbb vbbVar = mj2Var.r;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        this.r.getClass();
        this.w.r(ih6Var, mj2Var.c, this.b, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n);
        if (this.X) {
            this.c.p(this);
            return;
        }
        vh6 vh6Var = new vh6();
        vh6Var.a = this.j0;
        t(new wh6(vh6Var));
    }

    public final void F() {
        for (jo5 jo5Var : this.P) {
            jo5Var.G(this.l0);
        }
        this.l0 = false;
    }

    public final boolean G(long j, boolean z) {
        kn5 kn5Var;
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
                kn5Var = (kn5) arrayList.get(i2);
                if (kn5Var.h == j) {
                    break;
                }
            }
        }
        kn5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (0; i < length; i + 1) {
                jo5 jo5Var = this.P[i];
                if (kn5Var != null) {
                    J = jo5Var.I(kn5Var.g(i));
                } else {
                    long j2 = j();
                    J = jo5Var.J(j, j2 == Long.MIN_VALUE || j < j2);
                }
                i = (J || (!this.i0[i] && this.g0)) ? i + 1 : 0;
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        d57 d57Var = this.s;
        if (!d57Var.T()) {
            d57Var.d = null;
            F();
            return true;
        }
        if (this.W) {
            for (jo5 jo5Var2 : this.P) {
                jo5Var2.l();
            }
        }
        d57Var.v();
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
                    for (jo5 jo5Var : this.P) {
                        jo5Var.K(j);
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

    @Override // kh6
    public final void R(nh6 nh6Var, long j, long j2, int i) {
        mj2 mj2Var = (mj2) nh6Var;
        hh6 hh6Var = new hh6(mj2Var.a, mj2Var.b, j);
        if (i != 0) {
            vbb vbbVar = mj2Var.r;
            hh6Var.d = vbbVar.c;
            hh6Var.e = vbbVar.d;
            hh6Var.f = j2;
            hh6Var.g = vbbVar.b;
        }
        this.w.v(new ih6(hh6Var), mj2Var.c, this.b, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [jo5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [jo5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [e0f] */
    /* JADX WARN: Type inference failed for: r5v4, types: [jo5, w2a] */
    /* JADX WARN: Type inference failed for: r5v6, types: [fs3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // zb4
    public final e0f Z0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            wyh.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new jo5(this.e, this.h, this.n, this.N);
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
            jo5[] jo5VarArr = this.P;
            String str = lbf.a;
            ?? copyOf2 = Arrays.copyOf(jo5VarArr, jo5VarArr.length + 1);
            copyOf2[jo5VarArr.length] = r5;
            this.P = (jo5[]) copyOf2;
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
        io5 io5Var = this.T;
        if (io5Var != null) {
            return io5Var;
        }
        io5 io5Var2 = new io5(r5, this.x ? 1 : 0);
        this.T = io5Var2;
        return io5Var2;
    }

    @Override // v2a
    public final void a() {
        this.L.post(this.J);
    }

    @Override // oh6
    public final void c() {
        for (jo5 jo5Var : this.P) {
            jo5Var.G(true);
            zu3 zu3Var = jo5Var.h;
            if (zu3Var != null) {
                zu3Var.c(jo5Var.e);
                jo5Var.h = null;
                jo5Var.g = null;
            }
        }
    }

    public final void d() {
        wyh.q(this.X);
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
                kn5 kn5Var = (kn5) arrayList.get(i);
                for (int i3 = 0; i3 < this.P.length; i3++) {
                    if (this.P[i3].v() <= kn5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((kn5) arrayList.get(i2)).f0) {
                break;
            }
            i2++;
        }
    }

    @Override // iia
    public final boolean f() {
        return this.s.T();
    }

    @Override // kh6
    public final void i(nh6 nh6Var, long j, long j2, boolean z) {
        mj2 mj2Var = (mj2) nh6Var;
        this.O = null;
        hh6 hh6Var = new hh6(mj2Var.a, mj2Var.b, j);
        vbb vbbVar = mj2Var.r;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        this.r.getClass();
        this.w.o(ih6Var, mj2Var.c, this.b, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n);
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

    @Override // iia
    public final long j() {
        if (A()) {
            return this.k0;
        }
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013a  */
    @Override // kh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lh6 o0(nh6 nh6Var, long j, long j2, IOException iOException, int i) {
        fh6 fh6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        lh6 lh6Var;
        boolean a2;
        int i2;
        mj2 mj2Var = (mj2) nh6Var;
        in5 in5Var = this.d;
        jn5 jn5Var = in5Var.h;
        boolean z3 = mj2Var instanceof kn5;
        if (z3 && !((kn5) mj2Var).h() && (iOException instanceof cp5) && ((i2 = ((cp5) iOException).c) == 410 || i2 == 404)) {
            return d57.x;
        }
        long j4 = mj2Var.r.b;
        hh6 hh6Var = new hh6(mj2Var.a, mj2Var.b, j);
        vbb vbbVar = mj2Var.r;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = j4;
        ih6 ih6Var = new ih6(hh6Var);
        lbf.n0(mj2Var.h);
        lbf.n0(mj2Var.n);
        ne neVar = new ne((Object) iOException, i, (byte) 7);
        boolean z4 = mj2Var instanceof kn5;
        if (z4) {
            fh6Var = in5Var.a(((kn5) mj2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = in5Var.s.length();
            boolean z5 = jn5Var != null && jn5Var.k;
            fh6Var = new fh6(z5, 1, 0, length, in5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        gh6 e = d8i.e(fh6Var, neVar);
        if (e != null) {
            byte b = e.a;
            if (jn5Var == null || !jn5Var.k) {
                jn5Var = null;
            }
            int i3 = e.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (jn5Var != null) {
                    in5Var.s.f();
                    a = jn5Var.a(j5);
                } else if (z4) {
                    fe3 fe3Var = in5Var.g;
                    Uri uri = ((kn5) mj2Var).y;
                    ee3 ee3Var = (ee3) fe3Var.d.get(uri);
                    a = ee3Var != null ? ee3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    rfe.b(mob.j(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = in5Var.i.a(mj2Var.d);
                if (a3 != -1 && (u = in5Var.s.u(a3)) != -1) {
                    a = in5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long g = d8i.g(neVar);
                lh6Var = g != -9223372036854775807L ? new lh6(0, g) : d57.H;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.H;
                    wyh.q(((kn5) sh4.n(1, arrayList)) == mj2Var);
                    if (arrayList.isEmpty()) {
                        this.k0 = this.j0;
                    } else {
                        ((kn5) gth.c(arrayList)).d0 = true;
                    }
                }
                lh6Var = d57.y;
            }
            lh6 lh6Var2 = lh6Var;
            a2 = lh6Var2.a();
            this.w.s(ih6Var, mj2Var.c, this.b, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n, iOException, !a2);
            if (!a2) {
                this.O = null;
            }
            if (z2) {
                if (!this.X) {
                    vh6 vh6Var = new vh6();
                    vh6Var.a = this.j0;
                    t(new wh6(vh6Var));
                    return lh6Var2;
                }
                this.c.p(this);
            }
            return lh6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        lh6 lh6Var22 = lh6Var;
        a2 = lh6Var22.a();
        this.w.s(ih6Var, mj2Var.c, this.b, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return lh6Var22;
    }

    public final b0f p(a0f[] a0fVarArr) {
        for (int i = 0; i < a0fVarArr.length; i++) {
            a0f a0fVar = a0fVarArr[i];
            et4[] et4VarArr = new et4[a0fVar.a];
            for (int i2 = 0; i2 < a0fVar.a; i2++) {
                et4 et4Var = a0fVar.d[i2];
                int v = this.h.v(et4Var);
                dt4 a = et4Var.a();
                a.W = v;
                et4VarArr[i2] = new et4(a);
            }
            a0fVarArr[i] = new a0f(a0fVar.b, et4VarArr);
        }
        return new b0f(a0fVarArr);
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
    @Override // iia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(wh6 wh6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        wh6 wh6Var2;
        uw4 uw4Var;
        long j3;
        in5 in5Var;
        boolean z;
        Uri b;
        long j4;
        in5 in5Var2;
        kn5 kn5Var;
        long j5;
        cz czVar;
        boolean z2;
        byte[] bArr;
        d57 d57Var;
        boolean z3;
        byte[] bArr2;
        i93 i93Var;
        rn5 rn5Var;
        mq8 mq8Var;
        o93 o93Var;
        i93 i93Var2;
        boolean z4;
        ls5 ls5Var;
        r88 r88Var;
        i51 i51Var;
        bre breVar;
        byte[] bArr3;
        i93 i93Var3;
        String str;
        ee3 ee3Var;
        hn5 f;
        boolean z5;
        mj2 mj2Var;
        boolean z6;
        long j6;
        ee3 ee3Var2;
        if (!this.n0) {
            d57 d57Var2 = this.s;
            if (!d57Var2.T() && !d57Var2.Q()) {
                if (A()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.k0;
                    for (jo5 jo5Var : this.P) {
                        jo5Var.t = this.k0;
                    }
                    list = list2;
                    j = max;
                } else {
                    kn5 y = y();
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
                        for (jo5 jo5Var2 : this.P) {
                            j9 = Math.max(j9, jo5Var2.t());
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
                in5 in5Var3 = this.d;
                uw4 uw4Var2 = (uw4) in5Var3.k.b;
                fo5[] fo5VarArr = in5Var3.e;
                fe3 fe3Var = in5Var3.g;
                kn5 kn5Var2 = list.isEmpty() ? null : (kn5) gth.c(list);
                if (kn5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    uw4Var = uw4Var2;
                    wh6Var2 = wh6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = in5Var3.i.a(kn5Var2.d);
                    wh6Var2 = wh6Var;
                    uw4Var = uw4Var2;
                }
                long j10 = wh6Var2.a;
                long j11 = max - j10;
                long j12 = in5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (kn5Var2 == null || in5Var3.r) {
                    j3 = j13;
                    in5Var = in5Var3;
                } else {
                    in5Var = in5Var3;
                    j3 = j13;
                    long j14 = kn5Var2.n - kn5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                iu6[] b2 = in5Var.b(kn5Var2, max);
                if (a != -1) {
                    sa4 sa4Var = in5Var.s;
                    if (sa4Var.a(sa4Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        kn5 kn5Var3 = kn5Var2;
                        in5Var.s.b(j10, j11, j3, list, b2);
                        int m = in5Var.s.m();
                        boolean z10 = a == m;
                        b = fo5VarArr[m].b();
                        jn5 jn5Var = in5Var.h;
                        String str2 = (jn5Var == null && jn5Var.k) ? fo5VarArr[m].d : null;
                        if (fe3Var.g(b)) {
                            czVar2.d = b;
                            in5Var.q = b;
                            d57Var = d57Var2;
                            czVar = czVar2;
                        } else {
                            un5 b3 = fe3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            in5Var.r = b3.c;
                            in5Var.t = b3.o ? j2 : (j16 + b3.u) - fe3Var.P;
                            long j17 = j16 - fe3Var.P;
                            uw4 uw4Var3 = uw4Var;
                            in5 in5Var4 = in5Var;
                            Pair e = in5Var4.e(kn5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || kn5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = in5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = fo5VarArr[a].b();
                                    b3 = fe3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - fe3Var.P;
                                    Pair e2 = in5Var4.e(kn5Var3, false, b3, j18, j15);
                                    kn5Var = kn5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    in5Var2 = in5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    fv5 fv5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = fo5VarArr[a].b();
                                        ee3Var = (ee3) fe3Var.d.get(b4);
                                        if (ee3Var != null) {
                                            HashMap hashMap = ee3Var.b;
                                            wyh.q(hashMap.containsKey(b4));
                                            de3 de3Var = (de3) hashMap.get(b4);
                                            de3Var.getClass();
                                            de3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        in5Var2.o = new jj0();
                                        d57Var = d57Var2;
                                        czVar = czVar2;
                                    } else {
                                        hn5 f2 = in5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            czVar = czVar2;
                                            if (!b3.o) {
                                                czVar.d = b;
                                                in5Var2.q = b;
                                            } else if (z9 || fv5Var.isEmpty()) {
                                                czVar.b = true;
                                            } else {
                                                f2 = new hn5((sn5) gth.c(fv5Var), (j5 + fv5Var.size()) - 1, -1);
                                            }
                                            d57Var = d57Var2;
                                        } else {
                                            czVar = czVar2;
                                        }
                                        boolean z13 = f2.d;
                                        sn5 sn5Var = f2.a;
                                        in5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        rn5 rn5Var2 = sn5Var.b;
                                        long j19 = sn5Var.e;
                                        Uri d = (rn5Var2 == null || (str = rn5Var2.h) == null) ? null : b5i.d(str3, str);
                                        en5 g = in5Var2.g(d, m, true);
                                        czVar.c = g;
                                        if (g == null) {
                                            String str4 = sn5Var.h;
                                            Uri d2 = str4 == null ? null : b5i.d(str3, str4);
                                            en5 g2 = in5Var2.g(d2, m, false);
                                            czVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = sn5Var instanceof pn5 ? ((pn5) sn5Var).x || (f2.c == 0 && z12) : z12;
                                                if (kn5Var == null) {
                                                    AtomicInteger atomicInteger = kn5.g0;
                                                } else if (!b.equals(kn5Var.y) || !kn5Var.b0) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            ae3 ae3Var = in5Var2.a;
                                                            i93 i93Var4 = in5Var2.b;
                                                            et4 et4Var = in5Var2.f[m];
                                                            List list4 = in5Var2.j;
                                                            int o = in5Var2.s.o();
                                                            Object r = in5Var2.s.r();
                                                            boolean z15 = in5Var2.m;
                                                            whe wheVar = in5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) uw4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) uw4Var3.get(d);
                                                            mq8 mq8Var2 = in5Var2.l;
                                                            AtomicInteger atomicInteger2 = kn5.g0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = b5i.d(str3, sn5Var.a);
                                                            d57Var = d57Var2;
                                                            long j21 = sn5Var.r;
                                                            long j22 = sn5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            wyh.l(d3, "The uri must be set.");
                                                            o93 o93Var2 = new o93(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = sn5Var.n;
                                                                str5.getClass();
                                                                bArr2 = kn5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                i93Var = new ob(i93Var4, bArr, bArr2);
                                                            } else {
                                                                i93Var = i93Var4;
                                                            }
                                                            rn5Var = sn5Var.b;
                                                            if (rn5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = rn5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = kn5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = b5i.d(str3, rn5Var.a);
                                                                mq8Var = mq8Var2;
                                                                long j23 = rn5Var.r;
                                                                long j24 = rn5Var.s;
                                                                wyh.l(d4, "The uri must be set.");
                                                                o93 o93Var3 = new o93(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    i93Var3 = new ob(i93Var4, bArr4, bArr3);
                                                                } else {
                                                                    i93Var3 = i93Var4;
                                                                }
                                                                i93Var2 = i93Var3;
                                                                z4 = z17;
                                                                o93Var = o93Var3;
                                                            } else {
                                                                mq8Var = mq8Var2;
                                                                o93Var = null;
                                                                i93Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + sn5Var.c;
                                                            int i2 = b3.j + sn5Var.d;
                                                            if (kn5Var == null) {
                                                                o93 o93Var4 = kn5Var.K;
                                                                boolean z18 = o93Var == o93Var4 || (o93Var != null && o93Var4 != null && o93Var.a.equals(o93Var4.a) && o93Var.e == o93Var4.e);
                                                                boolean z19 = b.equals(kn5Var.y) && kn5Var.b0;
                                                                ls5Var = kn5Var.S;
                                                                r88Var = kn5Var.T;
                                                                i51Var = (z18 && z19 && !kn5Var.d0 && kn5Var.x == i2) ? kn5Var.W : null;
                                                            } else {
                                                                ls5Var = new ls5(null);
                                                                r88Var = new r88(10);
                                                                i51Var = null;
                                                            }
                                                            ls5 ls5Var2 = ls5Var;
                                                            r88 r88Var2 = r88Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = sn5Var.w;
                                                            SparseArray sparseArray = (SparseArray) wheVar.b;
                                                            breVar = (bre) sparseArray.get(i2);
                                                            if (breVar == null) {
                                                                breVar = new bre(9223372036854775806L);
                                                                sparseArray.put(i2, breVar);
                                                            }
                                                            czVar.c = new kn5(ae3Var, i93Var, o93Var2, et4Var, z3, i93Var2, o93Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, breVar, sn5Var.f, i51Var, ls5Var2, r88Var2, z2, z14, mq8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                ae3 ae3Var2 = in5Var2.a;
                                                i93 i93Var42 = in5Var2.b;
                                                et4 et4Var2 = in5Var2.f[m];
                                                List list42 = in5Var2.j;
                                                int o2 = in5Var2.s.o();
                                                Object r2 = in5Var2.s.r();
                                                boolean z152 = in5Var2.m;
                                                whe wheVar2 = in5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                mq8 mq8Var22 = in5Var2.l;
                                                AtomicInteger atomicInteger22 = kn5.g0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = b5i.d(str3, sn5Var.a);
                                                d57Var = d57Var2;
                                                long j212 = sn5Var.r;
                                                long j222 = sn5Var.s;
                                                if (!z13) {
                                                }
                                                wyh.l(d32, "The uri must be set.");
                                                o93 o93Var22 = new o93(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                rn5Var = sn5Var.b;
                                                if (rn5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + sn5Var.c;
                                                int i22 = b3.j + sn5Var.d;
                                                if (kn5Var == null) {
                                                }
                                                ls5 ls5Var22 = ls5Var;
                                                r88 r88Var22 = r88Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = sn5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) wheVar2.b;
                                                breVar = (bre) sparseArray2.get(i22);
                                                if (breVar == null) {
                                                }
                                                czVar.c = new kn5(ae3Var2, i93Var, o93Var22, et4Var2, z3, i93Var2, o93Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, breVar, sn5Var.f, i51Var, ls5Var22, r88Var22, z2, z14, mq8Var, str2);
                                            }
                                        }
                                        d57Var = d57Var2;
                                    }
                                }
                            }
                            kn5Var = kn5Var3;
                            in5Var2 = in5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            fv5 fv5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = fo5VarArr[a].b();
                                ee3Var = (ee3) fe3Var.d.get(b42);
                                if (ee3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = czVar.b;
                        mj2Var = (mj2) czVar.c;
                        Uri uri = (Uri) czVar.d;
                        if (mj2Var != null) {
                            long j28 = this.o0;
                            if (j28 != Long.MIN_VALUE && mj2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (mj2Var == null) {
                                            if (uri == null || (ee3Var2 = (ee3) ((ln5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            ee3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (mj2Var instanceof kn5) {
                                            kn5 kn5Var4 = (kn5) mj2Var;
                                            ArrayList arrayList = this.H;
                                            if (!arrayList.isEmpty()) {
                                                if (!y().h()) {
                                                    x(arrayList.size() - 1);
                                                }
                                                if (kn5Var4.H && kn5Var4.f0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((kn5) arrayList.get(size)).h;
                                                        long j30 = kn5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && e(size)) {
                                                            x(size);
                                                            kn5Var4.f0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.s0 = kn5Var4;
                                            this.Z = kn5Var4.d;
                                            this.k0 = j2;
                                            arrayList.add(kn5Var4);
                                            dv5 p = fv5.p();
                                            for (jo5 jo5Var3 : this.P) {
                                                p.c(Integer.valueOf(jo5Var3.z()));
                                            }
                                            gj9 g3 = p.g();
                                            kn5Var4.X = this;
                                            kn5Var4.c0 = g3;
                                            for (jo5 jo5Var4 : this.P) {
                                                jo5Var4.getClass();
                                                jo5Var4.F = kn5Var4.w;
                                                if (kn5Var4.f0) {
                                                    jo5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.O = mj2Var;
                                        d57Var.q0(mj2Var, this, this.r.f(mj2Var.c));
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
                kn5 kn5Var32 = kn5Var2;
                in5Var.s.b(j10, j11, j3, list, b2);
                int m2 = in5Var.s.m();
                if (a == m2) {
                }
                b = fo5VarArr[m2].b();
                jn5 jn5Var2 = in5Var.h;
                if (jn5Var2 == null) {
                }
                if (fe3Var.g(b)) {
                }
                z5 = czVar.b;
                mj2Var = (mj2) czVar.c;
                Uri uri2 = (Uri) czVar.d;
                if (mj2Var != null) {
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

    @Override // iia
    public final long u() {
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.k0;
        }
        long j = this.j0;
        kn5 y = y();
        if (!y.b0) {
            ArrayList arrayList = this.H;
            y = arrayList.size() > 1 ? (kn5) h50.g(2, arrayList) : null;
        }
        if (y != null) {
            j = Math.max(j, y.n);
        }
        if (this.W) {
            for (jo5 jo5Var : this.P) {
                j = Math.max(j, jo5Var.s());
            }
        }
        return j;
    }

    @Override // iia
    public final void v(long j) {
        d57 d57Var = this.s;
        if (d57Var.Q() || A()) {
            return;
        }
        boolean T = d57Var.T();
        in5 in5Var = this.d;
        ArrayList arrayList = this.H;
        List list = this.I;
        if (T) {
            mj2 mj2Var = this.O;
            mj2Var.getClass();
            if (!(mj2Var instanceof kn5) || e(arrayList.size() - 1)) {
                long j2 = this.o0;
                if (j2 == Long.MIN_VALUE || mj2Var.h < j2) {
                    if (!(in5Var.o == null ? in5Var.s.g(j, mj2Var, list) : false)) {
                        return;
                    }
                }
                d57Var.v();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && in5Var.c((kn5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            x(size);
        }
        int min = Math.min(arrayList.size(), (in5Var.o != null || in5Var.s.length() < 2) ? list.size() : in5Var.s.k(j, list));
        if (this.o0 != Long.MIN_VALUE) {
            while (min > 0 && ((kn5) arrayList.get(min - 1)).h >= this.o0) {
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
        wyh.q(!this.s.T());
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
        kn5 kn5Var = (kn5) arrayList.get(i);
        lbf.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(kn5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, kn5Var.h);
        } else {
            ((kn5) gth.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.B(kn5Var.h, this.U, j);
    }

    public final kn5 y() {
        return (kn5) h50.g(1, this.H);
    }

    @Override // zb4
    public final void z0() {
        this.p0 = true;
        this.L.post(this.K);
    }

    @Override // zb4
    public final void h1(b9a b9aVar) {
    }
}
