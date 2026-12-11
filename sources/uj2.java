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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class uj2 implements o0a, aga, fg6, jg6 {
    public final m0a[] E;
    public final jj2 F;
    public pj2 G;
    public sr4 H;
    public k83 I;
    public long J;
    public long K;
    public int L;
    public zh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final sr4[] c;
    public final boolean[] d;
    public final wc3 e;
    public final k83 f;
    public final jq h;
    public final wff n;
    public final x27 r;
    public final w41 s;
    public final ArrayList w;
    public final List x;
    public final m0a y;

    public uj2(int i, int[] iArr, sr4[] sr4VarArr, wc3 wc3Var, k83 k83Var, x27 x27Var, long j, yt3 yt3Var, vt3 vt3Var, wff wffVar, jq jqVar, boolean z, long j2, lh9 lh9Var) {
        this.a = i;
        this.b = iArr;
        this.c = sr4VarArr;
        this.e = wc3Var;
        this.f = k83Var;
        this.h = jqVar;
        this.n = wffVar;
        this.r = lh9Var != null ? new x27((Object) lh9Var, (byte) 5) : new x27("ChunkSampleStream");
        this.s = new w41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new m0a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        m0a[] m0aVarArr = new m0a[i2];
        yt3Var.getClass();
        m0a m0aVar = new m0a(x27Var, yt3Var, vt3Var);
        this.y = m0aVar;
        iArr2[0] = i;
        m0aVarArr[0] = m0aVar;
        int i3 = 0;
        while (i3 < length) {
            m0a m0aVar2 = new m0a(x27Var, null, null);
            this.E[i3] = m0aVar2;
            int i4 = i3 + 1;
            m0aVarArr[i4] = m0aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new jj2((Object) iArr2, (Object) m0aVarArr, (byte) 8);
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
            zh0 zh0Var = (zh0) this.w.get(i);
            sr4 sr4Var = zh0Var.d;
            if (!sr4Var.equals(this.H)) {
                this.h.i(this.a, sr4Var, zh0Var.e, zh0Var.f, zh0Var.h);
            }
            this.H = sr4Var;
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
        } while (((zh0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void C(k83 k83Var) {
        this.I = k83Var;
        m0a m0aVar = this.y;
        m0aVar.l();
        st3 st3Var = m0aVar.h;
        if (st3Var != null) {
            st3Var.c(m0aVar.e);
            m0aVar.h = null;
            m0aVar.g = null;
        }
        for (m0a m0aVar2 : this.E) {
            m0aVar2.l();
            st3 st3Var2 = m0aVar2.h;
            if (st3Var2 != null) {
                st3Var2.c(m0aVar2.e);
                m0aVar2.h = null;
                m0aVar2.g = null;
            }
        }
        this.r.e0(this);
    }

    @Override // fg6
    public final void J0(ig6 ig6Var, long j, long j2, int i) {
        pj2 pj2Var = (pj2) ig6Var;
        cg6 cg6Var = new cg6(pj2Var.a, pj2Var.b, j);
        if (i != 0) {
            hab habVar = pj2Var.r;
            cg6Var.d = habVar.c;
            cg6Var.e = habVar.d;
            cg6Var.f = j2;
            cg6Var.g = habVar.b;
        }
        this.h.u(new dg6(cg6Var), pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, i);
    }

    @Override // o0a
    public final int a() {
        if (this.N) {
            return 2;
        }
        return this.O ? 4 : 0;
    }

    @Override // jg6
    public final void b() {
        m0a m0aVar = this.y;
        m0aVar.G(true);
        st3 st3Var = m0aVar.h;
        if (st3Var != null) {
            st3Var.c(m0aVar.e);
            m0aVar.h = null;
            m0aVar.g = null;
        }
        for (m0a m0aVar2 : this.E) {
            m0aVar2.G(true);
            st3 st3Var2 = m0aVar2.h;
            if (st3Var2 != null) {
                st3Var2.c(m0aVar2.e);
                m0aVar2.h = null;
                m0aVar2.g = null;
            }
        }
        for (uc3 uc3Var : this.e.h) {
            x41 x41Var = uc3Var.a;
            if (x41Var != null) {
                x41Var.a.release();
            }
        }
        k83 k83Var = this.I;
        if (k83Var != null) {
            synchronized (k83Var) {
                wn8 wn8Var = (wn8) k83Var.E.remove(this);
                if (wn8Var != null) {
                    m0a m0aVar3 = wn8Var.a;
                    m0aVar3.G(true);
                    st3 st3Var3 = m0aVar3.h;
                    if (st3Var3 != null) {
                        st3Var3.c(null);
                        m0aVar3.h = null;
                        m0aVar3.g = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // fg6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gg6 c2(ig6 ig6Var, long j, long j2, IOException iOException, int i) {
        wff wffVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        gg6 gg6Var;
        boolean a;
        pj2 pj2Var = (pj2) ig6Var;
        hab habVar = pj2Var.r;
        sr4 sr4Var = pj2Var.d;
        long j4 = pj2Var.h;
        long j5 = habVar.b;
        boolean z5 = pj2Var instanceof zh0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && x(size)) ? false : true;
        cg6 cg6Var = new cg6(pj2Var.a, pj2Var.b, j);
        hab habVar2 = pj2Var.r;
        cg6Var.d = habVar2.c;
        cg6Var.e = habVar2.d;
        cg6Var.f = j2;
        cg6Var.g = j5;
        dg6 dg6Var = new dg6(cg6Var);
        nkc.i0(j4);
        nkc.i0(pj2Var.n);
        pd pdVar = new pd(iOException, i, (byte) 8);
        wc3 wc3Var = this.e;
        uc3[] uc3VarArr = wc3Var.h;
        mga mgaVar = wc3Var.b;
        wff wffVar2 = this.n;
        if (z6) {
            wn8 wn8Var = wc3Var.g;
            if (wn8Var != null) {
                long j6 = wn8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                xn8 xn8Var = wn8Var.e;
                if (xn8Var.f.d) {
                    if (!xn8Var.n) {
                        if (z7) {
                            if (xn8Var.h) {
                                xn8Var.n = true;
                                xn8Var.h = false;
                                p83 p83Var = (p83) xn8Var.b.a;
                                p83Var.I.removeCallbacks(p83Var.x);
                                p83Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    wffVar = wffVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            gg6Var = x27.y;
                            if (z2) {
                                g5f.p(v(size) == pj2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.J = this.K;
                                }
                            }
                            if (gg6Var == null) {
                                wffVar.getClass();
                                long w3 = wff.w3(pdVar);
                                gg6Var = w3 != -9223372036854775807L ? new gg6(0, w3) : x27.E;
                            }
                            gg6 gg6Var2 = gg6Var;
                            a = gg6Var2.a();
                            this.h.r(dg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a);
                            if (!a) {
                                this.G = null;
                                wffVar.getClass();
                                this.f.f(this);
                            }
                            return gg6Var2;
                        }
                        hod.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    gg6Var = null;
                    if (gg6Var == null) {
                    }
                    gg6 gg6Var22 = gg6Var;
                    a = gg6Var22.a();
                    this.h.r(dg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return gg6Var22;
                }
            }
            if (!wc3Var.j.d && (pj2Var instanceof as6) && (iOException instanceof zn5) && ((zn5) iOException).c == 404) {
                uc3 uc3Var = uc3VarArr[wc3Var.i.e(pj2Var.d)];
                long c = uc3Var.c();
                if (c != -1 && c != 0) {
                    q83 q83Var = uc3Var.d;
                    q83Var.getClass();
                    if (((as6) pj2Var).b() > ((q83Var.P() + uc3Var.f) + c) - 1) {
                        wc3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        wffVar = wffVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        gg6Var = null;
                        if (gg6Var == null) {
                        }
                        gg6 gg6Var222 = gg6Var;
                        a = gg6Var222.a();
                        this.h.r(dg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return gg6Var222;
                    }
                }
            }
            uc3 uc3Var2 = uc3VarArr[wc3Var.i.e(sr4Var)];
            rj9 rj9Var = uc3Var2.b;
            gi0 gi0Var = uc3Var2.c;
            gi0 a0 = mgaVar.a0(rj9Var.b);
            if (a0 == null || gi0Var.equals(a0)) {
                m94 m94Var = wc3Var.i;
                bu5 bu5Var = uc3Var2.b.b;
                wffVar = wffVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = m94Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (m94Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < bu5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((gi0) bu5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList e = mgaVar.e(bu5Var);
                for (int i5 = 0; i5 < e.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((gi0) e.get(i5)).c));
                }
                ag6 ag6Var = new ag6(false, size2, size2 - hashSet2.size(), length, i2);
                if (ag6Var.a(2) || ag6Var.a(1)) {
                    wffVar.getClass();
                    bg6 u3 = wff.u3(ag6Var, pdVar);
                    if (u3 != null) {
                        long j7 = u3.b;
                        byte b = u3.a;
                        if (ag6Var.a(b)) {
                            if (b == 2) {
                                m94 m94Var2 = wc3Var.i;
                                z4 = m94Var2.p(m94Var2.e(sr4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = gi0Var.b;
                                    HashMap hashMap = (HashMap) mgaVar.b;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = nkc.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = gi0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) mgaVar.c;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = nkc.a;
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
                            gg6Var = null;
                            if (gg6Var == null) {
                            }
                            gg6 gg6Var2222 = gg6Var;
                            a = gg6Var2222.a();
                            this.h.r(dg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return gg6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            wffVar = wffVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            gg6Var = null;
            if (gg6Var == null) {
            }
            gg6 gg6Var22222 = gg6Var;
            a = gg6Var22222.a();
            this.h.r(dg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a);
            if (!a) {
            }
            return gg6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        wffVar = wffVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        gg6Var = null;
        if (gg6Var == null) {
        }
        gg6 gg6Var222222 = gg6Var;
        a = gg6Var222222.a();
        this.h.r(dg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a);
        if (!a) {
        }
        return gg6Var222222;
    }

    @Override // aga
    public final long e() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return w().n;
    }

    @Override // fg6
    public final void e0(ig6 ig6Var, long j, long j2) {
        pj2 pj2Var = (pj2) ig6Var;
        this.G = null;
        wc3 wc3Var = this.e;
        uc3[] uc3VarArr = wc3Var.h;
        if (pj2Var instanceof dv5) {
            int e = wc3Var.i.e(((dv5) pj2Var).d);
            uc3 uc3Var = uc3VarArr[e];
            if (uc3Var.d == null) {
                x41 x41Var = uc3Var.a;
                x41Var.getClass();
                qj2 a = x41Var.a();
                if (a != null) {
                    rj9 rj9Var = uc3Var.b;
                    uc3VarArr[e] = new uc3(uc3Var.e, rj9Var, uc3Var.c, uc3Var.a, uc3Var.f, new xi2(a, rj9Var.c, (byte) 1));
                }
            }
        }
        wn8 wn8Var = wc3Var.g;
        if (wn8Var != null) {
            long j3 = wn8Var.d;
            if (j3 == -9223372036854775807L || pj2Var.n > j3) {
                wn8Var.d = pj2Var.n;
            }
            wn8Var.e.h = true;
        }
        cg6 cg6Var = new cg6(pj2Var.a, pj2Var.b, j);
        hab habVar = pj2Var.r;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        this.n.getClass();
        this.h.q(dg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        this.f.f(this);
    }

    @Override // o0a
    public final void f() {
        x27 x27Var = this.r;
        x27Var.f();
        this.y.C();
        if (x27Var.Y()) {
            return;
        }
        wc3 wc3Var = this.e;
        ti0 ti0Var = wc3Var.l;
        if (ti0Var != null) {
            throw ti0Var;
        }
        wc3Var.a.f();
    }

    @Override // aga
    public final boolean g() {
        return this.r.Y();
    }

    @Override // fg6
    public final void h(ig6 ig6Var, long j, long j2, boolean z) {
        pj2 pj2Var = (pj2) ig6Var;
        this.G = null;
        this.M = null;
        cg6 cg6Var = new cg6(pj2Var.a, pj2Var.b, j);
        hab habVar = pj2Var.r;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        this.n.getClass();
        this.h.o(dg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        if (z) {
            return;
        }
        if (y()) {
            this.y.G(false);
            for (m0a m0aVar : this.E) {
                m0aVar.G(false);
            }
        } else if (pj2Var instanceof zh0) {
            ArrayList arrayList = this.w;
            v(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.J = this.K;
            }
        }
        this.f.f(this);
    }

    @Override // o0a
    public final boolean j() {
        return !y() && this.y.A(this.S);
    }

    @Override // o0a
    public final int n(long j) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        m0a m0aVar = this.y;
        int x = m0aVar.x(j, z2);
        zh0 zh0Var = this.M;
        if (zh0Var != null) {
            x = Math.min(x, zh0Var.e(0) - m0aVar.v());
        }
        m0aVar.L(x);
        A();
        return x;
    }

    @Override // o0a
    public final int r(bq4 bq4Var, zb3 zb3Var, int i) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return -3;
        }
        zh0 zh0Var = this.M;
        m0a m0aVar = this.y;
        if (zh0Var != null && zh0Var.e(0) <= m0aVar.v()) {
            return -3;
        }
        A();
        return m0aVar.F(bq4Var, zb3Var, i, this.S);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // aga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(rg6 rg6Var) {
        long j;
        List list;
        w41 w41Var;
        long j2;
        boolean z;
        uc3[] uc3VarArr;
        long j3;
        x27 x27Var;
        w41 w41Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object vx2Var;
        la9 la9Var;
        long j7;
        boolean z3;
        boolean z4;
        pj2 pj2Var;
        boolean z5;
        long j8;
        if (this.S) {
            return false;
        }
        x27 x27Var2 = this.r;
        if (x27Var2.Y() || x27Var2.U()) {
            return false;
        }
        boolean y = y();
        if (y) {
            list = Collections.EMPTY_LIST;
            j = this.J;
        } else {
            j = w().n;
            list = this.x;
        }
        List list3 = list;
        wc3 wc3Var = this.e;
        ti0 ti0Var = wc3Var.l;
        w41 w41Var3 = this.s;
        if (ti0Var == null) {
            w41Var = w41Var3;
            long j9 = rg6Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = y;
            long T = nkc.T(wc3Var.j.b(wc3Var.k).b) + nkc.T(wc3Var.j.a) + j;
            wn8 wn8Var = wc3Var.g;
            if (wn8Var != null) {
                xn8 xn8Var = wn8Var.e;
                g83 g83Var = xn8Var.f;
                xhd xhdVar = xn8Var.b;
                if (!g83Var.d) {
                    z3 = false;
                } else if (xn8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = xn8Var.e.ceilingEntry(Long.valueOf(g83Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        p83 p83Var = (p83) xhdVar.a;
                        long j11 = p83Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            p83Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && xn8Var.h) {
                        xn8Var.n = true;
                        xn8Var.h = false;
                        p83 p83Var2 = (p83) xhdVar.a;
                        p83Var2.I.removeCallbacks(p83Var2.x);
                        p83Var2.D();
                    }
                }
            }
            long T2 = nkc.T(nkc.E(wc3Var.f));
            g83 g83Var2 = wc3Var.j;
            long j12 = g83Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - nkc.T(j12 + g83Var2.b(wc3Var.k).b);
            as6 as6Var = list3.isEmpty() ? null : (as6) kq1.o(1, list3);
            int length = wc3Var.i.length();
            bs6[] bs6VarArr = new bs6[length];
            int i = 0;
            while (true) {
                uc3VarArr = wc3Var.h;
                if (i >= length) {
                    break;
                }
                uc3 uc3Var = uc3VarArr[i];
                q83 q83Var = uc3Var.d;
                long j13 = T3;
                long j14 = uc3Var.f;
                long j15 = uc3Var.e;
                wff wffVar = bs6.z;
                if (q83Var == null) {
                    bs6VarArr[i] = wffVar;
                } else {
                    q83Var.getClass();
                    long l = q83Var.l(j15, T2) + j14;
                    long b = uc3Var.b(T2);
                    if (as6Var != null) {
                        j7 = as6Var.b();
                    } else {
                        q83 q83Var2 = uc3Var.d;
                        q83Var2.getClass();
                        j7 = nkc.j(q83Var2.D(j, j15) + j14, l, b);
                    }
                    long j16 = j7;
                    if (j16 < l) {
                        bs6VarArr[i] = wffVar;
                    } else {
                        bs6VarArr[i] = new vc3(wc3Var.b(i), j16, b);
                    }
                }
                i++;
                T3 = j13;
            }
            long j17 = T3;
            long j18 = 0;
            if (!wc3Var.j.d || uc3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = uc3VarArr[0].d(uc3VarArr[0].b(T2));
                g83 g83Var3 = wc3Var.j;
                long j19 = g83Var3.a;
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - nkc.T(j19 + g83Var3.b(wc3Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            x27Var = x27Var2;
            w41Var2 = w41Var;
            long j20 = j18;
            wc3Var.i.b(j9, j10, j3, list3, bs6VarArr);
            int d2 = wc3Var.i.d();
            SystemClock.elapsedRealtime();
            uc3 b2 = wc3Var.b(d2);
            long j21 = b2.e;
            long j22 = b2.f;
            q83 q83Var3 = b2.d;
            gi0 gi0Var = b2.c;
            x41 x41Var = b2.a;
            rj9 rj9Var = b2.b;
            if (x41Var != null) {
                la9 la9Var2 = x41Var.r == null ? rj9Var.e : null;
                if (q83Var3 == null) {
                    list2 = list3;
                    la9Var = rj9Var.c();
                } else {
                    list2 = list3;
                    la9Var = null;
                }
                if (la9Var2 != null || la9Var != null) {
                    o93 o93Var = wc3Var.e;
                    sr4 n = wc3Var.i.n();
                    int o = wc3Var.i.o();
                    Object r = wc3Var.i.r();
                    if (la9Var2 != null) {
                        la9 a = la9Var2.a(la9Var, gi0Var.a);
                        if (a != null) {
                            la9Var2 = a;
                        }
                    } else {
                        la9Var.getClass();
                        la9Var2 = la9Var;
                    }
                    w41Var2.c = new dv5(o93Var, aqe.a(rj9Var, gi0Var.a, la9Var2, 0), n, o, r, b2.a);
                    z4 = w41Var2.b;
                    pj2Var = (pj2) w41Var2.c;
                    w41Var2.c = null;
                    w41Var2.b = false;
                    if (pj2Var != null) {
                        long j23 = this.R;
                        if (j23 != Long.MIN_VALUE && pj2Var.h >= j23) {
                            z5 = true;
                            if (!z4) {
                                j8 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (pj2Var == null) {
                                        return false;
                                    }
                                    this.G = pj2Var;
                                    boolean z6 = pj2Var instanceof zh0;
                                    jj2 jj2Var = this.F;
                                    if (z6) {
                                        zh0 zh0Var = (zh0) pj2Var;
                                        if (z) {
                                            long j24 = zh0Var.h;
                                            long j25 = this.J;
                                            if (j24 < j25) {
                                                this.y.t = j25;
                                                for (m0a m0aVar : this.E) {
                                                    m0aVar.t = this.J;
                                                }
                                                this.O = this.N;
                                            }
                                            this.N = false;
                                            this.J = j2;
                                        }
                                        zh0Var.y = jj2Var;
                                        m0a[] m0aVarArr = (m0a[]) jj2Var.c;
                                        int[] iArr = new int[m0aVarArr.length];
                                        for (int i2 = 0; i2 < m0aVarArr.length; i2++) {
                                            iArr[i2] = m0aVarArr[i2].z();
                                        }
                                        zh0Var.E = iArr;
                                        this.w.add(zh0Var);
                                    } else if (pj2Var instanceof dv5) {
                                        ((dv5) pj2Var).w = jj2Var;
                                    }
                                    x27Var.v0(pj2Var, this, this.n.v3(pj2Var.c));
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
            g83 g83Var4 = wc3Var.j;
            boolean z7 = g83Var4.d && wc3Var.k == g83Var4.l.size() + (-1);
            boolean z8 = (z7 && j21 == -9223372036854775807L) ? false : true;
            if (b2.c() == j20) {
                w41Var2.b = z8;
            } else {
                q83Var3.getClass();
                boolean z9 = z8;
                long l2 = q83Var3.l(j21, T2) + j22;
                long b3 = b2.b(T2);
                if (z7) {
                    long d3 = b2.d(b3);
                    z2 = z9 & ((d3 - b2.e(b3)) + d3 >= j21);
                } else {
                    z2 = z9;
                }
                if (as6Var != null) {
                    j5 = as6Var.b();
                    j4 = b3;
                } else {
                    q83Var3.getClass();
                    j4 = b3;
                    j5 = nkc.j(q83Var3.D(j, j21) + j22, l2, j4);
                }
                long j26 = j5;
                if (j26 < l2) {
                    wc3Var.l = new ti0();
                } else {
                    if (j26 <= j4) {
                        long j27 = j;
                        if (!wc3Var.m || j26 < j4) {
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
                                o93 o93Var2 = wc3Var.e;
                                int i3 = wc3Var.d;
                                sr4 n2 = wc3Var.i.n();
                                int o2 = wc3Var.i.o();
                                Object r2 = wc3Var.i.r();
                                long e = b2.e(j26);
                                q83Var3.getClass();
                                la9 r3 = q83Var3.r(j26 - j22);
                                if (x41Var == null) {
                                    vx2Var = new sua(o93Var2, aqe.a(rj9Var, gi0Var.a, r3, b2.f(j26, j17) ? 0 : 8), n2, o2, r2, e, b2.d(j26), j26, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        q83Var3.getClass();
                                        la9 a2 = r3.a(q83Var3.r((j26 + i4) - j22), gi0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        r3 = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    vx2Var = new vx2(o93Var2, aqe.a(rj9Var, gi0Var.a, r3, b2.f(j30, j17) ? 0 : 8), n2, o2, r2, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, tl7.k(n2.t) ? e : -rj9Var.c, b2.a);
                                }
                                w41Var2.c = vx2Var;
                            } else {
                                w41Var2.b = true;
                            }
                        }
                    }
                    w41Var2.b = z2;
                }
            }
            z4 = w41Var2.b;
            pj2Var = (pj2) w41Var2.c;
            w41Var2.c = null;
            w41Var2.b = false;
            if (pj2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.J = j8;
            this.S = true;
            return true;
        }
        z = y;
        w41Var = w41Var3;
        j2 = -9223372036854775807L;
        x27Var = x27Var2;
        w41Var2 = w41Var;
        z4 = w41Var2.b;
        pj2Var = (pj2) w41Var2.c;
        w41Var2.c = null;
        w41Var2.b = false;
        if (pj2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.J = j8;
        this.S = true;
        return true;
    }

    @Override // aga
    public final long t() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.J;
        }
        long j = this.K;
        zh0 w = w();
        if (!w.d()) {
            ArrayList arrayList = this.w;
            w = arrayList.size() > 1 ? (zh0) j10.g(2, arrayList) : null;
        }
        if (w != null) {
            j = Math.max(j, w.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // aga
    public final void u(long j) {
        boolean z;
        x27 x27Var = this.r;
        if (x27Var.U() || y()) {
            return;
        }
        boolean Y = x27Var.Y();
        List list = this.x;
        wc3 wc3Var = this.e;
        ArrayList arrayList = this.w;
        if (Y) {
            pj2 pj2Var = this.G;
            pj2Var.getClass();
            boolean z2 = pj2Var instanceof zh0;
            if (z2 && x(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.R;
            if (j2 == Long.MIN_VALUE || pj2Var.h < j2) {
                if (!(wc3Var.l == null ? wc3Var.i.g(j, pj2Var, list) : false)) {
                    return;
                }
            }
            x27Var.v();
            if (z2) {
                this.M = (zh0) pj2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (wc3Var.l != null || wc3Var.i.length() < 2) ? list.size() : wc3Var.i.k(j, list));
        if (this.R != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((zh0) arrayList.get(min - 1)).h >= this.R) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            g5f.p(!x27Var.Y());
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
                long j3 = w().n;
                zh0 v = v(min);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
                this.S = false;
                this.h.B(v.h, this.a, j3);
            }
        }
        if (z) {
            this.J = -9223372036854775807L;
            this.S = true;
        }
    }

    public final zh0 v(int i) {
        ArrayList arrayList = this.w;
        zh0 zh0Var = (zh0) arrayList.get(i);
        nkc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(zh0Var.e(0));
        while (true) {
            m0a[] m0aVarArr = this.E;
            if (i2 >= m0aVarArr.length) {
                return zh0Var;
            }
            m0a m0aVar = m0aVarArr[i2];
            i2++;
            m0aVar.o(zh0Var.e(i2));
        }
    }

    public final zh0 w() {
        return (zh0) j10.g(1, this.w);
    }

    public final boolean x(int i) {
        int v;
        zh0 zh0Var = (zh0) this.w.get(i);
        if (this.y.v() > zh0Var.e(0)) {
            return true;
        }
        int i2 = 0;
        do {
            m0a[] m0aVarArr = this.E;
            if (i2 >= m0aVarArr.length) {
                return false;
            }
            v = m0aVarArr[i2].v();
            i2++;
        } while (v <= zh0Var.e(i2));
        return true;
    }

    public final boolean y() {
        return this.J != -9223372036854775807L;
    }

    public final boolean z() {
        return ((!this.N && !this.O) || this.S || this.r.U()) ? false : true;
    }
}
