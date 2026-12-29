// default package

import android.os.SystemClock;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rj2 implements y2a, iia, kh6, oh6 {
    public final w2a[] H;
    public final c57 I;
    public mj2 J;
    public et4 K;
    public e83 L;
    public long M;
    public long N;
    public int O;
    public pi0 P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public long U;
    public boolean V;
    public final int a;
    public final int[] b;
    public final et4[] c;
    public final boolean[] d;
    public final zc3 e;
    public final e83 f;
    public final wq h;
    public final d8i n;
    public final d57 r;
    public final f51 s;
    public final ArrayList w;
    public final List x;
    public final w2a y;

    public rj2(int i, int[] iArr, et4[] et4VarArr, zc3 zc3Var, e83 e83Var, cl2 cl2Var, long j, fv3 fv3Var, cv3 cv3Var, d8i d8iVar, wq wqVar, boolean z, long j2, oj9 oj9Var) {
        this.a = i;
        this.b = iArr;
        this.c = et4VarArr;
        this.e = zc3Var;
        this.f = e83Var;
        this.h = wqVar;
        this.n = d8iVar;
        this.r = oj9Var != null ? new d57((Object) oj9Var, (byte) 5) : new d57("ChunkSampleStream");
        this.s = new f51((byte) 3);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new w2a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        w2a[] w2aVarArr = new w2a[i2];
        fv3Var.getClass();
        w2a w2aVar = new w2a(cl2Var, fv3Var, cv3Var);
        this.y = w2aVar;
        iArr2[0] = i;
        w2aVarArr[0] = w2aVar;
        int i3 = 0;
        while (i3 < length) {
            w2a w2aVar2 = new w2a(cl2Var, null, null);
            this.H[i3] = w2aVar2;
            int i4 = i3 + 1;
            w2aVarArr[i4] = w2aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new c57(iArr2, w2aVarArr, (byte) 7);
        this.M = j;
        this.N = j;
        this.U = Long.MIN_VALUE;
        this.Q = z;
        if (!z || j2 == -9223372036854775807L) {
            return;
        }
        this.Q = false;
        this.R = j2 < j;
    }

    public final boolean A() {
        return ((!this.Q && !this.R) || this.V || this.r.Q()) ? false : true;
    }

    public final void B() {
        int C = C(this.y.v(), this.O - 1);
        while (true) {
            int i = this.O;
            if (i > C) {
                return;
            }
            this.O = i + 1;
            pi0 pi0Var = (pi0) this.w.get(i);
            et4 et4Var = pi0Var.d;
            if (!et4Var.equals(this.K)) {
                this.h.i(this.a, et4Var, pi0Var.e, pi0Var.f, pi0Var.h);
            }
            this.K = et4Var;
        }
    }

    public final int C(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.w;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((pi0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void D(e83 e83Var) {
        this.L = e83Var;
        w2a w2aVar = this.y;
        w2aVar.l();
        zu3 zu3Var = w2aVar.h;
        if (zu3Var != null) {
            zu3Var.c(w2aVar.e);
            w2aVar.h = null;
            w2aVar.g = null;
        }
        for (w2a w2aVar2 : this.H) {
            w2aVar2.l();
            zu3 zu3Var2 = w2aVar2.h;
            if (zu3Var2 != null) {
                zu3Var2.c(w2aVar2.e);
                w2aVar2.h = null;
                w2aVar2.g = null;
            }
        }
        this.r.Y(this);
    }

    @Override // kh6
    public final void E(nh6 nh6Var, long j, long j2) {
        mj2 mj2Var = (mj2) nh6Var;
        this.J = null;
        zc3 zc3Var = this.e;
        xc3[] xc3VarArr = zc3Var.h;
        if (mj2Var instanceof jw5) {
            int e = zc3Var.i.e(((jw5) mj2Var).d);
            xc3 xc3Var = xc3VarArr[e];
            if (xc3Var.d == null) {
                g51 g51Var = xc3Var.a;
                g51Var.getClass();
                nj2 a = g51Var.a();
                if (a != null) {
                    tl9 tl9Var = xc3Var.b;
                    xc3VarArr[e] = new xc3(xc3Var.e, tl9Var, xc3Var.c, xc3Var.a, xc3Var.f, new ui2(a, tl9Var.c, (byte) 1));
                }
            }
        }
        jq8 jq8Var = zc3Var.g;
        if (jq8Var != null) {
            long j3 = jq8Var.d;
            if (j3 == -9223372036854775807L || mj2Var.n > j3) {
                jq8Var.d = mj2Var.n;
            }
            jq8Var.e.h = true;
        }
        hh6 hh6Var = new hh6(mj2Var.a, mj2Var.b, j);
        vbb vbbVar = mj2Var.r;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        this.n.getClass();
        this.h.r(ih6Var, mj2Var.c, this.a, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n);
        this.f.p(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025 A[LOOP:0: B:11:0x0023->B:12:0x0025, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(long j) {
        boolean z;
        if (this.V) {
            long j2 = this.U;
            if (j2 != Long.MIN_VALUE && (j == Long.MIN_VALUE || j > j2)) {
                z = true;
                this.U = j;
                this.y.K(j);
                for (w2a w2aVar : this.H) {
                    w2aVar.K(j);
                }
                if (z) {
                    return;
                }
                this.V = false;
                this.f.p(this);
                return;
            }
        }
        z = false;
        this.U = j;
        this.y.K(j);
        while (r4 < r3) {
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
        this.h.v(new ih6(hh6Var), mj2Var.c, this.a, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n, i);
    }

    @Override // y2a
    public final int a() {
        if (this.Q) {
            return 2;
        }
        return this.R ? 4 : 0;
    }

    @Override // oh6
    public final void c() {
        w2a w2aVar = this.y;
        w2aVar.G(true);
        zu3 zu3Var = w2aVar.h;
        if (zu3Var != null) {
            zu3Var.c(w2aVar.e);
            w2aVar.h = null;
            w2aVar.g = null;
        }
        for (w2a w2aVar2 : this.H) {
            w2aVar2.G(true);
            zu3 zu3Var2 = w2aVar2.h;
            if (zu3Var2 != null) {
                zu3Var2.c(w2aVar2.e);
                w2aVar2.h = null;
                w2aVar2.g = null;
            }
        }
        for (xc3 xc3Var : this.e.h) {
            g51 g51Var = xc3Var.a;
            if (g51Var != null) {
                g51Var.a.release();
            }
        }
        e83 e83Var = this.L;
        if (e83Var != null) {
            synchronized (e83Var) {
                jq8 jq8Var = (jq8) e83Var.H.remove(this);
                if (jq8Var != null) {
                    w2a w2aVar3 = jq8Var.a;
                    w2aVar3.G(true);
                    zu3 zu3Var3 = w2aVar3.h;
                    if (zu3Var3 != null) {
                        zu3Var3.c(null);
                        w2aVar3.h = null;
                        w2aVar3.g = null;
                    }
                }
            }
        }
    }

    @Override // y2a
    public final boolean d() {
        return !z() && this.y.A(this.V);
    }

    @Override // y2a
    public final void e() {
        d57 d57Var = this.r;
        d57Var.e();
        this.y.C();
        if (d57Var.T()) {
            return;
        }
        zc3 zc3Var = this.e;
        jj0 jj0Var = zc3Var.l;
        if (jj0Var != null) {
            throw jj0Var;
        }
        zc3Var.a.e();
    }

    @Override // iia
    public final boolean f() {
        return this.r.T();
    }

    @Override // kh6
    public final void i(nh6 nh6Var, long j, long j2, boolean z) {
        mj2 mj2Var = (mj2) nh6Var;
        this.J = null;
        this.P = null;
        hh6 hh6Var = new hh6(mj2Var.a, mj2Var.b, j);
        vbb vbbVar = mj2Var.r;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        this.n.getClass();
        this.h.o(ih6Var, mj2Var.c, this.a, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n);
        if (z) {
            return;
        }
        if (z()) {
            this.y.G(false);
            for (w2a w2aVar : this.H) {
                w2aVar.G(false);
            }
        } else if (mj2Var instanceof pi0) {
            ArrayList arrayList = this.w;
            w(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.M = this.N;
            }
        }
        this.f.p(this);
    }

    @Override // iia
    public final long j() {
        if (z()) {
            return this.M;
        }
        if (this.V) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    @Override // y2a
    public final int o(long j) {
        boolean z = !this.S && A();
        if (z() || z || this.T) {
            return 0;
        }
        boolean z2 = this.V;
        w2a w2aVar = this.y;
        int x = w2aVar.x(j, z2);
        pi0 pi0Var = this.P;
        if (pi0Var != null) {
            x = Math.min(x, pi0Var.d(0) - w2aVar.v());
        }
        w2aVar.L(x);
        B();
        return x;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0298  */
    @Override // kh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lh6 o0(nh6 nh6Var, long j, long j2, IOException iOException, int i) {
        d8i d8iVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        lh6 lh6Var;
        boolean a;
        mj2 mj2Var = (mj2) nh6Var;
        vbb vbbVar = mj2Var.r;
        et4 et4Var = mj2Var.d;
        long j4 = mj2Var.h;
        long j5 = vbbVar.b;
        boolean z5 = mj2Var instanceof pi0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && y(size)) ? false : true;
        hh6 hh6Var = new hh6(mj2Var.a, mj2Var.b, j);
        vbb vbbVar2 = mj2Var.r;
        hh6Var.d = vbbVar2.c;
        hh6Var.e = vbbVar2.d;
        hh6Var.f = j2;
        hh6Var.g = j5;
        ih6 ih6Var = new ih6(hh6Var);
        lbf.n0(j4);
        lbf.n0(mj2Var.n);
        ne neVar = new ne(iOException, i, (byte) 7);
        zc3 zc3Var = this.e;
        xc3[] xc3VarArr = zc3Var.h;
        zia ziaVar = zc3Var.b;
        d8i d8iVar2 = this.n;
        if (z6) {
            jq8 jq8Var = zc3Var.g;
            if (jq8Var != null) {
                long j6 = jq8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                kq8 kq8Var = jq8Var.e;
                if (kq8Var.f.d) {
                    if (!kq8Var.n) {
                        if (z7) {
                            if (kq8Var.h) {
                                kq8Var.n = true;
                                kq8Var.h = false;
                                j83 j83Var = (j83) kq8Var.b.b;
                                j83Var.I.removeCallbacks(j83Var.x);
                                j83Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    d8iVar = d8iVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            lh6Var = d57.y;
                            if (z2) {
                                wyh.q(w(size) == mj2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.M = this.N;
                                }
                            }
                            if (lh6Var == null) {
                                d8iVar.getClass();
                                long g = d8i.g(neVar);
                                lh6Var = g != -9223372036854775807L ? new lh6(0, g) : d57.H;
                            }
                            lh6 lh6Var2 = lh6Var;
                            a = lh6Var2.a();
                            this.h.s(ih6Var, mj2Var.c, this.a, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n, iOException, !a);
                            if (!a) {
                                this.J = null;
                                d8iVar.getClass();
                                this.f.p(this);
                            }
                            return lh6Var2;
                        }
                        tgg.g("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    lh6Var = null;
                    if (lh6Var == null) {
                    }
                    lh6 lh6Var22 = lh6Var;
                    a = lh6Var22.a();
                    this.h.s(ih6Var, mj2Var.c, this.a, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return lh6Var22;
                }
            }
            if (!zc3Var.j.d && (mj2Var instanceof hu6) && (iOException instanceof cp5) && ((cp5) iOException).c == 404) {
                xc3 xc3Var = xc3VarArr[zc3Var.i.e(mj2Var.d)];
                long c = xc3Var.c();
                if (c != -1 && c != 0) {
                    k83 k83Var = xc3Var.d;
                    k83Var.getClass();
                    if (((hu6) mj2Var).b() > ((k83Var.M0() + xc3Var.f) + c) - 1) {
                        zc3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        d8iVar = d8iVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        lh6Var = null;
                        if (lh6Var == null) {
                        }
                        lh6 lh6Var222 = lh6Var;
                        a = lh6Var222.a();
                        this.h.s(ih6Var, mj2Var.c, this.a, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return lh6Var222;
                    }
                }
            }
            xc3 xc3Var2 = xc3VarArr[zc3Var.i.e(et4Var)];
            tl9 tl9Var = xc3Var2.b;
            wi0 wi0Var = xc3Var2.c;
            wi0 N = ziaVar.N(tl9Var.b);
            if (N == null || wi0Var.equals(N)) {
                sa4 sa4Var = zc3Var.i;
                fv5 fv5Var = xc3Var2.b.b;
                d8iVar = d8iVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = sa4Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (sa4Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < fv5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((wi0) fv5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList f = ziaVar.f(fv5Var);
                for (int i5 = 0; i5 < f.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((wi0) f.get(i5)).c));
                }
                fh6 fh6Var = new fh6(false, size2, size2 - hashSet2.size(), length, i2);
                if (fh6Var.a(2) || fh6Var.a(1)) {
                    d8iVar.getClass();
                    gh6 e = d8i.e(fh6Var, neVar);
                    if (e != null) {
                        long j7 = e.b;
                        byte b = e.a;
                        if (fh6Var.a(b)) {
                            if (b == 2) {
                                sa4 sa4Var2 = zc3Var.i;
                                z4 = sa4Var2.p(sa4Var2.e(et4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = wi0Var.b;
                                    HashMap hashMap = (HashMap) ziaVar.b;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = lbf.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = wi0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) ziaVar.c;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = lbf.a;
                                            elapsedRealtime2 = Math.max(elapsedRealtime2, l2.longValue());
                                        }
                                        hashMap2.put(valueOf, Long.valueOf(elapsedRealtime2));
                                    }
                                    z4 = true;
                                }
                                z4 = false;
                            }
                            if (z4) {
                            }
                            lh6Var = null;
                            if (lh6Var == null) {
                            }
                            lh6 lh6Var2222 = lh6Var;
                            a = lh6Var2222.a();
                            this.h.s(ih6Var, mj2Var.c, this.a, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return lh6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            d8iVar = d8iVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            lh6Var = null;
            if (lh6Var == null) {
            }
            lh6 lh6Var22222 = lh6Var;
            a = lh6Var22222.a();
            this.h.s(ih6Var, mj2Var.c, this.a, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n, iOException, !a);
            if (!a) {
            }
            return lh6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        d8iVar = d8iVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        lh6Var = null;
        if (lh6Var == null) {
        }
        lh6 lh6Var222222 = lh6Var;
        a = lh6Var222222.a();
        this.h.s(ih6Var, mj2Var.c, this.a, mj2Var.d, mj2Var.e, mj2Var.f, mj2Var.h, mj2Var.n, iOException, !a);
        if (!a) {
        }
        return lh6Var222222;
    }

    @Override // y2a
    public final int p(ey3 ey3Var, xb3 xb3Var, int i) {
        boolean z = !this.S && A();
        if (z() || z || this.T) {
            return -3;
        }
        pi0 pi0Var = this.P;
        w2a w2aVar = this.y;
        if (pi0Var != null && pi0Var.d(0) <= w2aVar.v()) {
            return -3;
        }
        B();
        return w2aVar.F(ey3Var, xb3Var, i, this.V);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // iia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(wh6 wh6Var) {
        long j;
        List list;
        f51 f51Var;
        long j2;
        boolean z;
        xc3[] xc3VarArr;
        long j3;
        d57 d57Var;
        f51 f51Var2;
        List list2;
        boolean z2;
        long j4;
        long k;
        long j5;
        Object px2Var;
        vc9 vc9Var;
        long k2;
        boolean z3;
        boolean z4;
        mj2 mj2Var;
        boolean z5;
        long j6;
        if (this.V) {
            return false;
        }
        d57 d57Var2 = this.r;
        if (d57Var2.T() || d57Var2.Q()) {
            return false;
        }
        boolean z6 = z();
        if (z6) {
            list = Collections.EMPTY_LIST;
            j = this.M;
        } else {
            j = x().n;
            list = this.x;
        }
        List list3 = list;
        zc3 zc3Var = this.e;
        jj0 jj0Var = zc3Var.l;
        f51 f51Var3 = this.s;
        if (jj0Var == null) {
            f51Var = f51Var3;
            long j7 = wh6Var.a;
            long j8 = j - j7;
            j2 = -9223372036854775807L;
            z = z6;
            long X = lbf.X(zc3Var.j.b(zc3Var.k).b) + lbf.X(zc3Var.j.a) + j;
            jq8 jq8Var = zc3Var.g;
            if (jq8Var != null) {
                kq8 kq8Var = jq8Var.e;
                a83 a83Var = kq8Var.f;
                j75 j75Var = kq8Var.b;
                if (!a83Var.d) {
                    z3 = false;
                } else if (kq8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = kq8Var.e.ceilingEntry(Long.valueOf(a83Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= X) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        j83 j83Var = (j83) j75Var.b;
                        long j9 = j83Var.P;
                        if (j9 == -9223372036854775807L || j9 < longValue) {
                            j83Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && kq8Var.h) {
                        kq8Var.n = true;
                        kq8Var.h = false;
                        j83 j83Var2 = (j83) j75Var.b;
                        j83Var2.I.removeCallbacks(j83Var2.x);
                        j83Var2.D();
                    }
                }
            }
            long X2 = lbf.X(lbf.G(zc3Var.f));
            a83 a83Var2 = zc3Var.j;
            long j10 = a83Var2.a;
            long X3 = j10 == -9223372036854775807L ? -9223372036854775807L : X2 - lbf.X(j10 + a83Var2.b(zc3Var.k).b);
            hu6 hu6Var = list3.isEmpty() ? null : (hu6) oq1.n(1, list3);
            int length = zc3Var.i.length();
            iu6[] iu6VarArr = new iu6[length];
            int i = 0;
            while (true) {
                xc3VarArr = zc3Var.h;
                if (i >= length) {
                    break;
                }
                xc3 xc3Var = xc3VarArr[i];
                k83 k83Var = xc3Var.d;
                long j11 = X3;
                long j12 = xc3Var.f;
                long j13 = xc3Var.e;
                yji yjiVar = iu6.z;
                if (k83Var == null) {
                    iu6VarArr[i] = yjiVar;
                } else {
                    k83Var.getClass();
                    long x = k83Var.x(j13, X2) + j12;
                    long b = xc3Var.b(X2);
                    if (hu6Var != null) {
                        k2 = hu6Var.b();
                    } else {
                        k83 k83Var2 = xc3Var.d;
                        k83Var2.getClass();
                        k2 = lbf.k(k83Var2.p0(j, j13) + j12, x, b);
                    }
                    long j14 = k2;
                    if (j14 < x) {
                        iu6VarArr[i] = yjiVar;
                    } else {
                        iu6VarArr[i] = new yc3(zc3Var.b(i), j14, b);
                    }
                }
                i++;
                X3 = j11;
            }
            long j15 = X3;
            long j16 = 0;
            if (!zc3Var.j.d || xc3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = xc3VarArr[0].d(xc3VarArr[0].b(X2));
                a83 a83Var3 = zc3Var.j;
                long j17 = a83Var3.a;
                long min = Math.min(j17 == -9223372036854775807L ? -9223372036854775807L : X2 - lbf.X(j17 + a83Var3.b(zc3Var.k).b), d) - j7;
                j16 = 0;
                j3 = Math.max(0L, min);
            }
            d57Var = d57Var2;
            f51Var2 = f51Var;
            long j18 = j16;
            zc3Var.i.b(j7, j8, j3, list3, iu6VarArr);
            int d2 = zc3Var.i.d();
            SystemClock.elapsedRealtime();
            xc3 b2 = zc3Var.b(d2);
            long j19 = b2.e;
            long j20 = b2.f;
            k83 k83Var3 = b2.d;
            wi0 wi0Var = b2.c;
            g51 g51Var = b2.a;
            tl9 tl9Var = b2.b;
            if (g51Var != null) {
                vc9 vc9Var2 = g51Var.r == null ? tl9Var.e : null;
                if (k83Var3 == null) {
                    list2 = list3;
                    vc9Var = tl9Var.d();
                } else {
                    list2 = list3;
                    vc9Var = null;
                }
                if (vc9Var2 != null || vc9Var != null) {
                    i93 i93Var = zc3Var.e;
                    et4 n = zc3Var.i.n();
                    int o = zc3Var.i.o();
                    Object r = zc3Var.i.r();
                    if (vc9Var2 != null) {
                        vc9 a = vc9Var2.a(vc9Var, wi0Var.a);
                        if (a != null) {
                            vc9Var2 = a;
                        }
                    } else {
                        vc9Var.getClass();
                        vc9Var2 = vc9Var;
                    }
                    f51Var2.c = new jw5(i93Var, ujh.a(tl9Var, wi0Var.a, vc9Var2, 0), n, o, r, b2.a);
                    z4 = f51Var2.b;
                    mj2Var = (mj2) f51Var2.c;
                    f51Var2.c = null;
                    f51Var2.b = false;
                    if (mj2Var != null) {
                        long j21 = this.U;
                        if (j21 != Long.MIN_VALUE && mj2Var.h >= j21) {
                            z5 = true;
                            if (!z4) {
                                j6 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (mj2Var == null) {
                                        return false;
                                    }
                                    this.J = mj2Var;
                                    boolean z7 = mj2Var instanceof pi0;
                                    c57 c57Var = this.I;
                                    if (z7) {
                                        pi0 pi0Var = (pi0) mj2Var;
                                        if (z) {
                                            long j22 = pi0Var.h;
                                            long j23 = this.M;
                                            if (j22 < j23) {
                                                this.y.t = j23;
                                                for (w2a w2aVar : this.H) {
                                                    w2aVar.t = this.M;
                                                }
                                                this.R = this.Q;
                                            }
                                            this.Q = false;
                                            this.M = j2;
                                        }
                                        pi0Var.y = c57Var;
                                        w2a[] w2aVarArr = (w2a[]) c57Var.c;
                                        int[] iArr = new int[w2aVarArr.length];
                                        for (int i2 = 0; i2 < w2aVarArr.length; i2++) {
                                            iArr[i2] = w2aVarArr[i2].z();
                                        }
                                        pi0Var.H = iArr;
                                        this.w.add(pi0Var);
                                    } else if (mj2Var instanceof jw5) {
                                        ((jw5) mj2Var).w = c57Var;
                                    }
                                    d57Var.q0(mj2Var, this, this.n.f(mj2Var.c));
                                    return true;
                                }
                                j6 = j2;
                            }
                            this.M = j6;
                            this.V = true;
                            return true;
                        }
                    }
                    z5 = false;
                    if (!z4) {
                    }
                    this.M = j6;
                    this.V = true;
                    return true;
                }
            } else {
                list2 = list3;
            }
            a83 a83Var4 = zc3Var.j;
            boolean z8 = a83Var4.d && zc3Var.k == a83Var4.l.size() + (-1);
            boolean z9 = (z8 && j19 == -9223372036854775807L) ? false : true;
            if (b2.c() == j18) {
                f51Var2.b = z9;
            } else {
                k83Var3.getClass();
                boolean z10 = z9;
                long x2 = k83Var3.x(j19, X2) + j20;
                long b3 = b2.b(X2);
                if (z8) {
                    long d3 = b2.d(b3);
                    z2 = z10 & ((d3 - b2.e(b3)) + d3 >= j19);
                } else {
                    z2 = z10;
                }
                if (hu6Var != null) {
                    k = hu6Var.b();
                    j4 = b3;
                } else {
                    k83Var3.getClass();
                    j4 = b3;
                    k = lbf.k(k83Var3.p0(j, j19) + j20, x2, j4);
                }
                long j24 = k;
                if (j24 < x2) {
                    zc3Var.l = new jj0();
                } else {
                    if (j24 <= j4) {
                        long j25 = j;
                        if (!zc3Var.m || j24 < j4) {
                            if (!z2 || b2.e(j24) < j19) {
                                long j26 = 1;
                                int min2 = (int) Math.min(1L, (j4 - j24) + 1);
                                if (j19 != -9223372036854775807L) {
                                    while (min2 > 1) {
                                        j5 = j26;
                                        if (b2.e((min2 + j24) - j5) < j19) {
                                            break;
                                        }
                                        min2--;
                                        j26 = j5;
                                    }
                                }
                                j5 = j26;
                                long j27 = list2.isEmpty() ? j25 : -9223372036854775807L;
                                i93 i93Var2 = zc3Var.e;
                                int i3 = zc3Var.d;
                                et4 n2 = zc3Var.i.n();
                                int o2 = zc3Var.i.o();
                                Object r2 = zc3Var.i.r();
                                long e = b2.e(j24);
                                k83Var3.getClass();
                                vc9 D = k83Var3.D(j24 - j20);
                                if (g51Var == null) {
                                    px2Var = new kwa(i93Var2, ujh.a(tl9Var, wi0Var.a, D, b2.f(j24, j15) ? 0 : 8), n2, o2, r2, e, b2.d(j24), j24, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        k83Var3.getClass();
                                        vc9 a2 = D.a(k83Var3.D((j24 + i4) - j20), wi0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        D = a2;
                                    }
                                    long j28 = (j24 + i5) - j5;
                                    long d4 = b2.d(j28);
                                    px2Var = new px2(i93Var2, ujh.a(tl9Var, wi0Var.a, D, b2.f(j28, j15) ? 0 : 8), n2, o2, r2, e, d4, j27, (j19 == -9223372036854775807L || j19 > d4) ? -9223372036854775807L : j19, j24, i5, xn7.k(n2.t) ? e : -tl9Var.c, b2.a);
                                }
                                f51Var2.c = px2Var;
                            } else {
                                f51Var2.b = true;
                            }
                        }
                    }
                    f51Var2.b = z2;
                }
            }
            z4 = f51Var2.b;
            mj2Var = (mj2) f51Var2.c;
            f51Var2.c = null;
            f51Var2.b = false;
            if (mj2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.M = j6;
            this.V = true;
            return true;
        }
        z = z6;
        f51Var = f51Var3;
        j2 = -9223372036854775807L;
        d57Var = d57Var2;
        f51Var2 = f51Var;
        z4 = f51Var2.b;
        mj2Var = (mj2) f51Var2.c;
        f51Var2.c = null;
        f51Var2.b = false;
        if (mj2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.M = j6;
        this.V = true;
        return true;
    }

    @Override // iia
    public final long u() {
        if (this.V) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.M;
        }
        long j = this.N;
        pi0 x = x();
        if (!x.c()) {
            ArrayList arrayList = this.w;
            x = arrayList.size() > 1 ? (pi0) h50.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // iia
    public final void v(long j) {
        boolean z;
        d57 d57Var = this.r;
        if (d57Var.Q() || z()) {
            return;
        }
        boolean T = d57Var.T();
        List list = this.x;
        zc3 zc3Var = this.e;
        ArrayList arrayList = this.w;
        if (T) {
            mj2 mj2Var = this.J;
            mj2Var.getClass();
            boolean z2 = mj2Var instanceof pi0;
            if (z2 && y(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.U;
            if (j2 == Long.MIN_VALUE || mj2Var.h < j2) {
                if (!(zc3Var.l == null ? zc3Var.i.g(j, mj2Var, list) : false)) {
                    return;
                }
            }
            d57Var.v();
            if (z2) {
                this.P = (pi0) mj2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (zc3Var.l != null || zc3Var.i.length() < 2) ? list.size() : zc3Var.i.k(j, list));
        if (this.U != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((pi0) arrayList.get(min - 1)).h >= this.U) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            wyh.q(!d57Var.T());
            int size = arrayList.size();
            while (true) {
                if (min >= size) {
                    min = -1;
                    break;
                } else if (!y(min)) {
                    break;
                } else {
                    min++;
                }
            }
            if (min != -1) {
                long j3 = x().n;
                pi0 w = w(min);
                if (arrayList.isEmpty()) {
                    this.M = this.N;
                }
                this.V = false;
                this.h.B(w.h, this.a, j3);
            }
        }
        if (z) {
            this.M = -9223372036854775807L;
            this.V = true;
        }
    }

    public final pi0 w(int i) {
        ArrayList arrayList = this.w;
        pi0 pi0Var = (pi0) arrayList.get(i);
        lbf.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(pi0Var.d(0));
        while (true) {
            w2a[] w2aVarArr = this.H;
            if (i2 >= w2aVarArr.length) {
                return pi0Var;
            }
            w2a w2aVar = w2aVarArr[i2];
            i2++;
            w2aVar.o(pi0Var.d(i2));
        }
    }

    public final pi0 x() {
        return (pi0) h50.g(1, this.w);
    }

    public final boolean y(int i) {
        int v;
        pi0 pi0Var = (pi0) this.w.get(i);
        if (this.y.v() > pi0Var.d(0)) {
            return true;
        }
        int i2 = 0;
        do {
            w2a[] w2aVarArr = this.H;
            if (i2 >= w2aVarArr.length) {
                return false;
            }
            v = w2aVarArr[i2].v();
            i2++;
        } while (v <= pi0Var.d(i2));
        return true;
    }

    public final boolean z() {
        return this.M != -9223372036854775807L;
    }
}
