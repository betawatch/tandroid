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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class co5 implements bh6, fh6, fha, bb4, r1a {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final zn5 G;
    public final zn5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public bk2 L;
    public bo5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public ao5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public fs4 W;
    public fs4 X;
    public boolean Y;
    public tbc Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final ul4 c;
    public int c0;
    public final an5 d;
    public boolean d0;
    public final s37 e;
    public boolean[] e0;
    public final fs4 f;
    public boolean[] f0;
    public long g0;
    public final mu3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final ju3 n;
    public long n0;
    public eu3 o0;
    public cn5 p0;
    public final ohf r;
    public final s37 s;
    public final kq w;
    public final boolean x;
    public final oy y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [zn5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [zn5] */
    public co5(String str, int i, ul4 ul4Var, an5 an5Var, Map map, s37 s37Var, long j, fs4 fs4Var, mu3 mu3Var, ju3 ju3Var, ohf ohfVar, kq kqVar, int i2, ni9 ni9Var) {
        this.a = str;
        this.b = i;
        this.c = ul4Var;
        this.d = an5Var;
        this.K = map;
        this.e = s37Var;
        this.f = fs4Var;
        this.h = mu3Var;
        this.n = ju3Var;
        this.r = ohfVar;
        this.w = kqVar;
        this.x = i2;
        this.s = ni9Var != null ? new s37((Object) ni9Var, (byte) 5) : new s37("Loader:HlsSampleStreamWrapper");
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
        this.M = new bo5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: zn5
            public final /* synthetic */ co5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                co5 co5Var = this.b;
                switch (b2) {
                    case 0:
                        co5Var.E();
                        break;
                    default:
                        for (bo5 bo5Var : co5Var.M) {
                            bo5Var.K(co5Var.l0);
                        }
                        co5Var.T = true;
                        co5Var.E();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: zn5
            public final /* synthetic */ co5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                co5 co5Var = this.b;
                switch (b22) {
                    case 0:
                        co5Var.E();
                        break;
                    default:
                        for (bo5 bo5Var : co5Var.M) {
                            bo5Var.K(co5Var.l0);
                        }
                        co5Var.T = true;
                        co5Var.E();
                        break;
                }
            }
        };
        this.I = gmc.q(null);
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

    public static mr3 o(int i, int i2) {
        zpd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new mr3();
    }

    public static fs4 x(fs4 fs4Var, fs4 fs4Var2, boolean z) {
        String b;
        if (fs4Var == null) {
            return fs4Var2;
        }
        String str = fs4Var.l;
        String str2 = fs4Var2.t;
        int h = qm7.h(str2);
        if (gmc.v(h, str) == 1) {
            b = gmc.w(h, str);
            str2 = qm7.d(b);
        } else {
            b = qm7.b(str, str2);
        }
        fs4Var2.o = fs4Var.o;
        fs4Var2.p = fs4Var.p;
        fs4Var2.q = fs4Var.q;
        fs4Var2.r = fs4Var.r;
        es4 a = fs4Var2.a();
        a.a = fs4Var.a;
        a.b = fs4Var.b;
        a.c = wu5.q(fs4Var.c);
        a.d = fs4Var.d;
        a.e = fs4Var.e;
        a.f = fs4Var.f;
        a.i = z ? fs4Var.i : -1;
        a.j = z ? fs4Var.j : -1;
        a.k = b;
        a.q = fs4Var.q;
        a.o = fs4Var.p;
        a.n = fs4Var.o;
        a.p = fs4Var.r;
        if (h == 2) {
            a.z = fs4Var.A;
            a.A = fs4Var.B;
            a.a(fs4Var.F);
        }
        if (str2 != null) {
            a.s = qm7.n(str2);
        }
        int i = fs4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        hm7 hm7Var = fs4Var.m;
        if (hm7Var != null) {
            hm7 hm7Var2 = fs4Var2.m;
            if (hm7Var2 != null) {
                hm7Var = hm7Var2.b(hm7Var);
            }
            a.l = hm7Var;
        }
        return new fs4(a);
    }

    public final cn5 A() {
        return (cn5) o40.h(1, this.E);
    }

    @Override // bb4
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
            for (bo5 bo5Var : this.M) {
                if (bo5Var.y() == null) {
                    return;
                }
            }
            tbc tbcVar = this.Z;
            if (tbcVar != null) {
                int i3 = tbcVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        bo5[] bo5VarArr = this.M;
                        if (i5 < bo5VarArr.length) {
                            fs4 y = bo5VarArr[i5].y();
                            y.getClass();
                            fs4 fs4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = fs4Var.t;
                            int h = qm7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == fs4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == qm7.h(str2)) {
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
                    ((yn5) obj).c();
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
                fs4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (qm7.m(str3)) {
                    i9 = 2;
                } else if (!qm7.i(str3)) {
                    i9 = qm7.l(str3) ? 3 : -2;
                }
                if (B(i9) > B(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            sbc sbcVar = this.d.i;
            int i10 = sbcVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            sbc[] sbcVarArr = new sbc[length];
            int i12 = 0;
            while (i12 < length) {
                fs4 y3 = this.M[i12].y();
                y3.getClass();
                fs4 fs4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    fs4[] fs4VarArr = new fs4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        fs4 fs4Var3 = sbcVar.d[i13];
                        if (i8 == 1 && fs4Var2 != null) {
                            fs4Var3 = fs4Var3.d(fs4Var2);
                        }
                        fs4VarArr[i13] = i10 == 1 ? y3.d(fs4Var3) : x(fs4Var3, y3, true);
                    }
                    sbcVarArr[i12] = new sbc(str4, fs4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !qm7.i(y3.t)) {
                        fs4Var2 = null;
                    }
                    StringBuilder m = o40.m(str4, ":muxed:");
                    m.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = m.toString();
                    i = 0;
                    es4 a = x(fs4Var2, y3, false).a();
                    a.m = str4;
                    sbcVarArr[i12] = new sbc(sb, new fs4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = t(sbcVarArr);
            a7f.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.w();
        }
    }

    public final void F() {
        this.s.b();
        an5 an5Var = this.d;
        ti0 ti0Var = an5Var.o;
        if (ti0Var != null) {
            throw ti0Var;
        }
        Uri uri = an5Var.p;
        if (uri == null || !uri.equals(an5Var.q)) {
            return;
        }
        an5Var.g.j(an5Var.p);
    }

    public final void G(sbc[] sbcVarArr, int... iArr) {
        this.Z = t(sbcVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new ub5(this.c, (byte) 15));
        this.U = true;
    }

    public final void H() {
        for (bo5 bo5Var : this.M) {
            bo5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean I(long j, boolean z) {
        cn5 cn5Var;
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
                cn5Var = (cn5) arrayList.get(i2);
                if (cn5Var.h == j) {
                    break;
                }
            }
        }
        cn5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                bo5 bo5Var = this.M[i];
                if (cn5Var != null) {
                    J = bo5Var.I(cn5Var.g(i));
                } else {
                    long g = g();
                    J = bo5Var.J(j, g == Long.MIN_VALUE || j < g);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        s37 s37Var = this.s;
        if (!s37Var.Y()) {
            s37Var.d = null;
            H();
            return true;
        }
        if (this.T) {
            for (bo5 bo5Var2 : this.M) {
                bo5Var2.l();
            }
        }
        s37Var.s();
        return true;
    }

    @Override // r1a
    public final void a() {
        this.I.post(this.G);
    }

    public final void b() {
        a7f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override // fh6
    public final void c() {
        for (bo5 bo5Var : this.M) {
            bo5Var.G(true);
            gu3 gu3Var = bo5Var.h;
            if (gu3Var != null) {
                gu3Var.c(bo5Var.e);
                bo5Var.h = null;
                bo5Var.g = null;
            }
        }
    }

    @Override // fha
    public final boolean d() {
        return this.s.Y();
    }

    @Override // fha
    public final long g() {
        if (D()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return A().n;
    }

    @Override // bh6
    public final void i(eh6 eh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) eh6Var;
        this.L = null;
        yg6 yg6Var = new yg6(bk2Var.a, bk2Var.b, j);
        ubb ubbVar = bk2Var.r;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        this.r.getClass();
        this.w.o(zg6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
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
                cn5 cn5Var = (cn5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= cn5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((cn5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bh6
    public final void l(eh6 eh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) eh6Var;
        this.L = null;
        if (bk2Var instanceof wm5) {
            wm5 wm5Var = (wm5) bk2Var;
            byte[] bArr = wm5Var.s;
            an5 an5Var = this.d;
            an5Var.n = bArr;
            t64 t64Var = an5Var.k;
            Uri uri = wm5Var.b.a;
            byte[] bArr2 = wm5Var.x;
            bArr2.getClass();
            nv4 nv4Var = (nv4) t64Var.a;
            uri.getClass();
        }
        yg6 yg6Var = new yg6(bk2Var.a, bk2Var.b, j);
        ubb ubbVar = bk2Var.r;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        this.r.getClass();
        this.w.q(zg6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (this.U) {
            this.c.c(this);
            return;
        }
        mh6 mh6Var = new mh6();
        mh6Var.a = this.g0;
        u(new nh6(mh6Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [bo5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [bo5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [wbc] */
    /* JADX WARN: Type inference failed for: r5v4, types: [bo5, s1a] */
    /* JADX WARN: Type inference failed for: r5v6, types: [mr3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // bb4
    public final wbc m0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            a7f.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new bo5(this.e, this.h, this.n, this.K);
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
            bo5[] bo5VarArr = this.M;
            String str = gmc.a;
            ?? copyOf2 = Arrays.copyOf(bo5VarArr, bo5VarArr.length + 1);
            copyOf2[bo5VarArr.length] = r5;
            this.M = (bo5[]) copyOf2;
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
        ao5 ao5Var = this.Q;
        if (ao5Var != null) {
            return ao5Var;
        }
        ao5 ao5Var2 = new ao5(r5, this.x ? 1 : 0);
        this.Q = ao5Var2;
        return ao5Var2;
    }

    @Override // bh6
    public final void r(eh6 eh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) eh6Var;
        yg6 yg6Var = new yg6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            ubb ubbVar = bk2Var.r;
            yg6Var.d = ubbVar.c;
            yg6Var.e = ubbVar.d;
            yg6Var.f = j2;
            yg6Var.g = ubbVar.b;
        }
        this.w.u(new zg6(yg6Var), bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
    }

    public final tbc t(sbc[] sbcVarArr) {
        for (int i = 0; i < sbcVarArr.length; i++) {
            sbc sbcVar = sbcVarArr[i];
            fs4[] fs4VarArr = new fs4[sbcVar.a];
            for (int i2 = 0; i2 < sbcVar.a; i2++) {
                fs4 fs4Var = sbcVar.d[i2];
                int o = this.h.o(fs4Var);
                es4 a = fs4Var.a();
                a.W = o;
                fs4VarArr[i2] = new fs4(a);
            }
            sbcVarArr[i] = new sbc(sbcVar.b, fs4VarArr);
        }
        return new tbc(sbcVarArr);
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
    @Override // fha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(nh6 nh6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        nh6 nh6Var2;
        nv4 nv4Var;
        long j3;
        an5 an5Var;
        boolean z;
        Uri b;
        long j4;
        an5 an5Var2;
        cn5 cn5Var;
        long j5;
        oy oyVar;
        boolean z2;
        byte[] bArr;
        s37 s37Var;
        boolean z3;
        byte[] bArr2;
        ca3 ca3Var;
        jn5 jn5Var;
        zo8 zo8Var;
        ia3 ia3Var;
        ca3 ca3Var2;
        boolean z4;
        ds5 ds5Var;
        p68 p68Var;
        z41 z41Var;
        u2c u2cVar;
        byte[] bArr3;
        ca3 ca3Var3;
        String str;
        he3 he3Var;
        zm5 f;
        boolean z5;
        bk2 bk2Var;
        boolean z6;
        long j6;
        he3 he3Var2;
        if (!this.k0) {
            s37 s37Var2 = this.s;
            if (!s37Var2.Y() && !s37Var2.T()) {
                if (D()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (bo5 bo5Var : this.M) {
                        bo5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    cn5 A = A();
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
                        for (bo5 bo5Var2 : this.M) {
                            j9 = Math.max(j9, bo5Var2.t());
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
                an5 an5Var3 = this.d;
                nv4 nv4Var2 = (nv4) an5Var3.k.a;
                xn5[] xn5VarArr = an5Var3.e;
                ie3 ie3Var = an5Var3.g;
                cn5 cn5Var2 = list.isEmpty() ? null : (cn5) b1f.b(list);
                if (cn5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    nv4Var = nv4Var2;
                    nh6Var2 = nh6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = an5Var3.i.a(cn5Var2.d);
                    nh6Var2 = nh6Var;
                    nv4Var = nv4Var2;
                }
                long j10 = nh6Var2.a;
                long j11 = max - j10;
                long j12 = an5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (cn5Var2 == null || an5Var3.r) {
                    j3 = j13;
                    an5Var = an5Var3;
                } else {
                    an5Var = an5Var3;
                    j3 = j13;
                    long j14 = cn5Var2.n - cn5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                ws6[] b2 = an5Var.b(cn5Var2, max);
                if (a != -1) {
                    aa4 aa4Var = an5Var.s;
                    if (aa4Var.a(aa4Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        cn5 cn5Var3 = cn5Var2;
                        an5Var.s.b(j10, j11, j3, list, b2);
                        int m = an5Var.s.m();
                        boolean z10 = a == m;
                        b = xn5VarArr[m].b();
                        bn5 bn5Var = an5Var.h;
                        String str2 = (bn5Var == null && bn5Var.k) ? xn5VarArr[m].d : null;
                        if (ie3Var.g(b)) {
                            oyVar2.d = b;
                            an5Var.q = b;
                            s37Var = s37Var2;
                            oyVar = oyVar2;
                        } else {
                            mn5 b3 = ie3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            an5Var.r = b3.c;
                            an5Var.t = b3.o ? j2 : (j16 + b3.u) - ie3Var.M;
                            long j17 = j16 - ie3Var.M;
                            nv4 nv4Var3 = nv4Var;
                            an5 an5Var4 = an5Var;
                            Pair e = an5Var4.e(cn5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || cn5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = an5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = xn5VarArr[a].b();
                                    b3 = ie3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - ie3Var.M;
                                    Pair e2 = an5Var4.e(cn5Var3, false, b3, j18, j15);
                                    cn5Var = cn5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    an5Var2 = an5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    wu5 wu5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = xn5VarArr[a].b();
                                        he3Var = (he3) ie3Var.d.get(b4);
                                        if (he3Var != null) {
                                            HashMap hashMap = he3Var.b;
                                            a7f.p(hashMap.containsKey(b4));
                                            ge3 ge3Var = (ge3) hashMap.get(b4);
                                            ge3Var.getClass();
                                            ge3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        an5Var2.o = new ti0();
                                        s37Var = s37Var2;
                                        oyVar = oyVar2;
                                    } else {
                                        zm5 f2 = an5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            oyVar = oyVar2;
                                            if (!b3.o) {
                                                oyVar.d = b;
                                                an5Var2.q = b;
                                            } else if (z9 || wu5Var.isEmpty()) {
                                                oyVar.b = true;
                                            } else {
                                                f2 = new zm5((kn5) b1f.b(wu5Var), (j5 + wu5Var.size()) - 1, -1);
                                            }
                                            s37Var = s37Var2;
                                        } else {
                                            oyVar = oyVar2;
                                        }
                                        boolean z13 = f2.d;
                                        kn5 kn5Var = f2.a;
                                        an5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        jn5 jn5Var2 = kn5Var.b;
                                        long j19 = kn5Var.e;
                                        Uri d = (jn5Var2 == null || (str = jn5Var2.h) == null) ? null : edf.d(str3, str);
                                        wm5 g = an5Var2.g(d, m, true);
                                        oyVar.c = g;
                                        if (g == null) {
                                            String str4 = kn5Var.h;
                                            Uri d2 = str4 == null ? null : edf.d(str3, str4);
                                            wm5 g2 = an5Var2.g(d2, m, false);
                                            oyVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = kn5Var instanceof hn5 ? ((hn5) kn5Var).x || (f2.c == 0 && z12) : z12;
                                                if (cn5Var == null) {
                                                    AtomicInteger atomicInteger = cn5.d0;
                                                } else if (!b.equals(cn5Var.y) || !cn5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            ee3 ee3Var = an5Var2.a;
                                                            ca3 ca3Var4 = an5Var2.b;
                                                            fs4 fs4Var = an5Var2.f[m];
                                                            List list4 = an5Var2.j;
                                                            int o = an5Var2.s.o();
                                                            Object r = an5Var2.s.r();
                                                            boolean z15 = an5Var2.m;
                                                            hx8 hx8Var = an5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) nv4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) nv4Var3.get(d);
                                                            zo8 zo8Var2 = an5Var2.l;
                                                            AtomicInteger atomicInteger2 = cn5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = edf.d(str3, kn5Var.a);
                                                            s37Var = s37Var2;
                                                            long j21 = kn5Var.r;
                                                            long j22 = kn5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            a7f.l(d3, "The uri must be set.");
                                                            ia3 ia3Var2 = new ia3(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = kn5Var.n;
                                                                str5.getClass();
                                                                bArr2 = cn5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                ca3Var = new qb(ca3Var4, bArr, bArr2);
                                                            } else {
                                                                ca3Var = ca3Var4;
                                                            }
                                                            jn5Var = kn5Var.b;
                                                            if (jn5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = jn5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = cn5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = edf.d(str3, jn5Var.a);
                                                                zo8Var = zo8Var2;
                                                                long j23 = jn5Var.r;
                                                                long j24 = jn5Var.s;
                                                                a7f.l(d4, "The uri must be set.");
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
                                                                zo8Var = zo8Var2;
                                                                ia3Var = null;
                                                                ca3Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + kn5Var.c;
                                                            int i2 = b3.j + kn5Var.d;
                                                            if (cn5Var == null) {
                                                                ia3 ia3Var4 = cn5Var.H;
                                                                boolean z18 = ia3Var == ia3Var4 || (ia3Var != null && ia3Var4 != null && ia3Var.a.equals(ia3Var4.a) && ia3Var.e == ia3Var4.e);
                                                                boolean z19 = b.equals(cn5Var.y) && cn5Var.Y;
                                                                ds5Var = cn5Var.P;
                                                                p68Var = cn5Var.Q;
                                                                z41Var = (z18 && z19 && !cn5Var.a0 && cn5Var.x == i2) ? cn5Var.T : null;
                                                            } else {
                                                                ds5Var = new ds5(null);
                                                                p68Var = new p68(10);
                                                                z41Var = null;
                                                            }
                                                            ds5 ds5Var2 = ds5Var;
                                                            p68 p68Var2 = p68Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = kn5Var.w;
                                                            SparseArray sparseArray = (SparseArray) hx8Var.b;
                                                            u2cVar = (u2c) sparseArray.get(i2);
                                                            if (u2cVar == null) {
                                                                u2cVar = new u2c(9223372036854775806L);
                                                                sparseArray.put(i2, u2cVar);
                                                            }
                                                            oyVar.c = new cn5(ee3Var, ca3Var, ia3Var2, fs4Var, z3, ca3Var2, ia3Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, u2cVar, kn5Var.f, z41Var, ds5Var2, p68Var2, z2, z14, zo8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                ee3 ee3Var2 = an5Var2.a;
                                                ca3 ca3Var42 = an5Var2.b;
                                                fs4 fs4Var2 = an5Var2.f[m];
                                                List list42 = an5Var2.j;
                                                int o2 = an5Var2.s.o();
                                                Object r2 = an5Var2.s.r();
                                                boolean z152 = an5Var2.m;
                                                hx8 hx8Var2 = an5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                zo8 zo8Var22 = an5Var2.l;
                                                AtomicInteger atomicInteger22 = cn5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = edf.d(str3, kn5Var.a);
                                                s37Var = s37Var2;
                                                long j212 = kn5Var.r;
                                                long j222 = kn5Var.s;
                                                if (!z13) {
                                                }
                                                a7f.l(d32, "The uri must be set.");
                                                ia3 ia3Var22 = new ia3(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                jn5Var = kn5Var.b;
                                                if (jn5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + kn5Var.c;
                                                int i22 = b3.j + kn5Var.d;
                                                if (cn5Var == null) {
                                                }
                                                ds5 ds5Var22 = ds5Var;
                                                p68 p68Var22 = p68Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = kn5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) hx8Var2.b;
                                                u2cVar = (u2c) sparseArray2.get(i22);
                                                if (u2cVar == null) {
                                                }
                                                oyVar.c = new cn5(ee3Var2, ca3Var, ia3Var22, fs4Var2, z3, ca3Var2, ia3Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, u2cVar, kn5Var.f, z41Var, ds5Var22, p68Var22, z2, z14, zo8Var, str2);
                                            }
                                        }
                                        s37Var = s37Var2;
                                    }
                                }
                            }
                            cn5Var = cn5Var3;
                            an5Var2 = an5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            wu5 wu5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = xn5VarArr[a].b();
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
                                            if (uri == null || (he3Var2 = (he3) ((dn5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            he3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (bk2Var instanceof cn5) {
                                            cn5 cn5Var4 = (cn5) bk2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!A().h()) {
                                                    y(arrayList.size() - 1);
                                                }
                                                if (cn5Var4.E && cn5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((cn5) arrayList.get(size)).h;
                                                        long j30 = cn5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && j(size)) {
                                                            y(size);
                                                            cn5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = cn5Var4;
                                            this.W = cn5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(cn5Var4);
                                            tu5 p = wu5.p();
                                            for (bo5 bo5Var3 : this.M) {
                                                p.c(Integer.valueOf(bo5Var3.z()));
                                            }
                                            fi9 f3 = p.f();
                                            cn5Var4.U = this;
                                            cn5Var4.Z = f3;
                                            for (bo5 bo5Var4 : this.M) {
                                                bo5Var4.getClass();
                                                bo5Var4.F = cn5Var4.w;
                                                if (cn5Var4.c0) {
                                                    bo5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = bk2Var;
                                        s37Var.s0(bk2Var, this, this.r.v3(bk2Var.c));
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
                cn5 cn5Var32 = cn5Var2;
                an5Var.s.b(j10, j11, j3, list, b2);
                int m2 = an5Var.s.m();
                if (a == m2) {
                }
                b = xn5VarArr[m2].b();
                bn5 bn5Var2 = an5Var.h;
                if (bn5Var2 == null) {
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

    @Override // fha
    public final long v() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (D()) {
            return this.h0;
        }
        long j = this.g0;
        cn5 A = A();
        if (!A.Y) {
            ArrayList arrayList = this.E;
            A = arrayList.size() > 1 ? (cn5) o40.h(2, arrayList) : null;
        }
        if (A != null) {
            j = Math.max(j, A.n);
        }
        if (this.T) {
            for (bo5 bo5Var : this.M) {
                j = Math.max(j, bo5Var.s());
            }
        }
        return j;
    }

    @Override // fha
    public final void w(long j) {
        s37 s37Var = this.s;
        if (s37Var.T() || D()) {
            return;
        }
        boolean Y = s37Var.Y();
        an5 an5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (Y) {
            bk2 bk2Var = this.L;
            bk2Var.getClass();
            if (!(bk2Var instanceof cn5) || j(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || bk2Var.h < j2) {
                    if (!(an5Var.o == null ? an5Var.s.g(j, bk2Var, list) : false)) {
                        return;
                    }
                }
                s37Var.s();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && an5Var.c((cn5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            y(size);
        }
        int min = Math.min(arrayList.size(), (an5Var.o != null || an5Var.s.length() < 2) ? list.size() : an5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((cn5) arrayList.get(min - 1)).h >= this.l0) {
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
        a7f.p(!this.s.Y());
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
        cn5 cn5Var = (cn5) arrayList.get(i);
        gmc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(cn5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, cn5Var.h);
        } else {
            ((cn5) b1f.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.A(cn5Var.h, this.R, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // bh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ch6 z(eh6 eh6Var, long j, long j2, IOException iOException, int i) {
        wg6 wg6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        ch6 ch6Var;
        boolean a2;
        int i2;
        bk2 bk2Var = (bk2) eh6Var;
        an5 an5Var = this.d;
        bn5 bn5Var = an5Var.h;
        boolean z3 = bk2Var instanceof cn5;
        if (z3 && !((cn5) bk2Var).h() && (iOException instanceof uo5) && ((i2 = ((uo5) iOException).c) == 410 || i2 == 404)) {
            return s37.x;
        }
        long j4 = bk2Var.r.b;
        yg6 yg6Var = new yg6(bk2Var.a, bk2Var.b, j);
        ubb ubbVar = bk2Var.r;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = j4;
        zg6 zg6Var = new zg6(yg6Var);
        gmc.i0(bk2Var.h);
        gmc.i0(bk2Var.n);
        qd qdVar = new qd((Object) iOException, i, (byte) 8);
        boolean z4 = bk2Var instanceof cn5;
        if (z4) {
            wg6Var = an5Var.a(((cn5) bk2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = an5Var.s.length();
            boolean z5 = bn5Var != null && bn5Var.k;
            wg6Var = new wg6(z5, 1, 0, length, an5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        xg6 u3 = ohf.u3(wg6Var, qdVar);
        if (u3 != null) {
            byte b = u3.a;
            if (bn5Var == null || !bn5Var.k) {
                bn5Var = null;
            }
            int i3 = u3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (bn5Var != null) {
                    an5Var.s.f();
                    a = bn5Var.a(j5);
                } else if (z4) {
                    ie3 ie3Var = an5Var.g;
                    Uri uri = ((cn5) bk2Var).y;
                    he3 he3Var = (he3) ie3Var.d.get(uri);
                    a = he3Var != null ? he3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    irb.b(ms9.j(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = an5Var.i.a(bk2Var.d);
                if (a3 != -1 && (u = an5Var.s.u(a3)) != -1) {
                    a = an5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long w3 = ohf.w3(qdVar);
                ch6Var = w3 != -9223372036854775807L ? new ch6(0, w3) : s37.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    a7f.p(((cn5) go4.l(1, arrayList)) == bk2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((cn5) b1f.b(arrayList)).a0 = true;
                    }
                }
                ch6Var = s37.y;
            }
            ch6 ch6Var2 = ch6Var;
            a2 = ch6Var2.a();
            this.w.r(zg6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    mh6 mh6Var = new mh6();
                    mh6Var.a = this.g0;
                    u(new nh6(mh6Var));
                    return ch6Var2;
                }
                this.c.c(this);
            }
            return ch6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        ch6 ch6Var22 = ch6Var;
        a2 = ch6Var22.a();
        this.w.r(zg6Var, bk2Var.c, this.b, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return ch6Var22;
    }

    @Override // bb4
    public final void w0(u7a u7aVar) {
    }
}
