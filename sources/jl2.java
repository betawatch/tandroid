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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jl2 implements o9a, ipa, km6, om6 {
    public final m9a[] H;
    public final yk2 I;
    public el2 J;
    public ew4 K;
    public ea3 L;
    public long M;
    public long N;
    public int O;
    public li0 P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public long U;
    public boolean V;
    public final int a;
    public final int[] b;
    public final ew4[] c;
    public final boolean[] d;
    public final af3 e;
    public final ea3 f;
    public final lq h;
    public final ewe n;
    public final p97 r;
    public final n51 s;
    public final ArrayList w;
    public final List x;
    public final m9a y;

    public jl2(int i, int[] iArr, ew4[] ew4VarArr, af3 af3Var, ea3 ea3Var, re3 re3Var, long j, dx3 dx3Var, ax3 ax3Var, ewe eweVar, lq lqVar, boolean z, long j2, pp9 pp9Var) {
        this.a = i;
        this.b = iArr;
        this.c = ew4VarArr;
        this.e = af3Var;
        this.f = ea3Var;
        this.h = lqVar;
        this.n = eweVar;
        this.r = pp9Var != null ? new p97((Object) pp9Var, (byte) 5) : new p97("ChunkSampleStream");
        this.s = new n51((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new m9a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        m9a[] m9aVarArr = new m9a[i2];
        dx3Var.getClass();
        m9a m9aVar = new m9a(re3Var, dx3Var, ax3Var);
        this.y = m9aVar;
        iArr2[0] = i;
        m9aVarArr[0] = m9aVar;
        int i3 = 0;
        while (i3 < length) {
            m9a m9aVar2 = new m9a(re3Var, null, null);
            this.H[i3] = m9aVar2;
            int i4 = i3 + 1;
            m9aVarArr[i4] = m9aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new yk2((Object) iArr2, (Object) m9aVarArr, (byte) 8);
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
        return this.M != -9223372036854775807L;
    }

    public final boolean B() {
        return ((!this.Q && !this.R) || this.V || this.r.Y()) ? false : true;
    }

    public final void C() {
        int D = D(this.y.v(), this.O - 1);
        while (true) {
            int i = this.O;
            if (i > D) {
                return;
            }
            this.O = i + 1;
            li0 li0Var = (li0) this.w.get(i);
            ew4 ew4Var = li0Var.d;
            if (!ew4Var.equals(this.K)) {
                this.h.j(this.a, ew4Var, li0Var.e, li0Var.f, li0Var.h);
            }
            this.K = ew4Var;
        }
    }

    public final int D(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.w;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((li0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void E(ea3 ea3Var) {
        this.L = ea3Var;
        m9a m9aVar = this.y;
        m9aVar.l();
        xw3 xw3Var = m9aVar.h;
        if (xw3Var != null) {
            xw3Var.c(m9aVar.e);
            m9aVar.h = null;
            m9aVar.g = null;
        }
        for (m9a m9aVar2 : this.H) {
            m9aVar2.l();
            xw3 xw3Var2 = m9aVar2.h;
            if (xw3Var2 != null) {
                xw3Var2.c(m9aVar2.e);
                m9aVar2.h = null;
                m9aVar2.g = null;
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
    public final void F(long j) {
        boolean z;
        if (this.V) {
            long j2 = this.U;
            if (j2 != Long.MIN_VALUE && (j == Long.MIN_VALUE || j > j2)) {
                z = true;
                this.U = j;
                this.y.K(j);
                for (m9a m9aVar : this.H) {
                    m9aVar.K(j);
                }
                if (z) {
                    return;
                }
                this.V = false;
                this.f.V(this);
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

    @Override // km6
    public final void G(nm6 nm6Var, long j, long j2, int i) {
        el2 el2Var = (el2) nm6Var;
        hm6 hm6Var = new hm6(el2Var.a, el2Var.b, j);
        if (i != 0) {
            sjb sjbVar = el2Var.r;
            hm6Var.d = sjbVar.c;
            hm6Var.e = sjbVar.d;
            hm6Var.f = j2;
            hm6Var.g = sjbVar.b;
        }
        this.h.v(new im6(hm6Var), el2Var.c, this.a, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0298  */
    @Override // km6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lm6 V(nm6 nm6Var, long j, long j2, IOException iOException, int i) {
        ewe eweVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        lm6 lm6Var;
        boolean a;
        el2 el2Var = (el2) nm6Var;
        sjb sjbVar = el2Var.r;
        ew4 ew4Var = el2Var.d;
        long j4 = el2Var.h;
        long j5 = sjbVar.b;
        boolean z5 = el2Var instanceof li0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && z(size)) ? false : true;
        hm6 hm6Var = new hm6(el2Var.a, el2Var.b, j);
        sjb sjbVar2 = el2Var.r;
        hm6Var.d = sjbVar2.c;
        hm6Var.e = sjbVar2.d;
        hm6Var.f = j2;
        hm6Var.g = j5;
        im6 im6Var = new im6(hm6Var);
        ovc.n0(j4);
        ovc.n0(el2Var.n);
        rd rdVar = new rd(iOException, i, (byte) 6);
        af3 af3Var = this.e;
        ye3[] ye3VarArr = af3Var.h;
        zpa zpaVar = af3Var.b;
        ewe eweVar2 = this.n;
        if (z6) {
            tv8 tv8Var = af3Var.g;
            if (tv8Var != null) {
                long j6 = tv8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                uv8 uv8Var = tv8Var.e;
                if (uv8Var.f.d) {
                    if (!uv8Var.n) {
                        if (z7) {
                            if (uv8Var.h) {
                                uv8Var.n = true;
                                uv8Var.h = false;
                                ja3 ja3Var = (ja3) uv8Var.b.a;
                                ja3Var.I.removeCallbacks(ja3Var.x);
                                ja3Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    eweVar = eweVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            lm6Var = p97.y;
                            if (z2) {
                                nif.q(r(size) == el2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.M = this.N;
                                }
                            }
                            if (lm6Var == null) {
                                eweVar.getClass();
                                long g = ewe.g(rdVar);
                                lm6Var = g != -9223372036854775807L ? new lm6(0, g) : p97.H;
                            }
                            lm6 lm6Var2 = lm6Var;
                            a = lm6Var2.a();
                            this.h.s(im6Var, el2Var.c, this.a, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n, iOException, !a);
                            if (!a) {
                                this.J = null;
                                eweVar.getClass();
                                this.f.V(this);
                            }
                            return lm6Var2;
                        }
                        v0e.g("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    lm6Var = null;
                    if (lm6Var == null) {
                    }
                    lm6 lm6Var22 = lm6Var;
                    a = lm6Var22.a();
                    this.h.s(im6Var, el2Var.c, this.a, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return lm6Var22;
                }
            }
            if (!af3Var.j.d && (el2Var instanceof vy6) && (iOException instanceof rt5) && ((rt5) iOException).c == 404) {
                ye3 ye3Var = ye3VarArr[af3Var.i.e(el2Var.d)];
                long c = ye3Var.c();
                if (c != -1 && c != 0) {
                    ka3 ka3Var = ye3Var.d;
                    ka3Var.getClass();
                    if (((vy6) el2Var).b() > ((ka3Var.O0() + ye3Var.f) + c) - 1) {
                        af3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        eweVar = eweVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        lm6Var = null;
                        if (lm6Var == null) {
                        }
                        lm6 lm6Var222 = lm6Var;
                        a = lm6Var222.a();
                        this.h.s(im6Var, el2Var.c, this.a, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return lm6Var222;
                    }
                }
            }
            ye3 ye3Var2 = ye3VarArr[af3Var.i.e(ew4Var)];
            vr9 vr9Var = ye3Var2.b;
            si0 si0Var = ye3Var2.c;
            si0 b0 = zpaVar.b0(vr9Var.b);
            if (b0 == null || si0Var.equals(b0)) {
                id4 id4Var = af3Var.i;
                uz5 uz5Var = ye3Var2.b.b;
                eweVar = eweVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = id4Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (id4Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < uz5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((si0) uz5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList h = zpaVar.h(uz5Var);
                for (int i5 = 0; i5 < h.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((si0) h.get(i5)).c));
                }
                fm6 fm6Var = new fm6(false, size2, size2 - hashSet2.size(), length, i2);
                if (fm6Var.a(2) || fm6Var.a(1)) {
                    eweVar.getClass();
                    gm6 e = ewe.e(fm6Var, rdVar);
                    if (e != null) {
                        long j7 = e.b;
                        byte b = e.a;
                        if (fm6Var.a(b)) {
                            if (b == 2) {
                                id4 id4Var2 = af3Var.i;
                                z4 = id4Var2.p(id4Var2.e(ew4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = si0Var.b;
                                    HashMap hashMap = (HashMap) zpaVar.b;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = ovc.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = si0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) zpaVar.c;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = ovc.a;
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
                            lm6Var = null;
                            if (lm6Var == null) {
                            }
                            lm6 lm6Var2222 = lm6Var;
                            a = lm6Var2222.a();
                            this.h.s(im6Var, el2Var.c, this.a, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return lm6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            eweVar = eweVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            lm6Var = null;
            if (lm6Var == null) {
            }
            lm6 lm6Var22222 = lm6Var;
            a = lm6Var22222.a();
            this.h.s(im6Var, el2Var.c, this.a, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n, iOException, !a);
            if (!a) {
            }
            return lm6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        eweVar = eweVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        lm6Var = null;
        if (lm6Var == null) {
        }
        lm6 lm6Var222222 = lm6Var;
        a = lm6Var222222.a();
        this.h.s(im6Var, el2Var.c, this.a, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n, iOException, !a);
        if (!a) {
        }
        return lm6Var222222;
    }

    @Override // o9a
    public final int a() {
        if (this.Q) {
            return 2;
        }
        return this.R ? 4 : 0;
    }

    @Override // o9a
    public final int b(bb4 bb4Var, xd3 xd3Var, int i) {
        boolean z = !this.S && B();
        if (A() || z || this.T) {
            return -3;
        }
        li0 li0Var = this.P;
        m9a m9aVar = this.y;
        if (li0Var != null && li0Var.d(0) <= m9aVar.v()) {
            return -3;
        }
        C();
        return m9aVar.F(bb4Var, xd3Var, i, this.V);
    }

    @Override // om6
    public final void d() {
        m9a m9aVar = this.y;
        m9aVar.G(true);
        xw3 xw3Var = m9aVar.h;
        if (xw3Var != null) {
            xw3Var.c(m9aVar.e);
            m9aVar.h = null;
            m9aVar.g = null;
        }
        for (m9a m9aVar2 : this.H) {
            m9aVar2.G(true);
            xw3 xw3Var2 = m9aVar2.h;
            if (xw3Var2 != null) {
                xw3Var2.c(m9aVar2.e);
                m9aVar2.h = null;
                m9aVar2.g = null;
            }
        }
        for (ye3 ye3Var : this.e.h) {
            o51 o51Var = ye3Var.a;
            if (o51Var != null) {
                o51Var.a.release();
            }
        }
        ea3 ea3Var = this.L;
        if (ea3Var != null) {
            synchronized (ea3Var) {
                tv8 tv8Var = (tv8) ea3Var.H.remove(this);
                if (tv8Var != null) {
                    m9a m9aVar3 = tv8Var.a;
                    m9aVar3.G(true);
                    xw3 xw3Var3 = m9aVar3.h;
                    if (xw3Var3 != null) {
                        xw3Var3.c(null);
                        m9aVar3.h = null;
                        m9aVar3.g = null;
                    }
                }
            }
        }
    }

    @Override // ipa
    public final boolean f() {
        return this.r.c0();
    }

    @Override // o9a
    public final void g() {
        p97 p97Var = this.r;
        p97Var.g();
        this.y.C();
        if (p97Var.c0()) {
            return;
        }
        af3 af3Var = this.e;
        fj0 fj0Var = af3Var.l;
        if (fj0Var != null) {
            throw fj0Var;
        }
        af3Var.a.g();
    }

    @Override // ipa
    public final long i() {
        if (A()) {
            return this.M;
        }
        if (this.V) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    @Override // o9a
    public final boolean k() {
        return !A() && this.y.A(this.V);
    }

    @Override // km6
    public final void o(nm6 nm6Var, long j, long j2, boolean z) {
        el2 el2Var = (el2) nm6Var;
        this.J = null;
        this.P = null;
        hm6 hm6Var = new hm6(el2Var.a, el2Var.b, j);
        sjb sjbVar = el2Var.r;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        this.n.getClass();
        this.h.p(im6Var, el2Var.c, this.a, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n);
        if (z) {
            return;
        }
        if (A()) {
            this.y.G(false);
            for (m9a m9aVar : this.H) {
                m9aVar.G(false);
            }
        } else if (el2Var instanceof li0) {
            ArrayList arrayList = this.w;
            r(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.M = this.N;
            }
        }
        this.f.V(this);
    }

    @Override // o9a
    public final int p(long j) {
        boolean z = !this.S && B();
        if (A() || z || this.T) {
            return 0;
        }
        boolean z2 = this.V;
        m9a m9aVar = this.y;
        int x = m9aVar.x(j, z2);
        li0 li0Var = this.P;
        if (li0Var != null) {
            x = Math.min(x, li0Var.d(0) - m9aVar.v());
        }
        m9aVar.L(x);
        C();
        return x;
    }

    public final li0 r(int i) {
        ArrayList arrayList = this.w;
        li0 li0Var = (li0) arrayList.get(i);
        ovc.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(li0Var.d(0));
        while (true) {
            m9a[] m9aVarArr = this.H;
            if (i2 >= m9aVarArr.length) {
                return li0Var;
            }
            m9a m9aVar = m9aVarArr[i2];
            i2++;
            m9aVar.o(li0Var.d(i2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // ipa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(wm6 wm6Var) {
        long j;
        List list;
        n51 n51Var;
        long j2;
        boolean z;
        ye3[] ye3VarArr;
        long j3;
        p97 p97Var;
        n51 n51Var2;
        List list2;
        boolean z2;
        long j4;
        long k;
        long j5;
        Object nz2Var;
        oi9 oi9Var;
        long k2;
        boolean z3;
        boolean z4;
        el2 el2Var;
        boolean z5;
        long j6;
        if (this.V) {
            return false;
        }
        p97 p97Var2 = this.r;
        if (p97Var2.c0() || p97Var2.Y()) {
            return false;
        }
        boolean A = A();
        if (A) {
            list = Collections.EMPTY_LIST;
            j = this.M;
        } else {
            j = y().n;
            list = this.x;
        }
        List list3 = list;
        af3 af3Var = this.e;
        fj0 fj0Var = af3Var.l;
        n51 n51Var3 = this.s;
        if (fj0Var == null) {
            n51Var = n51Var3;
            long j7 = wm6Var.a;
            long j8 = j - j7;
            j2 = -9223372036854775807L;
            z = A;
            long X = ovc.X(af3Var.j.b(af3Var.k).b) + ovc.X(af3Var.j.a) + j;
            tv8 tv8Var = af3Var.g;
            if (tv8Var != null) {
                uv8 uv8Var = tv8Var.e;
                aa3 aa3Var = uv8Var.f;
                ha5 ha5Var = uv8Var.b;
                if (!aa3Var.d) {
                    z3 = false;
                } else if (uv8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = uv8Var.e.ceilingEntry(Long.valueOf(aa3Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= X) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        ja3 ja3Var = (ja3) ha5Var.a;
                        long j9 = ja3Var.P;
                        if (j9 == -9223372036854775807L || j9 < longValue) {
                            ja3Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && uv8Var.h) {
                        uv8Var.n = true;
                        uv8Var.h = false;
                        ja3 ja3Var2 = (ja3) ha5Var.a;
                        ja3Var2.I.removeCallbacks(ja3Var2.x);
                        ja3Var2.D();
                    }
                }
            }
            long X2 = ovc.X(ovc.G(af3Var.f));
            aa3 aa3Var2 = af3Var.j;
            long j10 = aa3Var2.a;
            long X3 = j10 == -9223372036854775807L ? -9223372036854775807L : X2 - ovc.X(j10 + aa3Var2.b(af3Var.k).b);
            vy6 vy6Var = list3.isEmpty() ? null : (vy6) fr1.n(1, list3);
            int length = af3Var.i.length();
            wy6[] wy6VarArr = new wy6[length];
            int i = 0;
            while (true) {
                ye3VarArr = af3Var.h;
                if (i >= length) {
                    break;
                }
                ye3 ye3Var = ye3VarArr[i];
                ka3 ka3Var = ye3Var.d;
                long j11 = X3;
                long j12 = ye3Var.f;
                long j13 = ye3Var.e;
                ipf ipfVar = wy6.z;
                if (ka3Var == null) {
                    wy6VarArr[i] = ipfVar;
                } else {
                    ka3Var.getClass();
                    long C = ka3Var.C(j13, X2) + j12;
                    long b = ye3Var.b(X2);
                    if (vy6Var != null) {
                        k2 = vy6Var.b();
                    } else {
                        ka3 ka3Var2 = ye3Var.d;
                        ka3Var2.getClass();
                        k2 = ovc.k(ka3Var2.n0(j, j13) + j12, C, b);
                    }
                    long j14 = k2;
                    if (j14 < C) {
                        wy6VarArr[i] = ipfVar;
                    } else {
                        wy6VarArr[i] = new ze3(af3Var.b(i), j14, b);
                    }
                }
                i++;
                X3 = j11;
            }
            long j15 = X3;
            long j16 = 0;
            if (!af3Var.j.d || ye3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = ye3VarArr[0].d(ye3VarArr[0].b(X2));
                aa3 aa3Var3 = af3Var.j;
                long j17 = aa3Var3.a;
                long min = Math.min(j17 == -9223372036854775807L ? -9223372036854775807L : X2 - ovc.X(j17 + aa3Var3.b(af3Var.k).b), d) - j7;
                j16 = 0;
                j3 = Math.max(0L, min);
            }
            p97Var = p97Var2;
            n51Var2 = n51Var;
            long j18 = j16;
            af3Var.i.b(j7, j8, j3, list3, wy6VarArr);
            int d2 = af3Var.i.d();
            SystemClock.elapsedRealtime();
            ye3 b2 = af3Var.b(d2);
            long j19 = b2.e;
            long j20 = b2.f;
            ka3 ka3Var3 = b2.d;
            si0 si0Var = b2.c;
            o51 o51Var = b2.a;
            vr9 vr9Var = b2.b;
            if (o51Var != null) {
                oi9 oi9Var2 = o51Var.r == null ? vr9Var.e : null;
                if (ka3Var3 == null) {
                    list2 = list3;
                    oi9Var = vr9Var.c();
                } else {
                    list2 = list3;
                    oi9Var = null;
                }
                if (oi9Var2 != null || oi9Var != null) {
                    ib3 ib3Var = af3Var.e;
                    ew4 n = af3Var.i.n();
                    int o = af3Var.i.o();
                    Object r = af3Var.i.r();
                    if (oi9Var2 != null) {
                        oi9 a = oi9Var2.a(oi9Var, si0Var.a);
                        if (a != null) {
                            oi9Var2 = a;
                        }
                    } else {
                        oi9Var.getClass();
                        oi9Var2 = oi9Var;
                    }
                    n51Var2.c = new y06(ib3Var, n3f.a(vr9Var, si0Var.a, oi9Var2, 0), n, o, r, b2.a);
                    z4 = n51Var2.b;
                    el2Var = (el2) n51Var2.c;
                    n51Var2.c = null;
                    n51Var2.b = false;
                    if (el2Var != null) {
                        long j21 = this.U;
                        if (j21 != Long.MIN_VALUE && el2Var.h >= j21) {
                            z5 = true;
                            if (!z4) {
                                j6 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (el2Var == null) {
                                        return false;
                                    }
                                    this.J = el2Var;
                                    boolean z6 = el2Var instanceof li0;
                                    yk2 yk2Var = this.I;
                                    if (z6) {
                                        li0 li0Var = (li0) el2Var;
                                        if (z) {
                                            long j22 = li0Var.h;
                                            long j23 = this.M;
                                            if (j22 < j23) {
                                                this.y.t = j23;
                                                for (m9a m9aVar : this.H) {
                                                    m9aVar.t = this.M;
                                                }
                                                this.R = this.Q;
                                            }
                                            this.Q = false;
                                            this.M = j2;
                                        }
                                        li0Var.y = yk2Var;
                                        m9a[] m9aVarArr = (m9a[]) yk2Var.c;
                                        int[] iArr = new int[m9aVarArr.length];
                                        for (int i2 = 0; i2 < m9aVarArr.length; i2++) {
                                            iArr[i2] = m9aVarArr[i2].z();
                                        }
                                        li0Var.H = iArr;
                                        this.w.add(li0Var);
                                    } else if (el2Var instanceof y06) {
                                        ((y06) el2Var).w = yk2Var;
                                    }
                                    p97Var.A0(el2Var, this, this.n.f(el2Var.c));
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
            aa3 aa3Var4 = af3Var.j;
            boolean z7 = aa3Var4.d && af3Var.k == aa3Var4.l.size() + (-1);
            boolean z8 = (z7 && j19 == -9223372036854775807L) ? false : true;
            if (b2.c() == j18) {
                n51Var2.b = z8;
            } else {
                ka3Var3.getClass();
                boolean z9 = z8;
                long C2 = ka3Var3.C(j19, X2) + j20;
                long b3 = b2.b(X2);
                if (z7) {
                    long d3 = b2.d(b3);
                    z2 = z9 & ((d3 - b2.e(b3)) + d3 >= j19);
                } else {
                    z2 = z9;
                }
                if (vy6Var != null) {
                    k = vy6Var.b();
                    j4 = b3;
                } else {
                    ka3Var3.getClass();
                    j4 = b3;
                    k = ovc.k(ka3Var3.n0(j, j19) + j20, C2, j4);
                }
                long j24 = k;
                if (j24 < C2) {
                    af3Var.l = new fj0();
                } else {
                    if (j24 <= j4) {
                        long j25 = j;
                        if (!af3Var.m || j24 < j4) {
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
                                ib3 ib3Var2 = af3Var.e;
                                int i3 = af3Var.d;
                                ew4 n2 = af3Var.i.n();
                                int o2 = af3Var.i.o();
                                Object r2 = af3Var.i.r();
                                long e = b2.e(j24);
                                ka3Var3.getClass();
                                oi9 O = ka3Var3.O(j24 - j20);
                                if (o51Var == null) {
                                    nz2Var = new c4b(ib3Var2, n3f.a(vr9Var, si0Var.a, O, b2.f(j24, j15) ? 0 : 8), n2, o2, r2, e, b2.d(j24), j24, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        ka3Var3.getClass();
                                        oi9 a2 = O.a(ka3Var3.O((j24 + i4) - j20), si0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        O = a2;
                                    }
                                    long j28 = (j24 + i5) - j5;
                                    long d4 = b2.d(j28);
                                    nz2Var = new nz2(ib3Var2, n3f.a(vr9Var, si0Var.a, O, b2.f(j28, j15) ? 0 : 8), n2, o2, r2, e, d4, j27, (j19 == -9223372036854775807L || j19 > d4) ? -9223372036854775807L : j19, j24, i5, ns7.k(n2.t) ? e : -vr9Var.c, b2.a);
                                }
                                n51Var2.c = nz2Var;
                            } else {
                                n51Var2.b = true;
                            }
                        }
                    }
                    n51Var2.b = z2;
                }
            }
            z4 = n51Var2.b;
            el2Var = (el2) n51Var2.c;
            n51Var2.c = null;
            n51Var2.b = false;
            if (el2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.M = j6;
            this.V = true;
            return true;
        }
        z = A;
        n51Var = n51Var3;
        j2 = -9223372036854775807L;
        p97Var = p97Var2;
        n51Var2 = n51Var;
        z4 = n51Var2.b;
        el2Var = (el2) n51Var2.c;
        n51Var2.c = null;
        n51Var2.b = false;
        if (el2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.M = j6;
        this.V = true;
        return true;
    }

    @Override // ipa
    public final long v() {
        if (this.V) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.M;
        }
        long j = this.N;
        li0 y = y();
        if (!y.c()) {
            ArrayList arrayList = this.w;
            y = arrayList.size() > 1 ? (li0) y40.g(2, arrayList) : null;
        }
        if (y != null) {
            j = Math.max(j, y.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // ipa
    public final void w(long j) {
        boolean z;
        p97 p97Var = this.r;
        if (p97Var.Y() || A()) {
            return;
        }
        boolean c0 = p97Var.c0();
        List list = this.x;
        af3 af3Var = this.e;
        ArrayList arrayList = this.w;
        if (c0) {
            el2 el2Var = this.J;
            el2Var.getClass();
            boolean z2 = el2Var instanceof li0;
            if (z2 && z(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.U;
            if (j2 == Long.MIN_VALUE || el2Var.h < j2) {
                if (!(af3Var.l == null ? af3Var.i.g(j, el2Var, list) : false)) {
                    return;
                }
            }
            p97Var.o();
            if (z2) {
                this.P = (li0) el2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (af3Var.l != null || af3Var.i.length() < 2) ? list.size() : af3Var.i.k(j, list));
        if (this.U != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((li0) arrayList.get(min - 1)).h >= this.U) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            nif.q(!p97Var.c0());
            int size = arrayList.size();
            while (true) {
                if (min >= size) {
                    min = -1;
                    break;
                } else if (!z(min)) {
                    break;
                } else {
                    min++;
                }
            }
            if (min != -1) {
                long j3 = y().n;
                li0 r = r(min);
                if (arrayList.isEmpty()) {
                    this.M = this.N;
                }
                this.V = false;
                this.h.B(r.h, this.a, j3);
            }
        }
        if (z) {
            this.M = -9223372036854775807L;
            this.V = true;
        }
    }

    @Override // km6
    public final void x(nm6 nm6Var, long j, long j2) {
        el2 el2Var = (el2) nm6Var;
        this.J = null;
        af3 af3Var = this.e;
        ye3[] ye3VarArr = af3Var.h;
        if (el2Var instanceof y06) {
            int e = af3Var.i.e(((y06) el2Var).d);
            ye3 ye3Var = ye3VarArr[e];
            if (ye3Var.d == null) {
                o51 o51Var = ye3Var.a;
                o51Var.getClass();
                fl2 a = o51Var.a();
                if (a != null) {
                    vr9 vr9Var = ye3Var.b;
                    ye3VarArr[e] = new ye3(ye3Var.e, vr9Var, ye3Var.c, ye3Var.a, ye3Var.f, new mk2(a, vr9Var.c, (byte) 1));
                }
            }
        }
        tv8 tv8Var = af3Var.g;
        if (tv8Var != null) {
            long j3 = tv8Var.d;
            if (j3 == -9223372036854775807L || el2Var.n > j3) {
                tv8Var.d = el2Var.n;
            }
            tv8Var.e.h = true;
        }
        hm6 hm6Var = new hm6(el2Var.a, el2Var.b, j);
        sjb sjbVar = el2Var.r;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        this.n.getClass();
        this.h.r(im6Var, el2Var.c, this.a, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n);
        this.f.V(this);
    }

    public final li0 y() {
        return (li0) y40.g(1, this.w);
    }

    public final boolean z(int i) {
        int v;
        li0 li0Var = (li0) this.w.get(i);
        if (this.y.v() > li0Var.d(0)) {
            return true;
        }
        int i2 = 0;
        do {
            m9a[] m9aVarArr = this.H;
            if (i2 >= m9aVarArr.length) {
                return false;
            }
            v = m9aVarArr[i2].v();
            i2++;
        } while (v <= li0Var.d(i2));
        return true;
    }
}
