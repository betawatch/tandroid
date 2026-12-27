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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dm2 implements v9a, spa, kn6, on6 {
    public final t9a[] H;
    public final ea7 I;
    public xl2 J;
    public bx4 K;
    public za3 L;
    public long M;
    public long N;
    public int O;
    public ij0 P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public long U;
    public boolean V;
    public final int a;
    public final int[] b;
    public final bx4[] c;
    public final boolean[] d;
    public final uf3 e;
    public final za3 f;
    public final jr h;
    public final jgg n;
    public final fa7 r;
    public final g61 s;
    public final ArrayList w;
    public final List x;
    public final t9a y;

    public dm2(int i, int[] iArr, bx4[] bx4VarArr, uf3 uf3Var, za3 za3Var, s63 s63Var, long j, ey3 ey3Var, by3 by3Var, jgg jggVar, jr jrVar, boolean z, long j2, cq9 cq9Var) {
        this.a = i;
        this.b = iArr;
        this.c = bx4VarArr;
        this.e = uf3Var;
        this.f = za3Var;
        this.h = jrVar;
        this.n = jggVar;
        this.r = cq9Var != null ? new fa7((Object) cq9Var, (byte) 5) : new fa7("ChunkSampleStream");
        this.s = new g61((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new t9a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        t9a[] t9aVarArr = new t9a[i2];
        ey3Var.getClass();
        t9a t9aVar = new t9a(s63Var, ey3Var, by3Var);
        this.y = t9aVar;
        iArr2[0] = i;
        t9aVarArr[0] = t9aVar;
        int i3 = 0;
        while (i3 < length) {
            t9a t9aVar2 = new t9a(s63Var, null, null);
            this.H[i3] = t9aVar2;
            int i4 = i3 + 1;
            t9aVarArr[i4] = t9aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new ea7((Object) iArr2, (Object) t9aVarArr, (byte) 7);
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
        return ((!this.Q && !this.R) || this.V || this.r.X()) ? false : true;
    }

    public final void B() {
        int C = C(this.y.v(), this.O - 1);
        while (true) {
            int i = this.O;
            if (i > C) {
                return;
            }
            this.O = i + 1;
            ij0 ij0Var = (ij0) this.w.get(i);
            bx4 bx4Var = ij0Var.d;
            if (!bx4Var.equals(this.K)) {
                this.h.j(this.a, bx4Var, ij0Var.e, ij0Var.f, ij0Var.h);
            }
            this.K = bx4Var;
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
        } while (((ij0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void D(za3 za3Var) {
        this.L = za3Var;
        t9a t9aVar = this.y;
        t9aVar.l();
        yx3 yx3Var = t9aVar.h;
        if (yx3Var != null) {
            yx3Var.c(t9aVar.e);
            t9aVar.h = null;
            t9aVar.g = null;
        }
        for (t9a t9aVar2 : this.H) {
            t9aVar2.l();
            yx3 yx3Var2 = t9aVar2.h;
            if (yx3Var2 != null) {
                yx3Var2.c(t9aVar2.e);
                t9aVar2.h = null;
                t9aVar2.g = null;
            }
        }
        this.r.i0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025 A[LOOP:0: B:11:0x0023->B:12:0x0025, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(long j) {
        boolean z;
        if (this.V) {
            long j2 = this.U;
            if (j2 != Long.MIN_VALUE && (j == Long.MIN_VALUE || j > j2)) {
                z = true;
                this.U = j;
                this.y.K(j);
                for (t9a t9aVar : this.H) {
                    t9aVar.K(j);
                }
                if (z) {
                    return;
                }
                this.V = false;
                this.f.c0(this);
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

    @Override // kn6
    public final void G(nn6 nn6Var, long j, long j2) {
        xl2 xl2Var = (xl2) nn6Var;
        this.J = null;
        uf3 uf3Var = this.e;
        sf3[] sf3VarArr = uf3Var.h;
        if (xl2Var instanceof v16) {
            int e = uf3Var.i.e(((v16) xl2Var).d);
            sf3 sf3Var = sf3VarArr[e];
            if (sf3Var.d == null) {
                h61 h61Var = sf3Var.a;
                h61Var.getClass();
                yl2 a = h61Var.a();
                if (a != null) {
                    hs9 hs9Var = sf3Var.b;
                    sf3VarArr[e] = new sf3(sf3Var.e, hs9Var, sf3Var.c, sf3Var.a, sf3Var.f, new fl2(a, hs9Var.c, (byte) 1));
                }
            }
        }
        bw8 bw8Var = uf3Var.g;
        if (bw8Var != null) {
            long j3 = bw8Var.d;
            if (j3 == -9223372036854775807L || xl2Var.n > j3) {
                bw8Var.d = xl2Var.n;
            }
            bw8Var.e.h = true;
        }
        hn6 hn6Var = new hn6(xl2Var.a, xl2Var.b, j);
        kkb kkbVar = xl2Var.r;
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        in6 in6Var = new in6(hn6Var);
        this.n.getClass();
        this.h.r(in6Var, xl2Var.c, this.a, xl2Var.d, xl2Var.e, xl2Var.f, xl2Var.h, xl2Var.n);
        this.f.c0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0298  */
    @Override // kn6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ln6 M0(nn6 nn6Var, long j, long j2, IOException iOException, int i) {
        jgg jggVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        ln6 ln6Var;
        boolean a;
        xl2 xl2Var = (xl2) nn6Var;
        kkb kkbVar = xl2Var.r;
        bx4 bx4Var = xl2Var.d;
        long j4 = xl2Var.h;
        long j5 = kkbVar.b;
        boolean z5 = xl2Var instanceof ij0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && y(size)) ? false : true;
        hn6 hn6Var = new hn6(xl2Var.a, xl2Var.b, j);
        kkb kkbVar2 = xl2Var.r;
        hn6Var.d = kkbVar2.c;
        hn6Var.e = kkbVar2.d;
        hn6Var.f = j2;
        hn6Var.g = j5;
        in6 in6Var = new in6(hn6Var);
        ufe.n0(j4);
        ufe.n0(xl2Var.n);
        re reVar = new re(iOException, i, (byte) 6);
        uf3 uf3Var = this.e;
        sf3[] sf3VarArr = uf3Var.h;
        jqa jqaVar = uf3Var.b;
        jgg jggVar2 = this.n;
        if (z6) {
            bw8 bw8Var = uf3Var.g;
            if (bw8Var != null) {
                long j6 = bw8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                cw8 cw8Var = bw8Var.e;
                if (cw8Var.f.d) {
                    if (!cw8Var.n) {
                        if (z7) {
                            if (cw8Var.h) {
                                cw8Var.n = true;
                                cw8Var.h = false;
                                eb3 eb3Var = (eb3) cw8Var.b.a;
                                eb3Var.I.removeCallbacks(eb3Var.x);
                                eb3Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    jggVar = jggVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            ln6Var = fa7.y;
                            if (z2) {
                                v2h.q(w(size) == xl2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.M = this.N;
                                }
                            }
                            if (ln6Var == null) {
                                jggVar.getClass();
                                long g = jgg.g(reVar);
                                ln6Var = g != -9223372036854775807L ? new ln6(0, g) : fa7.H;
                            }
                            ln6 ln6Var2 = ln6Var;
                            a = ln6Var2.a();
                            this.h.s(in6Var, xl2Var.c, this.a, xl2Var.d, xl2Var.e, xl2Var.f, xl2Var.h, xl2Var.n, iOException, !a);
                            if (!a) {
                                this.J = null;
                                jggVar.getClass();
                                this.f.c0(this);
                            }
                            return ln6Var2;
                        }
                        flf.g("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    ln6Var = null;
                    if (ln6Var == null) {
                    }
                    ln6 ln6Var22 = ln6Var;
                    a = ln6Var22.a();
                    this.h.s(in6Var, xl2Var.c, this.a, xl2Var.d, xl2Var.e, xl2Var.f, xl2Var.h, xl2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return ln6Var22;
                }
            }
            if (!uf3Var.j.d && (xl2Var instanceof kz6) && (iOException instanceof nu5) && ((nu5) iOException).c == 404) {
                sf3 sf3Var = sf3VarArr[uf3Var.i.e(xl2Var.d)];
                long c = sf3Var.c();
                if (c != -1 && c != 0) {
                    fb3 fb3Var = sf3Var.d;
                    fb3Var.getClass();
                    if (((kz6) xl2Var).b() > ((fb3Var.R1() + sf3Var.f) + c) - 1) {
                        uf3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        jggVar = jggVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        ln6Var = null;
                        if (ln6Var == null) {
                        }
                        ln6 ln6Var222 = ln6Var;
                        a = ln6Var222.a();
                        this.h.s(in6Var, xl2Var.c, this.a, xl2Var.d, xl2Var.e, xl2Var.f, xl2Var.h, xl2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return ln6Var222;
                    }
                }
            }
            sf3 sf3Var2 = sf3VarArr[uf3Var.i.e(bx4Var)];
            hs9 hs9Var = sf3Var2.b;
            pj0 pj0Var = sf3Var2.c;
            pj0 F = jqaVar.F(hs9Var.b);
            if (F == null || pj0Var.equals(F)) {
                fe4 fe4Var = uf3Var.i;
                r06 r06Var = sf3Var2.b.b;
                jggVar = jggVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = fe4Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (fe4Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < r06Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((pj0) r06Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList d = jqaVar.d(r06Var);
                for (int i5 = 0; i5 < d.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((pj0) d.get(i5)).c));
                }
                fn6 fn6Var = new fn6(false, size2, size2 - hashSet2.size(), length, i2);
                if (fn6Var.a(2) || fn6Var.a(1)) {
                    jggVar.getClass();
                    gn6 d2 = jgg.d(fn6Var, reVar);
                    if (d2 != null) {
                        long j7 = d2.b;
                        byte b = d2.a;
                        if (fn6Var.a(b)) {
                            if (b == 2) {
                                fe4 fe4Var2 = uf3Var.i;
                                z4 = fe4Var2.p(fe4Var2.e(bx4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = pj0Var.b;
                                    HashMap hashMap = (HashMap) jqaVar.b;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = ufe.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = pj0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) jqaVar.c;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = ufe.a;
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
                            ln6Var = null;
                            if (ln6Var == null) {
                            }
                            ln6 ln6Var2222 = ln6Var;
                            a = ln6Var2222.a();
                            this.h.s(in6Var, xl2Var.c, this.a, xl2Var.d, xl2Var.e, xl2Var.f, xl2Var.h, xl2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return ln6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            jggVar = jggVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            ln6Var = null;
            if (ln6Var == null) {
            }
            ln6 ln6Var22222 = ln6Var;
            a = ln6Var22222.a();
            this.h.s(in6Var, xl2Var.c, this.a, xl2Var.d, xl2Var.e, xl2Var.f, xl2Var.h, xl2Var.n, iOException, !a);
            if (!a) {
            }
            return ln6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        jggVar = jggVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        ln6Var = null;
        if (ln6Var == null) {
        }
        ln6 ln6Var222222 = ln6Var;
        a = ln6Var222222.a();
        this.h.s(in6Var, xl2Var.c, this.a, xl2Var.d, xl2Var.e, xl2Var.f, xl2Var.h, xl2Var.n, iOException, !a);
        if (!a) {
        }
        return ln6Var222222;
    }

    @Override // v9a
    public final int a() {
        if (this.Q) {
            return 2;
        }
        return this.R ? 4 : 0;
    }

    @Override // v9a
    public final void b() {
        fa7 fa7Var = this.r;
        fa7Var.b();
        this.y.C();
        if (fa7Var.b0()) {
            return;
        }
        uf3 uf3Var = this.e;
        ck0 ck0Var = uf3Var.l;
        if (ck0Var != null) {
            throw ck0Var;
        }
        uf3Var.a.b();
    }

    @Override // on6
    public final void d() {
        t9a t9aVar = this.y;
        t9aVar.G(true);
        yx3 yx3Var = t9aVar.h;
        if (yx3Var != null) {
            yx3Var.c(t9aVar.e);
            t9aVar.h = null;
            t9aVar.g = null;
        }
        for (t9a t9aVar2 : this.H) {
            t9aVar2.G(true);
            yx3 yx3Var2 = t9aVar2.h;
            if (yx3Var2 != null) {
                yx3Var2.c(t9aVar2.e);
                t9aVar2.h = null;
                t9aVar2.g = null;
            }
        }
        for (sf3 sf3Var : this.e.h) {
            h61 h61Var = sf3Var.a;
            if (h61Var != null) {
                h61Var.a.release();
            }
        }
        za3 za3Var = this.L;
        if (za3Var != null) {
            synchronized (za3Var) {
                bw8 bw8Var = (bw8) za3Var.H.remove(this);
                if (bw8Var != null) {
                    t9a t9aVar3 = bw8Var.a;
                    t9aVar3.G(true);
                    yx3 yx3Var3 = t9aVar3.h;
                    if (yx3Var3 != null) {
                        yx3Var3.c(null);
                        t9aVar3.h = null;
                        t9aVar3.g = null;
                    }
                }
            }
        }
    }

    @Override // spa
    public final boolean f() {
        return this.r.b0();
    }

    @Override // spa
    public final long h() {
        if (z()) {
            return this.M;
        }
        if (this.V) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    @Override // v9a
    public final boolean j() {
        return !z() && this.y.A(this.V);
    }

    @Override // v9a
    public final int n(long j) {
        boolean z = !this.S && A();
        if (z() || z || this.T) {
            return 0;
        }
        boolean z2 = this.V;
        t9a t9aVar = this.y;
        int x = t9aVar.x(j, z2);
        ij0 ij0Var = this.P;
        if (ij0Var != null) {
            x = Math.min(x, ij0Var.d(0) - t9aVar.v());
        }
        t9aVar.L(x);
        B();
        return x;
    }

    @Override // kn6
    public final void p(nn6 nn6Var, long j, long j2, boolean z) {
        xl2 xl2Var = (xl2) nn6Var;
        this.J = null;
        this.P = null;
        hn6 hn6Var = new hn6(xl2Var.a, xl2Var.b, j);
        kkb kkbVar = xl2Var.r;
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        in6 in6Var = new in6(hn6Var);
        this.n.getClass();
        this.h.p(in6Var, xl2Var.c, this.a, xl2Var.d, xl2Var.e, xl2Var.f, xl2Var.h, xl2Var.n);
        if (z) {
            return;
        }
        if (z()) {
            this.y.G(false);
            for (t9a t9aVar : this.H) {
                t9aVar.G(false);
            }
        } else if (xl2Var instanceof ij0) {
            ArrayList arrayList = this.w;
            w(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.M = this.N;
            }
        }
        this.f.c0(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // spa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(wn6 wn6Var) {
        long j;
        List list;
        g61 g61Var;
        long j2;
        boolean z;
        sf3[] sf3VarArr;
        long j3;
        fa7 fa7Var;
        g61 g61Var2;
        List list2;
        boolean z2;
        long j4;
        long k;
        long j5;
        Object g03Var;
        dj9 dj9Var;
        long k2;
        boolean z3;
        boolean z4;
        xl2 xl2Var;
        boolean z5;
        long j6;
        if (this.V) {
            return false;
        }
        fa7 fa7Var2 = this.r;
        if (fa7Var2.b0() || fa7Var2.X()) {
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
        uf3 uf3Var = this.e;
        ck0 ck0Var = uf3Var.l;
        g61 g61Var3 = this.s;
        if (ck0Var == null) {
            g61Var = g61Var3;
            long j7 = wn6Var.a;
            long j8 = j - j7;
            j2 = -9223372036854775807L;
            z = z6;
            long X = ufe.X(uf3Var.j.b(uf3Var.k).b) + ufe.X(uf3Var.j.a) + j;
            bw8 bw8Var = uf3Var.g;
            if (bw8Var != null) {
                cw8 cw8Var = bw8Var.e;
                va3 va3Var = cw8Var.f;
                vv6 vv6Var = cw8Var.b;
                if (!va3Var.d) {
                    z3 = false;
                } else if (cw8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = cw8Var.e.ceilingEntry(Long.valueOf(va3Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= X) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        eb3 eb3Var = (eb3) vv6Var.a;
                        long j9 = eb3Var.P;
                        if (j9 == -9223372036854775807L || j9 < longValue) {
                            eb3Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && cw8Var.h) {
                        cw8Var.n = true;
                        cw8Var.h = false;
                        eb3 eb3Var2 = (eb3) vv6Var.a;
                        eb3Var2.I.removeCallbacks(eb3Var2.x);
                        eb3Var2.D();
                    }
                }
            }
            long X2 = ufe.X(ufe.G(uf3Var.f));
            va3 va3Var2 = uf3Var.j;
            long j10 = va3Var2.a;
            long X3 = j10 == -9223372036854775807L ? -9223372036854775807L : X2 - ufe.X(j10 + va3Var2.b(uf3Var.k).b);
            kz6 kz6Var = list3.isEmpty() ? null : (kz6) wr1.n(1, list3);
            int length = uf3Var.i.length();
            lz6[] lz6VarArr = new lz6[length];
            int i = 0;
            while (true) {
                sf3VarArr = uf3Var.h;
                if (i >= length) {
                    break;
                }
                sf3 sf3Var = sf3VarArr[i];
                fb3 fb3Var = sf3Var.d;
                long j11 = X3;
                long j12 = sf3Var.f;
                long j13 = sf3Var.e;
                m9h m9hVar = lz6.z;
                if (fb3Var == null) {
                    lz6VarArr[i] = m9hVar;
                } else {
                    fb3Var.getClass();
                    long y = fb3Var.y(j13, X2) + j12;
                    long b = sf3Var.b(X2);
                    if (kz6Var != null) {
                        k2 = kz6Var.b();
                    } else {
                        fb3 fb3Var2 = sf3Var.d;
                        fb3Var2.getClass();
                        k2 = ufe.k(fb3Var2.B0(j, j13) + j12, y, b);
                    }
                    long j14 = k2;
                    if (j14 < y) {
                        lz6VarArr[i] = m9hVar;
                    } else {
                        lz6VarArr[i] = new tf3(uf3Var.b(i), j14, b);
                    }
                }
                i++;
                X3 = j11;
            }
            long j15 = X3;
            long j16 = 0;
            if (!uf3Var.j.d || sf3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = sf3VarArr[0].d(sf3VarArr[0].b(X2));
                va3 va3Var3 = uf3Var.j;
                long j17 = va3Var3.a;
                long min = Math.min(j17 == -9223372036854775807L ? -9223372036854775807L : X2 - ufe.X(j17 + va3Var3.b(uf3Var.k).b), d) - j7;
                j16 = 0;
                j3 = Math.max(0L, min);
            }
            fa7Var = fa7Var2;
            g61Var2 = g61Var;
            long j18 = j16;
            uf3Var.i.b(j7, j8, j3, list3, lz6VarArr);
            int d2 = uf3Var.i.d();
            SystemClock.elapsedRealtime();
            sf3 b2 = uf3Var.b(d2);
            long j19 = b2.e;
            long j20 = b2.f;
            fb3 fb3Var3 = b2.d;
            pj0 pj0Var = b2.c;
            h61 h61Var = b2.a;
            hs9 hs9Var = b2.b;
            if (h61Var != null) {
                dj9 dj9Var2 = h61Var.r == null ? hs9Var.e : null;
                if (fb3Var3 == null) {
                    list2 = list3;
                    dj9Var = hs9Var.c();
                } else {
                    list2 = list3;
                    dj9Var = null;
                }
                if (dj9Var2 != null || dj9Var != null) {
                    dc3 dc3Var = uf3Var.e;
                    bx4 n = uf3Var.i.n();
                    int o = uf3Var.i.o();
                    Object r = uf3Var.i.r();
                    if (dj9Var2 != null) {
                        dj9 a = dj9Var2.a(dj9Var, pj0Var.a);
                        if (a != null) {
                            dj9Var2 = a;
                        }
                    } else {
                        dj9Var.getClass();
                        dj9Var2 = dj9Var;
                    }
                    g61Var2.c = new v16(dc3Var, wng.a(hs9Var, pj0Var.a, dj9Var2, 0), n, o, r, b2.a);
                    z4 = g61Var2.b;
                    xl2Var = (xl2) g61Var2.c;
                    g61Var2.c = null;
                    g61Var2.b = false;
                    if (xl2Var != null) {
                        long j21 = this.U;
                        if (j21 != Long.MIN_VALUE && xl2Var.h >= j21) {
                            z5 = true;
                            if (!z4) {
                                j6 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (xl2Var == null) {
                                        return false;
                                    }
                                    this.J = xl2Var;
                                    boolean z7 = xl2Var instanceof ij0;
                                    ea7 ea7Var = this.I;
                                    if (z7) {
                                        ij0 ij0Var = (ij0) xl2Var;
                                        if (z) {
                                            long j22 = ij0Var.h;
                                            long j23 = this.M;
                                            if (j22 < j23) {
                                                this.y.t = j23;
                                                for (t9a t9aVar : this.H) {
                                                    t9aVar.t = this.M;
                                                }
                                                this.R = this.Q;
                                            }
                                            this.Q = false;
                                            this.M = j2;
                                        }
                                        ij0Var.y = ea7Var;
                                        t9a[] t9aVarArr = (t9a[]) ea7Var.c;
                                        int[] iArr = new int[t9aVarArr.length];
                                        for (int i2 = 0; i2 < t9aVarArr.length; i2++) {
                                            iArr[i2] = t9aVarArr[i2].z();
                                        }
                                        ij0Var.H = iArr;
                                        this.w.add(ij0Var);
                                    } else if (xl2Var instanceof v16) {
                                        ((v16) xl2Var).w = ea7Var;
                                    }
                                    fa7Var.B0(xl2Var, this, this.n.f(xl2Var.c));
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
            va3 va3Var4 = uf3Var.j;
            boolean z8 = va3Var4.d && uf3Var.k == va3Var4.l.size() + (-1);
            boolean z9 = (z8 && j19 == -9223372036854775807L) ? false : true;
            if (b2.c() == j18) {
                g61Var2.b = z9;
            } else {
                fb3Var3.getClass();
                boolean z10 = z9;
                long y2 = fb3Var3.y(j19, X2) + j20;
                long b3 = b2.b(X2);
                if (z8) {
                    long d3 = b2.d(b3);
                    z2 = z10 & ((d3 - b2.e(b3)) + d3 >= j19);
                } else {
                    z2 = z10;
                }
                if (kz6Var != null) {
                    k = kz6Var.b();
                    j4 = b3;
                } else {
                    fb3Var3.getClass();
                    j4 = b3;
                    k = ufe.k(fb3Var3.B0(j, j19) + j20, y2, j4);
                }
                long j24 = k;
                if (j24 < y2) {
                    uf3Var.l = new ck0();
                } else {
                    if (j24 <= j4) {
                        long j25 = j;
                        if (!uf3Var.m || j24 < j4) {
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
                                dc3 dc3Var2 = uf3Var.e;
                                int i3 = uf3Var.d;
                                bx4 n2 = uf3Var.i.n();
                                int o2 = uf3Var.i.o();
                                Object r2 = uf3Var.i.r();
                                long e = b2.e(j24);
                                fb3Var3.getClass();
                                dj9 N = fb3Var3.N(j24 - j20);
                                if (h61Var == null) {
                                    g03Var = new s4b(dc3Var2, wng.a(hs9Var, pj0Var.a, N, b2.f(j24, j15) ? 0 : 8), n2, o2, r2, e, b2.d(j24), j24, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        fb3Var3.getClass();
                                        dj9 a2 = N.a(fb3Var3.N((j24 + i4) - j20), pj0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        N = a2;
                                    }
                                    long j28 = (j24 + i5) - j5;
                                    long d4 = b2.d(j28);
                                    g03Var = new g03(dc3Var2, wng.a(hs9Var, pj0Var.a, N, b2.f(j28, j15) ? 0 : 8), n2, o2, r2, e, d4, j27, (j19 == -9223372036854775807L || j19 > d4) ? -9223372036854775807L : j19, j24, i5, ht7.k(n2.t) ? e : -hs9Var.c, b2.a);
                                }
                                g61Var2.c = g03Var;
                            } else {
                                g61Var2.b = true;
                            }
                        }
                    }
                    g61Var2.b = z2;
                }
            }
            z4 = g61Var2.b;
            xl2Var = (xl2) g61Var2.c;
            g61Var2.c = null;
            g61Var2.b = false;
            if (xl2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.M = j6;
            this.V = true;
            return true;
        }
        z = z6;
        g61Var = g61Var3;
        j2 = -9223372036854775807L;
        fa7Var = fa7Var2;
        g61Var2 = g61Var;
        z4 = g61Var2.b;
        xl2Var = (xl2) g61Var2.c;
        g61Var2.c = null;
        g61Var2.b = false;
        if (xl2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.M = j6;
        this.V = true;
        return true;
    }

    @Override // spa
    public final long t() {
        if (this.V) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.M;
        }
        long j = this.N;
        ij0 x = x();
        if (!x.c()) {
            ArrayList arrayList = this.w;
            x = arrayList.size() > 1 ? (ij0) w50.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // v9a
    public final int u(si4 si4Var, se3 se3Var, int i) {
        boolean z = !this.S && A();
        if (z() || z || this.T) {
            return -3;
        }
        ij0 ij0Var = this.P;
        t9a t9aVar = this.y;
        if (ij0Var != null && ij0Var.d(0) <= t9aVar.v()) {
            return -3;
        }
        B();
        return t9aVar.F(si4Var, se3Var, i, this.V);
    }

    @Override // spa
    public final void v(long j) {
        boolean z;
        fa7 fa7Var = this.r;
        if (fa7Var.X() || z()) {
            return;
        }
        boolean b0 = fa7Var.b0();
        List list = this.x;
        uf3 uf3Var = this.e;
        ArrayList arrayList = this.w;
        if (b0) {
            xl2 xl2Var = this.J;
            xl2Var.getClass();
            boolean z2 = xl2Var instanceof ij0;
            if (z2 && y(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.U;
            if (j2 == Long.MIN_VALUE || xl2Var.h < j2) {
                if (!(uf3Var.l == null ? uf3Var.i.g(j, xl2Var, list) : false)) {
                    return;
                }
            }
            fa7Var.r();
            if (z2) {
                this.P = (ij0) xl2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (uf3Var.l != null || uf3Var.i.length() < 2) ? list.size() : uf3Var.i.k(j, list));
        if (this.U != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((ij0) arrayList.get(min - 1)).h >= this.U) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            v2h.q(!fa7Var.b0());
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
                ij0 w = w(min);
                if (arrayList.isEmpty()) {
                    this.M = this.N;
                }
                this.V = false;
                this.h.C(w.h, this.a, j3);
            }
        }
        if (z) {
            this.M = -9223372036854775807L;
            this.V = true;
        }
    }

    @Override // kn6
    public final void v0(nn6 nn6Var, long j, long j2, int i) {
        xl2 xl2Var = (xl2) nn6Var;
        hn6 hn6Var = new hn6(xl2Var.a, xl2Var.b, j);
        if (i != 0) {
            kkb kkbVar = xl2Var.r;
            hn6Var.d = kkbVar.c;
            hn6Var.e = kkbVar.d;
            hn6Var.f = j2;
            hn6Var.g = kkbVar.b;
        }
        this.h.v(new in6(hn6Var), xl2Var.c, this.a, xl2Var.d, xl2Var.e, xl2Var.f, xl2Var.h, xl2Var.n, i);
    }

    public final ij0 w(int i) {
        ArrayList arrayList = this.w;
        ij0 ij0Var = (ij0) arrayList.get(i);
        ufe.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(ij0Var.d(0));
        while (true) {
            t9a[] t9aVarArr = this.H;
            if (i2 >= t9aVarArr.length) {
                return ij0Var;
            }
            t9a t9aVar = t9aVarArr[i2];
            i2++;
            t9aVar.o(ij0Var.d(i2));
        }
    }

    public final ij0 x() {
        return (ij0) w50.g(1, this.w);
    }

    public final boolean y(int i) {
        int v;
        ij0 ij0Var = (ij0) this.w.get(i);
        if (this.y.v() > ij0Var.d(0)) {
            return true;
        }
        int i2 = 0;
        do {
            t9a[] t9aVarArr = this.H;
            if (i2 >= t9aVarArr.length) {
                return false;
            }
            v = t9aVarArr[i2].v();
            i2++;
        } while (v <= ij0Var.d(i2));
        return true;
    }

    public final boolean z() {
        return this.M != -9223372036854775807L;
    }
}
