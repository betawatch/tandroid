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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fo5 implements eh6, ih6, jha, eb4, v1a {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final co5 G;
    public final co5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public bk2 L;
    public eo5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public do5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public is4 W;
    public is4 X;
    public boolean Y;
    public ccc Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final xl4 c;
    public int c0;
    public final dn5 d;
    public boolean d0;
    public final w37 e;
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
    public fn5 p0;
    public final aif r;
    public final w37 s;
    public final kq w;
    public final boolean x;
    public final oy y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [co5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [co5] */
    public fo5(String str, int i, xl4 xl4Var, dn5 dn5Var, Map map, w37 w37Var, long j, is4 is4Var, pu3 pu3Var, mu3 mu3Var, aif aifVar, kq kqVar, int i2, ri9 ri9Var) {
        this.a = str;
        this.b = i;
        this.c = xl4Var;
        this.d = dn5Var;
        this.K = map;
        this.e = w37Var;
        this.f = is4Var;
        this.h = pu3Var;
        this.n = mu3Var;
        this.r = aifVar;
        this.w = kqVar;
        this.x = i2;
        this.s = ri9Var != null ? new w37((Object) ri9Var, (byte) 5) : new w37("Loader:HlsSampleStreamWrapper");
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
        this.M = new eo5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: co5
            public final /* synthetic */ fo5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                fo5 fo5Var = this.b;
                switch (b2) {
                    case 0:
                        fo5Var.E();
                        break;
                    default:
                        for (eo5 eo5Var : fo5Var.M) {
                            eo5Var.K(fo5Var.l0);
                        }
                        fo5Var.T = true;
                        fo5Var.E();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: co5
            public final /* synthetic */ fo5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                fo5 fo5Var = this.b;
                switch (b22) {
                    case 0:
                        fo5Var.E();
                        break;
                    default:
                        for (eo5 eo5Var : fo5Var.M) {
                            eo5Var.K(fo5Var.l0);
                        }
                        fo5Var.T = true;
                        fo5Var.E();
                        break;
                }
            }
        };
        this.I = pmc.q(null);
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
        lqd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new pr3();
    }

    public static is4 x(is4 is4Var, is4 is4Var2, boolean z) {
        String b;
        if (is4Var == null) {
            return is4Var2;
        }
        String str = is4Var.l;
        String str2 = is4Var2.t;
        int h = um7.h(str2);
        if (pmc.v(h, str) == 1) {
            b = pmc.w(h, str);
            str2 = um7.d(b);
        } else {
            b = um7.b(str, str2);
        }
        is4Var2.o = is4Var.o;
        is4Var2.p = is4Var.p;
        is4Var2.q = is4Var.q;
        is4Var2.r = is4Var.r;
        hs4 a = is4Var2.a();
        a.a = is4Var.a;
        a.b = is4Var.b;
        a.c = zu5.q(is4Var.c);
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
            a.s = um7.n(str2);
        }
        int i = is4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        lm7 lm7Var = is4Var.m;
        if (lm7Var != null) {
            lm7 lm7Var2 = is4Var2.m;
            if (lm7Var2 != null) {
                lm7Var = lm7Var2.b(lm7Var);
            }
            a.l = lm7Var;
        }
        return new is4(a);
    }

    public final fn5 A() {
        return (fn5) o40.h(1, this.E);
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
            for (eo5 eo5Var : this.M) {
                if (eo5Var.y() == null) {
                    return;
                }
            }
            ccc cccVar = this.Z;
            if (cccVar != null) {
                int i3 = cccVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        eo5[] eo5VarArr = this.M;
                        if (i5 < eo5VarArr.length) {
                            is4 y = eo5VarArr[i5].y();
                            y.getClass();
                            is4 is4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = is4Var.t;
                            int h = um7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == is4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == um7.h(str2)) {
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
                    ((bo5) obj).c();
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
                if (um7.m(str3)) {
                    i9 = 2;
                } else if (!um7.i(str3)) {
                    i9 = um7.l(str3) ? 3 : -2;
                }
                if (B(i9) > B(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            bcc bccVar = this.d.i;
            int i10 = bccVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            bcc[] bccVarArr = new bcc[length];
            int i12 = 0;
            while (i12 < length) {
                is4 y3 = this.M[i12].y();
                y3.getClass();
                is4 is4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    is4[] is4VarArr = new is4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        is4 is4Var3 = bccVar.d[i13];
                        if (i8 == 1 && is4Var2 != null) {
                            is4Var3 = is4Var3.d(is4Var2);
                        }
                        is4VarArr[i13] = i10 == 1 ? y3.d(is4Var3) : x(is4Var3, y3, true);
                    }
                    bccVarArr[i12] = new bcc(str4, is4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !um7.i(y3.t)) {
                        is4Var2 = null;
                    }
                    StringBuilder m = o40.m(str4, ":muxed:");
                    m.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = m.toString();
                    i = 0;
                    hs4 a = x(is4Var2, y3, false).a();
                    a.m = str4;
                    bccVarArr[i12] = new bcc(sb, new is4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = t(bccVarArr);
            m7f.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.w();
        }
    }

    public final void F() {
        this.s.b();
        dn5 dn5Var = this.d;
        ti0 ti0Var = dn5Var.o;
        if (ti0Var != null) {
            throw ti0Var;
        }
        Uri uri = dn5Var.p;
        if (uri == null || !uri.equals(dn5Var.q)) {
            return;
        }
        dn5Var.g.j(dn5Var.p);
    }

    public final void G(bcc[] bccVarArr, int... iArr) {
        this.Z = t(bccVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new xb5(this.c, (byte) 15));
        this.U = true;
    }

    public final void H() {
        for (eo5 eo5Var : this.M) {
            eo5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean I(long j, boolean z) {
        fn5 fn5Var;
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
                fn5Var = (fn5) arrayList.get(i2);
                if (fn5Var.h == j) {
                    break;
                }
            }
        }
        fn5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                eo5 eo5Var = this.M[i];
                if (fn5Var != null) {
                    J = eo5Var.I(fn5Var.g(i));
                } else {
                    long g = g();
                    J = eo5Var.J(j, g == Long.MIN_VALUE || j < g);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        w37 w37Var = this.s;
        if (!w37Var.Y()) {
            w37Var.d = null;
            H();
            return true;
        }
        if (this.T) {
            for (eo5 eo5Var2 : this.M) {
                eo5Var2.l();
            }
        }
        w37Var.s();
        return true;
    }

    @Override // v1a
    public final void a() {
        this.I.post(this.G);
    }

    public final void b() {
        m7f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override // ih6
    public final void c() {
        for (eo5 eo5Var : this.M) {
            eo5Var.G(true);
            ju3 ju3Var = eo5Var.h;
            if (ju3Var != null) {
                ju3Var.c(eo5Var.e);
                eo5Var.h = null;
                eo5Var.g = null;
            }
        }
    }

    @Override // jha
    public final boolean d() {
        return this.s.Y();
    }

    @Override // jha
    public final long g() {
        if (D()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return A().n;
    }

    @Override // eh6
    public final void i(hh6 hh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) hh6Var;
        this.L = null;
        bh6 bh6Var = new bh6(bk2Var.a, bk2Var.b, j);
        ybb ybbVar = bk2Var.r;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        this.r.getClass();
        this.w.o(ch6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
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
                fn5 fn5Var = (fn5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= fn5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((fn5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // eh6
    public final void l(hh6 hh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) hh6Var;
        this.L = null;
        if (bk2Var instanceof zm5) {
            zm5 zm5Var = (zm5) bk2Var;
            byte[] bArr = zm5Var.s;
            dn5 dn5Var = this.d;
            dn5Var.n = bArr;
            w64 w64Var = dn5Var.k;
            Uri uri = zm5Var.b.a;
            byte[] bArr2 = zm5Var.x;
            bArr2.getClass();
            qv4 qv4Var = (qv4) w64Var.a;
            uri.getClass();
        }
        bh6 bh6Var = new bh6(bk2Var.a, bk2Var.b, j);
        ybb ybbVar = bk2Var.r;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        this.r.getClass();
        this.w.q(ch6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (this.U) {
            this.c.c(this);
            return;
        }
        ph6 ph6Var = new ph6();
        ph6Var.a = this.g0;
        u(new qh6(ph6Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [eo5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [eo5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [fcc] */
    /* JADX WARN: Type inference failed for: r5v4, types: [eo5, w1a] */
    /* JADX WARN: Type inference failed for: r5v6, types: [pr3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // eb4
    public final fcc m0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            m7f.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new eo5(this.e, this.h, this.n, this.K);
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
            eo5[] eo5VarArr = this.M;
            String str = pmc.a;
            ?? copyOf2 = Arrays.copyOf(eo5VarArr, eo5VarArr.length + 1);
            copyOf2[eo5VarArr.length] = r5;
            this.M = (eo5[]) copyOf2;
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
        do5 do5Var = this.Q;
        if (do5Var != null) {
            return do5Var;
        }
        do5 do5Var2 = new do5(r5, this.x ? 1 : 0);
        this.Q = do5Var2;
        return do5Var2;
    }

    @Override // eh6
    public final void r(hh6 hh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) hh6Var;
        bh6 bh6Var = new bh6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            ybb ybbVar = bk2Var.r;
            bh6Var.d = ybbVar.c;
            bh6Var.e = ybbVar.d;
            bh6Var.f = j2;
            bh6Var.g = ybbVar.b;
        }
        this.w.u(new ch6(bh6Var), bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
    }

    public final ccc t(bcc[] bccVarArr) {
        for (int i = 0; i < bccVarArr.length; i++) {
            bcc bccVar = bccVarArr[i];
            is4[] is4VarArr = new is4[bccVar.a];
            for (int i2 = 0; i2 < bccVar.a; i2++) {
                is4 is4Var = bccVar.d[i2];
                int o = this.h.o(is4Var);
                hs4 a = is4Var.a();
                a.W = o;
                is4VarArr[i2] = new is4(a);
            }
            bccVarArr[i] = new bcc(bccVar.b, is4VarArr);
        }
        return new ccc(bccVarArr);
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
    @Override // jha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(qh6 qh6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        qh6 qh6Var2;
        qv4 qv4Var;
        long j3;
        dn5 dn5Var;
        boolean z;
        Uri b;
        long j4;
        dn5 dn5Var2;
        fn5 fn5Var;
        long j5;
        oy oyVar;
        boolean z2;
        byte[] bArr;
        w37 w37Var;
        boolean z3;
        byte[] bArr2;
        ca3 ca3Var;
        mn5 mn5Var;
        dp8 dp8Var;
        ia3 ia3Var;
        ca3 ca3Var2;
        boolean z4;
        gs5 gs5Var;
        t68 t68Var;
        z41 z41Var;
        e3c e3cVar;
        byte[] bArr3;
        ca3 ca3Var3;
        String str;
        he3 he3Var;
        cn5 f;
        boolean z5;
        bk2 bk2Var;
        boolean z6;
        long j6;
        he3 he3Var2;
        if (!this.k0) {
            w37 w37Var2 = this.s;
            if (!w37Var2.Y() && !w37Var2.T()) {
                if (D()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (eo5 eo5Var : this.M) {
                        eo5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    fn5 A = A();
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
                        for (eo5 eo5Var2 : this.M) {
                            j9 = Math.max(j9, eo5Var2.t());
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
                dn5 dn5Var3 = this.d;
                qv4 qv4Var2 = (qv4) dn5Var3.k.a;
                ao5[] ao5VarArr = dn5Var3.e;
                ie3 ie3Var = dn5Var3.g;
                fn5 fn5Var2 = list.isEmpty() ? null : (fn5) n1f.b(list);
                if (fn5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    qv4Var = qv4Var2;
                    qh6Var2 = qh6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = dn5Var3.i.a(fn5Var2.d);
                    qh6Var2 = qh6Var;
                    qv4Var = qv4Var2;
                }
                long j10 = qh6Var2.a;
                long j11 = max - j10;
                long j12 = dn5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (fn5Var2 == null || dn5Var3.r) {
                    j3 = j13;
                    dn5Var = dn5Var3;
                } else {
                    dn5Var = dn5Var3;
                    j3 = j13;
                    long j14 = fn5Var2.n - fn5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                zs6[] b2 = dn5Var.b(fn5Var2, max);
                if (a != -1) {
                    da4 da4Var = dn5Var.s;
                    if (da4Var.a(da4Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        fn5 fn5Var3 = fn5Var2;
                        dn5Var.s.b(j10, j11, j3, list, b2);
                        int m = dn5Var.s.m();
                        boolean z10 = a == m;
                        b = ao5VarArr[m].b();
                        en5 en5Var = dn5Var.h;
                        String str2 = (en5Var == null && en5Var.k) ? ao5VarArr[m].d : null;
                        if (ie3Var.g(b)) {
                            oyVar2.d = b;
                            dn5Var.q = b;
                            w37Var = w37Var2;
                            oyVar = oyVar2;
                        } else {
                            pn5 b3 = ie3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            dn5Var.r = b3.c;
                            dn5Var.t = b3.o ? j2 : (j16 + b3.u) - ie3Var.M;
                            long j17 = j16 - ie3Var.M;
                            qv4 qv4Var3 = qv4Var;
                            dn5 dn5Var4 = dn5Var;
                            Pair e = dn5Var4.e(fn5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || fn5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = dn5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = ao5VarArr[a].b();
                                    b3 = ie3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - ie3Var.M;
                                    Pair e2 = dn5Var4.e(fn5Var3, false, b3, j18, j15);
                                    fn5Var = fn5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    dn5Var2 = dn5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    zu5 zu5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = ao5VarArr[a].b();
                                        he3Var = (he3) ie3Var.d.get(b4);
                                        if (he3Var != null) {
                                            HashMap hashMap = he3Var.b;
                                            m7f.p(hashMap.containsKey(b4));
                                            ge3 ge3Var = (ge3) hashMap.get(b4);
                                            ge3Var.getClass();
                                            ge3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        dn5Var2.o = new ti0();
                                        w37Var = w37Var2;
                                        oyVar = oyVar2;
                                    } else {
                                        cn5 f2 = dn5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            oyVar = oyVar2;
                                            if (!b3.o) {
                                                oyVar.d = b;
                                                dn5Var2.q = b;
                                            } else if (z9 || zu5Var.isEmpty()) {
                                                oyVar.b = true;
                                            } else {
                                                f2 = new cn5((nn5) n1f.b(zu5Var), (j5 + zu5Var.size()) - 1, -1);
                                            }
                                            w37Var = w37Var2;
                                        } else {
                                            oyVar = oyVar2;
                                        }
                                        boolean z13 = f2.d;
                                        nn5 nn5Var = f2.a;
                                        dn5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        mn5 mn5Var2 = nn5Var.b;
                                        long j19 = nn5Var.e;
                                        Uri d = (mn5Var2 == null || (str = mn5Var2.h) == null) ? null : qdf.d(str3, str);
                                        zm5 g = dn5Var2.g(d, m, true);
                                        oyVar.c = g;
                                        if (g == null) {
                                            String str4 = nn5Var.h;
                                            Uri d2 = str4 == null ? null : qdf.d(str3, str4);
                                            zm5 g2 = dn5Var2.g(d2, m, false);
                                            oyVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = nn5Var instanceof kn5 ? ((kn5) nn5Var).x || (f2.c == 0 && z12) : z12;
                                                if (fn5Var == null) {
                                                    AtomicInteger atomicInteger = fn5.d0;
                                                } else if (!b.equals(fn5Var.y) || !fn5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            ee3 ee3Var = dn5Var2.a;
                                                            ca3 ca3Var4 = dn5Var2.b;
                                                            is4 is4Var = dn5Var2.f[m];
                                                            List list4 = dn5Var2.j;
                                                            int o = dn5Var2.s.o();
                                                            Object r = dn5Var2.s.r();
                                                            boolean z15 = dn5Var2.m;
                                                            lx8 lx8Var = dn5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) qv4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) qv4Var3.get(d);
                                                            dp8 dp8Var2 = dn5Var2.l;
                                                            AtomicInteger atomicInteger2 = fn5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = qdf.d(str3, nn5Var.a);
                                                            w37Var = w37Var2;
                                                            long j21 = nn5Var.r;
                                                            long j22 = nn5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            m7f.l(d3, "The uri must be set.");
                                                            ia3 ia3Var2 = new ia3(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = nn5Var.n;
                                                                str5.getClass();
                                                                bArr2 = fn5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                ca3Var = new qb(ca3Var4, bArr, bArr2);
                                                            } else {
                                                                ca3Var = ca3Var4;
                                                            }
                                                            mn5Var = nn5Var.b;
                                                            if (mn5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = mn5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = fn5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = qdf.d(str3, mn5Var.a);
                                                                dp8Var = dp8Var2;
                                                                long j23 = mn5Var.r;
                                                                long j24 = mn5Var.s;
                                                                m7f.l(d4, "The uri must be set.");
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
                                                                dp8Var = dp8Var2;
                                                                ia3Var = null;
                                                                ca3Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + nn5Var.c;
                                                            int i2 = b3.j + nn5Var.d;
                                                            if (fn5Var == null) {
                                                                ia3 ia3Var4 = fn5Var.H;
                                                                boolean z18 = ia3Var == ia3Var4 || (ia3Var != null && ia3Var4 != null && ia3Var.a.equals(ia3Var4.a) && ia3Var.e == ia3Var4.e);
                                                                boolean z19 = b.equals(fn5Var.y) && fn5Var.Y;
                                                                gs5Var = fn5Var.P;
                                                                t68Var = fn5Var.Q;
                                                                z41Var = (z18 && z19 && !fn5Var.a0 && fn5Var.x == i2) ? fn5Var.T : null;
                                                            } else {
                                                                gs5Var = new gs5(null);
                                                                t68Var = new t68(10);
                                                                z41Var = null;
                                                            }
                                                            gs5 gs5Var2 = gs5Var;
                                                            t68 t68Var2 = t68Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = nn5Var.w;
                                                            SparseArray sparseArray = (SparseArray) lx8Var.b;
                                                            e3cVar = (e3c) sparseArray.get(i2);
                                                            if (e3cVar == null) {
                                                                e3cVar = new e3c(9223372036854775806L);
                                                                sparseArray.put(i2, e3cVar);
                                                            }
                                                            oyVar.c = new fn5(ee3Var, ca3Var, ia3Var2, is4Var, z3, ca3Var2, ia3Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, e3cVar, nn5Var.f, z41Var, gs5Var2, t68Var2, z2, z14, dp8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                ee3 ee3Var2 = dn5Var2.a;
                                                ca3 ca3Var42 = dn5Var2.b;
                                                is4 is4Var2 = dn5Var2.f[m];
                                                List list42 = dn5Var2.j;
                                                int o2 = dn5Var2.s.o();
                                                Object r2 = dn5Var2.s.r();
                                                boolean z152 = dn5Var2.m;
                                                lx8 lx8Var2 = dn5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                dp8 dp8Var22 = dn5Var2.l;
                                                AtomicInteger atomicInteger22 = fn5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = qdf.d(str3, nn5Var.a);
                                                w37Var = w37Var2;
                                                long j212 = nn5Var.r;
                                                long j222 = nn5Var.s;
                                                if (!z13) {
                                                }
                                                m7f.l(d32, "The uri must be set.");
                                                ia3 ia3Var22 = new ia3(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                mn5Var = nn5Var.b;
                                                if (mn5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + nn5Var.c;
                                                int i22 = b3.j + nn5Var.d;
                                                if (fn5Var == null) {
                                                }
                                                gs5 gs5Var22 = gs5Var;
                                                t68 t68Var22 = t68Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = nn5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) lx8Var2.b;
                                                e3cVar = (e3c) sparseArray2.get(i22);
                                                if (e3cVar == null) {
                                                }
                                                oyVar.c = new fn5(ee3Var2, ca3Var, ia3Var22, is4Var2, z3, ca3Var2, ia3Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, e3cVar, nn5Var.f, z41Var, gs5Var22, t68Var22, z2, z14, dp8Var, str2);
                                            }
                                        }
                                        w37Var = w37Var2;
                                    }
                                }
                            }
                            fn5Var = fn5Var3;
                            dn5Var2 = dn5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            zu5 zu5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = ao5VarArr[a].b();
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
                                            if (uri == null || (he3Var2 = (he3) ((gn5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            he3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (bk2Var instanceof fn5) {
                                            fn5 fn5Var4 = (fn5) bk2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!A().h()) {
                                                    y(arrayList.size() - 1);
                                                }
                                                if (fn5Var4.E && fn5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((fn5) arrayList.get(size)).h;
                                                        long j30 = fn5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && j(size)) {
                                                            y(size);
                                                            fn5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = fn5Var4;
                                            this.W = fn5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(fn5Var4);
                                            wu5 p = zu5.p();
                                            for (eo5 eo5Var3 : this.M) {
                                                p.c(Integer.valueOf(eo5Var3.z()));
                                            }
                                            ji9 f3 = p.f();
                                            fn5Var4.U = this;
                                            fn5Var4.Z = f3;
                                            for (eo5 eo5Var4 : this.M) {
                                                eo5Var4.getClass();
                                                eo5Var4.F = fn5Var4.w;
                                                if (fn5Var4.c0) {
                                                    eo5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = bk2Var;
                                        w37Var.s0(bk2Var, this, this.r.v3(bk2Var.c));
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
                fn5 fn5Var32 = fn5Var2;
                dn5Var.s.b(j10, j11, j3, list, b2);
                int m2 = dn5Var.s.m();
                if (a == m2) {
                }
                b = ao5VarArr[m2].b();
                en5 en5Var2 = dn5Var.h;
                if (en5Var2 == null) {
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

    @Override // jha
    public final long v() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (D()) {
            return this.h0;
        }
        long j = this.g0;
        fn5 A = A();
        if (!A.Y) {
            ArrayList arrayList = this.E;
            A = arrayList.size() > 1 ? (fn5) o40.h(2, arrayList) : null;
        }
        if (A != null) {
            j = Math.max(j, A.n);
        }
        if (this.T) {
            for (eo5 eo5Var : this.M) {
                j = Math.max(j, eo5Var.s());
            }
        }
        return j;
    }

    @Override // jha
    public final void w(long j) {
        w37 w37Var = this.s;
        if (w37Var.T() || D()) {
            return;
        }
        boolean Y = w37Var.Y();
        dn5 dn5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (Y) {
            bk2 bk2Var = this.L;
            bk2Var.getClass();
            if (!(bk2Var instanceof fn5) || j(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || bk2Var.h < j2) {
                    if (!(dn5Var.o == null ? dn5Var.s.g(j, bk2Var, list) : false)) {
                        return;
                    }
                }
                w37Var.s();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && dn5Var.c((fn5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            y(size);
        }
        int min = Math.min(arrayList.size(), (dn5Var.o != null || dn5Var.s.length() < 2) ? list.size() : dn5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((fn5) arrayList.get(min - 1)).h >= this.l0) {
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
        m7f.p(!this.s.Y());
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
        fn5 fn5Var = (fn5) arrayList.get(i);
        pmc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(fn5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, fn5Var.h);
        } else {
            ((fn5) n1f.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.A(fn5Var.h, this.R, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // eh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fh6 z(hh6 hh6Var, long j, long j2, IOException iOException, int i) {
        zg6 zg6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        fh6 fh6Var;
        boolean a2;
        int i2;
        bk2 bk2Var = (bk2) hh6Var;
        dn5 dn5Var = this.d;
        en5 en5Var = dn5Var.h;
        boolean z3 = bk2Var instanceof fn5;
        if (z3 && !((fn5) bk2Var).h() && (iOException instanceof xo5) && ((i2 = ((xo5) iOException).c) == 410 || i2 == 404)) {
            return w37.x;
        }
        long j4 = bk2Var.r.b;
        bh6 bh6Var = new bh6(bk2Var.a, bk2Var.b, j);
        ybb ybbVar = bk2Var.r;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = j4;
        ch6 ch6Var = new ch6(bh6Var);
        pmc.i0(bk2Var.h);
        pmc.i0(bk2Var.n);
        qd qdVar = new qd((Object) iOException, i, (byte) 8);
        boolean z4 = bk2Var instanceof fn5;
        if (z4) {
            zg6Var = dn5Var.a(((fn5) bk2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = dn5Var.s.length();
            boolean z5 = en5Var != null && en5Var.k;
            zg6Var = new zg6(z5, 1, 0, length, dn5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        ah6 u3 = aif.u3(zg6Var, qdVar);
        if (u3 != null) {
            byte b = u3.a;
            if (en5Var == null || !en5Var.k) {
                en5Var = null;
            }
            int i3 = u3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (en5Var != null) {
                    dn5Var.s.f();
                    a = en5Var.a(j5);
                } else if (z4) {
                    ie3 ie3Var = dn5Var.g;
                    Uri uri = ((fn5) bk2Var).y;
                    he3 he3Var = (he3) ie3Var.d.get(uri);
                    a = he3Var != null ? he3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    trb.b(qs9.j(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = dn5Var.i.a(bk2Var.d);
                if (a3 != -1 && (u = dn5Var.s.u(a3)) != -1) {
                    a = dn5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long w3 = aif.w3(qdVar);
                fh6Var = w3 != -9223372036854775807L ? new fh6(0, w3) : w37.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    m7f.p(((fn5) jo4.l(1, arrayList)) == bk2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((fn5) n1f.b(arrayList)).a0 = true;
                    }
                }
                fh6Var = w37.y;
            }
            fh6 fh6Var2 = fh6Var;
            a2 = fh6Var2.a();
            this.w.r(ch6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    ph6 ph6Var = new ph6();
                    ph6Var.a = this.g0;
                    u(new qh6(ph6Var));
                    return fh6Var2;
                }
                this.c.c(this);
            }
            return fh6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        fh6 fh6Var22 = fh6Var;
        a2 = fh6Var22.a();
        this.w.r(ch6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return fh6Var22;
    }

    @Override // eb4
    public final void w0(y7a y7aVar) {
    }
}
