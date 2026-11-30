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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fi2 implements rw9, bca, tc6, xc6 {
    public final pw9[] E;
    public final uh2 F;
    public ai2 G;
    public np4 H;
    public p63 I;
    public long J;
    public long K;
    public int L;
    public pg0 M;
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
    public final bb3 e;
    public final p63 f;
    public final kp h;
    public final obf n;
    public final wz6 r;
    public final o31 s;
    public final ArrayList w;
    public final List x;
    public final pw9 y;

    public fi2(int i, int[] iArr, np4[] np4VarArr, bb3 bb3Var, p63 p63Var, wz6 wz6Var, long j, cs3 cs3Var, zr3 zr3Var, obf obfVar, kp kpVar, boolean z, long j2, gd9 gd9Var) {
        this.a = i;
        this.b = iArr;
        this.c = np4VarArr;
        this.e = bb3Var;
        this.f = p63Var;
        this.h = kpVar;
        this.n = obfVar;
        this.r = gd9Var != null ? new wz6((Object) gd9Var, (byte) 5) : new wz6("ChunkSampleStream");
        this.s = new o31((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new pw9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        pw9[] pw9VarArr = new pw9[i2];
        cs3Var.getClass();
        pw9 pw9Var = new pw9(wz6Var, cs3Var, zr3Var);
        this.y = pw9Var;
        iArr2[0] = i;
        pw9VarArr[0] = pw9Var;
        int i3 = 0;
        while (i3 < length) {
            pw9 pw9Var2 = new pw9(wz6Var, null, null);
            this.E[i3] = pw9Var2;
            int i4 = i3 + 1;
            pw9VarArr[i4] = pw9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new uh2(iArr2, pw9VarArr, (byte) 8);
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
            pg0 pg0Var = (pg0) this.w.get(i);
            np4 np4Var = pg0Var.d;
            if (!np4Var.equals(this.H)) {
                this.h.i(this.a, np4Var, pg0Var.e, pg0Var.f, pg0Var.h);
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
        } while (((pg0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void C(p63 p63Var) {
        this.I = p63Var;
        pw9 pw9Var = this.y;
        pw9Var.l();
        wr3 wr3Var = pw9Var.h;
        if (wr3Var != null) {
            wr3Var.c(pw9Var.e);
            pw9Var.h = null;
            pw9Var.g = null;
        }
        for (pw9 pw9Var2 : this.E) {
            pw9Var2.l();
            wr3 wr3Var2 = pw9Var2.h;
            if (wr3Var2 != null) {
                wr3Var2.c(pw9Var2.e);
                pw9Var2.h = null;
                pw9Var2.g = null;
            }
        }
        this.r.c0(this);
    }

    @Override // tc6
    public final void R0(wc6 wc6Var, long j, long j2, int i) {
        ai2 ai2Var = (ai2) wc6Var;
        qc6 qc6Var = new qc6(ai2Var.a, ai2Var.b, j);
        if (i != 0) {
            v5b v5bVar = ai2Var.r;
            qc6Var.d = v5bVar.c;
            qc6Var.e = v5bVar.d;
            qc6Var.f = j2;
            qc6Var.g = v5bVar.b;
        }
        this.h.v(new rc6(qc6Var), ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, i);
    }

    @Override // rw9
    public final int a() {
        if (this.N) {
            return 2;
        }
        return this.O ? 4 : 0;
    }

    @Override // xc6
    public final void b() {
        pw9 pw9Var = this.y;
        pw9Var.G(true);
        wr3 wr3Var = pw9Var.h;
        if (wr3Var != null) {
            wr3Var.c(pw9Var.e);
            pw9Var.h = null;
            pw9Var.g = null;
        }
        for (pw9 pw9Var2 : this.E) {
            pw9Var2.G(true);
            wr3 wr3Var2 = pw9Var2.h;
            if (wr3Var2 != null) {
                wr3Var2.c(pw9Var2.e);
                pw9Var2.h = null;
                pw9Var2.g = null;
            }
        }
        for (za3 za3Var : this.e.h) {
            p31 p31Var = za3Var.a;
            if (p31Var != null) {
                p31Var.a.release();
            }
        }
        p63 p63Var = this.I;
        if (p63Var != null) {
            synchronized (p63Var) {
                pj8 pj8Var = (pj8) p63Var.E.remove(this);
                if (pj8Var != null) {
                    pw9 pw9Var3 = pj8Var.a;
                    pw9Var3.G(true);
                    wr3 wr3Var3 = pw9Var3.h;
                    if (wr3Var3 != null) {
                        wr3Var3.c(null);
                        pw9Var3.h = null;
                        pw9Var3.g = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // tc6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final uc6 c2(wc6 wc6Var, long j, long j2, IOException iOException, int i) {
        obf obfVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        uc6 uc6Var;
        boolean a;
        ai2 ai2Var = (ai2) wc6Var;
        v5b v5bVar = ai2Var.r;
        np4 np4Var = ai2Var.d;
        long j4 = ai2Var.h;
        long j5 = v5bVar.b;
        boolean z5 = ai2Var instanceof pg0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && x(size)) ? false : true;
        qc6 qc6Var = new qc6(ai2Var.a, ai2Var.b, j);
        v5b v5bVar2 = ai2Var.r;
        qc6Var.d = v5bVar2.c;
        qc6Var.e = v5bVar2.d;
        qc6Var.f = j2;
        qc6Var.g = j5;
        rc6 rc6Var = new rc6(qc6Var);
        egc.i0(j4);
        egc.i0(ai2Var.n);
        ed edVar = new ed(iOException, i, (byte) 8);
        bb3 bb3Var = this.e;
        za3[] za3VarArr = bb3Var.h;
        nca ncaVar = bb3Var.b;
        obf obfVar2 = this.n;
        if (z6) {
            pj8 pj8Var = bb3Var.g;
            if (pj8Var != null) {
                long j6 = pj8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                qj8 qj8Var = pj8Var.e;
                if (qj8Var.f.d) {
                    if (!qj8Var.n) {
                        if (z7) {
                            if (qj8Var.h) {
                                qj8Var.n = true;
                                qj8Var.h = false;
                                u63 u63Var = (u63) qj8Var.b.a;
                                u63Var.I.removeCallbacks(u63Var.x);
                                u63Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    obfVar = obfVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            uc6Var = wz6.y;
                            if (z2) {
                                u0f.p(u(size) == ai2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.J = this.K;
                                }
                            }
                            if (uc6Var == null) {
                                obfVar.getClass();
                                long w3 = obf.w3(edVar);
                                uc6Var = w3 != -9223372036854775807L ? new uc6(0, w3) : wz6.E;
                            }
                            uc6 uc6Var2 = uc6Var;
                            a = uc6Var2.a();
                            this.h.r(rc6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a);
                            if (!a) {
                                this.G = null;
                                obfVar.getClass();
                                this.f.h(this);
                            }
                            return uc6Var2;
                        }
                        xjd.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    uc6Var = null;
                    if (uc6Var == null) {
                    }
                    uc6 uc6Var22 = uc6Var;
                    a = uc6Var22.a();
                    this.h.r(rc6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return uc6Var22;
                }
            }
            if (!bb3Var.j.d && (ai2Var instanceof mo6) && (iOException instanceof qk5) && ((qk5) iOException).c == 404) {
                za3 za3Var = za3VarArr[bb3Var.i.e(ai2Var.d)];
                long c = za3Var.c();
                if (c != -1 && c != 0) {
                    v63 v63Var = za3Var.d;
                    v63Var.getClass();
                    if (((mo6) ai2Var).b() > ((v63Var.T() + za3Var.f) + c) - 1) {
                        bb3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        obfVar = obfVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        uc6Var = null;
                        if (uc6Var == null) {
                        }
                        uc6 uc6Var222 = uc6Var;
                        a = uc6Var222.a();
                        this.h.r(rc6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return uc6Var222;
                    }
                }
            }
            za3 za3Var2 = za3VarArr[bb3Var.i.e(np4Var)];
            lf9 lf9Var = za3Var2.b;
            xg0 xg0Var = za3Var2.c;
            xg0 G = ncaVar.G(lf9Var.b);
            if (G == null || xg0Var.equals(G)) {
                p74 p74Var = bb3Var.i;
                sq5 sq5Var = za3Var2.b.b;
                obfVar = obfVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = p74Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (p74Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < sq5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((xg0) sq5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList h = ncaVar.h(sq5Var);
                for (int i5 = 0; i5 < h.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((xg0) h.get(i5)).c));
                }
                oc6 oc6Var = new oc6(false, size2, size2 - hashSet2.size(), length, i2);
                if (oc6Var.a(2) || oc6Var.a(1)) {
                    obfVar.getClass();
                    pc6 u3 = obf.u3(oc6Var, edVar);
                    if (u3 != null) {
                        long j7 = u3.b;
                        byte b = u3.a;
                        if (oc6Var.a(b)) {
                            if (b == 2) {
                                p74 p74Var2 = bb3Var.i;
                                z4 = p74Var2.p(p74Var2.e(np4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = xg0Var.b;
                                    HashMap hashMap = (HashMap) ncaVar.a;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = egc.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = xg0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) ncaVar.b;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = egc.a;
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
                            uc6Var = null;
                            if (uc6Var == null) {
                            }
                            uc6 uc6Var2222 = uc6Var;
                            a = uc6Var2222.a();
                            this.h.r(rc6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return uc6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            obfVar = obfVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            uc6Var = null;
            if (uc6Var == null) {
            }
            uc6 uc6Var22222 = uc6Var;
            a = uc6Var22222.a();
            this.h.r(rc6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a);
            if (!a) {
            }
            return uc6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        obfVar = obfVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        uc6Var = null;
        if (uc6Var == null) {
        }
        uc6 uc6Var222222 = uc6Var;
        a = uc6Var222222.a();
        this.h.r(rc6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a);
        if (!a) {
        }
        return uc6Var222222;
    }

    @Override // bca
    public final boolean e() {
        return this.r.X();
    }

    @Override // bca
    public final long f() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return v().n;
    }

    @Override // tc6
    public final void f0(wc6 wc6Var, long j, long j2) {
        ai2 ai2Var = (ai2) wc6Var;
        this.G = null;
        bb3 bb3Var = this.e;
        za3[] za3VarArr = bb3Var.h;
        if (ai2Var instanceof ur5) {
            int e = bb3Var.i.e(((ur5) ai2Var).d);
            za3 za3Var = za3VarArr[e];
            if (za3Var.d == null) {
                p31 p31Var = za3Var.a;
                p31Var.getClass();
                bi2 a = p31Var.a();
                if (a != null) {
                    lf9 lf9Var = za3Var.b;
                    za3VarArr[e] = new za3(za3Var.e, lf9Var, za3Var.c, za3Var.a, za3Var.f, new ih2(a, lf9Var.c, (byte) 1));
                }
            }
        }
        pj8 pj8Var = bb3Var.g;
        if (pj8Var != null) {
            long j3 = pj8Var.d;
            if (j3 == -9223372036854775807L || ai2Var.n > j3) {
                pj8Var.d = ai2Var.n;
            }
            pj8Var.e.h = true;
        }
        qc6 qc6Var = new qc6(ai2Var.a, ai2Var.b, j);
        v5b v5bVar = ai2Var.r;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        this.n.getClass();
        this.h.q(rc6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        this.f.h(this);
    }

    @Override // rw9
    public final void g() {
        wz6 wz6Var = this.r;
        wz6Var.g();
        this.y.C();
        if (wz6Var.X()) {
            return;
        }
        bb3 bb3Var = this.e;
        kh0 kh0Var = bb3Var.l;
        if (kh0Var != null) {
            throw kh0Var;
        }
        bb3Var.a.g();
    }

    @Override // rw9
    public final int h(ao4 ao4Var, ea3 ea3Var, int i) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return -3;
        }
        pg0 pg0Var = this.M;
        pw9 pw9Var = this.y;
        if (pg0Var != null && pg0Var.e(0) <= pw9Var.v()) {
            return -3;
        }
        A();
        return pw9Var.F(ao4Var, ea3Var, i, this.S);
    }

    @Override // rw9
    public final boolean j() {
        return !y() && this.y.A(this.S);
    }

    @Override // rw9
    public final int n(long j) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        pw9 pw9Var = this.y;
        int x = pw9Var.x(j, z2);
        pg0 pg0Var = this.M;
        if (pg0Var != null) {
            x = Math.min(x, pg0Var.e(0) - pw9Var.v());
        }
        pw9Var.L(x);
        A();
        return x;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // bca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(fd6 fd6Var) {
        long j;
        List list;
        o31 o31Var;
        long j2;
        boolean z;
        za3[] za3VarArr;
        long j3;
        wz6 wz6Var;
        o31 o31Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object cw2Var;
        b69 b69Var;
        long j7;
        boolean z3;
        boolean z4;
        ai2 ai2Var;
        boolean z5;
        long j8;
        if (this.S) {
            return false;
        }
        wz6 wz6Var2 = this.r;
        if (wz6Var2.X() || wz6Var2.T()) {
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
        bb3 bb3Var = this.e;
        kh0 kh0Var = bb3Var.l;
        o31 o31Var3 = this.s;
        if (kh0Var == null) {
            o31Var = o31Var3;
            long j9 = fd6Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = y;
            long T = egc.T(bb3Var.j.b(bb3Var.k).b) + egc.T(bb3Var.j.a) + j;
            pj8 pj8Var = bb3Var.g;
            if (pj8Var != null) {
                qj8 qj8Var = pj8Var.e;
                l63 l63Var = qj8Var.f;
                o15 o15Var = qj8Var.b;
                if (!l63Var.d) {
                    z3 = false;
                } else if (qj8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = qj8Var.e.ceilingEntry(Long.valueOf(l63Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        u63 u63Var = (u63) o15Var.a;
                        long j11 = u63Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            u63Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && qj8Var.h) {
                        qj8Var.n = true;
                        qj8Var.h = false;
                        u63 u63Var2 = (u63) o15Var.a;
                        u63Var2.I.removeCallbacks(u63Var2.x);
                        u63Var2.D();
                    }
                }
            }
            long T2 = egc.T(egc.E(bb3Var.f));
            l63 l63Var2 = bb3Var.j;
            long j12 = l63Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - egc.T(j12 + l63Var2.b(bb3Var.k).b);
            mo6 mo6Var = list3.isEmpty() ? null : (mo6) dp1.m(1, list3);
            int length = bb3Var.i.length();
            no6[] no6VarArr = new no6[length];
            int i = 0;
            while (true) {
                za3VarArr = bb3Var.h;
                if (i >= length) {
                    break;
                }
                za3 za3Var = za3VarArr[i];
                v63 v63Var = za3Var.d;
                long j13 = T3;
                long j14 = za3Var.f;
                long j15 = za3Var.e;
                obf obfVar = no6.z;
                if (v63Var == null) {
                    no6VarArr[i] = obfVar;
                } else {
                    v63Var.getClass();
                    long p = v63Var.p(j15, T2) + j14;
                    long b = za3Var.b(T2);
                    if (mo6Var != null) {
                        j7 = mo6Var.b();
                    } else {
                        v63 v63Var2 = za3Var.d;
                        v63Var2.getClass();
                        j7 = egc.j(v63Var2.G(j, j15) + j14, p, b);
                    }
                    long j16 = j7;
                    if (j16 < p) {
                        no6VarArr[i] = obfVar;
                    } else {
                        no6VarArr[i] = new ab3(bb3Var.b(i), j16, b);
                    }
                }
                i++;
                T3 = j13;
            }
            long j17 = T3;
            long j18 = 0;
            if (!bb3Var.j.d || za3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = za3VarArr[0].d(za3VarArr[0].b(T2));
                l63 l63Var3 = bb3Var.j;
                long j19 = l63Var3.a;
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - egc.T(j19 + l63Var3.b(bb3Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            wz6Var = wz6Var2;
            o31Var2 = o31Var;
            long j20 = j18;
            bb3Var.i.b(j9, j10, j3, list3, no6VarArr);
            int d2 = bb3Var.i.d();
            SystemClock.elapsedRealtime();
            za3 b2 = bb3Var.b(d2);
            long j21 = b2.e;
            long j22 = b2.f;
            v63 v63Var3 = b2.d;
            xg0 xg0Var = b2.c;
            p31 p31Var = b2.a;
            lf9 lf9Var = b2.b;
            if (p31Var != null) {
                b69 b69Var2 = p31Var.r == null ? lf9Var.e : null;
                if (v63Var3 == null) {
                    list2 = list3;
                    b69Var = lf9Var.c();
                } else {
                    list2 = list3;
                    b69Var = null;
                }
                if (b69Var2 != null || b69Var != null) {
                    t73 t73Var = bb3Var.e;
                    np4 n = bb3Var.i.n();
                    int o = bb3Var.i.o();
                    Object r = bb3Var.i.r();
                    if (b69Var2 != null) {
                        b69 a = b69Var2.a(b69Var, xg0Var.a);
                        if (a != null) {
                            b69Var2 = a;
                        }
                    } else {
                        b69Var.getClass();
                        b69Var2 = b69Var;
                    }
                    o31Var2.c = new ur5(t73Var, cle.a(lf9Var, xg0Var.a, b69Var2, 0), n, o, r, b2.a);
                    z4 = o31Var2.b;
                    ai2Var = (ai2) o31Var2.c;
                    o31Var2.c = null;
                    o31Var2.b = false;
                    if (ai2Var != null) {
                        long j23 = this.R;
                        if (j23 != Long.MIN_VALUE && ai2Var.h >= j23) {
                            z5 = true;
                            if (!z4) {
                                j8 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (ai2Var == null) {
                                        return false;
                                    }
                                    this.G = ai2Var;
                                    boolean z6 = ai2Var instanceof pg0;
                                    uh2 uh2Var = this.F;
                                    if (z6) {
                                        pg0 pg0Var = (pg0) ai2Var;
                                        if (z) {
                                            long j24 = pg0Var.h;
                                            long j25 = this.J;
                                            if (j24 < j25) {
                                                this.y.t = j25;
                                                for (pw9 pw9Var : this.E) {
                                                    pw9Var.t = this.J;
                                                }
                                                this.O = this.N;
                                            }
                                            this.N = false;
                                            this.J = j2;
                                        }
                                        pg0Var.y = uh2Var;
                                        pw9[] pw9VarArr = (pw9[]) uh2Var.c;
                                        int[] iArr = new int[pw9VarArr.length];
                                        for (int i2 = 0; i2 < pw9VarArr.length; i2++) {
                                            iArr[i2] = pw9VarArr[i2].z();
                                        }
                                        pg0Var.E = iArr;
                                        this.w.add(pg0Var);
                                    } else if (ai2Var instanceof ur5) {
                                        ((ur5) ai2Var).w = uh2Var;
                                    }
                                    wz6Var.t0(ai2Var, this, this.n.v3(ai2Var.c));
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
            l63 l63Var4 = bb3Var.j;
            boolean z7 = l63Var4.d && bb3Var.k == l63Var4.l.size() + (-1);
            boolean z8 = (z7 && j21 == -9223372036854775807L) ? false : true;
            if (b2.c() == j20) {
                o31Var2.b = z8;
            } else {
                v63Var3.getClass();
                boolean z9 = z8;
                long p2 = v63Var3.p(j21, T2) + j22;
                long b3 = b2.b(T2);
                if (z7) {
                    long d3 = b2.d(b3);
                    z2 = z9 & ((d3 - b2.e(b3)) + d3 >= j21);
                } else {
                    z2 = z9;
                }
                if (mo6Var != null) {
                    j5 = mo6Var.b();
                    j4 = b3;
                } else {
                    v63Var3.getClass();
                    j4 = b3;
                    j5 = egc.j(v63Var3.G(j, j21) + j22, p2, j4);
                }
                long j26 = j5;
                if (j26 < p2) {
                    bb3Var.l = new kh0();
                } else {
                    if (j26 <= j4) {
                        long j27 = j;
                        if (!bb3Var.m || j26 < j4) {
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
                                t73 t73Var2 = bb3Var.e;
                                int i3 = bb3Var.d;
                                np4 n2 = bb3Var.i.n();
                                int o2 = bb3Var.i.o();
                                Object r2 = bb3Var.i.r();
                                long e = b2.e(j26);
                                v63Var3.getClass();
                                b69 w = v63Var3.w(j26 - j22);
                                if (p31Var == null) {
                                    cw2Var = new fqa(t73Var2, cle.a(lf9Var, xg0Var.a, w, b2.f(j26, j17) ? 0 : 8), n2, o2, r2, e, b2.d(j26), j26, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        v63Var3.getClass();
                                        b69 a2 = w.a(v63Var3.w((j26 + i4) - j22), xg0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        w = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    cw2Var = new cw2(t73Var2, cle.a(lf9Var, xg0Var.a, w, b2.f(j30, j17) ? 0 : 8), n2, o2, r2, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, oi7.k(n2.t) ? e : -lf9Var.c, b2.a);
                                }
                                o31Var2.c = cw2Var;
                            } else {
                                o31Var2.b = true;
                            }
                        }
                    }
                    o31Var2.b = z2;
                }
            }
            z4 = o31Var2.b;
            ai2Var = (ai2) o31Var2.c;
            o31Var2.c = null;
            o31Var2.b = false;
            if (ai2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.J = j8;
            this.S = true;
            return true;
        }
        z = y;
        o31Var = o31Var3;
        j2 = -9223372036854775807L;
        wz6Var = wz6Var2;
        o31Var2 = o31Var;
        z4 = o31Var2.b;
        ai2Var = (ai2) o31Var2.c;
        o31Var2.c = null;
        o31Var2.b = false;
        if (ai2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.J = j8;
        this.S = true;
        return true;
    }

    @Override // bca
    public final long s() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.J;
        }
        long j = this.K;
        pg0 v = v();
        if (!v.d()) {
            ArrayList arrayList = this.w;
            v = arrayList.size() > 1 ? (pg0) b00.g(2, arrayList) : null;
        }
        if (v != null) {
            j = Math.max(j, v.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // bca
    public final void t(long j) {
        boolean z;
        wz6 wz6Var = this.r;
        if (wz6Var.T() || y()) {
            return;
        }
        boolean X = wz6Var.X();
        List list = this.x;
        bb3 bb3Var = this.e;
        ArrayList arrayList = this.w;
        if (X) {
            ai2 ai2Var = this.G;
            ai2Var.getClass();
            boolean z2 = ai2Var instanceof pg0;
            if (z2 && x(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.R;
            if (j2 == Long.MIN_VALUE || ai2Var.h < j2) {
                if (!(bb3Var.l == null ? bb3Var.i.g(j, ai2Var, list) : false)) {
                    return;
                }
            }
            wz6Var.v();
            if (z2) {
                this.M = (pg0) ai2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (bb3Var.l != null || bb3Var.i.length() < 2) ? list.size() : bb3Var.i.k(j, list));
        if (this.R != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((pg0) arrayList.get(min - 1)).h >= this.R) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            u0f.p(!wz6Var.X());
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
                pg0 u = u(min);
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

    public final pg0 u(int i) {
        ArrayList arrayList = this.w;
        pg0 pg0Var = (pg0) arrayList.get(i);
        egc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(pg0Var.e(0));
        while (true) {
            pw9[] pw9VarArr = this.E;
            if (i2 >= pw9VarArr.length) {
                return pg0Var;
            }
            pw9 pw9Var = pw9VarArr[i2];
            i2++;
            pw9Var.o(pg0Var.e(i2));
        }
    }

    public final pg0 v() {
        return (pg0) b00.g(1, this.w);
    }

    @Override // tc6
    public final void w(wc6 wc6Var, long j, long j2, boolean z) {
        ai2 ai2Var = (ai2) wc6Var;
        this.G = null;
        this.M = null;
        qc6 qc6Var = new qc6(ai2Var.a, ai2Var.b, j);
        v5b v5bVar = ai2Var.r;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        this.n.getClass();
        this.h.o(rc6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        if (z) {
            return;
        }
        if (y()) {
            this.y.G(false);
            for (pw9 pw9Var : this.E) {
                pw9Var.G(false);
            }
        } else if (ai2Var instanceof pg0) {
            ArrayList arrayList = this.w;
            u(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.J = this.K;
            }
        }
        this.f.h(this);
    }

    public final boolean x(int i) {
        int v;
        pg0 pg0Var = (pg0) this.w.get(i);
        if (this.y.v() > pg0Var.e(0)) {
            return true;
        }
        int i2 = 0;
        do {
            pw9[] pw9VarArr = this.E;
            if (i2 >= pw9VarArr.length) {
                return false;
            }
            v = pw9VarArr[i2].v();
            i2++;
        } while (v <= pg0Var.e(i2));
        return true;
    }

    public final boolean y() {
        return this.J != -9223372036854775807L;
    }

    public final boolean z() {
        return ((!this.N && !this.O) || this.S || this.r.T()) ? false : true;
    }
}
