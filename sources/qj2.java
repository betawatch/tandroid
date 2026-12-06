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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qj2 implements c0a, nfa, bf6, ff6 {
    public final a0a[] E;
    public final fj2 F;
    public lj2 G;
    public or4 H;
    public h83 I;
    public long J;
    public long K;
    public int L;
    public sh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final or4[] c;
    public final boolean[] d;
    public final tc3 e;
    public final h83 f;
    public final cq h;
    public final lff n;
    public final f27 r;
    public final r41 s;
    public final ArrayList w;
    public final List x;
    public final a0a y;

    public qj2(int i, int[] iArr, or4[] or4VarArr, tc3 tc3Var, h83 h83Var, f27 f27Var, long j, wt3 wt3Var, tt3 tt3Var, lff lffVar, cq cqVar, boolean z, long j2, qg9 qg9Var) {
        this.a = i;
        this.b = iArr;
        this.c = or4VarArr;
        this.e = tc3Var;
        this.f = h83Var;
        this.h = cqVar;
        this.n = lffVar;
        this.r = qg9Var != null ? new f27((Object) qg9Var, (byte) 5) : new f27("ChunkSampleStream");
        this.s = new r41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new a0a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        a0a[] a0aVarArr = new a0a[i2];
        wt3Var.getClass();
        a0a a0aVar = new a0a(f27Var, wt3Var, tt3Var);
        this.y = a0aVar;
        iArr2[0] = i;
        a0aVarArr[0] = a0aVar;
        int i3 = 0;
        while (i3 < length) {
            a0a a0aVar2 = new a0a(f27Var, null, null);
            this.E[i3] = a0aVar2;
            int i4 = i3 + 1;
            a0aVarArr[i4] = a0aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new fj2((Object) iArr2, (Object) a0aVarArr, (byte) 8);
        this.J = j;
        this.K = j;
        this.R = Long.MIN_VALUE;
        this.N = z;
        if (!z || j2 == -9223372036854775807L) {
            return;
        }
        this.N = false;
        this.O = j2 < j;
    }

    public final void A() {
        int B = B(this.y.v(), this.L - 1);
        while (true) {
            int i = this.L;
            if (i > B) {
                return;
            }
            this.L = i + 1;
            sh0 sh0Var = (sh0) this.w.get(i);
            or4 or4Var = sh0Var.d;
            if (!or4Var.equals(this.H)) {
                this.h.i(this.a, or4Var, sh0Var.e, sh0Var.f, sh0Var.h);
            }
            this.H = or4Var;
        }
    }

    public final int B(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.w;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((sh0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void C(h83 h83Var) {
        this.I = h83Var;
        a0a a0aVar = this.y;
        a0aVar.l();
        qt3 qt3Var = a0aVar.h;
        if (qt3Var != null) {
            qt3Var.c(a0aVar.e);
            a0aVar.h = null;
            a0aVar.g = null;
        }
        for (a0a a0aVar2 : this.E) {
            a0aVar2.l();
            qt3 qt3Var2 = a0aVar2.h;
            if (qt3Var2 != null) {
                qt3Var2.c(a0aVar2.e);
                a0aVar2.h = null;
                a0aVar2.g = null;
            }
        }
        this.r.f0(this);
    }

    @Override // bf6
    public final void K0(ef6 ef6Var, long j, long j2, int i) {
        lj2 lj2Var = (lj2) ef6Var;
        ye6 ye6Var = new ye6(lj2Var.a, lj2Var.b, j);
        if (i != 0) {
            q9b q9bVar = lj2Var.r;
            ye6Var.d = q9bVar.c;
            ye6Var.e = q9bVar.d;
            ye6Var.f = j2;
            ye6Var.g = q9bVar.b;
        }
        this.h.v(new ze6(ye6Var), lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, i);
    }

    @Override // c0a
    public final int a() {
        if (this.N) {
            return 2;
        }
        return this.O ? 4 : 0;
    }

    @Override // ff6
    public final void b() {
        a0a a0aVar = this.y;
        a0aVar.G(true);
        qt3 qt3Var = a0aVar.h;
        if (qt3Var != null) {
            qt3Var.c(a0aVar.e);
            a0aVar.h = null;
            a0aVar.g = null;
        }
        for (a0a a0aVar2 : this.E) {
            a0aVar2.G(true);
            qt3 qt3Var2 = a0aVar2.h;
            if (qt3Var2 != null) {
                qt3Var2.c(a0aVar2.e);
                a0aVar2.h = null;
                a0aVar2.g = null;
            }
        }
        for (rc3 rc3Var : this.e.h) {
            s41 s41Var = rc3Var.a;
            if (s41Var != null) {
                s41Var.a.release();
            }
        }
        h83 h83Var = this.I;
        if (h83Var != null) {
            synchronized (h83Var) {
                zm8 zm8Var = (zm8) h83Var.E.remove(this);
                if (zm8Var != null) {
                    a0a a0aVar3 = zm8Var.a;
                    a0aVar3.G(true);
                    qt3 qt3Var3 = a0aVar3.h;
                    if (qt3Var3 != null) {
                        qt3Var3.c(null);
                        a0aVar3.h = null;
                        a0aVar3.g = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // bf6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cf6 b2(ef6 ef6Var, long j, long j2, IOException iOException, int i) {
        lff lffVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        cf6 cf6Var;
        boolean a;
        lj2 lj2Var = (lj2) ef6Var;
        q9b q9bVar = lj2Var.r;
        or4 or4Var = lj2Var.d;
        long j4 = lj2Var.h;
        long j5 = q9bVar.b;
        boolean z5 = lj2Var instanceof sh0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && x(size)) ? false : true;
        ye6 ye6Var = new ye6(lj2Var.a, lj2Var.b, j);
        q9b q9bVar2 = lj2Var.r;
        ye6Var.d = q9bVar2.c;
        ye6Var.e = q9bVar2.d;
        ye6Var.f = j2;
        ye6Var.g = j5;
        ze6 ze6Var = new ze6(ye6Var);
        dkc.i0(j4);
        dkc.i0(lj2Var.n);
        rd rdVar = new rd(iOException, i, (byte) 8);
        tc3 tc3Var = this.e;
        rc3[] rc3VarArr = tc3Var.h;
        zfa zfaVar = tc3Var.b;
        lff lffVar2 = this.n;
        if (z6) {
            zm8 zm8Var = tc3Var.g;
            if (zm8Var != null) {
                long j6 = zm8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                an8 an8Var = zm8Var.e;
                if (an8Var.f.d) {
                    if (!an8Var.n) {
                        if (z7) {
                            if (an8Var.h) {
                                an8Var.n = true;
                                an8Var.h = false;
                                m83 m83Var = (m83) an8Var.b.a;
                                m83Var.I.removeCallbacks(m83Var.x);
                                m83Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    lffVar = lffVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            cf6Var = f27.y;
                            if (z2) {
                                u4f.p(u(size) == lj2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.J = this.K;
                                }
                            }
                            if (cf6Var == null) {
                                lffVar.getClass();
                                long v3 = lff.v3(rdVar);
                                cf6Var = v3 != -9223372036854775807L ? new cf6(0, v3) : f27.E;
                            }
                            cf6 cf6Var2 = cf6Var;
                            a = cf6Var2.a();
                            this.h.r(ze6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a);
                            if (!a) {
                                this.G = null;
                                lffVar.getClass();
                                this.f.q(this);
                            }
                            return cf6Var2;
                        }
                        vnd.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    cf6Var = null;
                    if (cf6Var == null) {
                    }
                    cf6 cf6Var22 = cf6Var;
                    a = cf6Var22.a();
                    this.h.r(ze6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return cf6Var22;
                }
            }
            if (!tc3Var.j.d && (lj2Var instanceof wq6) && (iOException instanceof wm5) && ((wm5) iOException).c == 404) {
                rc3 rc3Var = rc3VarArr[tc3Var.i.e(lj2Var.d)];
                long c = rc3Var.c();
                if (c != -1 && c != 0) {
                    n83 n83Var = rc3Var.d;
                    n83Var.getClass();
                    if (((wq6) lj2Var).b() > ((n83Var.S() + rc3Var.f) + c) - 1) {
                        tc3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        lffVar = lffVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        cf6Var = null;
                        if (cf6Var == null) {
                        }
                        cf6 cf6Var222 = cf6Var;
                        a = cf6Var222.a();
                        this.h.r(ze6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return cf6Var222;
                    }
                }
            }
            rc3 rc3Var2 = rc3VarArr[tc3Var.i.e(or4Var)];
            wi9 wi9Var = rc3Var2.b;
            ai0 ai0Var = rc3Var2.c;
            ai0 G = zfaVar.G(wi9Var.b);
            if (G == null || ai0Var.equals(G)) {
                j94 j94Var = tc3Var.i;
                ys5 ys5Var = rc3Var2.b.b;
                lffVar = lffVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = j94Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (j94Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < ys5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((ai0) ys5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList g = zfaVar.g(ys5Var);
                for (int i5 = 0; i5 < g.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((ai0) g.get(i5)).c));
                }
                we6 we6Var = new we6(false, size2, size2 - hashSet2.size(), length, i2);
                if (we6Var.a(2) || we6Var.a(1)) {
                    lffVar.getClass();
                    xe6 t3 = lff.t3(we6Var, rdVar);
                    if (t3 != null) {
                        long j7 = t3.b;
                        byte b = t3.a;
                        if (we6Var.a(b)) {
                            if (b == 2) {
                                j94 j94Var2 = tc3Var.i;
                                z4 = j94Var2.p(j94Var2.e(or4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = ai0Var.b;
                                    HashMap hashMap = (HashMap) zfaVar.a;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = dkc.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = ai0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) zfaVar.b;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = dkc.a;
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
                            cf6Var = null;
                            if (cf6Var == null) {
                            }
                            cf6 cf6Var2222 = cf6Var;
                            a = cf6Var2222.a();
                            this.h.r(ze6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return cf6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            lffVar = lffVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            cf6Var = null;
            if (cf6Var == null) {
            }
            cf6 cf6Var22222 = cf6Var;
            a = cf6Var22222.a();
            this.h.r(ze6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a);
            if (!a) {
            }
            return cf6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        lffVar = lffVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        cf6Var = null;
        if (cf6Var == null) {
        }
        cf6 cf6Var222222 = cf6Var;
        a = cf6Var222222.a();
        this.h.r(ze6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a);
        if (!a) {
        }
        return cf6Var222222;
    }

    @Override // nfa
    public final boolean e() {
        return this.r.Z();
    }

    @Override // bf6
    public final void e0(ef6 ef6Var, long j, long j2) {
        lj2 lj2Var = (lj2) ef6Var;
        this.G = null;
        tc3 tc3Var = this.e;
        rc3[] rc3VarArr = tc3Var.h;
        if (lj2Var instanceof au5) {
            int e = tc3Var.i.e(((au5) lj2Var).d);
            rc3 rc3Var = rc3VarArr[e];
            if (rc3Var.d == null) {
                s41 s41Var = rc3Var.a;
                s41Var.getClass();
                mj2 a = s41Var.a();
                if (a != null) {
                    wi9 wi9Var = rc3Var.b;
                    rc3VarArr[e] = new rc3(rc3Var.e, wi9Var, rc3Var.c, rc3Var.a, rc3Var.f, new ti2(a, wi9Var.c, (byte) 1));
                }
            }
        }
        zm8 zm8Var = tc3Var.g;
        if (zm8Var != null) {
            long j3 = zm8Var.d;
            if (j3 == -9223372036854775807L || lj2Var.n > j3) {
                zm8Var.d = lj2Var.n;
            }
            zm8Var.e.h = true;
        }
        ye6 ye6Var = new ye6(lj2Var.a, lj2Var.b, j);
        q9b q9bVar = lj2Var.r;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        this.n.getClass();
        this.h.q(ze6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
        this.f.q(this);
    }

    @Override // c0a
    public final void f() {
        f27 f27Var = this.r;
        f27Var.f();
        this.y.C();
        if (f27Var.Z()) {
            return;
        }
        tc3 tc3Var = this.e;
        ni0 ni0Var = tc3Var.l;
        if (ni0Var != null) {
            throw ni0Var;
        }
        tc3Var.a.f();
    }

    @Override // nfa
    public final long g() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return v().n;
    }

    @Override // c0a
    public final boolean i() {
        return !y() && this.y.A(this.S);
    }

    @Override // c0a
    public final int m(long j) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        a0a a0aVar = this.y;
        int x = a0aVar.x(j, z2);
        sh0 sh0Var = this.M;
        if (sh0Var != null) {
            x = Math.min(x, sh0Var.e(0) - a0aVar.v());
        }
        a0aVar.L(x);
        A();
        return x;
    }

    @Override // c0a
    public final int q(xp4 xp4Var, wb3 wb3Var, int i) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return -3;
        }
        sh0 sh0Var = this.M;
        a0a a0aVar = this.y;
        if (sh0Var != null && sh0Var.e(0) <= a0aVar.v()) {
            return -3;
        }
        A();
        return a0aVar.F(xp4Var, wb3Var, i, this.S);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // nfa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(nf6 nf6Var) {
        long j;
        List list;
        r41 r41Var;
        long j2;
        boolean z;
        rc3[] rc3VarArr;
        long j3;
        f27 f27Var;
        r41 r41Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object tx2Var;
        p99 p99Var;
        long j7;
        boolean z3;
        boolean z4;
        lj2 lj2Var;
        boolean z5;
        long j8;
        if (this.S) {
            return false;
        }
        f27 f27Var2 = this.r;
        if (f27Var2.Z() || f27Var2.V()) {
            return false;
        }
        boolean y = y();
        if (y) {
            list = Collections.EMPTY_LIST;
            j = this.J;
        } else {
            j = v().n;
            list = this.x;
        }
        List list3 = list;
        tc3 tc3Var = this.e;
        ni0 ni0Var = tc3Var.l;
        r41 r41Var3 = this.s;
        if (ni0Var == null) {
            r41Var = r41Var3;
            long j9 = nf6Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = y;
            long T = dkc.T(tc3Var.j.b(tc3Var.k).b) + dkc.T(tc3Var.j.a) + j;
            zm8 zm8Var = tc3Var.g;
            if (zm8Var != null) {
                an8 an8Var = zm8Var.e;
                d83 d83Var = an8Var.f;
                in6 in6Var = an8Var.b;
                if (!d83Var.d) {
                    z3 = false;
                } else if (an8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = an8Var.e.ceilingEntry(Long.valueOf(d83Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        m83 m83Var = (m83) in6Var.a;
                        long j11 = m83Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            m83Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && an8Var.h) {
                        an8Var.n = true;
                        an8Var.h = false;
                        m83 m83Var2 = (m83) in6Var.a;
                        m83Var2.I.removeCallbacks(m83Var2.x);
                        m83Var2.D();
                    }
                }
            }
            long T2 = dkc.T(dkc.E(tc3Var.f));
            d83 d83Var2 = tc3Var.j;
            long j12 = d83Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - dkc.T(j12 + d83Var2.b(tc3Var.k).b);
            wq6 wq6Var = list3.isEmpty() ? null : (wq6) iq1.o(1, list3);
            int length = tc3Var.i.length();
            xq6[] xq6VarArr = new xq6[length];
            int i = 0;
            while (true) {
                rc3VarArr = tc3Var.h;
                if (i >= length) {
                    break;
                }
                rc3 rc3Var = rc3VarArr[i];
                n83 n83Var = rc3Var.d;
                long j13 = T3;
                long j14 = rc3Var.f;
                long j15 = rc3Var.e;
                lff lffVar = xq6.z;
                if (n83Var == null) {
                    xq6VarArr[i] = lffVar;
                } else {
                    n83Var.getClass();
                    long p = n83Var.p(j15, T2) + j14;
                    long b = rc3Var.b(T2);
                    if (wq6Var != null) {
                        j7 = wq6Var.b();
                    } else {
                        n83 n83Var2 = rc3Var.d;
                        n83Var2.getClass();
                        j7 = dkc.j(n83Var2.D(j, j15) + j14, p, b);
                    }
                    long j16 = j7;
                    if (j16 < p) {
                        xq6VarArr[i] = lffVar;
                    } else {
                        xq6VarArr[i] = new sc3(tc3Var.b(i), j16, b);
                    }
                }
                i++;
                T3 = j13;
            }
            long j17 = T3;
            long j18 = 0;
            if (!tc3Var.j.d || rc3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = rc3VarArr[0].d(rc3VarArr[0].b(T2));
                d83 d83Var3 = tc3Var.j;
                long j19 = d83Var3.a;
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - dkc.T(j19 + d83Var3.b(tc3Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            f27Var = f27Var2;
            r41Var2 = r41Var;
            long j20 = j18;
            tc3Var.i.b(j9, j10, j3, list3, xq6VarArr);
            int d2 = tc3Var.i.d();
            SystemClock.elapsedRealtime();
            rc3 b2 = tc3Var.b(d2);
            long j21 = b2.e;
            long j22 = b2.f;
            n83 n83Var3 = b2.d;
            ai0 ai0Var = b2.c;
            s41 s41Var = b2.a;
            wi9 wi9Var = b2.b;
            if (s41Var != null) {
                p99 p99Var2 = s41Var.r == null ? wi9Var.e : null;
                if (n83Var3 == null) {
                    list2 = list3;
                    p99Var = wi9Var.c();
                } else {
                    list2 = list3;
                    p99Var = null;
                }
                if (p99Var2 != null || p99Var != null) {
                    l93 l93Var = tc3Var.e;
                    or4 n = tc3Var.i.n();
                    int o = tc3Var.i.o();
                    Object r = tc3Var.i.r();
                    if (p99Var2 != null) {
                        p99 a = p99Var2.a(p99Var, ai0Var.a);
                        if (a != null) {
                            p99Var2 = a;
                        }
                    } else {
                        p99Var.getClass();
                        p99Var2 = p99Var;
                    }
                    r41Var2.c = new au5(l93Var, ppe.a(wi9Var, ai0Var.a, p99Var2, 0), n, o, r, b2.a);
                    z4 = r41Var2.b;
                    lj2Var = (lj2) r41Var2.c;
                    r41Var2.c = null;
                    r41Var2.b = false;
                    if (lj2Var != null) {
                        long j23 = this.R;
                        if (j23 != Long.MIN_VALUE && lj2Var.h >= j23) {
                            z5 = true;
                            if (!z4) {
                                j8 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (lj2Var == null) {
                                        return false;
                                    }
                                    this.G = lj2Var;
                                    boolean z6 = lj2Var instanceof sh0;
                                    fj2 fj2Var = this.F;
                                    if (z6) {
                                        sh0 sh0Var = (sh0) lj2Var;
                                        if (z) {
                                            long j24 = sh0Var.h;
                                            long j25 = this.J;
                                            if (j24 < j25) {
                                                this.y.t = j25;
                                                for (a0a a0aVar : this.E) {
                                                    a0aVar.t = this.J;
                                                }
                                                this.O = this.N;
                                            }
                                            this.N = false;
                                            this.J = j2;
                                        }
                                        sh0Var.y = fj2Var;
                                        a0a[] a0aVarArr = (a0a[]) fj2Var.c;
                                        int[] iArr = new int[a0aVarArr.length];
                                        for (int i2 = 0; i2 < a0aVarArr.length; i2++) {
                                            iArr[i2] = a0aVarArr[i2].z();
                                        }
                                        sh0Var.E = iArr;
                                        this.w.add(sh0Var);
                                    } else if (lj2Var instanceof au5) {
                                        ((au5) lj2Var).w = fj2Var;
                                    }
                                    f27Var.w0(lj2Var, this, this.n.u3(lj2Var.c));
                                    return true;
                                }
                                j8 = j2;
                            }
                            this.J = j8;
                            this.S = true;
                            return true;
                        }
                    }
                    z5 = false;
                    if (!z4) {
                    }
                    this.J = j8;
                    this.S = true;
                    return true;
                }
            } else {
                list2 = list3;
            }
            d83 d83Var4 = tc3Var.j;
            boolean z7 = d83Var4.d && tc3Var.k == d83Var4.l.size() + (-1);
            boolean z8 = (z7 && j21 == -9223372036854775807L) ? false : true;
            if (b2.c() == j20) {
                r41Var2.b = z8;
            } else {
                n83Var3.getClass();
                boolean z9 = z8;
                long p2 = n83Var3.p(j21, T2) + j22;
                long b3 = b2.b(T2);
                if (z7) {
                    long d3 = b2.d(b3);
                    z2 = z9 & ((d3 - b2.e(b3)) + d3 >= j21);
                } else {
                    z2 = z9;
                }
                if (wq6Var != null) {
                    j5 = wq6Var.b();
                    j4 = b3;
                } else {
                    n83Var3.getClass();
                    j4 = b3;
                    j5 = dkc.j(n83Var3.D(j, j21) + j22, p2, j4);
                }
                long j26 = j5;
                if (j26 < p2) {
                    tc3Var.l = new ni0();
                } else {
                    if (j26 <= j4) {
                        long j27 = j;
                        if (!tc3Var.m || j26 < j4) {
                            if (!z2 || b2.e(j26) < j21) {
                                long j28 = 1;
                                int min2 = (int) Math.min(1L, (j4 - j26) + 1);
                                if (j21 != -9223372036854775807L) {
                                    while (min2 > 1) {
                                        j6 = j28;
                                        if (b2.e((min2 + j26) - j6) < j21) {
                                            break;
                                        }
                                        min2--;
                                        j28 = j6;
                                    }
                                }
                                j6 = j28;
                                long j29 = list2.isEmpty() ? j27 : -9223372036854775807L;
                                l93 l93Var2 = tc3Var.e;
                                int i3 = tc3Var.d;
                                or4 n2 = tc3Var.i.n();
                                int o2 = tc3Var.i.o();
                                Object r2 = tc3Var.i.r();
                                long e = b2.e(j26);
                                n83Var3.getClass();
                                p99 u = n83Var3.u(j26 - j22);
                                if (s41Var == null) {
                                    tx2Var = new bua(l93Var2, ppe.a(wi9Var, ai0Var.a, u, b2.f(j26, j17) ? 0 : 8), n2, o2, r2, e, b2.d(j26), j26, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        n83Var3.getClass();
                                        p99 a2 = u.a(n83Var3.u((j26 + i4) - j22), ai0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        u = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    tx2Var = new tx2(l93Var2, ppe.a(wi9Var, ai0Var.a, u, b2.f(j30, j17) ? 0 : 8), n2, o2, r2, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, al7.k(n2.t) ? e : -wi9Var.c, b2.a);
                                }
                                r41Var2.c = tx2Var;
                            } else {
                                r41Var2.b = true;
                            }
                        }
                    }
                    r41Var2.b = z2;
                }
            }
            z4 = r41Var2.b;
            lj2Var = (lj2) r41Var2.c;
            r41Var2.c = null;
            r41Var2.b = false;
            if (lj2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.J = j8;
            this.S = true;
            return true;
        }
        z = y;
        r41Var = r41Var3;
        j2 = -9223372036854775807L;
        f27Var = f27Var2;
        r41Var2 = r41Var;
        z4 = r41Var2.b;
        lj2Var = (lj2) r41Var2.c;
        r41Var2.c = null;
        r41Var2.b = false;
        if (lj2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.J = j8;
        this.S = true;
        return true;
    }

    @Override // nfa
    public final long s() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.J;
        }
        long j = this.K;
        sh0 v = v();
        if (!v.d()) {
            ArrayList arrayList = this.w;
            v = arrayList.size() > 1 ? (sh0) f10.g(2, arrayList) : null;
        }
        if (v != null) {
            j = Math.max(j, v.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // nfa
    public final void t(long j) {
        boolean z;
        f27 f27Var = this.r;
        if (f27Var.V() || y()) {
            return;
        }
        boolean Z = f27Var.Z();
        List list = this.x;
        tc3 tc3Var = this.e;
        ArrayList arrayList = this.w;
        if (Z) {
            lj2 lj2Var = this.G;
            lj2Var.getClass();
            boolean z2 = lj2Var instanceof sh0;
            if (z2 && x(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.R;
            if (j2 == Long.MIN_VALUE || lj2Var.h < j2) {
                if (!(tc3Var.l == null ? tc3Var.i.g(j, lj2Var, list) : false)) {
                    return;
                }
            }
            f27Var.t();
            if (z2) {
                this.M = (sh0) lj2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (tc3Var.l != null || tc3Var.i.length() < 2) ? list.size() : tc3Var.i.k(j, list));
        if (this.R != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((sh0) arrayList.get(min - 1)).h >= this.R) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            u4f.p(!f27Var.Z());
            int size = arrayList.size();
            while (true) {
                if (min >= size) {
                    min = -1;
                    break;
                } else if (!x(min)) {
                    break;
                } else {
                    min++;
                }
            }
            if (min != -1) {
                long j3 = v().n;
                sh0 u = u(min);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
                this.S = false;
                this.h.C(u.h, this.a, j3);
            }
        }
        if (z) {
            this.J = -9223372036854775807L;
            this.S = true;
        }
    }

    public final sh0 u(int i) {
        ArrayList arrayList = this.w;
        sh0 sh0Var = (sh0) arrayList.get(i);
        dkc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(sh0Var.e(0));
        while (true) {
            a0a[] a0aVarArr = this.E;
            if (i2 >= a0aVarArr.length) {
                return sh0Var;
            }
            a0a a0aVar = a0aVarArr[i2];
            i2++;
            a0aVar.o(sh0Var.e(i2));
        }
    }

    public final sh0 v() {
        return (sh0) f10.g(1, this.w);
    }

    @Override // bf6
    public final void w(ef6 ef6Var, long j, long j2, boolean z) {
        lj2 lj2Var = (lj2) ef6Var;
        this.G = null;
        this.M = null;
        ye6 ye6Var = new ye6(lj2Var.a, lj2Var.b, j);
        q9b q9bVar = lj2Var.r;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        this.n.getClass();
        this.h.o(ze6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
        if (z) {
            return;
        }
        if (y()) {
            this.y.G(false);
            for (a0a a0aVar : this.E) {
                a0aVar.G(false);
            }
        } else if (lj2Var instanceof sh0) {
            ArrayList arrayList = this.w;
            u(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.J = this.K;
            }
        }
        this.f.q(this);
    }

    public final boolean x(int i) {
        int v;
        sh0 sh0Var = (sh0) this.w.get(i);
        if (this.y.v() > sh0Var.e(0)) {
            return true;
        }
        int i2 = 0;
        do {
            a0a[] a0aVarArr = this.E;
            if (i2 >= a0aVarArr.length) {
                return false;
            }
            v = a0aVarArr[i2].v();
            i2++;
        } while (v <= sh0Var.e(i2));
        return true;
    }

    public final boolean y() {
        return this.J != -9223372036854775807L;
    }

    public final boolean z() {
        return ((!this.N && !this.O) || this.S || this.r.V()) ? false : true;
    }
}
