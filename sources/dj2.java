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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dj2 implements tv9, bba, kc6, oc6 {
    public final rv9[] E;
    public final nz6 F;
    public yi2 G;
    public np4 H;
    public l73 I;
    public long J;
    public long K;
    public int L;
    public qh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final np4[] c;
    public final boolean[] d;
    public final xb3 e;
    public final l73 f;
    public final kq h;
    public final iaf n;
    public final oz6 r;
    public final n41 s;
    public final ArrayList w;
    public final List x;
    public final rv9 y;

    public dj2(int i, int[] iArr, np4[] np4VarArr, xb3 xb3Var, l73 l73Var, oz6 oz6Var, long j, xs3 xs3Var, us3 us3Var, iaf iafVar, kq kqVar, boolean z, long j2, jc9 jc9Var) {
        this.a = i;
        this.b = iArr;
        this.c = np4VarArr;
        this.e = xb3Var;
        this.f = l73Var;
        this.h = kqVar;
        this.n = iafVar;
        this.r = jc9Var != null ? new oz6((Object) jc9Var, (byte) 5) : new oz6("ChunkSampleStream");
        this.s = new n41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new rv9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        rv9[] rv9VarArr = new rv9[i2];
        xs3Var.getClass();
        rv9 rv9Var = new rv9(oz6Var, xs3Var, us3Var);
        this.y = rv9Var;
        iArr2[0] = i;
        rv9VarArr[0] = rv9Var;
        int i3 = 0;
        while (i3 < length) {
            rv9 rv9Var2 = new rv9(oz6Var, null, null);
            this.E[i3] = rv9Var2;
            int i4 = i3 + 1;
            rv9VarArr[i4] = rv9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new nz6(iArr2, rv9VarArr, (byte) 7);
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
            qh0 qh0Var = (qh0) this.w.get(i);
            np4 np4Var = qh0Var.d;
            if (!np4Var.equals(this.H)) {
                this.h.i(this.a, np4Var, qh0Var.e, qh0Var.f, qh0Var.h);
            }
            this.H = np4Var;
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
        } while (((qh0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void C(l73 l73Var) {
        this.I = l73Var;
        rv9 rv9Var = this.y;
        rv9Var.l();
        rs3 rs3Var = rv9Var.h;
        if (rs3Var != null) {
            rs3Var.c(rv9Var.e);
            rv9Var.h = null;
            rv9Var.g = null;
        }
        for (rv9 rv9Var2 : this.E) {
            rv9Var2.l();
            rs3 rs3Var2 = rv9Var2.h;
            if (rs3Var2 != null) {
                rs3Var2.c(rv9Var2.e);
                rv9Var2.h = null;
                rv9Var2.g = null;
            }
        }
        this.r.c0(this);
    }

    @Override // kc6
    public final void R0(nc6 nc6Var, long j, long j2, int i) {
        yi2 yi2Var = (yi2) nc6Var;
        hc6 hc6Var = new hc6(yi2Var.a, yi2Var.b, j);
        if (i != 0) {
            v4b v4bVar = yi2Var.r;
            hc6Var.d = v4bVar.c;
            hc6Var.e = v4bVar.d;
            hc6Var.f = j2;
            hc6Var.g = v4bVar.b;
        }
        this.h.v(new ic6(hc6Var), yi2Var.c, this.a, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n, i);
    }

    @Override // tv9
    public final int a() {
        if (this.N) {
            return 2;
        }
        return this.O ? 4 : 0;
    }

    @Override // oc6
    public final void b() {
        rv9 rv9Var = this.y;
        rv9Var.G(true);
        rs3 rs3Var = rv9Var.h;
        if (rs3Var != null) {
            rs3Var.c(rv9Var.e);
            rv9Var.h = null;
            rv9Var.g = null;
        }
        for (rv9 rv9Var2 : this.E) {
            rv9Var2.G(true);
            rs3 rs3Var2 = rv9Var2.h;
            if (rs3Var2 != null) {
                rs3Var2.c(rv9Var2.e);
                rv9Var2.h = null;
                rv9Var2.g = null;
            }
        }
        for (vb3 vb3Var : this.e.h) {
            o41 o41Var = vb3Var.a;
            if (o41Var != null) {
                o41Var.a.release();
            }
        }
        l73 l73Var = this.I;
        if (l73Var != null) {
            synchronized (l73Var) {
                qi8 qi8Var = (qi8) l73Var.E.remove(this);
                if (qi8Var != null) {
                    rv9 rv9Var3 = qi8Var.a;
                    rv9Var3.G(true);
                    rs3 rs3Var3 = rv9Var3.h;
                    if (rs3Var3 != null) {
                        rs3Var3.c(null);
                        rv9Var3.h = null;
                        rv9Var3.g = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // kc6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lc6 c2(nc6 nc6Var, long j, long j2, IOException iOException, int i) {
        iaf iafVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        lc6 lc6Var;
        boolean a;
        yi2 yi2Var = (yi2) nc6Var;
        v4b v4bVar = yi2Var.r;
        np4 np4Var = yi2Var.d;
        long j4 = yi2Var.h;
        long j5 = v4bVar.b;
        boolean z5 = yi2Var instanceof qh0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && x(size)) ? false : true;
        hc6 hc6Var = new hc6(yi2Var.a, yi2Var.b, j);
        v4b v4bVar2 = yi2Var.r;
        hc6Var.d = v4bVar2.c;
        hc6Var.e = v4bVar2.d;
        hc6Var.f = j2;
        hc6Var.g = j5;
        ic6 ic6Var = new ic6(hc6Var);
        ifc.i0(j4);
        ifc.i0(yi2Var.n);
        ee eeVar = new ee(iOException, i, (byte) 8);
        xb3 xb3Var = this.e;
        vb3[] vb3VarArr = xb3Var.h;
        nba nbaVar = xb3Var.b;
        iaf iafVar2 = this.n;
        if (z6) {
            qi8 qi8Var = xb3Var.g;
            if (qi8Var != null) {
                long j6 = qi8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                ri8 ri8Var = qi8Var.e;
                if (ri8Var.f.d) {
                    if (!ri8Var.n) {
                        if (z7) {
                            if (ri8Var.h) {
                                ri8Var.n = true;
                                ri8Var.h = false;
                                q73 q73Var = (q73) ri8Var.b.a;
                                q73Var.I.removeCallbacks(q73Var.x);
                                q73Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    iafVar = iafVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            lc6Var = oz6.y;
                            if (z2) {
                                kze.p(r(size) == yi2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.J = this.K;
                                }
                            }
                            if (lc6Var == null) {
                                iafVar.getClass();
                                long w3 = iaf.w3(eeVar);
                                lc6Var = w3 != -9223372036854775807L ? new lc6(0, w3) : oz6.E;
                            }
                            lc6 lc6Var2 = lc6Var;
                            a = lc6Var2.a();
                            this.h.r(ic6Var, yi2Var.c, this.a, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n, iOException, !a);
                            if (!a) {
                                this.G = null;
                                iafVar.getClass();
                                this.f.r(this);
                            }
                            return lc6Var2;
                        }
                        rid.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    lc6Var = null;
                    if (lc6Var == null) {
                    }
                    lc6 lc6Var22 = lc6Var;
                    a = lc6Var22.a();
                    this.h.r(ic6Var, yi2Var.c, this.a, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return lc6Var22;
                }
            }
            if (!xb3Var.j.d && (yi2Var instanceof do6) && (iOException instanceof hk5) && ((hk5) iOException).c == 404) {
                vb3 vb3Var = vb3VarArr[xb3Var.i.e(yi2Var.d)];
                long c = vb3Var.c();
                if (c != -1 && c != 0) {
                    r73 r73Var = vb3Var.d;
                    r73Var.getClass();
                    if (((do6) yi2Var).b() > ((r73Var.T() + vb3Var.f) + c) - 1) {
                        xb3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        iafVar = iafVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        lc6Var = null;
                        if (lc6Var == null) {
                        }
                        lc6 lc6Var222 = lc6Var;
                        a = lc6Var222.a();
                        this.h.r(ic6Var, yi2Var.c, this.a, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return lc6Var222;
                    }
                }
            }
            vb3 vb3Var2 = vb3VarArr[xb3Var.i.e(np4Var)];
            oe9 oe9Var = vb3Var2.b;
            xh0 xh0Var = vb3Var2.c;
            xh0 E = nbaVar.E(oe9Var.b);
            if (E == null || xh0Var.equals(E)) {
                h84 h84Var = xb3Var.i;
                kq5 kq5Var = vb3Var2.b.b;
                iafVar = iafVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = h84Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (h84Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < kq5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((xh0) kq5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList g = nbaVar.g(kq5Var);
                for (int i5 = 0; i5 < g.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((xh0) g.get(i5)).c));
                }
                fc6 fc6Var = new fc6(false, size2, size2 - hashSet2.size(), length, i2);
                if (fc6Var.a(2) || fc6Var.a(1)) {
                    iafVar.getClass();
                    gc6 u3 = iaf.u3(fc6Var, eeVar);
                    if (u3 != null) {
                        long j7 = u3.b;
                        byte b = u3.a;
                        if (fc6Var.a(b)) {
                            if (b == 2) {
                                h84 h84Var2 = xb3Var.i;
                                z4 = h84Var2.p(h84Var2.e(np4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = xh0Var.b;
                                    HashMap hashMap = (HashMap) nbaVar.a;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = ifc.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = xh0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) nbaVar.b;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = ifc.a;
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
                            lc6Var = null;
                            if (lc6Var == null) {
                            }
                            lc6 lc6Var2222 = lc6Var;
                            a = lc6Var2222.a();
                            this.h.r(ic6Var, yi2Var.c, this.a, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return lc6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            iafVar = iafVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            lc6Var = null;
            if (lc6Var == null) {
            }
            lc6 lc6Var22222 = lc6Var;
            a = lc6Var22222.a();
            this.h.r(ic6Var, yi2Var.c, this.a, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n, iOException, !a);
            if (!a) {
            }
            return lc6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        iafVar = iafVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        lc6Var = null;
        if (lc6Var == null) {
        }
        lc6 lc6Var222222 = lc6Var;
        a = lc6Var222222.a();
        this.h.r(ic6Var, yi2Var.c, this.a, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n, iOException, !a);
        if (!a) {
        }
        return lc6Var222222;
    }

    @Override // bba
    public final boolean e() {
        return this.r.X();
    }

    @Override // bba
    public final long f() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return v().n;
    }

    @Override // kc6
    public final void f0(nc6 nc6Var, long j, long j2) {
        yi2 yi2Var = (yi2) nc6Var;
        this.G = null;
        xb3 xb3Var = this.e;
        vb3[] vb3VarArr = xb3Var.h;
        if (yi2Var instanceof mr5) {
            int e = xb3Var.i.e(((mr5) yi2Var).d);
            vb3 vb3Var = vb3VarArr[e];
            if (vb3Var.d == null) {
                o41 o41Var = vb3Var.a;
                o41Var.getClass();
                zi2 a = o41Var.a();
                if (a != null) {
                    oe9 oe9Var = vb3Var.b;
                    vb3VarArr[e] = new vb3(vb3Var.e, oe9Var, vb3Var.c, vb3Var.a, vb3Var.f, new gi2(a, oe9Var.c, (byte) 1));
                }
            }
        }
        qi8 qi8Var = xb3Var.g;
        if (qi8Var != null) {
            long j3 = qi8Var.d;
            if (j3 == -9223372036854775807L || yi2Var.n > j3) {
                qi8Var.d = yi2Var.n;
            }
            qi8Var.e.h = true;
        }
        hc6 hc6Var = new hc6(yi2Var.a, yi2Var.b, j);
        v4b v4bVar = yi2Var.r;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        this.n.getClass();
        this.h.q(ic6Var, yi2Var.c, this.a, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n);
        this.f.r(this);
    }

    @Override // tv9
    public final void g() {
        oz6 oz6Var = this.r;
        oz6Var.g();
        this.y.C();
        if (oz6Var.X()) {
            return;
        }
        xb3 xb3Var = this.e;
        ki0 ki0Var = xb3Var.l;
        if (ki0Var != null) {
            throw ki0Var;
        }
        xb3Var.a.g();
    }

    @Override // tv9
    public final boolean i() {
        return !y() && this.y.A(this.S);
    }

    @Override // tv9
    public final int m(long j) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        rv9 rv9Var = this.y;
        int x = rv9Var.x(j, z2);
        qh0 qh0Var = this.M;
        if (qh0Var != null) {
            x = Math.min(x, qh0Var.e(0) - rv9Var.v());
        }
        rv9Var.L(x);
        A();
        return x;
    }

    @Override // tv9
    public final int p(pk4 pk4Var, ab3 ab3Var, int i) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return -3;
        }
        qh0 qh0Var = this.M;
        rv9 rv9Var = this.y;
        if (qh0Var != null && qh0Var.e(0) <= rv9Var.v()) {
            return -3;
        }
        A();
        return rv9Var.F(pk4Var, ab3Var, i, this.S);
    }

    public final qh0 r(int i) {
        ArrayList arrayList = this.w;
        qh0 qh0Var = (qh0) arrayList.get(i);
        ifc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(qh0Var.e(0));
        while (true) {
            rv9[] rv9VarArr = this.E;
            if (i2 >= rv9VarArr.length) {
                return qh0Var;
            }
            rv9 rv9Var = rv9VarArr[i2];
            i2++;
            rv9Var.o(qh0Var.e(i2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // bba
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(wc6 wc6Var) {
        long j;
        List list;
        n41 n41Var;
        long j2;
        boolean z;
        vb3[] vb3VarArr;
        long j3;
        oz6 oz6Var;
        n41 n41Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object xw2Var;
        c59 c59Var;
        long j7;
        boolean z3;
        boolean z4;
        yi2 yi2Var;
        boolean z5;
        long j8;
        if (this.S) {
            return false;
        }
        oz6 oz6Var2 = this.r;
        if (oz6Var2.X() || oz6Var2.T()) {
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
        xb3 xb3Var = this.e;
        ki0 ki0Var = xb3Var.l;
        n41 n41Var3 = this.s;
        if (ki0Var == null) {
            n41Var = n41Var3;
            long j9 = wc6Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = y;
            long T = ifc.T(xb3Var.j.b(xb3Var.k).b) + ifc.T(xb3Var.j.a) + j;
            qi8 qi8Var = xb3Var.g;
            if (qi8Var != null) {
                ri8 ri8Var = qi8Var.e;
                h73 h73Var = ri8Var.f;
                p15 p15Var = ri8Var.b;
                if (!h73Var.d) {
                    z3 = false;
                } else if (ri8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = ri8Var.e.ceilingEntry(Long.valueOf(h73Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        q73 q73Var = (q73) p15Var.a;
                        long j11 = q73Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            q73Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && ri8Var.h) {
                        ri8Var.n = true;
                        ri8Var.h = false;
                        q73 q73Var2 = (q73) p15Var.a;
                        q73Var2.I.removeCallbacks(q73Var2.x);
                        q73Var2.D();
                    }
                }
            }
            long T2 = ifc.T(ifc.E(xb3Var.f));
            h73 h73Var2 = xb3Var.j;
            long j12 = h73Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - ifc.T(j12 + h73Var2.b(xb3Var.k).b);
            do6 do6Var = list3.isEmpty() ? null : (do6) bq1.m(1, list3);
            int length = xb3Var.i.length();
            eo6[] eo6VarArr = new eo6[length];
            int i = 0;
            while (true) {
                vb3VarArr = xb3Var.h;
                if (i >= length) {
                    break;
                }
                vb3 vb3Var = vb3VarArr[i];
                r73 r73Var = vb3Var.d;
                long j13 = T3;
                long j14 = vb3Var.f;
                long j15 = vb3Var.e;
                iaf iafVar = eo6.z;
                if (r73Var == null) {
                    eo6VarArr[i] = iafVar;
                } else {
                    r73Var.getClass();
                    long p = r73Var.p(j15, T2) + j14;
                    long b = vb3Var.b(T2);
                    if (do6Var != null) {
                        j7 = do6Var.b();
                    } else {
                        r73 r73Var2 = vb3Var.d;
                        r73Var2.getClass();
                        j7 = ifc.j(r73Var2.G(j, j15) + j14, p, b);
                    }
                    long j16 = j7;
                    if (j16 < p) {
                        eo6VarArr[i] = iafVar;
                    } else {
                        eo6VarArr[i] = new wb3(xb3Var.b(i), j16, b);
                    }
                }
                i++;
                T3 = j13;
            }
            long j17 = T3;
            long j18 = 0;
            if (!xb3Var.j.d || vb3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = vb3VarArr[0].d(vb3VarArr[0].b(T2));
                h73 h73Var3 = xb3Var.j;
                long j19 = h73Var3.a;
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - ifc.T(j19 + h73Var3.b(xb3Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            oz6Var = oz6Var2;
            n41Var2 = n41Var;
            long j20 = j18;
            xb3Var.i.b(j9, j10, j3, list3, eo6VarArr);
            int d2 = xb3Var.i.d();
            SystemClock.elapsedRealtime();
            vb3 b2 = xb3Var.b(d2);
            long j21 = b2.e;
            long j22 = b2.f;
            r73 r73Var3 = b2.d;
            xh0 xh0Var = b2.c;
            o41 o41Var = b2.a;
            oe9 oe9Var = b2.b;
            if (o41Var != null) {
                c59 c59Var2 = o41Var.r == null ? oe9Var.e : null;
                if (r73Var3 == null) {
                    list2 = list3;
                    c59Var = oe9Var.c();
                } else {
                    list2 = list3;
                    c59Var = null;
                }
                if (c59Var2 != null || c59Var != null) {
                    p83 p83Var = xb3Var.e;
                    np4 n = xb3Var.i.n();
                    int o = xb3Var.i.o();
                    Object r = xb3Var.i.r();
                    if (c59Var2 != null) {
                        c59 a = c59Var2.a(c59Var, xh0Var.a);
                        if (a != null) {
                            c59Var2 = a;
                        }
                    } else {
                        c59Var.getClass();
                        c59Var2 = c59Var;
                    }
                    n41Var2.c = new mr5(p83Var, vje.a(oe9Var, xh0Var.a, c59Var2, 0), n, o, r, b2.a);
                    z4 = n41Var2.b;
                    yi2Var = (yi2) n41Var2.c;
                    n41Var2.c = null;
                    n41Var2.b = false;
                    if (yi2Var != null) {
                        long j23 = this.R;
                        if (j23 != Long.MIN_VALUE && yi2Var.h >= j23) {
                            z5 = true;
                            if (!z4) {
                                j8 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (yi2Var == null) {
                                        return false;
                                    }
                                    this.G = yi2Var;
                                    boolean z6 = yi2Var instanceof qh0;
                                    nz6 nz6Var = this.F;
                                    if (z6) {
                                        qh0 qh0Var = (qh0) yi2Var;
                                        if (z) {
                                            long j24 = qh0Var.h;
                                            long j25 = this.J;
                                            if (j24 < j25) {
                                                this.y.t = j25;
                                                for (rv9 rv9Var : this.E) {
                                                    rv9Var.t = this.J;
                                                }
                                                this.O = this.N;
                                            }
                                            this.N = false;
                                            this.J = j2;
                                        }
                                        qh0Var.y = nz6Var;
                                        rv9[] rv9VarArr = (rv9[]) nz6Var.c;
                                        int[] iArr = new int[rv9VarArr.length];
                                        for (int i2 = 0; i2 < rv9VarArr.length; i2++) {
                                            iArr[i2] = rv9VarArr[i2].z();
                                        }
                                        qh0Var.E = iArr;
                                        this.w.add(qh0Var);
                                    } else if (yi2Var instanceof mr5) {
                                        ((mr5) yi2Var).w = nz6Var;
                                    }
                                    oz6Var.t0(yi2Var, this, this.n.v3(yi2Var.c));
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
            h73 h73Var4 = xb3Var.j;
            boolean z7 = h73Var4.d && xb3Var.k == h73Var4.l.size() + (-1);
            boolean z8 = (z7 && j21 == -9223372036854775807L) ? false : true;
            if (b2.c() == j20) {
                n41Var2.b = z8;
            } else {
                r73Var3.getClass();
                boolean z9 = z8;
                long p2 = r73Var3.p(j21, T2) + j22;
                long b3 = b2.b(T2);
                if (z7) {
                    long d3 = b2.d(b3);
                    z2 = z9 & ((d3 - b2.e(b3)) + d3 >= j21);
                } else {
                    z2 = z9;
                }
                if (do6Var != null) {
                    j5 = do6Var.b();
                    j4 = b3;
                } else {
                    r73Var3.getClass();
                    j4 = b3;
                    j5 = ifc.j(r73Var3.G(j, j21) + j22, p2, j4);
                }
                long j26 = j5;
                if (j26 < p2) {
                    xb3Var.l = new ki0();
                } else {
                    if (j26 <= j4) {
                        long j27 = j;
                        if (!xb3Var.m || j26 < j4) {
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
                                p83 p83Var2 = xb3Var.e;
                                int i3 = xb3Var.d;
                                np4 n2 = xb3Var.i.n();
                                int o2 = xb3Var.i.o();
                                Object r2 = xb3Var.i.r();
                                long e = b2.e(j26);
                                r73Var3.getClass();
                                c59 w = r73Var3.w(j26 - j22);
                                if (o41Var == null) {
                                    xw2Var = new gpa(p83Var2, vje.a(oe9Var, xh0Var.a, w, b2.f(j26, j17) ? 0 : 8), n2, o2, r2, e, b2.d(j26), j26, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        r73Var3.getClass();
                                        c59 a2 = w.a(r73Var3.w((j26 + i4) - j22), xh0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        w = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    xw2Var = new xw2(p83Var2, vje.a(oe9Var, xh0Var.a, w, b2.f(j30, j17) ? 0 : 8), n2, o2, r2, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, hi7.k(n2.t) ? e : -oe9Var.c, b2.a);
                                }
                                n41Var2.c = xw2Var;
                            } else {
                                n41Var2.b = true;
                            }
                        }
                    }
                    n41Var2.b = z2;
                }
            }
            z4 = n41Var2.b;
            yi2Var = (yi2) n41Var2.c;
            n41Var2.c = null;
            n41Var2.b = false;
            if (yi2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.J = j8;
            this.S = true;
            return true;
        }
        z = y;
        n41Var = n41Var3;
        j2 = -9223372036854775807L;
        oz6Var = oz6Var2;
        n41Var2 = n41Var;
        z4 = n41Var2.b;
        yi2Var = (yi2) n41Var2.c;
        n41Var2.c = null;
        n41Var2.b = false;
        if (yi2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.J = j8;
        this.S = true;
        return true;
    }

    @Override // bba
    public final long t() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.J;
        }
        long j = this.K;
        qh0 v = v();
        if (!v.d()) {
            ArrayList arrayList = this.w;
            v = arrayList.size() > 1 ? (qh0) b10.g(2, arrayList) : null;
        }
        if (v != null) {
            j = Math.max(j, v.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // bba
    public final void u(long j) {
        boolean z;
        oz6 oz6Var = this.r;
        if (oz6Var.T() || y()) {
            return;
        }
        boolean X = oz6Var.X();
        List list = this.x;
        xb3 xb3Var = this.e;
        ArrayList arrayList = this.w;
        if (X) {
            yi2 yi2Var = this.G;
            yi2Var.getClass();
            boolean z2 = yi2Var instanceof qh0;
            if (z2 && x(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.R;
            if (j2 == Long.MIN_VALUE || yi2Var.h < j2) {
                if (!(xb3Var.l == null ? xb3Var.i.g(j, yi2Var, list) : false)) {
                    return;
                }
            }
            oz6Var.v();
            if (z2) {
                this.M = (qh0) yi2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (xb3Var.l != null || xb3Var.i.length() < 2) ? list.size() : xb3Var.i.k(j, list));
        if (this.R != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((qh0) arrayList.get(min - 1)).h >= this.R) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            kze.p(!oz6Var.X());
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
                qh0 r = r(min);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
                this.S = false;
                this.h.C(r.h, this.a, j3);
            }
        }
        if (z) {
            this.J = -9223372036854775807L;
            this.S = true;
        }
    }

    public final qh0 v() {
        return (qh0) b10.g(1, this.w);
    }

    @Override // kc6
    public final void w(nc6 nc6Var, long j, long j2, boolean z) {
        yi2 yi2Var = (yi2) nc6Var;
        this.G = null;
        this.M = null;
        hc6 hc6Var = new hc6(yi2Var.a, yi2Var.b, j);
        v4b v4bVar = yi2Var.r;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        this.n.getClass();
        this.h.o(ic6Var, yi2Var.c, this.a, yi2Var.d, yi2Var.e, yi2Var.f, yi2Var.h, yi2Var.n);
        if (z) {
            return;
        }
        if (y()) {
            this.y.G(false);
            for (rv9 rv9Var : this.E) {
                rv9Var.G(false);
            }
        } else if (yi2Var instanceof qh0) {
            ArrayList arrayList = this.w;
            r(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.J = this.K;
            }
        }
        this.f.r(this);
    }

    public final boolean x(int i) {
        int v;
        qh0 qh0Var = (qh0) this.w.get(i);
        if (this.y.v() > qh0Var.e(0)) {
            return true;
        }
        int i2 = 0;
        do {
            rv9[] rv9VarArr = this.E;
            if (i2 >= rv9VarArr.length) {
                return false;
            }
            v = rv9VarArr[i2].v();
            i2++;
        } while (v <= qh0Var.e(i2));
        return true;
    }

    public final boolean y() {
        return this.J != -9223372036854775807L;
    }

    public final boolean z() {
        return ((!this.N && !this.O) || this.S || this.r.T()) ? false : true;
    }
}
