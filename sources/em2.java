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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class em2 implements uaa, rqa, mn6, qn6 {
    public final saa[] H;
    public final sa7 I;
    public yl2 J;
    public cx4 K;
    public ab3 L;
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
    public final cx4[] c;
    public final boolean[] d;
    public final vf3 e;
    public final ab3 f;
    public final jr h;
    public final yhg n;
    public final ta7 r;
    public final h61 s;
    public final ArrayList w;
    public final List x;
    public final saa y;

    public em2(int i, int[] iArr, cx4[] cx4VarArr, vf3 vf3Var, ab3 ab3Var, t63 t63Var, long j, fy3 fy3Var, cy3 cy3Var, yhg yhgVar, jr jrVar, boolean z, long j2, br9 br9Var) {
        this.a = i;
        this.b = iArr;
        this.c = cx4VarArr;
        this.e = vf3Var;
        this.f = ab3Var;
        this.h = jrVar;
        this.n = yhgVar;
        this.r = br9Var != null ? new ta7((Object) br9Var, (byte) 5) : new ta7("ChunkSampleStream");
        this.s = new h61((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new saa[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        saa[] saaVarArr = new saa[i2];
        fy3Var.getClass();
        saa saaVar = new saa(t63Var, fy3Var, cy3Var);
        this.y = saaVar;
        iArr2[0] = i;
        saaVarArr[0] = saaVar;
        int i3 = 0;
        while (i3 < length) {
            saa saaVar2 = new saa(t63Var, null, null);
            this.H[i3] = saaVar2;
            int i4 = i3 + 1;
            saaVarArr[i4] = saaVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new sa7((Object) iArr2, (Object) saaVarArr, (byte) 7);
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
            cx4 cx4Var = ij0Var.d;
            if (!cx4Var.equals(this.K)) {
                this.h.j(this.a, cx4Var, ij0Var.e, ij0Var.f, ij0Var.h);
            }
            this.K = cx4Var;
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

    public final void D(ab3 ab3Var) {
        this.L = ab3Var;
        saa saaVar = this.y;
        saaVar.l();
        zx3 zx3Var = saaVar.h;
        if (zx3Var != null) {
            zx3Var.c(saaVar.e);
            saaVar.h = null;
            saaVar.g = null;
        }
        for (saa saaVar2 : this.H) {
            saaVar2.l();
            zx3 zx3Var2 = saaVar2.h;
            if (zx3Var2 != null) {
                zx3Var2.c(saaVar2.e);
                saaVar2.h = null;
                saaVar2.g = null;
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
                for (saa saaVar : this.H) {
                    saaVar.K(j);
                }
                if (z) {
                    return;
                }
                this.V = false;
                this.f.b0(this);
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

    @Override // mn6
    public final void G(pn6 pn6Var, long j, long j2) {
        yl2 yl2Var = (yl2) pn6Var;
        this.J = null;
        vf3 vf3Var = this.e;
        tf3[] tf3VarArr = vf3Var.h;
        if (yl2Var instanceof x16) {
            int e = vf3Var.i.e(((x16) yl2Var).d);
            tf3 tf3Var = tf3VarArr[e];
            if (tf3Var.d == null) {
                i61 i61Var = tf3Var.a;
                i61Var.getClass();
                zl2 a = i61Var.a();
                if (a != null) {
                    gt9 gt9Var = tf3Var.b;
                    tf3VarArr[e] = new tf3(tf3Var.e, gt9Var, tf3Var.c, tf3Var.a, tf3Var.f, new gl2(a, gt9Var.c, (byte) 1));
                }
            }
        }
        bx8 bx8Var = vf3Var.g;
        if (bx8Var != null) {
            long j3 = bx8Var.d;
            if (j3 == -9223372036854775807L || yl2Var.n > j3) {
                bx8Var.d = yl2Var.n;
            }
            bx8Var.e.h = true;
        }
        jn6 jn6Var = new jn6(yl2Var.a, yl2Var.b, j);
        jlb jlbVar = yl2Var.r;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        this.n.getClass();
        this.h.r(kn6Var, yl2Var.c, this.a, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n);
        this.f.b0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0298  */
    @Override // mn6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nn6 N0(pn6 pn6Var, long j, long j2, IOException iOException, int i) {
        yhg yhgVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        nn6 nn6Var;
        boolean a;
        yl2 yl2Var = (yl2) pn6Var;
        jlb jlbVar = yl2Var.r;
        cx4 cx4Var = yl2Var.d;
        long j4 = yl2Var.h;
        long j5 = jlbVar.b;
        boolean z5 = yl2Var instanceof ij0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && y(size)) ? false : true;
        jn6 jn6Var = new jn6(yl2Var.a, yl2Var.b, j);
        jlb jlbVar2 = yl2Var.r;
        jn6Var.d = jlbVar2.c;
        jn6Var.e = jlbVar2.d;
        jn6Var.f = j2;
        jn6Var.g = j5;
        kn6 kn6Var = new kn6(jn6Var);
        ghe.n0(j4);
        ghe.n0(yl2Var.n);
        re reVar = new re(iOException, i, (byte) 6);
        vf3 vf3Var = this.e;
        tf3[] tf3VarArr = vf3Var.h;
        ira iraVar = vf3Var.b;
        yhg yhgVar2 = this.n;
        if (z6) {
            bx8 bx8Var = vf3Var.g;
            if (bx8Var != null) {
                long j6 = bx8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                cx8 cx8Var = bx8Var.e;
                if (cx8Var.f.d) {
                    if (!cx8Var.n) {
                        if (z7) {
                            if (cx8Var.h) {
                                cx8Var.n = true;
                                cx8Var.h = false;
                                fb3 fb3Var = (fb3) cx8Var.b.a;
                                fb3Var.I.removeCallbacks(fb3Var.x);
                                fb3Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    yhgVar = yhgVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            nn6Var = ta7.y;
                            if (z2) {
                                i4h.q(w(size) == yl2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.M = this.N;
                                }
                            }
                            if (nn6Var == null) {
                                yhgVar.getClass();
                                long f = yhg.f(reVar);
                                nn6Var = f != -9223372036854775807L ? new nn6(0, f) : ta7.H;
                            }
                            nn6 nn6Var2 = nn6Var;
                            a = nn6Var2.a();
                            this.h.s(kn6Var, yl2Var.c, this.a, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n, iOException, !a);
                            if (!a) {
                                this.J = null;
                                yhgVar.getClass();
                                this.f.b0(this);
                            }
                            return nn6Var2;
                        }
                        rmf.g("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    nn6Var = null;
                    if (nn6Var == null) {
                    }
                    nn6 nn6Var22 = nn6Var;
                    a = nn6Var22.a();
                    this.h.s(kn6Var, yl2Var.c, this.a, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return nn6Var22;
                }
            }
            if (!vf3Var.j.d && (yl2Var instanceof yz6) && (iOException instanceof pu5) && ((pu5) iOException).c == 404) {
                tf3 tf3Var = tf3VarArr[vf3Var.i.e(yl2Var.d)];
                long c = tf3Var.c();
                if (c != -1 && c != 0) {
                    gb3 gb3Var = tf3Var.d;
                    gb3Var.getClass();
                    if (((yz6) yl2Var).b() > ((gb3Var.R1() + tf3Var.f) + c) - 1) {
                        vf3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        yhgVar = yhgVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        nn6Var = null;
                        if (nn6Var == null) {
                        }
                        nn6 nn6Var222 = nn6Var;
                        a = nn6Var222.a();
                        this.h.s(kn6Var, yl2Var.c, this.a, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return nn6Var222;
                    }
                }
            }
            tf3 tf3Var2 = tf3VarArr[vf3Var.i.e(cx4Var)];
            gt9 gt9Var = tf3Var2.b;
            pj0 pj0Var = tf3Var2.c;
            pj0 F = iraVar.F(gt9Var.b);
            if (F == null || pj0Var.equals(F)) {
                ge4 ge4Var = vf3Var.i;
                t06 t06Var = tf3Var2.b.b;
                yhgVar = yhgVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = ge4Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (ge4Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < t06Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((pj0) t06Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList d = iraVar.d(t06Var);
                for (int i5 = 0; i5 < d.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((pj0) d.get(i5)).c));
                }
                hn6 hn6Var = new hn6(false, size2, size2 - hashSet2.size(), length, i2);
                if (hn6Var.a(2) || hn6Var.a(1)) {
                    yhgVar.getClass();
                    in6 d2 = yhg.d(hn6Var, reVar);
                    if (d2 != null) {
                        long j7 = d2.b;
                        byte b = d2.a;
                        if (hn6Var.a(b)) {
                            if (b == 2) {
                                ge4 ge4Var2 = vf3Var.i;
                                z4 = ge4Var2.p(ge4Var2.e(cx4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = pj0Var.b;
                                    HashMap hashMap = (HashMap) iraVar.b;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = ghe.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = pj0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) iraVar.c;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = ghe.a;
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
                            nn6Var = null;
                            if (nn6Var == null) {
                            }
                            nn6 nn6Var2222 = nn6Var;
                            a = nn6Var2222.a();
                            this.h.s(kn6Var, yl2Var.c, this.a, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return nn6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            yhgVar = yhgVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            nn6Var = null;
            if (nn6Var == null) {
            }
            nn6 nn6Var22222 = nn6Var;
            a = nn6Var22222.a();
            this.h.s(kn6Var, yl2Var.c, this.a, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n, iOException, !a);
            if (!a) {
            }
            return nn6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        yhgVar = yhgVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        nn6Var = null;
        if (nn6Var == null) {
        }
        nn6 nn6Var222222 = nn6Var;
        a = nn6Var222222.a();
        this.h.s(kn6Var, yl2Var.c, this.a, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n, iOException, !a);
        if (!a) {
        }
        return nn6Var222222;
    }

    @Override // uaa
    public final int a() {
        if (this.Q) {
            return 2;
        }
        return this.R ? 4 : 0;
    }

    @Override // uaa
    public final void b() {
        ta7 ta7Var = this.r;
        ta7Var.b();
        this.y.C();
        if (ta7Var.b0()) {
            return;
        }
        vf3 vf3Var = this.e;
        ck0 ck0Var = vf3Var.l;
        if (ck0Var != null) {
            throw ck0Var;
        }
        vf3Var.a.b();
    }

    @Override // qn6
    public final void d() {
        saa saaVar = this.y;
        saaVar.G(true);
        zx3 zx3Var = saaVar.h;
        if (zx3Var != null) {
            zx3Var.c(saaVar.e);
            saaVar.h = null;
            saaVar.g = null;
        }
        for (saa saaVar2 : this.H) {
            saaVar2.G(true);
            zx3 zx3Var2 = saaVar2.h;
            if (zx3Var2 != null) {
                zx3Var2.c(saaVar2.e);
                saaVar2.h = null;
                saaVar2.g = null;
            }
        }
        for (tf3 tf3Var : this.e.h) {
            i61 i61Var = tf3Var.a;
            if (i61Var != null) {
                i61Var.a.release();
            }
        }
        ab3 ab3Var = this.L;
        if (ab3Var != null) {
            synchronized (ab3Var) {
                bx8 bx8Var = (bx8) ab3Var.H.remove(this);
                if (bx8Var != null) {
                    saa saaVar3 = bx8Var.a;
                    saaVar3.G(true);
                    zx3 zx3Var3 = saaVar3.h;
                    if (zx3Var3 != null) {
                        zx3Var3.c(null);
                        saaVar3.h = null;
                        saaVar3.g = null;
                    }
                }
            }
        }
    }

    @Override // rqa
    public final boolean f() {
        return this.r.b0();
    }

    @Override // rqa
    public final long h() {
        if (z()) {
            return this.M;
        }
        if (this.V) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    @Override // uaa
    public final boolean j() {
        return !z() && this.y.A(this.V);
    }

    @Override // uaa
    public final int n(long j) {
        boolean z = !this.S && A();
        if (z() || z || this.T) {
            return 0;
        }
        boolean z2 = this.V;
        saa saaVar = this.y;
        int x = saaVar.x(j, z2);
        ij0 ij0Var = this.P;
        if (ij0Var != null) {
            x = Math.min(x, ij0Var.d(0) - saaVar.v());
        }
        saaVar.L(x);
        B();
        return x;
    }

    @Override // mn6
    public final void p(pn6 pn6Var, long j, long j2, boolean z) {
        yl2 yl2Var = (yl2) pn6Var;
        this.J = null;
        this.P = null;
        jn6 jn6Var = new jn6(yl2Var.a, yl2Var.b, j);
        jlb jlbVar = yl2Var.r;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        this.n.getClass();
        this.h.p(kn6Var, yl2Var.c, this.a, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n);
        if (z) {
            return;
        }
        if (z()) {
            this.y.G(false);
            for (saa saaVar : this.H) {
                saaVar.G(false);
            }
        } else if (yl2Var instanceof ij0) {
            ArrayList arrayList = this.w;
            w(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.M = this.N;
            }
        }
        this.f.b0(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // rqa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(yn6 yn6Var) {
        long j;
        List list;
        h61 h61Var;
        long j2;
        boolean z;
        tf3[] tf3VarArr;
        long j3;
        ta7 ta7Var;
        h61 h61Var2;
        List list2;
        boolean z2;
        long j4;
        long k;
        long j5;
        Object h03Var;
        dk9 dk9Var;
        long k2;
        boolean z3;
        boolean z4;
        yl2 yl2Var;
        boolean z5;
        long j6;
        if (this.V) {
            return false;
        }
        ta7 ta7Var2 = this.r;
        if (ta7Var2.b0() || ta7Var2.X()) {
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
        vf3 vf3Var = this.e;
        ck0 ck0Var = vf3Var.l;
        h61 h61Var3 = this.s;
        if (ck0Var == null) {
            h61Var = h61Var3;
            long j7 = yn6Var.a;
            long j8 = j - j7;
            j2 = -9223372036854775807L;
            z = z6;
            long X = ghe.X(vf3Var.j.b(vf3Var.k).b) + ghe.X(vf3Var.j.a) + j;
            bx8 bx8Var = vf3Var.g;
            if (bx8Var != null) {
                cx8 cx8Var = bx8Var.e;
                wa3 wa3Var = cx8Var.f;
                xv6 xv6Var = cx8Var.b;
                if (!wa3Var.d) {
                    z3 = false;
                } else if (cx8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = cx8Var.e.ceilingEntry(Long.valueOf(wa3Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= X) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        fb3 fb3Var = (fb3) xv6Var.a;
                        long j9 = fb3Var.P;
                        if (j9 == -9223372036854775807L || j9 < longValue) {
                            fb3Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && cx8Var.h) {
                        cx8Var.n = true;
                        cx8Var.h = false;
                        fb3 fb3Var2 = (fb3) xv6Var.a;
                        fb3Var2.I.removeCallbacks(fb3Var2.x);
                        fb3Var2.D();
                    }
                }
            }
            long X2 = ghe.X(ghe.G(vf3Var.f));
            wa3 wa3Var2 = vf3Var.j;
            long j10 = wa3Var2.a;
            long X3 = j10 == -9223372036854775807L ? -9223372036854775807L : X2 - ghe.X(j10 + wa3Var2.b(vf3Var.k).b);
            yz6 yz6Var = list3.isEmpty() ? null : (yz6) xr1.n(1, list3);
            int length = vf3Var.i.length();
            zz6[] zz6VarArr = new zz6[length];
            int i = 0;
            while (true) {
                tf3VarArr = vf3Var.h;
                if (i >= length) {
                    break;
                }
                tf3 tf3Var = tf3VarArr[i];
                gb3 gb3Var = tf3Var.d;
                long j11 = X3;
                long j12 = tf3Var.f;
                long j13 = tf3Var.e;
                bbh bbhVar = zz6.z;
                if (gb3Var == null) {
                    zz6VarArr[i] = bbhVar;
                } else {
                    gb3Var.getClass();
                    long y = gb3Var.y(j13, X2) + j12;
                    long b = tf3Var.b(X2);
                    if (yz6Var != null) {
                        k2 = yz6Var.b();
                    } else {
                        gb3 gb3Var2 = tf3Var.d;
                        gb3Var2.getClass();
                        k2 = ghe.k(gb3Var2.C0(j, j13) + j12, y, b);
                    }
                    long j14 = k2;
                    if (j14 < y) {
                        zz6VarArr[i] = bbhVar;
                    } else {
                        zz6VarArr[i] = new uf3(vf3Var.b(i), j14, b);
                    }
                }
                i++;
                X3 = j11;
            }
            long j15 = X3;
            long j16 = 0;
            if (!vf3Var.j.d || tf3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = tf3VarArr[0].d(tf3VarArr[0].b(X2));
                wa3 wa3Var3 = vf3Var.j;
                long j17 = wa3Var3.a;
                long min = Math.min(j17 == -9223372036854775807L ? -9223372036854775807L : X2 - ghe.X(j17 + wa3Var3.b(vf3Var.k).b), d) - j7;
                j16 = 0;
                j3 = Math.max(0L, min);
            }
            ta7Var = ta7Var2;
            h61Var2 = h61Var;
            long j18 = j16;
            vf3Var.i.b(j7, j8, j3, list3, zz6VarArr);
            int d2 = vf3Var.i.d();
            SystemClock.elapsedRealtime();
            tf3 b2 = vf3Var.b(d2);
            long j19 = b2.e;
            long j20 = b2.f;
            gb3 gb3Var3 = b2.d;
            pj0 pj0Var = b2.c;
            i61 i61Var = b2.a;
            gt9 gt9Var = b2.b;
            if (i61Var != null) {
                dk9 dk9Var2 = i61Var.r == null ? gt9Var.e : null;
                if (gb3Var3 == null) {
                    list2 = list3;
                    dk9Var = gt9Var.c();
                } else {
                    list2 = list3;
                    dk9Var = null;
                }
                if (dk9Var2 != null || dk9Var != null) {
                    ec3 ec3Var = vf3Var.e;
                    cx4 n = vf3Var.i.n();
                    int o = vf3Var.i.o();
                    Object r = vf3Var.i.r();
                    if (dk9Var2 != null) {
                        dk9 a = dk9Var2.a(dk9Var, pj0Var.a);
                        if (a != null) {
                            dk9Var2 = a;
                        }
                    } else {
                        dk9Var.getClass();
                        dk9Var2 = dk9Var;
                    }
                    h61Var2.c = new x16(ec3Var, hpg.a(gt9Var, pj0Var.a, dk9Var2, 0), n, o, r, b2.a);
                    z4 = h61Var2.b;
                    yl2Var = (yl2) h61Var2.c;
                    h61Var2.c = null;
                    h61Var2.b = false;
                    if (yl2Var != null) {
                        long j21 = this.U;
                        if (j21 != Long.MIN_VALUE && yl2Var.h >= j21) {
                            z5 = true;
                            if (!z4) {
                                j6 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (yl2Var == null) {
                                        return false;
                                    }
                                    this.J = yl2Var;
                                    boolean z7 = yl2Var instanceof ij0;
                                    sa7 sa7Var = this.I;
                                    if (z7) {
                                        ij0 ij0Var = (ij0) yl2Var;
                                        if (z) {
                                            long j22 = ij0Var.h;
                                            long j23 = this.M;
                                            if (j22 < j23) {
                                                this.y.t = j23;
                                                for (saa saaVar : this.H) {
                                                    saaVar.t = this.M;
                                                }
                                                this.R = this.Q;
                                            }
                                            this.Q = false;
                                            this.M = j2;
                                        }
                                        ij0Var.y = sa7Var;
                                        saa[] saaVarArr = (saa[]) sa7Var.c;
                                        int[] iArr = new int[saaVarArr.length];
                                        for (int i2 = 0; i2 < saaVarArr.length; i2++) {
                                            iArr[i2] = saaVarArr[i2].z();
                                        }
                                        ij0Var.H = iArr;
                                        this.w.add(ij0Var);
                                    } else if (yl2Var instanceof x16) {
                                        ((x16) yl2Var).w = sa7Var;
                                    }
                                    ta7Var.B0(yl2Var, this, this.n.e(yl2Var.c));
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
            wa3 wa3Var4 = vf3Var.j;
            boolean z8 = wa3Var4.d && vf3Var.k == wa3Var4.l.size() + (-1);
            boolean z9 = (z8 && j19 == -9223372036854775807L) ? false : true;
            if (b2.c() == j18) {
                h61Var2.b = z9;
            } else {
                gb3Var3.getClass();
                boolean z10 = z9;
                long y2 = gb3Var3.y(j19, X2) + j20;
                long b3 = b2.b(X2);
                if (z8) {
                    long d3 = b2.d(b3);
                    z2 = z10 & ((d3 - b2.e(b3)) + d3 >= j19);
                } else {
                    z2 = z10;
                }
                if (yz6Var != null) {
                    k = yz6Var.b();
                    j4 = b3;
                } else {
                    gb3Var3.getClass();
                    j4 = b3;
                    k = ghe.k(gb3Var3.C0(j, j19) + j20, y2, j4);
                }
                long j24 = k;
                if (j24 < y2) {
                    vf3Var.l = new ck0();
                } else {
                    if (j24 <= j4) {
                        long j25 = j;
                        if (!vf3Var.m || j24 < j4) {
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
                                ec3 ec3Var2 = vf3Var.e;
                                int i3 = vf3Var.d;
                                cx4 n2 = vf3Var.i.n();
                                int o2 = vf3Var.i.o();
                                Object r2 = vf3Var.i.r();
                                long e = b2.e(j24);
                                gb3Var3.getClass();
                                dk9 N = gb3Var3.N(j24 - j20);
                                if (i61Var == null) {
                                    h03Var = new r5b(ec3Var2, hpg.a(gt9Var, pj0Var.a, N, b2.f(j24, j15) ? 0 : 8), n2, o2, r2, e, b2.d(j24), j24, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        gb3Var3.getClass();
                                        dk9 a2 = N.a(gb3Var3.N((j24 + i4) - j20), pj0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        N = a2;
                                    }
                                    long j28 = (j24 + i5) - j5;
                                    long d4 = b2.d(j28);
                                    h03Var = new h03(ec3Var2, hpg.a(gt9Var, pj0Var.a, N, b2.f(j28, j15) ? 0 : 8), n2, o2, r2, e, d4, j27, (j19 == -9223372036854775807L || j19 > d4) ? -9223372036854775807L : j19, j24, i5, vt7.k(n2.t) ? e : -gt9Var.c, b2.a);
                                }
                                h61Var2.c = h03Var;
                            } else {
                                h61Var2.b = true;
                            }
                        }
                    }
                    h61Var2.b = z2;
                }
            }
            z4 = h61Var2.b;
            yl2Var = (yl2) h61Var2.c;
            h61Var2.c = null;
            h61Var2.b = false;
            if (yl2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.M = j6;
            this.V = true;
            return true;
        }
        z = z6;
        h61Var = h61Var3;
        j2 = -9223372036854775807L;
        ta7Var = ta7Var2;
        h61Var2 = h61Var;
        z4 = h61Var2.b;
        yl2Var = (yl2) h61Var2.c;
        h61Var2.c = null;
        h61Var2.b = false;
        if (yl2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.M = j6;
        this.V = true;
        return true;
    }

    @Override // rqa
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

    @Override // uaa
    public final int u(ti4 ti4Var, te3 te3Var, int i) {
        boolean z = !this.S && A();
        if (z() || z || this.T) {
            return -3;
        }
        ij0 ij0Var = this.P;
        saa saaVar = this.y;
        if (ij0Var != null && ij0Var.d(0) <= saaVar.v()) {
            return -3;
        }
        B();
        return saaVar.F(ti4Var, te3Var, i, this.V);
    }

    @Override // rqa
    public final void v(long j) {
        boolean z;
        ta7 ta7Var = this.r;
        if (ta7Var.X() || z()) {
            return;
        }
        boolean b0 = ta7Var.b0();
        List list = this.x;
        vf3 vf3Var = this.e;
        ArrayList arrayList = this.w;
        if (b0) {
            yl2 yl2Var = this.J;
            yl2Var.getClass();
            boolean z2 = yl2Var instanceof ij0;
            if (z2 && y(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.U;
            if (j2 == Long.MIN_VALUE || yl2Var.h < j2) {
                if (!(vf3Var.l == null ? vf3Var.i.g(j, yl2Var, list) : false)) {
                    return;
                }
            }
            ta7Var.r();
            if (z2) {
                this.P = (ij0) yl2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (vf3Var.l != null || vf3Var.i.length() < 2) ? list.size() : vf3Var.i.k(j, list));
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
            i4h.q(!ta7Var.b0());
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

    public final ij0 w(int i) {
        ArrayList arrayList = this.w;
        ij0 ij0Var = (ij0) arrayList.get(i);
        ghe.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(ij0Var.d(0));
        while (true) {
            saa[] saaVarArr = this.H;
            if (i2 >= saaVarArr.length) {
                return ij0Var;
            }
            saa saaVar = saaVarArr[i2];
            i2++;
            saaVar.o(ij0Var.d(i2));
        }
    }

    @Override // mn6
    public final void w0(pn6 pn6Var, long j, long j2, int i) {
        yl2 yl2Var = (yl2) pn6Var;
        jn6 jn6Var = new jn6(yl2Var.a, yl2Var.b, j);
        if (i != 0) {
            jlb jlbVar = yl2Var.r;
            jn6Var.d = jlbVar.c;
            jn6Var.e = jlbVar.d;
            jn6Var.f = j2;
            jn6Var.g = jlbVar.b;
        }
        this.h.v(new kn6(jn6Var), yl2Var.c, this.a, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n, i);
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
            saa[] saaVarArr = this.H;
            if (i2 >= saaVarArr.length) {
                return false;
            }
            v = saaVarArr[i2].v();
            i2++;
        } while (v <= ij0Var.d(i2));
        return true;
    }

    public final boolean z() {
        return this.M != -9223372036854775807L;
    }
}
