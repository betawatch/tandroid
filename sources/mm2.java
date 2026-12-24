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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mm2 implements cba, zqa, tn6, xn6 {
    public final aba[] H;
    public final ab7 I;
    public hm2 J;
    public ix4 K;
    public ib3 L;
    public long M;
    public long N;
    public int O;
    public lj0 P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public long U;
    public boolean V;
    public final int a;
    public final int[] b;
    public final ix4[] c;
    public final boolean[] d;
    public final dg3 e;
    public final ib3 f;
    public final lr h;
    public final sye n;
    public final bb7 r;
    public final n61 s;
    public final ArrayList w;
    public final List x;
    public final aba y;

    public mm2(int i, int[] iArr, ix4[] ix4VarArr, dg3 dg3Var, ib3 ib3Var, b73 b73Var, long j, ly3 ly3Var, iy3 iy3Var, sye syeVar, lr lrVar, boolean z, long j2, hr9 hr9Var) {
        this.a = i;
        this.b = iArr;
        this.c = ix4VarArr;
        this.e = dg3Var;
        this.f = ib3Var;
        this.h = lrVar;
        this.n = syeVar;
        this.r = hr9Var != null ? new bb7((Object) hr9Var, (byte) 5) : new bb7("ChunkSampleStream");
        this.s = new n61((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new aba[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        aba[] abaVarArr = new aba[i2];
        ly3Var.getClass();
        aba abaVar = new aba(b73Var, ly3Var, iy3Var);
        this.y = abaVar;
        iArr2[0] = i;
        abaVarArr[0] = abaVar;
        int i3 = 0;
        while (i3 < length) {
            aba abaVar2 = new aba(b73Var, null, null);
            this.H[i3] = abaVar2;
            int i4 = i3 + 1;
            abaVarArr[i4] = abaVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new ab7((Object) iArr2, (Object) abaVarArr, (byte) 7);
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
            lj0 lj0Var = (lj0) this.w.get(i);
            ix4 ix4Var = lj0Var.d;
            if (!ix4Var.equals(this.K)) {
                this.h.j(this.a, ix4Var, lj0Var.e, lj0Var.f, lj0Var.h);
            }
            this.K = ix4Var;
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
        } while (((lj0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void E(ib3 ib3Var) {
        this.L = ib3Var;
        aba abaVar = this.y;
        abaVar.l();
        fy3 fy3Var = abaVar.h;
        if (fy3Var != null) {
            fy3Var.c(abaVar.e);
            abaVar.h = null;
            abaVar.g = null;
        }
        for (aba abaVar2 : this.H) {
            abaVar2.l();
            fy3 fy3Var2 = abaVar2.h;
            if (fy3Var2 != null) {
                fy3Var2.c(abaVar2.e);
                abaVar2.h = null;
                abaVar2.g = null;
            }
        }
        this.r.l0(this);
    }

    @Override // tn6
    public final void F(wn6 wn6Var, long j, long j2, int i) {
        hm2 hm2Var = (hm2) wn6Var;
        qn6 qn6Var = new qn6(hm2Var.a, hm2Var.b, j);
        if (i != 0) {
            qlb qlbVar = hm2Var.r;
            qn6Var.d = qlbVar.c;
            qn6Var.e = qlbVar.d;
            qn6Var.f = j2;
            qn6Var.g = qlbVar.b;
        }
        this.h.v(new rn6(qn6Var), hm2Var.c, this.a, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025 A[LOOP:0: B:11:0x0023->B:12:0x0025, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(long j) {
        boolean z;
        if (this.V) {
            long j2 = this.U;
            if (j2 != Long.MIN_VALUE && (j == Long.MIN_VALUE || j > j2)) {
                z = true;
                this.U = j;
                this.y.K(j);
                for (aba abaVar : this.H) {
                    abaVar.K(j);
                }
                if (z) {
                    return;
                }
                this.V = false;
                this.f.R(this);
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

    /* JADX WARN: Removed duplicated region for block: B:14:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0298  */
    @Override // tn6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final un6 V(wn6 wn6Var, long j, long j2, IOException iOException, int i) {
        sye syeVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        un6 un6Var;
        boolean a;
        hm2 hm2Var = (hm2) wn6Var;
        qlb qlbVar = hm2Var.r;
        ix4 ix4Var = hm2Var.d;
        long j4 = hm2Var.h;
        long j5 = qlbVar.b;
        boolean z5 = hm2Var instanceof lj0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && z(size)) ? false : true;
        qn6 qn6Var = new qn6(hm2Var.a, hm2Var.b, j);
        qlb qlbVar2 = hm2Var.r;
        qn6Var.d = qlbVar2.c;
        qn6Var.e = qlbVar2.d;
        qn6Var.f = j2;
        qn6Var.g = j5;
        rn6 rn6Var = new rn6(qn6Var);
        ayc.n0(j4);
        ayc.n0(hm2Var.n);
        re reVar = new re(iOException, i, (byte) 6);
        dg3 dg3Var = this.e;
        bg3[] bg3VarArr = dg3Var.h;
        qra qraVar = dg3Var.b;
        sye syeVar2 = this.n;
        if (z6) {
            gx8 gx8Var = dg3Var.g;
            if (gx8Var != null) {
                long j6 = gx8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                hx8 hx8Var = gx8Var.e;
                if (hx8Var.f.d) {
                    if (!hx8Var.n) {
                        if (z7) {
                            if (hx8Var.h) {
                                hx8Var.n = true;
                                hx8Var.h = false;
                                nb3 nb3Var = (nb3) hx8Var.b.a;
                                nb3Var.I.removeCallbacks(nb3Var.x);
                                nb3Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    syeVar = syeVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            un6Var = bb7.y;
                            if (z2) {
                                alf.q(x(size) == hm2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.M = this.N;
                                }
                            }
                            if (un6Var == null) {
                                syeVar.getClass();
                                long i2 = sye.i(reVar);
                                un6Var = i2 != -9223372036854775807L ? new un6(0, i2) : bb7.H;
                            }
                            un6 un6Var2 = un6Var;
                            a = un6Var2.a();
                            this.h.s(rn6Var, hm2Var.c, this.a, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n, iOException, !a);
                            if (!a) {
                                this.J = null;
                                syeVar.getClass();
                                this.f.R(this);
                            }
                            return un6Var2;
                        }
                        j3e.g("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    un6Var = null;
                    if (un6Var == null) {
                    }
                    un6 un6Var22 = un6Var;
                    a = un6Var22.a();
                    this.h.s(rn6Var, hm2Var.c, this.a, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return un6Var22;
                }
            }
            if (!dg3Var.j.d && (hm2Var instanceof g07) && (iOException instanceof yu5) && ((yu5) iOException).c == 404) {
                bg3 bg3Var = bg3VarArr[dg3Var.i.e(hm2Var.d)];
                long c = bg3Var.c();
                if (c != -1 && c != 0) {
                    ob3 ob3Var = bg3Var.d;
                    ob3Var.getClass();
                    if (((g07) hm2Var).b() > ((ob3Var.O1() + bg3Var.f) + c) - 1) {
                        dg3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        syeVar = syeVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        un6Var = null;
                        if (un6Var == null) {
                        }
                        un6 un6Var222 = un6Var;
                        a = un6Var222.a();
                        this.h.s(rn6Var, hm2Var.c, this.a, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return un6Var222;
                    }
                }
            }
            bg3 bg3Var2 = bg3VarArr[dg3Var.i.e(ix4Var)];
            nt9 nt9Var = bg3Var2.b;
            sj0 sj0Var = bg3Var2.c;
            sj0 b0 = qraVar.b0(nt9Var.b);
            if (b0 == null || sj0Var.equals(b0)) {
                ne4 ne4Var = dg3Var.i;
                b16 b16Var = bg3Var2.b.b;
                syeVar = syeVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = ne4Var.length();
                arrayList = arrayList2;
                int i3 = 0;
                for (int i4 = 0; i4 < length; i4++) {
                    if (ne4Var.a(i4, elapsedRealtime)) {
                        i3++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i5 = 0; i5 < b16Var.size(); i5++) {
                    hashSet.add(Integer.valueOf(((sj0) b16Var.get(i5)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList h = qraVar.h(b16Var);
                for (int i6 = 0; i6 < h.size(); i6++) {
                    hashSet2.add(Integer.valueOf(((sj0) h.get(i6)).c));
                }
                on6 on6Var = new on6(false, size2, size2 - hashSet2.size(), length, i3);
                if (on6Var.a(2) || on6Var.a(1)) {
                    syeVar.getClass();
                    pn6 d = sye.d(on6Var, reVar);
                    if (d != null) {
                        long j7 = d.b;
                        byte b = d.a;
                        if (on6Var.a(b)) {
                            if (b == 2) {
                                ne4 ne4Var2 = dg3Var.i;
                                z4 = ne4Var2.p(ne4Var2.e(ix4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = sj0Var.b;
                                    HashMap hashMap = (HashMap) qraVar.b;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = ayc.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i7 = sj0Var.c;
                                    if (i7 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i7);
                                        HashMap hashMap2 = (HashMap) qraVar.c;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = ayc.a;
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
                            un6Var = null;
                            if (un6Var == null) {
                            }
                            un6 un6Var2222 = un6Var;
                            a = un6Var2222.a();
                            this.h.s(rn6Var, hm2Var.c, this.a, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return un6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            syeVar = syeVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            un6Var = null;
            if (un6Var == null) {
            }
            un6 un6Var22222 = un6Var;
            a = un6Var22222.a();
            this.h.s(rn6Var, hm2Var.c, this.a, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n, iOException, !a);
            if (!a) {
            }
            return un6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        syeVar = syeVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        un6Var = null;
        if (un6Var == null) {
        }
        un6 un6Var222222 = un6Var;
        a = un6Var222222.a();
        this.h.s(rn6Var, hm2Var.c, this.a, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n, iOException, !a);
        if (!a) {
        }
        return un6Var222222;
    }

    @Override // cba
    public final int a() {
        if (this.Q) {
            return 2;
        }
        return this.R ? 4 : 0;
    }

    @Override // xn6
    public final void c() {
        aba abaVar = this.y;
        abaVar.G(true);
        fy3 fy3Var = abaVar.h;
        if (fy3Var != null) {
            fy3Var.c(abaVar.e);
            abaVar.h = null;
            abaVar.g = null;
        }
        for (aba abaVar2 : this.H) {
            abaVar2.G(true);
            fy3 fy3Var2 = abaVar2.h;
            if (fy3Var2 != null) {
                fy3Var2.c(abaVar2.e);
                abaVar2.h = null;
                abaVar2.g = null;
            }
        }
        for (bg3 bg3Var : this.e.h) {
            o61 o61Var = bg3Var.a;
            if (o61Var != null) {
                o61Var.a.release();
            }
        }
        ib3 ib3Var = this.L;
        if (ib3Var != null) {
            synchronized (ib3Var) {
                gx8 gx8Var = (gx8) ib3Var.H.remove(this);
                if (gx8Var != null) {
                    aba abaVar3 = gx8Var.a;
                    abaVar3.G(true);
                    fy3 fy3Var3 = abaVar3.h;
                    if (fy3Var3 != null) {
                        fy3Var3.c(null);
                        abaVar3.h = null;
                        abaVar3.g = null;
                    }
                }
            }
        }
    }

    @Override // zqa
    public final boolean f() {
        return this.r.d0();
    }

    @Override // cba
    public final void g() {
        bb7 bb7Var = this.r;
        bb7Var.g();
        this.y.C();
        if (bb7Var.d0()) {
            return;
        }
        dg3 dg3Var = this.e;
        fk0 fk0Var = dg3Var.l;
        if (fk0Var != null) {
            throw fk0Var;
        }
        dg3Var.a.g();
    }

    @Override // zqa
    public final long h() {
        if (A()) {
            return this.M;
        }
        if (this.V) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    @Override // cba
    public final boolean j() {
        return !A() && this.y.A(this.V);
    }

    @Override // tn6
    public final void l(wn6 wn6Var, long j, long j2, boolean z) {
        hm2 hm2Var = (hm2) wn6Var;
        this.J = null;
        this.P = null;
        qn6 qn6Var = new qn6(hm2Var.a, hm2Var.b, j);
        qlb qlbVar = hm2Var.r;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        this.n.getClass();
        this.h.p(rn6Var, hm2Var.c, this.a, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n);
        if (z) {
            return;
        }
        if (A()) {
            this.y.G(false);
            for (aba abaVar : this.H) {
                abaVar.G(false);
            }
        } else if (hm2Var instanceof lj0) {
            ArrayList arrayList = this.w;
            x(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.M = this.N;
            }
        }
        this.f.R(this);
    }

    @Override // cba
    public final int o(long j) {
        boolean z = !this.S && B();
        if (A() || z || this.T) {
            return 0;
        }
        boolean z2 = this.V;
        aba abaVar = this.y;
        int x = abaVar.x(j, z2);
        lj0 lj0Var = this.P;
        if (lj0Var != null) {
            x = Math.min(x, lj0Var.d(0) - abaVar.v());
        }
        abaVar.L(x);
        C();
        return x;
    }

    @Override // cba
    public final int r(aj4 aj4Var, bf3 bf3Var, int i) {
        boolean z = !this.S && B();
        if (A() || z || this.T) {
            return -3;
        }
        lj0 lj0Var = this.P;
        aba abaVar = this.y;
        if (lj0Var != null && lj0Var.d(0) <= abaVar.v()) {
            return -3;
        }
        C();
        return abaVar.F(aj4Var, bf3Var, i, this.V);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // zqa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(fo6 fo6Var) {
        long j;
        List list;
        n61 n61Var;
        long j2;
        boolean z;
        bg3[] bg3VarArr;
        long j3;
        bb7 bb7Var;
        n61 n61Var2;
        List list2;
        boolean z2;
        long j4;
        long k;
        long j5;
        Object p03Var;
        ik9 ik9Var;
        long k2;
        boolean z3;
        boolean z4;
        hm2 hm2Var;
        boolean z5;
        long j6;
        if (this.V) {
            return false;
        }
        bb7 bb7Var2 = this.r;
        if (bb7Var2.d0() || bb7Var2.Y()) {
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
        dg3 dg3Var = this.e;
        fk0 fk0Var = dg3Var.l;
        n61 n61Var3 = this.s;
        if (fk0Var == null) {
            n61Var = n61Var3;
            long j7 = fo6Var.a;
            long j8 = j - j7;
            j2 = -9223372036854775807L;
            z = A;
            long X = ayc.X(dg3Var.j.b(dg3Var.k).b) + ayc.X(dg3Var.j.a) + j;
            gx8 gx8Var = dg3Var.g;
            if (gx8Var != null) {
                hx8 hx8Var = gx8Var.e;
                eb3 eb3Var = hx8Var.f;
                qb5 qb5Var = hx8Var.b;
                if (!eb3Var.d) {
                    z3 = false;
                } else if (hx8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = hx8Var.e.ceilingEntry(Long.valueOf(eb3Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= X) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        nb3 nb3Var = (nb3) qb5Var.a;
                        long j9 = nb3Var.P;
                        if (j9 == -9223372036854775807L || j9 < longValue) {
                            nb3Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && hx8Var.h) {
                        hx8Var.n = true;
                        hx8Var.h = false;
                        nb3 nb3Var2 = (nb3) qb5Var.a;
                        nb3Var2.I.removeCallbacks(nb3Var2.x);
                        nb3Var2.D();
                    }
                }
            }
            long X2 = ayc.X(ayc.G(dg3Var.f));
            eb3 eb3Var2 = dg3Var.j;
            long j10 = eb3Var2.a;
            long X3 = j10 == -9223372036854775807L ? -9223372036854775807L : X2 - ayc.X(j10 + eb3Var2.b(dg3Var.k).b);
            g07 g07Var = list3.isEmpty() ? null : (g07) ds1.n(1, list3);
            int length = dg3Var.i.length();
            h07[] h07VarArr = new h07[length];
            int i = 0;
            while (true) {
                bg3VarArr = dg3Var.h;
                if (i >= length) {
                    break;
                }
                bg3 bg3Var = bg3VarArr[i];
                ob3 ob3Var = bg3Var.d;
                long j11 = X3;
                long j12 = bg3Var.f;
                long j13 = bg3Var.e;
                vrf vrfVar = h07.z;
                if (ob3Var == null) {
                    h07VarArr[i] = vrfVar;
                } else {
                    ob3Var.getClass();
                    long u = ob3Var.u(j13, X2) + j12;
                    long b = bg3Var.b(X2);
                    if (g07Var != null) {
                        k2 = g07Var.b();
                    } else {
                        ob3 ob3Var2 = bg3Var.d;
                        ob3Var2.getClass();
                        k2 = ayc.k(ob3Var2.B0(j, j13) + j12, u, b);
                    }
                    long j14 = k2;
                    if (j14 < u) {
                        h07VarArr[i] = vrfVar;
                    } else {
                        h07VarArr[i] = new cg3(dg3Var.b(i), j14, b);
                    }
                }
                i++;
                X3 = j11;
            }
            long j15 = X3;
            long j16 = 0;
            if (!dg3Var.j.d || bg3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = bg3VarArr[0].d(bg3VarArr[0].b(X2));
                eb3 eb3Var3 = dg3Var.j;
                long j17 = eb3Var3.a;
                long min = Math.min(j17 == -9223372036854775807L ? -9223372036854775807L : X2 - ayc.X(j17 + eb3Var3.b(dg3Var.k).b), d) - j7;
                j16 = 0;
                j3 = Math.max(0L, min);
            }
            bb7Var = bb7Var2;
            n61Var2 = n61Var;
            long j18 = j16;
            dg3Var.i.b(j7, j8, j3, list3, h07VarArr);
            int d2 = dg3Var.i.d();
            SystemClock.elapsedRealtime();
            bg3 b2 = dg3Var.b(d2);
            long j19 = b2.e;
            long j20 = b2.f;
            ob3 ob3Var3 = b2.d;
            sj0 sj0Var = b2.c;
            o61 o61Var = b2.a;
            nt9 nt9Var = b2.b;
            if (o61Var != null) {
                ik9 ik9Var2 = o61Var.r == null ? nt9Var.e : null;
                if (ob3Var3 == null) {
                    list2 = list3;
                    ik9Var = nt9Var.c();
                } else {
                    list2 = list3;
                    ik9Var = null;
                }
                if (ik9Var2 != null || ik9Var != null) {
                    mc3 mc3Var = dg3Var.e;
                    ix4 n = dg3Var.i.n();
                    int o = dg3Var.i.o();
                    Object r = dg3Var.i.r();
                    if (ik9Var2 != null) {
                        ik9 a = ik9Var2.a(ik9Var, sj0Var.a);
                        if (a != null) {
                            ik9Var2 = a;
                        }
                    } else {
                        ik9Var.getClass();
                        ik9Var2 = ik9Var;
                    }
                    n61Var2.c = new f26(mc3Var, a6f.a(nt9Var, sj0Var.a, ik9Var2, 0), n, o, r, b2.a);
                    z4 = n61Var2.b;
                    hm2Var = (hm2) n61Var2.c;
                    n61Var2.c = null;
                    n61Var2.b = false;
                    if (hm2Var != null) {
                        long j21 = this.U;
                        if (j21 != Long.MIN_VALUE && hm2Var.h >= j21) {
                            z5 = true;
                            if (!z4) {
                                j6 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (hm2Var == null) {
                                        return false;
                                    }
                                    this.J = hm2Var;
                                    boolean z6 = hm2Var instanceof lj0;
                                    ab7 ab7Var = this.I;
                                    if (z6) {
                                        lj0 lj0Var = (lj0) hm2Var;
                                        if (z) {
                                            long j22 = lj0Var.h;
                                            long j23 = this.M;
                                            if (j22 < j23) {
                                                this.y.t = j23;
                                                for (aba abaVar : this.H) {
                                                    abaVar.t = this.M;
                                                }
                                                this.R = this.Q;
                                            }
                                            this.Q = false;
                                            this.M = j2;
                                        }
                                        lj0Var.y = ab7Var;
                                        aba[] abaVarArr = (aba[]) ab7Var.c;
                                        int[] iArr = new int[abaVarArr.length];
                                        for (int i2 = 0; i2 < abaVarArr.length; i2++) {
                                            iArr[i2] = abaVarArr[i2].z();
                                        }
                                        lj0Var.H = iArr;
                                        this.w.add(lj0Var);
                                    } else if (hm2Var instanceof f26) {
                                        ((f26) hm2Var).w = ab7Var;
                                    }
                                    bb7Var.C0(hm2Var, this, this.n.e(hm2Var.c));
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
            eb3 eb3Var4 = dg3Var.j;
            boolean z7 = eb3Var4.d && dg3Var.k == eb3Var4.l.size() + (-1);
            boolean z8 = (z7 && j19 == -9223372036854775807L) ? false : true;
            if (b2.c() == j18) {
                n61Var2.b = z8;
            } else {
                ob3Var3.getClass();
                boolean z9 = z8;
                long u2 = ob3Var3.u(j19, X2) + j20;
                long b3 = b2.b(X2);
                if (z7) {
                    long d3 = b2.d(b3);
                    z2 = z9 & ((d3 - b2.e(b3)) + d3 >= j19);
                } else {
                    z2 = z9;
                }
                if (g07Var != null) {
                    k = g07Var.b();
                    j4 = b3;
                } else {
                    ob3Var3.getClass();
                    j4 = b3;
                    k = ayc.k(ob3Var3.B0(j, j19) + j20, u2, j4);
                }
                long j24 = k;
                if (j24 < u2) {
                    dg3Var.l = new fk0();
                } else {
                    if (j24 <= j4) {
                        long j25 = j;
                        if (!dg3Var.m || j24 < j4) {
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
                                mc3 mc3Var2 = dg3Var.e;
                                int i3 = dg3Var.d;
                                ix4 n2 = dg3Var.i.n();
                                int o2 = dg3Var.i.o();
                                Object r2 = dg3Var.i.r();
                                long e = b2.e(j24);
                                ob3Var3.getClass();
                                ik9 M = ob3Var3.M(j24 - j20);
                                if (o61Var == null) {
                                    p03Var = new y5b(mc3Var2, a6f.a(nt9Var, sj0Var.a, M, b2.f(j24, j15) ? 0 : 8), n2, o2, r2, e, b2.d(j24), j24, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        ob3Var3.getClass();
                                        ik9 a2 = M.a(ob3Var3.M((j24 + i4) - j20), sj0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        M = a2;
                                    }
                                    long j28 = (j24 + i5) - j5;
                                    long d4 = b2.d(j28);
                                    p03Var = new p03(mc3Var2, a6f.a(nt9Var, sj0Var.a, M, b2.f(j28, j15) ? 0 : 8), n2, o2, r2, e, d4, j27, (j19 == -9223372036854775807L || j19 > d4) ? -9223372036854775807L : j19, j24, i5, zt7.k(n2.t) ? e : -nt9Var.c, b2.a);
                                }
                                n61Var2.c = p03Var;
                            } else {
                                n61Var2.b = true;
                            }
                        }
                    }
                    n61Var2.b = z2;
                }
            }
            z4 = n61Var2.b;
            hm2Var = (hm2) n61Var2.c;
            n61Var2.c = null;
            n61Var2.b = false;
            if (hm2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.M = j6;
            this.V = true;
            return true;
        }
        z = A;
        n61Var = n61Var3;
        j2 = -9223372036854775807L;
        bb7Var = bb7Var2;
        n61Var2 = n61Var;
        z4 = n61Var2.b;
        hm2Var = (hm2) n61Var2.c;
        n61Var2.c = null;
        n61Var2.b = false;
        if (hm2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.M = j6;
        this.V = true;
        return true;
    }

    @Override // tn6
    public final void u(wn6 wn6Var, long j, long j2) {
        hm2 hm2Var = (hm2) wn6Var;
        this.J = null;
        dg3 dg3Var = this.e;
        bg3[] bg3VarArr = dg3Var.h;
        if (hm2Var instanceof f26) {
            int e = dg3Var.i.e(((f26) hm2Var).d);
            bg3 bg3Var = bg3VarArr[e];
            if (bg3Var.d == null) {
                o61 o61Var = bg3Var.a;
                o61Var.getClass();
                im2 a = o61Var.a();
                if (a != null) {
                    nt9 nt9Var = bg3Var.b;
                    bg3VarArr[e] = new bg3(bg3Var.e, nt9Var, bg3Var.c, bg3Var.a, bg3Var.f, new pl2(a, nt9Var.c, (byte) 1));
                }
            }
        }
        gx8 gx8Var = dg3Var.g;
        if (gx8Var != null) {
            long j3 = gx8Var.d;
            if (j3 == -9223372036854775807L || hm2Var.n > j3) {
                gx8Var.d = hm2Var.n;
            }
            gx8Var.e.h = true;
        }
        qn6 qn6Var = new qn6(hm2Var.a, hm2Var.b, j);
        qlb qlbVar = hm2Var.r;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        this.n.getClass();
        this.h.r(rn6Var, hm2Var.c, this.a, hm2Var.d, hm2Var.e, hm2Var.f, hm2Var.h, hm2Var.n);
        this.f.R(this);
    }

    @Override // zqa
    public final long v() {
        if (this.V) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.M;
        }
        long j = this.N;
        lj0 y = y();
        if (!y.c()) {
            ArrayList arrayList = this.w;
            y = arrayList.size() > 1 ? (lj0) y50.g(2, arrayList) : null;
        }
        if (y != null) {
            j = Math.max(j, y.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // zqa
    public final void w(long j) {
        boolean z;
        bb7 bb7Var = this.r;
        if (bb7Var.Y() || A()) {
            return;
        }
        boolean d0 = bb7Var.d0();
        List list = this.x;
        dg3 dg3Var = this.e;
        ArrayList arrayList = this.w;
        if (d0) {
            hm2 hm2Var = this.J;
            hm2Var.getClass();
            boolean z2 = hm2Var instanceof lj0;
            if (z2 && z(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.U;
            if (j2 == Long.MIN_VALUE || hm2Var.h < j2) {
                if (!(dg3Var.l == null ? dg3Var.i.g(j, hm2Var, list) : false)) {
                    return;
                }
            }
            bb7Var.p();
            if (z2) {
                this.P = (lj0) hm2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (dg3Var.l != null || dg3Var.i.length() < 2) ? list.size() : dg3Var.i.k(j, list));
        if (this.U != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((lj0) arrayList.get(min - 1)).h >= this.U) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            alf.q(!bb7Var.d0());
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
                lj0 x = x(min);
                if (arrayList.isEmpty()) {
                    this.M = this.N;
                }
                this.V = false;
                this.h.B(x.h, this.a, j3);
            }
        }
        if (z) {
            this.M = -9223372036854775807L;
            this.V = true;
        }
    }

    public final lj0 x(int i) {
        ArrayList arrayList = this.w;
        lj0 lj0Var = (lj0) arrayList.get(i);
        ayc.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(lj0Var.d(0));
        while (true) {
            aba[] abaVarArr = this.H;
            if (i2 >= abaVarArr.length) {
                return lj0Var;
            }
            aba abaVar = abaVarArr[i2];
            i2++;
            abaVar.o(lj0Var.d(i2));
        }
    }

    public final lj0 y() {
        return (lj0) y50.g(1, this.w);
    }

    public final boolean z(int i) {
        int v;
        lj0 lj0Var = (lj0) this.w.get(i);
        if (this.y.v() > lj0Var.d(0)) {
            return true;
        }
        int i2 = 0;
        do {
            aba[] abaVarArr = this.H;
            if (i2 >= abaVarArr.length) {
                return false;
            }
            v = abaVarArr[i2].v();
            i2++;
        } while (v <= lj0Var.d(i2));
        return true;
    }
}
