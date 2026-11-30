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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ui5 implements pb6, tb6, vaa, p84, gv9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final ri5 G;
    public final ri5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public zh2 L;
    public ti5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public si5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public ip4 W;
    public ip4 X;
    public boolean Y;
    public l4c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final hk4 c;
    public int c0;
    public final rh5 d;
    public boolean d0;
    public final vy6 e;
    public boolean[] e0;
    public final ip4 f;
    public boolean[] f0;
    public long g0;
    public final zr3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final wr3 n;
    public long n0;
    public rr3 o0;
    public uh5 p0;
    public final w9f r;
    public final vy6 s;
    public final kp w;
    public final boolean x;
    public final qx y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [ri5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [ri5] */
    public ui5(String str, int i, hk4 hk4Var, rh5 rh5Var, Map map, vy6 vy6Var, long j, ip4 ip4Var, zr3 zr3Var, wr3 wr3Var, w9f w9fVar, kp kpVar, int i2, zb9 zb9Var) {
        this.a = str;
        this.b = i;
        this.c = hk4Var;
        this.d = rh5Var;
        this.K = map;
        this.e = vy6Var;
        this.f = ip4Var;
        this.h = zr3Var;
        this.n = wr3Var;
        this.r = w9fVar;
        this.w = kpVar;
        this.x = i2;
        this.s = zb9Var != null ? new vy6((Object) zb9Var, (byte) 5) : new vy6("Loader:HlsSampleStreamWrapper");
        qx qxVar = new qx();
        qxVar.c = null;
        final byte b = 0;
        qxVar.b = false;
        qxVar.d = null;
        this.y = qxVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new ti5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: ri5
            public final /* synthetic */ ui5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ui5 ui5Var = this.b;
                switch (b2) {
                    case 0:
                        ui5Var.A();
                        break;
                    default:
                        for (ti5 ti5Var : ui5Var.M) {
                            ti5Var.K(ui5Var.l0);
                        }
                        ui5Var.T = true;
                        ui5Var.A();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: ri5
            public final /* synthetic */ ui5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                ui5 ui5Var = this.b;
                switch (b22) {
                    case 0:
                        ui5Var.A();
                        break;
                    default:
                        for (ti5 ti5Var : ui5Var.M) {
                            ti5Var.K(ui5Var.l0);
                        }
                        ui5Var.T = true;
                        ui5Var.A();
                        break;
                }
            }
        };
        this.I = xec.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static zo3 k(int i, int i2) {
        bid.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new zo3();
    }

    public static ip4 v(ip4 ip4Var, ip4 ip4Var2, boolean z) {
        String b;
        if (ip4Var == null) {
            return ip4Var2;
        }
        String str = ip4Var.l;
        String str2 = ip4Var2.t;
        int h = lh7.h(str2);
        if (xec.v(h, str) == 1) {
            b = xec.w(h, str);
            str2 = lh7.d(b);
        } else {
            b = lh7.b(str, str2);
        }
        ip4Var2.o = ip4Var.o;
        ip4Var2.p = ip4Var.p;
        ip4Var2.q = ip4Var.q;
        ip4Var2.r = ip4Var.r;
        hp4 a = ip4Var2.a();
        a.a = ip4Var.a;
        a.b = ip4Var.b;
        a.c = op5.q(ip4Var.c);
        a.d = ip4Var.d;
        a.e = ip4Var.e;
        a.f = ip4Var.f;
        a.i = z ? ip4Var.i : -1;
        a.j = z ? ip4Var.j : -1;
        a.k = b;
        a.q = ip4Var.q;
        a.o = ip4Var.p;
        a.n = ip4Var.o;
        a.p = ip4Var.r;
        if (h == 2) {
            a.z = ip4Var.A;
            a.A = ip4Var.B;
            a.a(ip4Var.F);
        }
        if (str2 != null) {
            a.s = lh7.n(str2);
        }
        int i = ip4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        ch7 ch7Var = ip4Var.m;
        if (ch7Var != null) {
            ch7 ch7Var2 = ip4Var2.m;
            if (ch7Var2 != null) {
                ch7Var = ch7Var2.b(ch7Var);
            }
            a.l = ch7Var;
        }
        return new ip4(a);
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
            for (ti5 ti5Var : this.M) {
                if (ti5Var.y() == null) {
                    return;
                }
            }
            l4c l4cVar = this.Z;
            if (l4cVar != null) {
                int i3 = l4cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        ti5[] ti5VarArr = this.M;
                        if (i5 < ti5VarArr.length) {
                            ip4 y = ti5VarArr[i5].y();
                            y.getClass();
                            ip4 ip4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = ip4Var.t;
                            int h = lh7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == ip4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == lh7.h(str2)) {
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
                    ((qi5) obj).b();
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
                ip4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (lh7.m(str3)) {
                    i9 = 2;
                } else if (!lh7.i(str3)) {
                    i9 = lh7.l(str3) ? 3 : -2;
                }
                if (y(i9) > y(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            k4c k4cVar = this.d.i;
            int i10 = k4cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            k4c[] k4cVarArr = new k4c[length];
            int i12 = 0;
            while (i12 < length) {
                ip4 y3 = this.M[i12].y();
                y3.getClass();
                ip4 ip4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    ip4[] ip4VarArr = new ip4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        ip4 ip4Var3 = k4cVar.d[i13];
                        if (i8 == 1 && ip4Var2 != null) {
                            ip4Var3 = ip4Var3.d(ip4Var2);
                        }
                        ip4VarArr[i13] = i10 == 1 ? y3.d(ip4Var3) : v(ip4Var3, y3, true);
                    }
                    k4cVarArr[i12] = new k4c(str4, ip4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !lh7.i(y3.t)) {
                        ip4Var2 = null;
                    }
                    StringBuilder l = b00.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    hp4 a = v(ip4Var2, y3, false).a();
                    a.m = str4;
                    k4cVarArr[i12] = new k4c(sb, new ip4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = o(k4cVarArr);
            yye.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.Y();
        }
    }

    public final void B() {
        this.s.g();
        rh5 rh5Var = this.d;
        kh0 kh0Var = rh5Var.o;
        if (kh0Var != null) {
            throw kh0Var;
        }
        Uri uri = rh5Var.p;
        if (uri == null || !uri.equals(rh5Var.q)) {
            return;
        }
        rh5Var.g.j(rh5Var.p);
    }

    public final void C(k4c[] k4cVarArr, int... iArr) {
        this.Z = o(k4cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new ib5(this.c, (byte) 8));
        this.U = true;
    }

    @Override // p84
    public final void D() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void E() {
        for (ti5 ti5Var : this.M) {
            ti5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        uh5 uh5Var;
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
                uh5Var = (uh5) arrayList.get(i2);
                if (uh5Var.h == j) {
                    break;
                }
            }
        }
        uh5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                ti5 ti5Var = this.M[i];
                if (uh5Var != null) {
                    J = ti5Var.I(uh5Var.g(i));
                } else {
                    long h = h();
                    J = ti5Var.J(j, h == Long.MIN_VALUE || j < h);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        vy6 vy6Var = this.s;
        if (!vy6Var.Z()) {
            vy6Var.d = null;
            E();
            return true;
        }
        if (this.T) {
            for (ti5 ti5Var2 : this.M) {
                ti5Var2.l();
            }
        }
        vy6Var.u();
        return true;
    }

    @Override // pb6
    public final void R0(sb6 sb6Var, long j, long j2, int i) {
        zh2 zh2Var = (zh2) sb6Var;
        mb6 mb6Var = new mb6(zh2Var.a, zh2Var.b, j);
        if (i != 0) {
            p4b p4bVar = zh2Var.r;
            mb6Var.d = p4bVar.c;
            mb6Var.e = p4bVar.d;
            mb6Var.f = j2;
            mb6Var.g = p4bVar.b;
        }
        this.w.v(new nb6(mb6Var), zh2Var.c, this.b, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n, i);
    }

    @Override // gv9
    public final void a() {
        this.I.post(this.G);
    }

    @Override // tb6
    public final void b() {
        for (ti5 ti5Var : this.M) {
            ti5Var.G(true);
            tr3 tr3Var = ti5Var.h;
            if (tr3Var != null) {
                tr3Var.c(ti5Var.e);
                ti5Var.h = null;
                ti5Var.g = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // pb6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qb6 c2(sb6 sb6Var, long j, long j2, IOException iOException, int i) {
        kb6 kb6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        qb6 qb6Var;
        boolean a2;
        int i2;
        zh2 zh2Var = (zh2) sb6Var;
        rh5 rh5Var = this.d;
        th5 th5Var = rh5Var.h;
        boolean z3 = zh2Var instanceof uh5;
        if (z3 && !((uh5) zh2Var).h() && (iOException instanceof mj5) && ((i2 = ((mj5) iOException).c) == 410 || i2 == 404)) {
            return vy6.x;
        }
        long j4 = zh2Var.r.b;
        mb6 mb6Var = new mb6(zh2Var.a, zh2Var.b, j);
        p4b p4bVar = zh2Var.r;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = j4;
        nb6 nb6Var = new nb6(mb6Var);
        xec.i0(zh2Var.h);
        xec.i0(zh2Var.n);
        dd ddVar = new dd((Object) iOException, i, (byte) 8);
        boolean z4 = zh2Var instanceof uh5;
        if (z4) {
            kb6Var = rh5Var.a(((uh5) zh2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = rh5Var.s.length();
            boolean z5 = th5Var != null && th5Var.k;
            kb6Var = new kb6(z5, 1, 0, length, rh5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        lb6 u3 = w9f.u3(kb6Var, ddVar);
        if (u3 != null) {
            byte b = u3.a;
            if (th5Var == null || !th5Var.k) {
                th5Var = null;
            }
            int i3 = u3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (th5Var != null) {
                    rh5Var.s.f();
                    a = th5Var.a(j5);
                } else if (z4) {
                    vb3 vb3Var = rh5Var.g;
                    Uri uri = ((uh5) zh2Var).y;
                    ub3 ub3Var = (ub3) vb3Var.d.get(uri);
                    a = ub3Var != null ? ub3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    wtb.i(ck9.k(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = rh5Var.i.a(zh2Var.d);
                if (a3 != -1 && (u = rh5Var.s.u(a3)) != -1) {
                    a = rh5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long w3 = w9f.w3(ddVar);
                qb6Var = w3 != -9223372036854775807L ? new qb6(0, w3) : vy6.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    yye.p(((uh5) me4.l(1, arrayList)) == zh2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((uh5) ate.b(arrayList)).a0 = true;
                    }
                }
                qb6Var = vy6.y;
            }
            qb6 qb6Var2 = qb6Var;
            a2 = qb6Var2.a();
            this.w.r(nb6Var, zh2Var.c, this.b, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    ac6 ac6Var = new ac6();
                    ac6Var.a = this.g0;
                    s(new bc6(ac6Var));
                    return qb6Var2;
                }
                this.c.f(this);
            }
            return qb6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        qb6 qb6Var22 = qb6Var;
        a2 = qb6Var22.a();
        this.w.r(nb6Var, zh2Var.c, this.b, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return qb6Var22;
    }

    @Override // vaa
    public final boolean e() {
        return this.s.Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [ti5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [ti5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [o4c] */
    /* JADX WARN: Type inference failed for: r5v4, types: [hv9, ti5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [zo3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // p84
    public final o4c e0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            yye.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.N[i3] = i;
                }
                r5 = this.N[i3] == i ? this.M[i3] : k(i, i2);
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
                return k(i, i2);
            }
            int length = this.M.length;
            boolean z = i2 == 1 || i2 == 2;
            r5 = new ti5(this.e, this.h, this.n, this.K);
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
            ti5[] ti5VarArr = this.M;
            String str = xec.a;
            ?? copyOf2 = Arrays.copyOf(ti5VarArr, ti5VarArr.length + 1);
            copyOf2[ti5VarArr.length] = r5;
            this.M = (ti5[]) copyOf2;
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
        si5 si5Var = this.Q;
        if (si5Var != null) {
            return si5Var;
        }
        si5 si5Var2 = new si5(r5, this.x ? 1 : 0);
        this.Q = si5Var2;
        return si5Var2;
    }

    @Override // pb6
    public final void f(sb6 sb6Var, long j, long j2, boolean z) {
        zh2 zh2Var = (zh2) sb6Var;
        this.L = null;
        mb6 mb6Var = new mb6(zh2Var.a, zh2Var.b, j);
        p4b p4bVar = zh2Var.r;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        this.r.getClass();
        this.w.o(nb6Var, zh2Var.c, this.b, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n);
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pb6
    public final void f0(sb6 sb6Var, long j, long j2) {
        zh2 zh2Var = (zh2) sb6Var;
        this.L = null;
        if (zh2Var instanceof nh5) {
            nh5 nh5Var = (nh5) zh2Var;
            byte[] bArr = nh5Var.s;
            rh5 rh5Var = this.d;
            rh5Var.n = bArr;
            e44 e44Var = rh5Var.k;
            Uri uri = nh5Var.b.a;
            byte[] bArr2 = nh5Var.x;
            bArr2.getClass();
            os4 os4Var = (os4) e44Var.b;
            uri.getClass();
        }
        mb6 mb6Var = new mb6(zh2Var.a, zh2Var.b, j);
        p4b p4bVar = zh2Var.r;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        this.r.getClass();
        this.w.q(nb6Var, zh2Var.c, this.b, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n);
        if (this.U) {
            this.c.f(this);
            return;
        }
        ac6 ac6Var = new ac6();
        ac6Var.a = this.g0;
        s(new bc6(ac6Var));
    }

    public final void g() {
        yye.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override // vaa
    public final long h() {
        if (z()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return x().n;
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
                uh5 uh5Var = (uh5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= uh5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((uh5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    public final l4c o(k4c[] k4cVarArr) {
        for (int i = 0; i < k4cVarArr.length; i++) {
            k4c k4cVar = k4cVarArr[i];
            ip4[] ip4VarArr = new ip4[k4cVar.a];
            for (int i2 = 0; i2 < k4cVar.a; i2++) {
                ip4 ip4Var = k4cVar.d[i2];
                int x = this.h.x(ip4Var);
                hp4 a = ip4Var.a();
                a.W = x;
                ip4VarArr[i2] = new ip4(a);
            }
            k4cVarArr[i] = new k4c(k4cVar.b, ip4VarArr);
        }
        return new l4c(k4cVarArr);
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
    @Override // vaa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(bc6 bc6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        bc6 bc6Var2;
        os4 os4Var;
        long j3;
        rh5 rh5Var;
        boolean z;
        Uri b;
        long j4;
        rh5 rh5Var2;
        uh5 uh5Var;
        long j5;
        qx qxVar;
        boolean z2;
        byte[] bArr;
        vy6 vy6Var;
        boolean z3;
        byte[] bArr2;
        q73 q73Var;
        bi5 bi5Var;
        ki8 ki8Var;
        w73 w73Var;
        q73 q73Var2;
        boolean z4;
        um5 um5Var;
        b08 b08Var;
        r31 r31Var;
        kvb kvbVar;
        byte[] bArr3;
        q73 q73Var3;
        String str;
        ub3 ub3Var;
        qh5 f;
        boolean z5;
        zh2 zh2Var;
        boolean z6;
        long j6;
        ub3 ub3Var2;
        if (!this.k0) {
            vy6 vy6Var2 = this.s;
            if (!vy6Var2.Z() && !vy6Var2.U()) {
                if (z()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (ti5 ti5Var : this.M) {
                        ti5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    uh5 x = x();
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
                        for (ti5 ti5Var2 : this.M) {
                            j9 = Math.max(j9, ti5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                qx qxVar2 = this.y;
                qxVar2.c = null;
                qxVar2.b = false;
                qxVar2.d = null;
                boolean z9 = this.U || !list.isEmpty();
                rh5 rh5Var3 = this.d;
                os4 os4Var2 = (os4) rh5Var3.k.b;
                pi5[] pi5VarArr = rh5Var3.e;
                vb3 vb3Var = rh5Var3.g;
                uh5 uh5Var2 = list.isEmpty() ? null : (uh5) ate.b(list);
                if (uh5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    os4Var = os4Var2;
                    bc6Var2 = bc6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = rh5Var3.i.a(uh5Var2.d);
                    bc6Var2 = bc6Var;
                    os4Var = os4Var2;
                }
                long j10 = bc6Var2.a;
                long j11 = max - j10;
                long j12 = rh5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (uh5Var2 == null || rh5Var3.r) {
                    j3 = j13;
                    rh5Var = rh5Var3;
                } else {
                    rh5Var = rh5Var3;
                    j3 = j13;
                    long j14 = uh5Var2.n - uh5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                ln6[] b2 = rh5Var.b(uh5Var2, max);
                if (a != -1) {
                    n74 n74Var = rh5Var.s;
                    if (n74Var.a(n74Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        uh5 uh5Var3 = uh5Var2;
                        rh5Var.s.b(j10, j11, j3, list, b2);
                        int m = rh5Var.s.m();
                        boolean z10 = a == m;
                        b = pi5VarArr[m].b();
                        th5 th5Var = rh5Var.h;
                        String str2 = (th5Var == null && th5Var.k) ? pi5VarArr[m].d : null;
                        if (vb3Var.h(b)) {
                            qxVar2.d = b;
                            rh5Var.q = b;
                            vy6Var = vy6Var2;
                            qxVar = qxVar2;
                        } else {
                            ei5 b3 = vb3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            rh5Var.r = b3.c;
                            rh5Var.t = b3.o ? j2 : (j16 + b3.u) - vb3Var.M;
                            long j17 = j16 - vb3Var.M;
                            os4 os4Var3 = os4Var;
                            rh5 rh5Var4 = rh5Var;
                            Pair e = rh5Var4.e(uh5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || uh5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = rh5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = pi5VarArr[a].b();
                                    b3 = vb3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - vb3Var.M;
                                    Pair e2 = rh5Var4.e(uh5Var3, false, b3, j18, j15);
                                    uh5Var = uh5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    rh5Var2 = rh5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    op5 op5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = pi5VarArr[a].b();
                                        ub3Var = (ub3) vb3Var.d.get(b4);
                                        if (ub3Var != null) {
                                            HashMap hashMap = ub3Var.b;
                                            yye.p(hashMap.containsKey(b4));
                                            tb3 tb3Var = (tb3) hashMap.get(b4);
                                            tb3Var.getClass();
                                            tb3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        rh5Var2.o = new kh0();
                                        vy6Var = vy6Var2;
                                        qxVar = qxVar2;
                                    } else {
                                        qh5 f2 = rh5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            qxVar = qxVar2;
                                            if (!b3.o) {
                                                qxVar.d = b;
                                                rh5Var2.q = b;
                                            } else if (z9 || op5Var.isEmpty()) {
                                                qxVar.b = true;
                                            } else {
                                                f2 = new qh5((ci5) ate.b(op5Var), (j5 + op5Var.size()) - 1, -1);
                                            }
                                            vy6Var = vy6Var2;
                                        } else {
                                            qxVar = qxVar2;
                                        }
                                        boolean z13 = f2.d;
                                        ci5 ci5Var = f2.a;
                                        rh5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        bi5 bi5Var2 = ci5Var.b;
                                        long j19 = ci5Var.e;
                                        Uri d = (bi5Var2 == null || (str = bi5Var2.h) == null) ? null : b5f.d(str3, str);
                                        nh5 g = rh5Var2.g(d, m, true);
                                        qxVar.c = g;
                                        if (g == null) {
                                            String str4 = ci5Var.h;
                                            Uri d2 = str4 == null ? null : b5f.d(str3, str4);
                                            nh5 g2 = rh5Var2.g(d2, m, false);
                                            qxVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = ci5Var instanceof zh5 ? ((zh5) ci5Var).x || (f2.c == 0 && z12) : z12;
                                                if (uh5Var == null) {
                                                    AtomicInteger atomicInteger = uh5.d0;
                                                } else if (!b.equals(uh5Var.y) || !uh5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            rb3 rb3Var = rh5Var2.a;
                                                            q73 q73Var4 = rh5Var2.b;
                                                            ip4 ip4Var = rh5Var2.f[m];
                                                            List list4 = rh5Var2.j;
                                                            int o = rh5Var2.s.o();
                                                            Object r = rh5Var2.s.r();
                                                            boolean z15 = rh5Var2.m;
                                                            us8 us8Var = rh5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) os4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) os4Var3.get(d);
                                                            ki8 ki8Var2 = rh5Var2.l;
                                                            AtomicInteger atomicInteger2 = uh5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = b5f.d(str3, ci5Var.a);
                                                            vy6Var = vy6Var2;
                                                            long j21 = ci5Var.r;
                                                            long j22 = ci5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            yye.l(d3, "The uri must be set.");
                                                            w73 w73Var2 = new w73(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = ci5Var.n;
                                                                str5.getClass();
                                                                bArr2 = uh5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                q73Var = new mb(q73Var4, bArr, bArr2);
                                                            } else {
                                                                q73Var = q73Var4;
                                                            }
                                                            bi5Var = ci5Var.b;
                                                            if (bi5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = bi5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = uh5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = b5f.d(str3, bi5Var.a);
                                                                ki8Var = ki8Var2;
                                                                long j23 = bi5Var.r;
                                                                long j24 = bi5Var.s;
                                                                yye.l(d4, "The uri must be set.");
                                                                w73 w73Var3 = new w73(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    q73Var3 = new mb(q73Var4, bArr4, bArr3);
                                                                } else {
                                                                    q73Var3 = q73Var4;
                                                                }
                                                                q73Var2 = q73Var3;
                                                                z4 = z17;
                                                                w73Var = w73Var3;
                                                            } else {
                                                                ki8Var = ki8Var2;
                                                                w73Var = null;
                                                                q73Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + ci5Var.c;
                                                            int i2 = b3.j + ci5Var.d;
                                                            if (uh5Var == null) {
                                                                w73 w73Var4 = uh5Var.H;
                                                                boolean z18 = w73Var == w73Var4 || (w73Var != null && w73Var4 != null && w73Var.a.equals(w73Var4.a) && w73Var.e == w73Var4.e);
                                                                boolean z19 = b.equals(uh5Var.y) && uh5Var.Y;
                                                                um5Var = uh5Var.P;
                                                                b08Var = uh5Var.Q;
                                                                r31Var = (z18 && z19 && !uh5Var.a0 && uh5Var.x == i2) ? uh5Var.T : null;
                                                            } else {
                                                                um5Var = new um5(null);
                                                                b08Var = new b08(10);
                                                                r31Var = null;
                                                            }
                                                            um5 um5Var2 = um5Var;
                                                            b08 b08Var2 = b08Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = ci5Var.w;
                                                            SparseArray sparseArray = (SparseArray) us8Var.b;
                                                            kvbVar = (kvb) sparseArray.get(i2);
                                                            if (kvbVar == null) {
                                                                kvbVar = new kvb(9223372036854775806L);
                                                                sparseArray.put(i2, kvbVar);
                                                            }
                                                            qxVar.c = new uh5(rb3Var, q73Var, w73Var2, ip4Var, z3, q73Var2, w73Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, kvbVar, ci5Var.f, r31Var, um5Var2, b08Var2, z2, z14, ki8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                rb3 rb3Var2 = rh5Var2.a;
                                                q73 q73Var42 = rh5Var2.b;
                                                ip4 ip4Var2 = rh5Var2.f[m];
                                                List list42 = rh5Var2.j;
                                                int o2 = rh5Var2.s.o();
                                                Object r2 = rh5Var2.s.r();
                                                boolean z152 = rh5Var2.m;
                                                us8 us8Var2 = rh5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                ki8 ki8Var22 = rh5Var2.l;
                                                AtomicInteger atomicInteger22 = uh5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = b5f.d(str3, ci5Var.a);
                                                vy6Var = vy6Var2;
                                                long j212 = ci5Var.r;
                                                long j222 = ci5Var.s;
                                                if (!z13) {
                                                }
                                                yye.l(d32, "The uri must be set.");
                                                w73 w73Var22 = new w73(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                bi5Var = ci5Var.b;
                                                if (bi5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + ci5Var.c;
                                                int i22 = b3.j + ci5Var.d;
                                                if (uh5Var == null) {
                                                }
                                                um5 um5Var22 = um5Var;
                                                b08 b08Var22 = b08Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = ci5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) us8Var2.b;
                                                kvbVar = (kvb) sparseArray2.get(i22);
                                                if (kvbVar == null) {
                                                }
                                                qxVar.c = new uh5(rb3Var2, q73Var, w73Var22, ip4Var2, z3, q73Var2, w73Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, kvbVar, ci5Var.f, r31Var, um5Var22, b08Var22, z2, z14, ki8Var, str2);
                                            }
                                        }
                                        vy6Var = vy6Var2;
                                    }
                                }
                            }
                            uh5Var = uh5Var3;
                            rh5Var2 = rh5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            op5 op5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = pi5VarArr[a].b();
                                ub3Var = (ub3) vb3Var.d.get(b42);
                                if (ub3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = qxVar.b;
                        zh2Var = (zh2) qxVar.c;
                        Uri uri = (Uri) qxVar.d;
                        if (zh2Var != null) {
                            long j28 = this.l0;
                            if (j28 != Long.MIN_VALUE && zh2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (zh2Var == null) {
                                            if (uri == null || (ub3Var2 = (ub3) ((vh5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            ub3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (zh2Var instanceof uh5) {
                                            uh5 uh5Var4 = (uh5) zh2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!x().h()) {
                                                    w(arrayList.size() - 1);
                                                }
                                                if (uh5Var4.E && uh5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((uh5) arrayList.get(size)).h;
                                                        long j30 = uh5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && i(size)) {
                                                            w(size);
                                                            uh5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = uh5Var4;
                                            this.W = uh5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(uh5Var4);
                                            lp5 p = op5.p();
                                            for (ti5 ti5Var3 : this.M) {
                                                p.c(Integer.valueOf(ti5Var3.z()));
                                            }
                                            rb9 f3 = p.f();
                                            uh5Var4.U = this;
                                            uh5Var4.Z = f3;
                                            for (ti5 ti5Var4 : this.M) {
                                                ti5Var4.getClass();
                                                ti5Var4.F = uh5Var4.w;
                                                if (uh5Var4.c0) {
                                                    ti5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = zh2Var;
                                        vy6Var.w0(zh2Var, this, this.r.v3(zh2Var.c));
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
                uh5 uh5Var32 = uh5Var2;
                rh5Var.s.b(j10, j11, j3, list, b2);
                int m2 = rh5Var.s.m();
                if (a == m2) {
                }
                b = pi5VarArr[m2].b();
                th5 th5Var2 = rh5Var.h;
                if (th5Var2 == null) {
                }
                if (vb3Var.h(b)) {
                }
                z5 = qxVar.b;
                zh2Var = (zh2) qxVar.c;
                Uri uri2 = (Uri) qxVar.d;
                if (zh2Var != null) {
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

    @Override // vaa
    public final long t() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.h0;
        }
        long j = this.g0;
        uh5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            x = arrayList.size() > 1 ? (uh5) b00.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (ti5 ti5Var : this.M) {
                j = Math.max(j, ti5Var.s());
            }
        }
        return j;
    }

    @Override // vaa
    public final void u(long j) {
        vy6 vy6Var = this.s;
        if (vy6Var.U() || z()) {
            return;
        }
        boolean Z = vy6Var.Z();
        rh5 rh5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (Z) {
            zh2 zh2Var = this.L;
            zh2Var.getClass();
            if (!(zh2Var instanceof uh5) || i(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || zh2Var.h < j2) {
                    if (!(rh5Var.o == null ? rh5Var.s.g(j, zh2Var, list) : false)) {
                        return;
                    }
                }
                vy6Var.u();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && rh5Var.c((uh5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            w(size);
        }
        int min = Math.min(arrayList.size(), (rh5Var.o != null || rh5Var.s.length() < 2) ? list.size() : rh5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((uh5) arrayList.get(min - 1)).h >= this.l0) {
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
        yye.p(!this.s.Z());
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
        uh5 uh5Var = (uh5) arrayList.get(i);
        xec.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(uh5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, uh5Var.h);
        } else {
            ((uh5) ate.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(uh5Var.h, this.R, j);
    }

    public final uh5 x() {
        return (uh5) b00.g(1, this.E);
    }

    public final boolean z() {
        return this.h0 != -9223372036854775807L;
    }

    @Override // p84
    public final void m0(k1a k1aVar) {
    }
}
