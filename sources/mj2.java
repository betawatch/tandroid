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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class mj2 implements ky9, vda, me6, qe6 {
    public final iy9[] E;
    public final bj2 F;
    public hj2 G;
    public er4 H;
    public d83 I;
    public long J;
    public long K;
    public int L;
    public oh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final er4[] c;
    public final boolean[] d;
    public final pc3 e;
    public final d83 f;
    public final xp h;
    public final qdf n;
    public final p17 r;
    public final m41 s;
    public final ArrayList w;
    public final List x;
    public final iy9 y;

    public mj2(int i, int[] iArr, er4[] er4VarArr, pc3 pc3Var, d83 d83Var, p17 p17Var, long j, rt3 rt3Var, ot3 ot3Var, qdf qdfVar, xp xpVar, boolean z, long j2, bf9 bf9Var) {
        this.a = i;
        this.b = iArr;
        this.c = er4VarArr;
        this.e = pc3Var;
        this.f = d83Var;
        this.h = xpVar;
        this.n = qdfVar;
        this.r = bf9Var != null ? new p17((Object) bf9Var, (byte) 5) : new p17("ChunkSampleStream");
        this.s = new m41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new iy9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        iy9[] iy9VarArr = new iy9[i2];
        rt3Var.getClass();
        iy9 iy9Var = new iy9(p17Var, rt3Var, ot3Var);
        this.y = iy9Var;
        iArr2[0] = i;
        iy9VarArr[0] = iy9Var;
        int i3 = 0;
        while (i3 < length) {
            iy9 iy9Var2 = new iy9(p17Var, null, null);
            this.E[i3] = iy9Var2;
            int i4 = i3 + 1;
            iy9VarArr[i4] = iy9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new bj2((Object) iArr2, (Object) iy9VarArr, (byte) 8);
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
            oh0 oh0Var = (oh0) this.w.get(i);
            er4 er4Var = oh0Var.d;
            if (!er4Var.equals(this.H)) {
                this.h.i(this.a, er4Var, oh0Var.e, oh0Var.f, oh0Var.h);
            }
            this.H = er4Var;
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
        } while (((oh0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void C(d83 d83Var) {
        this.I = d83Var;
        iy9 iy9Var = this.y;
        iy9Var.l();
        lt3 lt3Var = iy9Var.h;
        if (lt3Var != null) {
            lt3Var.c(iy9Var.e);
            iy9Var.h = null;
            iy9Var.g = null;
        }
        for (iy9 iy9Var2 : this.E) {
            iy9Var2.l();
            lt3 lt3Var2 = iy9Var2.h;
            if (lt3Var2 != null) {
                lt3Var2.c(iy9Var2.e);
                iy9Var2.h = null;
                iy9Var2.g = null;
            }
        }
        this.r.h0(this);
    }

    @Override // me6
    public final void R0(pe6 pe6Var, long j, long j2, int i) {
        hj2 hj2Var = (hj2) pe6Var;
        je6 je6Var = new je6(hj2Var.a, hj2Var.b, j);
        if (i != 0) {
            u7b u7bVar = hj2Var.r;
            je6Var.d = u7bVar.c;
            je6Var.e = u7bVar.d;
            je6Var.f = j2;
            je6Var.g = u7bVar.b;
        }
        this.h.v(new ke6(je6Var), hj2Var.c, this.a, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n, i);
    }

    @Override // ky9
    public final int a() {
        if (this.N) {
            return 2;
        }
        return this.O ? 4 : 0;
    }

    @Override // qe6
    public final void b() {
        iy9 iy9Var = this.y;
        iy9Var.G(true);
        lt3 lt3Var = iy9Var.h;
        if (lt3Var != null) {
            lt3Var.c(iy9Var.e);
            iy9Var.h = null;
            iy9Var.g = null;
        }
        for (iy9 iy9Var2 : this.E) {
            iy9Var2.G(true);
            lt3 lt3Var2 = iy9Var2.h;
            if (lt3Var2 != null) {
                lt3Var2.c(iy9Var2.e);
                iy9Var2.h = null;
                iy9Var2.g = null;
            }
        }
        for (nc3 nc3Var : this.e.h) {
            n41 n41Var = nc3Var.a;
            if (n41Var != null) {
                n41Var.a.release();
            }
        }
        d83 d83Var = this.I;
        if (d83Var != null) {
            synchronized (d83Var) {
                ll8 ll8Var = (ll8) d83Var.E.remove(this);
                if (ll8Var != null) {
                    iy9 iy9Var3 = ll8Var.a;
                    iy9Var3.G(true);
                    lt3 lt3Var3 = iy9Var3.h;
                    if (lt3Var3 != null) {
                        lt3Var3.c(null);
                        iy9Var3.h = null;
                        iy9Var3.g = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // me6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ne6 c2(pe6 pe6Var, long j, long j2, IOException iOException, int i) {
        qdf qdfVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        ne6 ne6Var;
        boolean a;
        hj2 hj2Var = (hj2) pe6Var;
        u7b u7bVar = hj2Var.r;
        er4 er4Var = hj2Var.d;
        long j4 = hj2Var.h;
        long j5 = u7bVar.b;
        boolean z5 = hj2Var instanceof oh0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && x(size)) ? false : true;
        je6 je6Var = new je6(hj2Var.a, hj2Var.b, j);
        u7b u7bVar2 = hj2Var.r;
        je6Var.d = u7bVar2.c;
        je6Var.e = u7bVar2.d;
        je6Var.f = j2;
        je6Var.g = j5;
        ke6 ke6Var = new ke6(je6Var);
        hic.i0(j4);
        hic.i0(hj2Var.n);
        md mdVar = new md(iOException, i, (byte) 8);
        pc3 pc3Var = this.e;
        nc3[] nc3VarArr = pc3Var.h;
        hea heaVar = pc3Var.b;
        qdf qdfVar2 = this.n;
        if (z6) {
            ll8 ll8Var = pc3Var.g;
            if (ll8Var != null) {
                long j6 = ll8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                ml8 ml8Var = ll8Var.e;
                if (ml8Var.f.d) {
                    if (!ml8Var.n) {
                        if (z7) {
                            if (ml8Var.h) {
                                ml8Var.n = true;
                                ml8Var.h = false;
                                i83 i83Var = (i83) ml8Var.b.a;
                                i83Var.I.removeCallbacks(i83Var.x);
                                i83Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    qdfVar = qdfVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            ne6Var = p17.y;
                            if (z2) {
                                v2f.p(t(size) == hj2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.J = this.K;
                                }
                            }
                            if (ne6Var == null) {
                                qdfVar.getClass();
                                long w3 = qdf.w3(mdVar);
                                ne6Var = w3 != -9223372036854775807L ? new ne6(0, w3) : p17.E;
                            }
                            ne6 ne6Var2 = ne6Var;
                            a = ne6Var2.a();
                            this.h.r(ke6Var, hj2Var.c, this.a, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n, iOException, !a);
                            if (!a) {
                                this.G = null;
                                qdfVar.getClass();
                                this.f.t(this);
                            }
                            return ne6Var2;
                        }
                        amd.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    ne6Var = null;
                    if (ne6Var == null) {
                    }
                    ne6 ne6Var22 = ne6Var;
                    a = ne6Var22.a();
                    this.h.r(ke6Var, hj2Var.c, this.a, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return ne6Var22;
                }
            }
            if (!pc3Var.j.d && (hj2Var instanceof fq6) && (iOException instanceof jm5) && ((jm5) iOException).c == 404) {
                nc3 nc3Var = nc3VarArr[pc3Var.i.e(hj2Var.d)];
                long c = nc3Var.c();
                if (c != -1 && c != 0) {
                    j83 j83Var = nc3Var.d;
                    j83Var.getClass();
                    if (((fq6) hj2Var).b() > ((j83Var.Q() + nc3Var.f) + c) - 1) {
                        pc3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        qdfVar = qdfVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        ne6Var = null;
                        if (ne6Var == null) {
                        }
                        ne6 ne6Var222 = ne6Var;
                        a = ne6Var222.a();
                        this.h.r(ke6Var, hj2Var.c, this.a, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return ne6Var222;
                    }
                }
            }
            nc3 nc3Var2 = nc3VarArr[pc3Var.i.e(er4Var)];
            fh9 fh9Var = nc3Var2.b;
            vh0 vh0Var = nc3Var2.c;
            vh0 F = heaVar.F(fh9Var.b);
            if (F == null || vh0Var.equals(F)) {
                g94 g94Var = pc3Var.i;
                ks5 ks5Var = nc3Var2.b.b;
                qdfVar = qdfVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = g94Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (g94Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < ks5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((vh0) ks5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList f = heaVar.f(ks5Var);
                for (int i5 = 0; i5 < f.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((vh0) f.get(i5)).c));
                }
                he6 he6Var = new he6(false, size2, size2 - hashSet2.size(), length, i2);
                if (he6Var.a(2) || he6Var.a(1)) {
                    qdfVar.getClass();
                    ie6 u3 = qdf.u3(he6Var, mdVar);
                    if (u3 != null) {
                        long j7 = u3.b;
                        byte b = u3.a;
                        if (he6Var.a(b)) {
                            if (b == 2) {
                                g94 g94Var2 = pc3Var.i;
                                z4 = g94Var2.p(g94Var2.e(er4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = vh0Var.b;
                                    HashMap hashMap = (HashMap) heaVar.a;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = hic.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = vh0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) heaVar.b;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = hic.a;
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
                            ne6Var = null;
                            if (ne6Var == null) {
                            }
                            ne6 ne6Var2222 = ne6Var;
                            a = ne6Var2222.a();
                            this.h.r(ke6Var, hj2Var.c, this.a, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return ne6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            qdfVar = qdfVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            ne6Var = null;
            if (ne6Var == null) {
            }
            ne6 ne6Var22222 = ne6Var;
            a = ne6Var22222.a();
            this.h.r(ke6Var, hj2Var.c, this.a, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n, iOException, !a);
            if (!a) {
            }
            return ne6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        qdfVar = qdfVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        ne6Var = null;
        if (ne6Var == null) {
        }
        ne6 ne6Var222222 = ne6Var;
        a = ne6Var222222.a();
        this.h.r(ke6Var, hj2Var.c, this.a, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n, iOException, !a);
        if (!a) {
        }
        return ne6Var222222;
    }

    @Override // vda
    public final long e() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return v().n;
    }

    @Override // vda
    public final boolean f() {
        return this.r.Z();
    }

    @Override // me6
    public final void f0(pe6 pe6Var, long j, long j2) {
        hj2 hj2Var = (hj2) pe6Var;
        this.G = null;
        pc3 pc3Var = this.e;
        nc3[] nc3VarArr = pc3Var.h;
        if (hj2Var instanceof mt5) {
            int e = pc3Var.i.e(((mt5) hj2Var).d);
            nc3 nc3Var = nc3VarArr[e];
            if (nc3Var.d == null) {
                n41 n41Var = nc3Var.a;
                n41Var.getClass();
                ij2 a = n41Var.a();
                if (a != null) {
                    fh9 fh9Var = nc3Var.b;
                    nc3VarArr[e] = new nc3(nc3Var.e, fh9Var, nc3Var.c, nc3Var.a, nc3Var.f, new pi2(a, fh9Var.c, (byte) 1));
                }
            }
        }
        ll8 ll8Var = pc3Var.g;
        if (ll8Var != null) {
            long j3 = ll8Var.d;
            if (j3 == -9223372036854775807L || hj2Var.n > j3) {
                ll8Var.d = hj2Var.n;
            }
            ll8Var.e.h = true;
        }
        je6 je6Var = new je6(hj2Var.a, hj2Var.b, j);
        u7b u7bVar = hj2Var.r;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        this.n.getClass();
        this.h.q(ke6Var, hj2Var.c, this.a, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n);
        this.f.t(this);
    }

    @Override // ky9
    public final void g() {
        p17 p17Var = this.r;
        p17Var.g();
        this.y.C();
        if (p17Var.Z()) {
            return;
        }
        pc3 pc3Var = this.e;
        ii0 ii0Var = pc3Var.l;
        if (ii0Var != null) {
            throw ii0Var;
        }
        pc3Var.a.g();
    }

    @Override // ky9
    public final boolean i() {
        return !y() && this.y.A(this.S);
    }

    @Override // ky9
    public final int m(long j) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        iy9 iy9Var = this.y;
        int x = iy9Var.x(j, z2);
        oh0 oh0Var = this.M;
        if (oh0Var != null) {
            x = Math.min(x, oh0Var.d(0) - iy9Var.v());
        }
        iy9Var.L(x);
        A();
        return x;
    }

    @Override // ky9
    public final int p(em4 em4Var, sb3 sb3Var, int i) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return -3;
        }
        oh0 oh0Var = this.M;
        iy9 iy9Var = this.y;
        if (oh0Var != null && oh0Var.d(0) <= iy9Var.v()) {
            return -3;
        }
        A();
        return iy9Var.F(em4Var, sb3Var, i, this.S);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // vda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(ye6 ye6Var) {
        long j;
        List list;
        m41 m41Var;
        long j2;
        boolean z;
        nc3[] nc3VarArr;
        long j3;
        p17 p17Var;
        m41 m41Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object px2Var;
        x79 x79Var;
        long j7;
        boolean z3;
        boolean z4;
        hj2 hj2Var;
        boolean z5;
        long j8;
        if (this.S) {
            return false;
        }
        p17 p17Var2 = this.r;
        if (p17Var2.Z() || p17Var2.V()) {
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
        pc3 pc3Var = this.e;
        ii0 ii0Var = pc3Var.l;
        m41 m41Var3 = this.s;
        if (ii0Var == null) {
            m41Var = m41Var3;
            long j9 = ye6Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = y;
            long T = hic.T(pc3Var.j.b(pc3Var.k).b) + hic.T(pc3Var.j.a) + j;
            ll8 ll8Var = pc3Var.g;
            if (ll8Var != null) {
                ml8 ml8Var = ll8Var.e;
                z73 z73Var = ml8Var.f;
                rfd rfdVar = ml8Var.b;
                if (!z73Var.d) {
                    z3 = false;
                } else if (ml8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = ml8Var.e.ceilingEntry(Long.valueOf(z73Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        i83 i83Var = (i83) rfdVar.a;
                        long j11 = i83Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            i83Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && ml8Var.h) {
                        ml8Var.n = true;
                        ml8Var.h = false;
                        i83 i83Var2 = (i83) rfdVar.a;
                        i83Var2.I.removeCallbacks(i83Var2.x);
                        i83Var2.D();
                    }
                }
            }
            long T2 = hic.T(hic.E(pc3Var.f));
            z73 z73Var2 = pc3Var.j;
            long j12 = z73Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - hic.T(j12 + z73Var2.b(pc3Var.k).b);
            fq6 fq6Var = list3.isEmpty() ? null : (fq6) dq1.n(1, list3);
            int length = pc3Var.i.length();
            gq6[] gq6VarArr = new gq6[length];
            int i = 0;
            while (true) {
                nc3VarArr = pc3Var.h;
                if (i >= length) {
                    break;
                }
                nc3 nc3Var = nc3VarArr[i];
                j83 j83Var = nc3Var.d;
                long j13 = T3;
                long j14 = nc3Var.f;
                long j15 = nc3Var.e;
                qdf qdfVar = gq6.z;
                if (j83Var == null) {
                    gq6VarArr[i] = qdfVar;
                } else {
                    j83Var.getClass();
                    long l = j83Var.l(j15, T2) + j14;
                    long b = nc3Var.b(T2);
                    if (fq6Var != null) {
                        j7 = fq6Var.b();
                    } else {
                        j83 j83Var2 = nc3Var.d;
                        j83Var2.getClass();
                        j7 = hic.j(j83Var2.w(j, j15) + j14, l, b);
                    }
                    long j16 = j7;
                    if (j16 < l) {
                        gq6VarArr[i] = qdfVar;
                    } else {
                        gq6VarArr[i] = new oc3(pc3Var.b(i), j16, b);
                    }
                }
                i++;
                T3 = j13;
            }
            long j17 = T3;
            long j18 = 0;
            if (!pc3Var.j.d || nc3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = nc3VarArr[0].d(nc3VarArr[0].b(T2));
                z73 z73Var3 = pc3Var.j;
                long j19 = z73Var3.a;
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - hic.T(j19 + z73Var3.b(pc3Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            p17Var = p17Var2;
            m41Var2 = m41Var;
            long j20 = j18;
            pc3Var.i.b(j9, j10, j3, list3, gq6VarArr);
            int d2 = pc3Var.i.d();
            SystemClock.elapsedRealtime();
            nc3 b2 = pc3Var.b(d2);
            long j21 = b2.e;
            long j22 = b2.f;
            j83 j83Var3 = b2.d;
            vh0 vh0Var = b2.c;
            n41 n41Var = b2.a;
            fh9 fh9Var = b2.b;
            if (n41Var != null) {
                x79 x79Var2 = n41Var.r == null ? fh9Var.e : null;
                if (j83Var3 == null) {
                    list2 = list3;
                    x79Var = fh9Var.c();
                } else {
                    list2 = list3;
                    x79Var = null;
                }
                if (x79Var2 != null || x79Var != null) {
                    h93 h93Var = pc3Var.e;
                    er4 n = pc3Var.i.n();
                    int o = pc3Var.i.o();
                    Object r = pc3Var.i.r();
                    if (x79Var2 != null) {
                        x79 a = x79Var2.a(x79Var, vh0Var.a);
                        if (a != null) {
                            x79Var2 = a;
                        }
                    } else {
                        x79Var.getClass();
                        x79Var2 = x79Var;
                    }
                    m41Var2.c = new mt5(h93Var, une.a(fh9Var, vh0Var.a, x79Var2, 0), n, o, r, b2.a);
                    z4 = m41Var2.b;
                    hj2Var = (hj2) m41Var2.c;
                    m41Var2.c = null;
                    m41Var2.b = false;
                    if (hj2Var != null) {
                        long j23 = this.R;
                        if (j23 != Long.MIN_VALUE && hj2Var.h >= j23) {
                            z5 = true;
                            if (!z4) {
                                j8 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (hj2Var == null) {
                                        return false;
                                    }
                                    this.G = hj2Var;
                                    boolean z6 = hj2Var instanceof oh0;
                                    bj2 bj2Var = this.F;
                                    if (z6) {
                                        oh0 oh0Var = (oh0) hj2Var;
                                        if (z) {
                                            long j24 = oh0Var.h;
                                            long j25 = this.J;
                                            if (j24 < j25) {
                                                this.y.t = j25;
                                                for (iy9 iy9Var : this.E) {
                                                    iy9Var.t = this.J;
                                                }
                                                this.O = this.N;
                                            }
                                            this.N = false;
                                            this.J = j2;
                                        }
                                        oh0Var.y = bj2Var;
                                        iy9[] iy9VarArr = (iy9[]) bj2Var.c;
                                        int[] iArr = new int[iy9VarArr.length];
                                        for (int i2 = 0; i2 < iy9VarArr.length; i2++) {
                                            iArr[i2] = iy9VarArr[i2].z();
                                        }
                                        oh0Var.E = iArr;
                                        this.w.add(oh0Var);
                                    } else if (hj2Var instanceof mt5) {
                                        ((mt5) hj2Var).w = bj2Var;
                                    }
                                    p17Var.y0(hj2Var, this, this.n.v3(hj2Var.c));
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
            z73 z73Var4 = pc3Var.j;
            boolean z7 = z73Var4.d && pc3Var.k == z73Var4.l.size() + (-1);
            boolean z8 = (z7 && j21 == -9223372036854775807L) ? false : true;
            if (b2.c() == j20) {
                m41Var2.b = z8;
            } else {
                j83Var3.getClass();
                boolean z9 = z8;
                long l2 = j83Var3.l(j21, T2) + j22;
                long b3 = b2.b(T2);
                if (z7) {
                    long d3 = b2.d(b3);
                    z2 = z9 & ((d3 - b2.e(b3)) + d3 >= j21);
                } else {
                    z2 = z9;
                }
                if (fq6Var != null) {
                    j5 = fq6Var.b();
                    j4 = b3;
                } else {
                    j83Var3.getClass();
                    j4 = b3;
                    j5 = hic.j(j83Var3.w(j, j21) + j22, l2, j4);
                }
                long j26 = j5;
                if (j26 < l2) {
                    pc3Var.l = new ii0();
                } else {
                    if (j26 <= j4) {
                        long j27 = j;
                        if (!pc3Var.m || j26 < j4) {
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
                                h93 h93Var2 = pc3Var.e;
                                int i3 = pc3Var.d;
                                er4 n2 = pc3Var.i.n();
                                int o2 = pc3Var.i.o();
                                Object r2 = pc3Var.i.r();
                                long e = b2.e(j26);
                                j83Var3.getClass();
                                x79 v = j83Var3.v(j26 - j22);
                                if (n41Var == null) {
                                    px2Var = new csa(h93Var2, une.a(fh9Var, vh0Var.a, v, b2.f(j26, j17) ? 0 : 8), n2, o2, r2, e, b2.d(j26), j26, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        j83Var3.getClass();
                                        x79 a2 = v.a(j83Var3.v((j26 + i4) - j22), vh0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        v = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    px2Var = new px2(h93Var2, une.a(fh9Var, vh0Var.a, v, b2.f(j30, j17) ? 0 : 8), n2, o2, r2, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, jk7.k(n2.t) ? e : -fh9Var.c, b2.a);
                                }
                                m41Var2.c = px2Var;
                            } else {
                                m41Var2.b = true;
                            }
                        }
                    }
                    m41Var2.b = z2;
                }
            }
            z4 = m41Var2.b;
            hj2Var = (hj2) m41Var2.c;
            m41Var2.c = null;
            m41Var2.b = false;
            if (hj2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.J = j8;
            this.S = true;
            return true;
        }
        z = y;
        m41Var = m41Var3;
        j2 = -9223372036854775807L;
        p17Var = p17Var2;
        m41Var2 = m41Var;
        z4 = m41Var2.b;
        hj2Var = (hj2) m41Var2.c;
        m41Var2.c = null;
        m41Var2.b = false;
        if (hj2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.J = j8;
        this.S = true;
        return true;
    }

    @Override // vda
    public final long s() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.J;
        }
        long j = this.K;
        oh0 v = v();
        if (!v.c()) {
            ArrayList arrayList = this.w;
            v = arrayList.size() > 1 ? (oh0) a10.g(2, arrayList) : null;
        }
        if (v != null) {
            j = Math.max(j, v.n);
        }
        return Math.max(j, this.y.s());
    }

    public final oh0 t(int i) {
        ArrayList arrayList = this.w;
        oh0 oh0Var = (oh0) arrayList.get(i);
        hic.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(oh0Var.d(0));
        while (true) {
            iy9[] iy9VarArr = this.E;
            if (i2 >= iy9VarArr.length) {
                return oh0Var;
            }
            iy9 iy9Var = iy9VarArr[i2];
            i2++;
            iy9Var.o(oh0Var.d(i2));
        }
    }

    @Override // vda
    public final void u(long j) {
        boolean z;
        p17 p17Var = this.r;
        if (p17Var.V() || y()) {
            return;
        }
        boolean Z = p17Var.Z();
        List list = this.x;
        pc3 pc3Var = this.e;
        ArrayList arrayList = this.w;
        if (Z) {
            hj2 hj2Var = this.G;
            hj2Var.getClass();
            boolean z2 = hj2Var instanceof oh0;
            if (z2 && x(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.R;
            if (j2 == Long.MIN_VALUE || hj2Var.h < j2) {
                if (!(pc3Var.l == null ? pc3Var.i.g(j, hj2Var, list) : false)) {
                    return;
                }
            }
            p17Var.w();
            if (z2) {
                this.M = (oh0) hj2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (pc3Var.l != null || pc3Var.i.length() < 2) ? list.size() : pc3Var.i.k(j, list));
        if (this.R != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((oh0) arrayList.get(min - 1)).h >= this.R) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            v2f.p(!p17Var.Z());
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
                oh0 t = t(min);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
                this.S = false;
                this.h.B(t.h, this.a, j3);
            }
        }
        if (z) {
            this.J = -9223372036854775807L;
            this.S = true;
        }
    }

    public final oh0 v() {
        return (oh0) a10.g(1, this.w);
    }

    @Override // me6
    public final void w(pe6 pe6Var, long j, long j2, boolean z) {
        hj2 hj2Var = (hj2) pe6Var;
        this.G = null;
        this.M = null;
        je6 je6Var = new je6(hj2Var.a, hj2Var.b, j);
        u7b u7bVar = hj2Var.r;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        this.n.getClass();
        this.h.o(ke6Var, hj2Var.c, this.a, hj2Var.d, hj2Var.e, hj2Var.f, hj2Var.h, hj2Var.n);
        if (z) {
            return;
        }
        if (y()) {
            this.y.G(false);
            for (iy9 iy9Var : this.E) {
                iy9Var.G(false);
            }
        } else if (hj2Var instanceof oh0) {
            ArrayList arrayList = this.w;
            t(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.J = this.K;
            }
        }
        this.f.t(this);
    }

    public final boolean x(int i) {
        int v;
        oh0 oh0Var = (oh0) this.w.get(i);
        if (this.y.v() > oh0Var.d(0)) {
            return true;
        }
        int i2 = 0;
        do {
            iy9[] iy9VarArr = this.E;
            if (i2 >= iy9VarArr.length) {
                return false;
            }
            v = iy9VarArr[i2].v();
            i2++;
        } while (v <= oh0Var.d(i2));
        return true;
    }

    public final boolean y() {
        return this.J != -9223372036854775807L;
    }

    public final boolean z() {
        return ((!this.N && !this.O) || this.S || this.r.V()) ? false : true;
    }
}
