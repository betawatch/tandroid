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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lj2 implements jy9, uda, ke6, oe6 {
    public final hy9[] E;
    public final aj2 F;
    public gj2 G;
    public cr4 H;
    public c83 I;
    public long J;
    public long K;
    public int L;
    public nh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final cr4[] c;
    public final boolean[] d;
    public final oc3 e;
    public final c83 f;
    public final wp h;
    public final qdf n;
    public final n17 r;
    public final l41 s;
    public final ArrayList w;
    public final List x;
    public final hy9 y;

    public lj2(int i, int[] iArr, cr4[] cr4VarArr, oc3 oc3Var, c83 c83Var, n17 n17Var, long j, qt3 qt3Var, nt3 nt3Var, qdf qdfVar, wp wpVar, boolean z, long j2, af9 af9Var) {
        this.a = i;
        this.b = iArr;
        this.c = cr4VarArr;
        this.e = oc3Var;
        this.f = c83Var;
        this.h = wpVar;
        this.n = qdfVar;
        this.r = af9Var != null ? new n17((Object) af9Var, (byte) 5) : new n17("ChunkSampleStream");
        this.s = new l41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new hy9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        hy9[] hy9VarArr = new hy9[i2];
        qt3Var.getClass();
        hy9 hy9Var = new hy9(n17Var, qt3Var, nt3Var);
        this.y = hy9Var;
        iArr2[0] = i;
        hy9VarArr[0] = hy9Var;
        int i3 = 0;
        while (i3 < length) {
            hy9 hy9Var2 = new hy9(n17Var, null, null);
            this.E[i3] = hy9Var2;
            int i4 = i3 + 1;
            hy9VarArr[i4] = hy9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new aj2((Object) iArr2, (Object) hy9VarArr, (byte) 8);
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
            nh0 nh0Var = (nh0) this.w.get(i);
            cr4 cr4Var = nh0Var.d;
            if (!cr4Var.equals(this.H)) {
                this.h.i(this.a, cr4Var, nh0Var.e, nh0Var.f, nh0Var.h);
            }
            this.H = cr4Var;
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
        } while (((nh0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void C(c83 c83Var) {
        this.I = c83Var;
        hy9 hy9Var = this.y;
        hy9Var.l();
        kt3 kt3Var = hy9Var.h;
        if (kt3Var != null) {
            kt3Var.c(hy9Var.e);
            hy9Var.h = null;
            hy9Var.g = null;
        }
        for (hy9 hy9Var2 : this.E) {
            hy9Var2.l();
            kt3 kt3Var2 = hy9Var2.h;
            if (kt3Var2 != null) {
                kt3Var2.c(hy9Var2.e);
                hy9Var2.h = null;
                hy9Var2.g = null;
            }
        }
        this.r.h0(this);
    }

    @Override // ke6
    public final void R0(ne6 ne6Var, long j, long j2, int i) {
        gj2 gj2Var = (gj2) ne6Var;
        he6 he6Var = new he6(gj2Var.a, gj2Var.b, j);
        if (i != 0) {
            t7b t7bVar = gj2Var.r;
            he6Var.d = t7bVar.c;
            he6Var.e = t7bVar.d;
            he6Var.f = j2;
            he6Var.g = t7bVar.b;
        }
        this.h.v(new ie6(he6Var), gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, i);
    }

    @Override // jy9
    public final int a() {
        if (this.N) {
            return 2;
        }
        return this.O ? 4 : 0;
    }

    @Override // oe6
    public final void b() {
        hy9 hy9Var = this.y;
        hy9Var.G(true);
        kt3 kt3Var = hy9Var.h;
        if (kt3Var != null) {
            kt3Var.c(hy9Var.e);
            hy9Var.h = null;
            hy9Var.g = null;
        }
        for (hy9 hy9Var2 : this.E) {
            hy9Var2.G(true);
            kt3 kt3Var2 = hy9Var2.h;
            if (kt3Var2 != null) {
                kt3Var2.c(hy9Var2.e);
                hy9Var2.h = null;
                hy9Var2.g = null;
            }
        }
        for (mc3 mc3Var : this.e.h) {
            m41 m41Var = mc3Var.a;
            if (m41Var != null) {
                m41Var.a.release();
            }
        }
        c83 c83Var = this.I;
        if (c83Var != null) {
            synchronized (c83Var) {
                kl8 kl8Var = (kl8) c83Var.E.remove(this);
                if (kl8Var != null) {
                    hy9 hy9Var3 = kl8Var.a;
                    hy9Var3.G(true);
                    kt3 kt3Var3 = hy9Var3.h;
                    if (kt3Var3 != null) {
                        kt3Var3.c(null);
                        hy9Var3.h = null;
                        hy9Var3.g = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // ke6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final le6 c2(ne6 ne6Var, long j, long j2, IOException iOException, int i) {
        qdf qdfVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        le6 le6Var;
        boolean a;
        gj2 gj2Var = (gj2) ne6Var;
        t7b t7bVar = gj2Var.r;
        cr4 cr4Var = gj2Var.d;
        long j4 = gj2Var.h;
        long j5 = t7bVar.b;
        boolean z5 = gj2Var instanceof nh0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && x(size)) ? false : true;
        he6 he6Var = new he6(gj2Var.a, gj2Var.b, j);
        t7b t7bVar2 = gj2Var.r;
        he6Var.d = t7bVar2.c;
        he6Var.e = t7bVar2.d;
        he6Var.f = j2;
        he6Var.g = j5;
        ie6 ie6Var = new ie6(he6Var);
        gic.i0(j4);
        gic.i0(gj2Var.n);
        ld ldVar = new ld(iOException, i, (byte) 8);
        oc3 oc3Var = this.e;
        mc3[] mc3VarArr = oc3Var.h;
        gea geaVar = oc3Var.b;
        qdf qdfVar2 = this.n;
        if (z6) {
            kl8 kl8Var = oc3Var.g;
            if (kl8Var != null) {
                long j6 = kl8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                ll8 ll8Var = kl8Var.e;
                if (ll8Var.f.d) {
                    if (!ll8Var.n) {
                        if (z7) {
                            if (ll8Var.h) {
                                ll8Var.n = true;
                                ll8Var.h = false;
                                h83 h83Var = (h83) ll8Var.b.a;
                                h83Var.I.removeCallbacks(h83Var.x);
                                h83Var.D();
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
                            le6Var = n17.y;
                            if (z2) {
                                v2f.p(t(size) == gj2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.J = this.K;
                                }
                            }
                            if (le6Var == null) {
                                qdfVar.getClass();
                                long w3 = qdf.w3(ldVar);
                                le6Var = w3 != -9223372036854775807L ? new le6(0, w3) : n17.E;
                            }
                            le6 le6Var2 = le6Var;
                            a = le6Var2.a();
                            this.h.r(ie6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
                            if (!a) {
                                this.G = null;
                                qdfVar.getClass();
                                this.f.t(this);
                            }
                            return le6Var2;
                        }
                        amd.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    le6Var = null;
                    if (le6Var == null) {
                    }
                    le6 le6Var22 = le6Var;
                    a = le6Var22.a();
                    this.h.r(ie6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return le6Var22;
                }
            }
            if (!oc3Var.j.d && (gj2Var instanceof dq6) && (iOException instanceof hm5) && ((hm5) iOException).c == 404) {
                mc3 mc3Var = mc3VarArr[oc3Var.i.e(gj2Var.d)];
                long c = mc3Var.c();
                if (c != -1 && c != 0) {
                    i83 i83Var = mc3Var.d;
                    i83Var.getClass();
                    if (((dq6) gj2Var).b() > ((i83Var.Q() + mc3Var.f) + c) - 1) {
                        oc3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        qdfVar = qdfVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        le6Var = null;
                        if (le6Var == null) {
                        }
                        le6 le6Var222 = le6Var;
                        a = le6Var222.a();
                        this.h.r(ie6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return le6Var222;
                    }
                }
            }
            mc3 mc3Var2 = mc3VarArr[oc3Var.i.e(cr4Var)];
            eh9 eh9Var = mc3Var2.b;
            uh0 uh0Var = mc3Var2.c;
            uh0 F = geaVar.F(eh9Var.b);
            if (F == null || uh0Var.equals(F)) {
                f94 f94Var = oc3Var.i;
                is5 is5Var = mc3Var2.b.b;
                qdfVar = qdfVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = f94Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (f94Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < is5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((uh0) is5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList f = geaVar.f(is5Var);
                for (int i5 = 0; i5 < f.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((uh0) f.get(i5)).c));
                }
                fe6 fe6Var = new fe6(false, size2, size2 - hashSet2.size(), length, i2);
                if (fe6Var.a(2) || fe6Var.a(1)) {
                    qdfVar.getClass();
                    ge6 u3 = qdf.u3(fe6Var, ldVar);
                    if (u3 != null) {
                        long j7 = u3.b;
                        byte b = u3.a;
                        if (fe6Var.a(b)) {
                            if (b == 2) {
                                f94 f94Var2 = oc3Var.i;
                                z4 = f94Var2.p(f94Var2.e(cr4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = uh0Var.b;
                                    HashMap hashMap = (HashMap) geaVar.a;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = gic.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = uh0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) geaVar.b;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = gic.a;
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
                            le6Var = null;
                            if (le6Var == null) {
                            }
                            le6 le6Var2222 = le6Var;
                            a = le6Var2222.a();
                            this.h.r(ie6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return le6Var2222;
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
            le6Var = null;
            if (le6Var == null) {
            }
            le6 le6Var22222 = le6Var;
            a = le6Var22222.a();
            this.h.r(ie6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
            if (!a) {
            }
            return le6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        qdfVar = qdfVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        le6Var = null;
        if (le6Var == null) {
        }
        le6 le6Var222222 = le6Var;
        a = le6Var222222.a();
        this.h.r(ie6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
        if (!a) {
        }
        return le6Var222222;
    }

    @Override // uda
    public final long e() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return v().n;
    }

    @Override // uda
    public final boolean f() {
        return this.r.Z();
    }

    @Override // ke6
    public final void f0(ne6 ne6Var, long j, long j2) {
        gj2 gj2Var = (gj2) ne6Var;
        this.G = null;
        oc3 oc3Var = this.e;
        mc3[] mc3VarArr = oc3Var.h;
        if (gj2Var instanceof kt5) {
            int e = oc3Var.i.e(((kt5) gj2Var).d);
            mc3 mc3Var = mc3VarArr[e];
            if (mc3Var.d == null) {
                m41 m41Var = mc3Var.a;
                m41Var.getClass();
                hj2 a = m41Var.a();
                if (a != null) {
                    eh9 eh9Var = mc3Var.b;
                    mc3VarArr[e] = new mc3(mc3Var.e, eh9Var, mc3Var.c, mc3Var.a, mc3Var.f, new oi2(a, eh9Var.c, (byte) 1));
                }
            }
        }
        kl8 kl8Var = oc3Var.g;
        if (kl8Var != null) {
            long j3 = kl8Var.d;
            if (j3 == -9223372036854775807L || gj2Var.n > j3) {
                kl8Var.d = gj2Var.n;
            }
            kl8Var.e.h = true;
        }
        he6 he6Var = new he6(gj2Var.a, gj2Var.b, j);
        t7b t7bVar = gj2Var.r;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        this.n.getClass();
        this.h.q(ie6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        this.f.t(this);
    }

    @Override // jy9
    public final void g() {
        n17 n17Var = this.r;
        n17Var.g();
        this.y.C();
        if (n17Var.Z()) {
            return;
        }
        oc3 oc3Var = this.e;
        hi0 hi0Var = oc3Var.l;
        if (hi0Var != null) {
            throw hi0Var;
        }
        oc3Var.a.g();
    }

    @Override // jy9
    public final boolean i() {
        return !y() && this.y.A(this.S);
    }

    @Override // jy9
    public final int m(long j) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        hy9 hy9Var = this.y;
        int x = hy9Var.x(j, z2);
        nh0 nh0Var = this.M;
        if (nh0Var != null) {
            x = Math.min(x, nh0Var.d(0) - hy9Var.v());
        }
        hy9Var.L(x);
        A();
        return x;
    }

    @Override // jy9
    public final int p(dm4 dm4Var, rb3 rb3Var, int i) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return -3;
        }
        nh0 nh0Var = this.M;
        hy9 hy9Var = this.y;
        if (nh0Var != null && nh0Var.d(0) <= hy9Var.v()) {
            return -3;
        }
        A();
        return hy9Var.F(dm4Var, rb3Var, i, this.S);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // uda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(we6 we6Var) {
        long j;
        List list;
        l41 l41Var;
        long j2;
        boolean z;
        mc3[] mc3VarArr;
        long j3;
        n17 n17Var;
        l41 l41Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object ox2Var;
        w79 w79Var;
        long j7;
        boolean z3;
        boolean z4;
        gj2 gj2Var;
        boolean z5;
        long j8;
        if (this.S) {
            return false;
        }
        n17 n17Var2 = this.r;
        if (n17Var2.Z() || n17Var2.V()) {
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
        oc3 oc3Var = this.e;
        hi0 hi0Var = oc3Var.l;
        l41 l41Var3 = this.s;
        if (hi0Var == null) {
            l41Var = l41Var3;
            long j9 = we6Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = y;
            long T = gic.T(oc3Var.j.b(oc3Var.k).b) + gic.T(oc3Var.j.a) + j;
            kl8 kl8Var = oc3Var.g;
            if (kl8Var != null) {
                ll8 ll8Var = kl8Var.e;
                y73 y73Var = ll8Var.f;
                rfd rfdVar = ll8Var.b;
                if (!y73Var.d) {
                    z3 = false;
                } else if (ll8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = ll8Var.e.ceilingEntry(Long.valueOf(y73Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        h83 h83Var = (h83) rfdVar.a;
                        long j11 = h83Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            h83Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && ll8Var.h) {
                        ll8Var.n = true;
                        ll8Var.h = false;
                        h83 h83Var2 = (h83) rfdVar.a;
                        h83Var2.I.removeCallbacks(h83Var2.x);
                        h83Var2.D();
                    }
                }
            }
            long T2 = gic.T(gic.E(oc3Var.f));
            y73 y73Var2 = oc3Var.j;
            long j12 = y73Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - gic.T(j12 + y73Var2.b(oc3Var.k).b);
            dq6 dq6Var = list3.isEmpty() ? null : (dq6) cq1.m(1, list3);
            int length = oc3Var.i.length();
            eq6[] eq6VarArr = new eq6[length];
            int i = 0;
            while (true) {
                mc3VarArr = oc3Var.h;
                if (i >= length) {
                    break;
                }
                mc3 mc3Var = mc3VarArr[i];
                i83 i83Var = mc3Var.d;
                long j13 = T3;
                long j14 = mc3Var.f;
                long j15 = mc3Var.e;
                qdf qdfVar = eq6.z;
                if (i83Var == null) {
                    eq6VarArr[i] = qdfVar;
                } else {
                    i83Var.getClass();
                    long l = i83Var.l(j15, T2) + j14;
                    long b = mc3Var.b(T2);
                    if (dq6Var != null) {
                        j7 = dq6Var.b();
                    } else {
                        i83 i83Var2 = mc3Var.d;
                        i83Var2.getClass();
                        j7 = gic.j(i83Var2.w(j, j15) + j14, l, b);
                    }
                    long j16 = j7;
                    if (j16 < l) {
                        eq6VarArr[i] = qdfVar;
                    } else {
                        eq6VarArr[i] = new nc3(oc3Var.b(i), j16, b);
                    }
                }
                i++;
                T3 = j13;
            }
            long j17 = T3;
            long j18 = 0;
            if (!oc3Var.j.d || mc3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = mc3VarArr[0].d(mc3VarArr[0].b(T2));
                y73 y73Var3 = oc3Var.j;
                long j19 = y73Var3.a;
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - gic.T(j19 + y73Var3.b(oc3Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            n17Var = n17Var2;
            l41Var2 = l41Var;
            long j20 = j18;
            oc3Var.i.b(j9, j10, j3, list3, eq6VarArr);
            int d2 = oc3Var.i.d();
            SystemClock.elapsedRealtime();
            mc3 b2 = oc3Var.b(d2);
            long j21 = b2.e;
            long j22 = b2.f;
            i83 i83Var3 = b2.d;
            uh0 uh0Var = b2.c;
            m41 m41Var = b2.a;
            eh9 eh9Var = b2.b;
            if (m41Var != null) {
                w79 w79Var2 = m41Var.r == null ? eh9Var.e : null;
                if (i83Var3 == null) {
                    list2 = list3;
                    w79Var = eh9Var.c();
                } else {
                    list2 = list3;
                    w79Var = null;
                }
                if (w79Var2 != null || w79Var != null) {
                    g93 g93Var = oc3Var.e;
                    cr4 n = oc3Var.i.n();
                    int o = oc3Var.i.o();
                    Object r = oc3Var.i.r();
                    if (w79Var2 != null) {
                        w79 a = w79Var2.a(w79Var, uh0Var.a);
                        if (a != null) {
                            w79Var2 = a;
                        }
                    } else {
                        w79Var.getClass();
                        w79Var2 = w79Var;
                    }
                    l41Var2.c = new kt5(g93Var, une.a(eh9Var, uh0Var.a, w79Var2, 0), n, o, r, b2.a);
                    z4 = l41Var2.b;
                    gj2Var = (gj2) l41Var2.c;
                    l41Var2.c = null;
                    l41Var2.b = false;
                    if (gj2Var != null) {
                        long j23 = this.R;
                        if (j23 != Long.MIN_VALUE && gj2Var.h >= j23) {
                            z5 = true;
                            if (!z4) {
                                j8 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (gj2Var == null) {
                                        return false;
                                    }
                                    this.G = gj2Var;
                                    boolean z6 = gj2Var instanceof nh0;
                                    aj2 aj2Var = this.F;
                                    if (z6) {
                                        nh0 nh0Var = (nh0) gj2Var;
                                        if (z) {
                                            long j24 = nh0Var.h;
                                            long j25 = this.J;
                                            if (j24 < j25) {
                                                this.y.t = j25;
                                                for (hy9 hy9Var : this.E) {
                                                    hy9Var.t = this.J;
                                                }
                                                this.O = this.N;
                                            }
                                            this.N = false;
                                            this.J = j2;
                                        }
                                        nh0Var.y = aj2Var;
                                        hy9[] hy9VarArr = (hy9[]) aj2Var.c;
                                        int[] iArr = new int[hy9VarArr.length];
                                        for (int i2 = 0; i2 < hy9VarArr.length; i2++) {
                                            iArr[i2] = hy9VarArr[i2].z();
                                        }
                                        nh0Var.E = iArr;
                                        this.w.add(nh0Var);
                                    } else if (gj2Var instanceof kt5) {
                                        ((kt5) gj2Var).w = aj2Var;
                                    }
                                    n17Var.y0(gj2Var, this, this.n.v3(gj2Var.c));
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
            y73 y73Var4 = oc3Var.j;
            boolean z7 = y73Var4.d && oc3Var.k == y73Var4.l.size() + (-1);
            boolean z8 = (z7 && j21 == -9223372036854775807L) ? false : true;
            if (b2.c() == j20) {
                l41Var2.b = z8;
            } else {
                i83Var3.getClass();
                boolean z9 = z8;
                long l2 = i83Var3.l(j21, T2) + j22;
                long b3 = b2.b(T2);
                if (z7) {
                    long d3 = b2.d(b3);
                    z2 = z9 & ((d3 - b2.e(b3)) + d3 >= j21);
                } else {
                    z2 = z9;
                }
                if (dq6Var != null) {
                    j5 = dq6Var.b();
                    j4 = b3;
                } else {
                    i83Var3.getClass();
                    j4 = b3;
                    j5 = gic.j(i83Var3.w(j, j21) + j22, l2, j4);
                }
                long j26 = j5;
                if (j26 < l2) {
                    oc3Var.l = new hi0();
                } else {
                    if (j26 <= j4) {
                        long j27 = j;
                        if (!oc3Var.m || j26 < j4) {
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
                                g93 g93Var2 = oc3Var.e;
                                int i3 = oc3Var.d;
                                cr4 n2 = oc3Var.i.n();
                                int o2 = oc3Var.i.o();
                                Object r2 = oc3Var.i.r();
                                long e = b2.e(j26);
                                i83Var3.getClass();
                                w79 v = i83Var3.v(j26 - j22);
                                if (m41Var == null) {
                                    ox2Var = new bsa(g93Var2, une.a(eh9Var, uh0Var.a, v, b2.f(j26, j17) ? 0 : 8), n2, o2, r2, e, b2.d(j26), j26, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        i83Var3.getClass();
                                        w79 a2 = v.a(i83Var3.v((j26 + i4) - j22), uh0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        v = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    ox2Var = new ox2(g93Var2, une.a(eh9Var, uh0Var.a, v, b2.f(j30, j17) ? 0 : 8), n2, o2, r2, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, ik7.k(n2.t) ? e : -eh9Var.c, b2.a);
                                }
                                l41Var2.c = ox2Var;
                            } else {
                                l41Var2.b = true;
                            }
                        }
                    }
                    l41Var2.b = z2;
                }
            }
            z4 = l41Var2.b;
            gj2Var = (gj2) l41Var2.c;
            l41Var2.c = null;
            l41Var2.b = false;
            if (gj2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.J = j8;
            this.S = true;
            return true;
        }
        z = y;
        l41Var = l41Var3;
        j2 = -9223372036854775807L;
        n17Var = n17Var2;
        l41Var2 = l41Var;
        z4 = l41Var2.b;
        gj2Var = (gj2) l41Var2.c;
        l41Var2.c = null;
        l41Var2.b = false;
        if (gj2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.J = j8;
        this.S = true;
        return true;
    }

    @Override // uda
    public final long s() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.J;
        }
        long j = this.K;
        nh0 v = v();
        if (!v.c()) {
            ArrayList arrayList = this.w;
            v = arrayList.size() > 1 ? (nh0) z00.g(2, arrayList) : null;
        }
        if (v != null) {
            j = Math.max(j, v.n);
        }
        return Math.max(j, this.y.s());
    }

    public final nh0 t(int i) {
        ArrayList arrayList = this.w;
        nh0 nh0Var = (nh0) arrayList.get(i);
        gic.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(nh0Var.d(0));
        while (true) {
            hy9[] hy9VarArr = this.E;
            if (i2 >= hy9VarArr.length) {
                return nh0Var;
            }
            hy9 hy9Var = hy9VarArr[i2];
            i2++;
            hy9Var.o(nh0Var.d(i2));
        }
    }

    @Override // uda
    public final void u(long j) {
        boolean z;
        n17 n17Var = this.r;
        if (n17Var.V() || y()) {
            return;
        }
        boolean Z = n17Var.Z();
        List list = this.x;
        oc3 oc3Var = this.e;
        ArrayList arrayList = this.w;
        if (Z) {
            gj2 gj2Var = this.G;
            gj2Var.getClass();
            boolean z2 = gj2Var instanceof nh0;
            if (z2 && x(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.R;
            if (j2 == Long.MIN_VALUE || gj2Var.h < j2) {
                if (!(oc3Var.l == null ? oc3Var.i.g(j, gj2Var, list) : false)) {
                    return;
                }
            }
            n17Var.w();
            if (z2) {
                this.M = (nh0) gj2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (oc3Var.l != null || oc3Var.i.length() < 2) ? list.size() : oc3Var.i.k(j, list));
        if (this.R != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((nh0) arrayList.get(min - 1)).h >= this.R) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            v2f.p(!n17Var.Z());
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
                nh0 t = t(min);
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

    public final nh0 v() {
        return (nh0) z00.g(1, this.w);
    }

    @Override // ke6
    public final void w(ne6 ne6Var, long j, long j2, boolean z) {
        gj2 gj2Var = (gj2) ne6Var;
        this.G = null;
        this.M = null;
        he6 he6Var = new he6(gj2Var.a, gj2Var.b, j);
        t7b t7bVar = gj2Var.r;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        this.n.getClass();
        this.h.o(ie6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (z) {
            return;
        }
        if (y()) {
            this.y.G(false);
            for (hy9 hy9Var : this.E) {
                hy9Var.G(false);
            }
        } else if (gj2Var instanceof nh0) {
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
        nh0 nh0Var = (nh0) this.w.get(i);
        if (this.y.v() > nh0Var.d(0)) {
            return true;
        }
        int i2 = 0;
        do {
            hy9[] hy9VarArr = this.E;
            if (i2 >= hy9VarArr.length) {
                return false;
            }
            v = hy9VarArr[i2].v();
            i2++;
        } while (v <= nh0Var.d(i2));
        return true;
    }

    public final boolean y() {
        return this.J != -9223372036854775807L;
    }

    public final boolean z() {
        return ((!this.N && !this.O) || this.S || this.r.V()) ? false : true;
    }
}
