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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class km2 implements caa, zpa, qn6, un6 {
    public final aaa[] H;
    public final la7 I;
    public fm2 J;
    public gx4 K;
    public gb3 L;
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
    public final gx4[] c;
    public final boolean[] d;
    public final bg3 e;
    public final gb3 f;
    public final lr h;
    public final jxe n;
    public final ma7 r;
    public final l61 s;
    public final ArrayList w;
    public final List x;
    public final aaa y;

    public km2(int i, int[] iArr, gx4[] gx4VarArr, bg3 bg3Var, gb3 gb3Var, z63 z63Var, long j, jy3 jy3Var, gy3 gy3Var, jxe jxeVar, lr lrVar, boolean z, long j2, hq9 hq9Var) {
        this.a = i;
        this.b = iArr;
        this.c = gx4VarArr;
        this.e = bg3Var;
        this.f = gb3Var;
        this.h = lrVar;
        this.n = jxeVar;
        this.r = hq9Var != null ? new ma7((Object) hq9Var, (byte) 5) : new ma7("ChunkSampleStream");
        this.s = new l61((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new aaa[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        aaa[] aaaVarArr = new aaa[i2];
        jy3Var.getClass();
        aaa aaaVar = new aaa(z63Var, jy3Var, gy3Var);
        this.y = aaaVar;
        iArr2[0] = i;
        aaaVarArr[0] = aaaVar;
        int i3 = 0;
        while (i3 < length) {
            aaa aaaVar2 = new aaa(z63Var, null, null);
            this.H[i3] = aaaVar2;
            int i4 = i3 + 1;
            aaaVarArr[i4] = aaaVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new la7((Object) iArr2, (Object) aaaVarArr, (byte) 7);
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
        return ((!this.Q && !this.R) || this.V || this.r.Z()) ? false : true;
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
            gx4 gx4Var = lj0Var.d;
            if (!gx4Var.equals(this.K)) {
                this.h.j(this.a, gx4Var, lj0Var.e, lj0Var.f, lj0Var.h);
            }
            this.K = gx4Var;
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

    public final void E(gb3 gb3Var) {
        this.L = gb3Var;
        aaa aaaVar = this.y;
        aaaVar.l();
        dy3 dy3Var = aaaVar.h;
        if (dy3Var != null) {
            dy3Var.c(aaaVar.e);
            aaaVar.h = null;
            aaaVar.g = null;
        }
        for (aaa aaaVar2 : this.H) {
            aaaVar2.l();
            dy3 dy3Var2 = aaaVar2.h;
            if (dy3Var2 != null) {
                dy3Var2.c(aaaVar2.e);
                aaaVar2.h = null;
                aaaVar2.g = null;
            }
        }
        this.r.l0(this);
    }

    @Override // qn6
    public final void F(tn6 tn6Var, long j, long j2, int i) {
        fm2 fm2Var = (fm2) tn6Var;
        nn6 nn6Var = new nn6(fm2Var.a, fm2Var.b, j);
        if (i != 0) {
            rkb rkbVar = fm2Var.r;
            nn6Var.d = rkbVar.c;
            nn6Var.e = rkbVar.d;
            nn6Var.f = j2;
            nn6Var.g = rkbVar.b;
        }
        this.h.v(new on6(nn6Var), fm2Var.c, this.a, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n, i);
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
                for (aaa aaaVar : this.H) {
                    aaaVar.K(j);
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
    @Override // qn6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rn6 V(tn6 tn6Var, long j, long j2, IOException iOException, int i) {
        jxe jxeVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        rn6 rn6Var;
        boolean a;
        fm2 fm2Var = (fm2) tn6Var;
        rkb rkbVar = fm2Var.r;
        gx4 gx4Var = fm2Var.d;
        long j4 = fm2Var.h;
        long j5 = rkbVar.b;
        boolean z5 = fm2Var instanceof lj0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && z(size)) ? false : true;
        nn6 nn6Var = new nn6(fm2Var.a, fm2Var.b, j);
        rkb rkbVar2 = fm2Var.r;
        nn6Var.d = rkbVar2.c;
        nn6Var.e = rkbVar2.d;
        nn6Var.f = j2;
        nn6Var.g = j5;
        on6 on6Var = new on6(nn6Var);
        swc.n0(j4);
        swc.n0(fm2Var.n);
        re reVar = new re(iOException, i, (byte) 6);
        bg3 bg3Var = this.e;
        zf3[] zf3VarArr = bg3Var.h;
        qqa qqaVar = bg3Var.b;
        jxe jxeVar2 = this.n;
        if (z6) {
            gw8 gw8Var = bg3Var.g;
            if (gw8Var != null) {
                long j6 = gw8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                hw8 hw8Var = gw8Var.e;
                if (hw8Var.f.d) {
                    if (!hw8Var.n) {
                        if (z7) {
                            if (hw8Var.h) {
                                hw8Var.n = true;
                                hw8Var.h = false;
                                lb3 lb3Var = (lb3) hw8Var.b.a;
                                lb3Var.I.removeCallbacks(lb3Var.x);
                                lb3Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    jxeVar = jxeVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            rn6Var = ma7.y;
                            if (z2) {
                                tjf.q(x(size) == fm2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.M = this.N;
                                }
                            }
                            if (rn6Var == null) {
                                jxeVar.getClass();
                                long i2 = jxe.i(reVar);
                                rn6Var = i2 != -9223372036854775807L ? new rn6(0, i2) : ma7.H;
                            }
                            rn6 rn6Var2 = rn6Var;
                            a = rn6Var2.a();
                            this.h.s(on6Var, fm2Var.c, this.a, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n, iOException, !a);
                            if (!a) {
                                this.J = null;
                                jxeVar.getClass();
                                this.f.R(this);
                            }
                            return rn6Var2;
                        }
                        b2e.g("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    rn6Var = null;
                    if (rn6Var == null) {
                    }
                    rn6 rn6Var22 = rn6Var;
                    a = rn6Var22.a();
                    this.h.s(on6Var, fm2Var.c, this.a, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return rn6Var22;
                }
            }
            if (!bg3Var.j.d && (fm2Var instanceof rz6) && (iOException instanceof uu5) && ((uu5) iOException).c == 404) {
                zf3 zf3Var = zf3VarArr[bg3Var.i.e(fm2Var.d)];
                long c = zf3Var.c();
                if (c != -1 && c != 0) {
                    mb3 mb3Var = zf3Var.d;
                    mb3Var.getClass();
                    if (((rz6) fm2Var).b() > ((mb3Var.O1() + zf3Var.f) + c) - 1) {
                        bg3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        jxeVar = jxeVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        rn6Var = null;
                        if (rn6Var == null) {
                        }
                        rn6 rn6Var222 = rn6Var;
                        a = rn6Var222.a();
                        this.h.s(on6Var, fm2Var.c, this.a, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return rn6Var222;
                    }
                }
            }
            zf3 zf3Var2 = zf3VarArr[bg3Var.i.e(gx4Var)];
            ns9 ns9Var = zf3Var2.b;
            sj0 sj0Var = zf3Var2.c;
            sj0 b0 = qqaVar.b0(ns9Var.b);
            if (b0 == null || sj0Var.equals(b0)) {
                le4 le4Var = bg3Var.i;
                x06 x06Var = zf3Var2.b.b;
                jxeVar = jxeVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = le4Var.length();
                arrayList = arrayList2;
                int i3 = 0;
                for (int i4 = 0; i4 < length; i4++) {
                    if (le4Var.a(i4, elapsedRealtime)) {
                        i3++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i5 = 0; i5 < x06Var.size(); i5++) {
                    hashSet.add(Integer.valueOf(((sj0) x06Var.get(i5)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList h = qqaVar.h(x06Var);
                for (int i6 = 0; i6 < h.size(); i6++) {
                    hashSet2.add(Integer.valueOf(((sj0) h.get(i6)).c));
                }
                ln6 ln6Var = new ln6(false, size2, size2 - hashSet2.size(), length, i3);
                if (ln6Var.a(2) || ln6Var.a(1)) {
                    jxeVar.getClass();
                    mn6 e = jxe.e(ln6Var, reVar);
                    if (e != null) {
                        long j7 = e.b;
                        byte b = e.a;
                        if (ln6Var.a(b)) {
                            if (b == 2) {
                                le4 le4Var2 = bg3Var.i;
                                z4 = le4Var2.p(le4Var2.e(gx4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = sj0Var.b;
                                    HashMap hashMap = (HashMap) qqaVar.b;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = swc.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i7 = sj0Var.c;
                                    if (i7 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i7);
                                        HashMap hashMap2 = (HashMap) qqaVar.c;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = swc.a;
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
                            rn6Var = null;
                            if (rn6Var == null) {
                            }
                            rn6 rn6Var2222 = rn6Var;
                            a = rn6Var2222.a();
                            this.h.s(on6Var, fm2Var.c, this.a, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return rn6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            jxeVar = jxeVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            rn6Var = null;
            if (rn6Var == null) {
            }
            rn6 rn6Var22222 = rn6Var;
            a = rn6Var22222.a();
            this.h.s(on6Var, fm2Var.c, this.a, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n, iOException, !a);
            if (!a) {
            }
            return rn6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        jxeVar = jxeVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        rn6Var = null;
        if (rn6Var == null) {
        }
        rn6 rn6Var222222 = rn6Var;
        a = rn6Var222222.a();
        this.h.s(on6Var, fm2Var.c, this.a, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n, iOException, !a);
        if (!a) {
        }
        return rn6Var222222;
    }

    @Override // caa
    public final int a() {
        if (this.Q) {
            return 2;
        }
        return this.R ? 4 : 0;
    }

    @Override // un6
    public final void c() {
        aaa aaaVar = this.y;
        aaaVar.G(true);
        dy3 dy3Var = aaaVar.h;
        if (dy3Var != null) {
            dy3Var.c(aaaVar.e);
            aaaVar.h = null;
            aaaVar.g = null;
        }
        for (aaa aaaVar2 : this.H) {
            aaaVar2.G(true);
            dy3 dy3Var2 = aaaVar2.h;
            if (dy3Var2 != null) {
                dy3Var2.c(aaaVar2.e);
                aaaVar2.h = null;
                aaaVar2.g = null;
            }
        }
        for (zf3 zf3Var : this.e.h) {
            m61 m61Var = zf3Var.a;
            if (m61Var != null) {
                m61Var.a.release();
            }
        }
        gb3 gb3Var = this.L;
        if (gb3Var != null) {
            synchronized (gb3Var) {
                gw8 gw8Var = (gw8) gb3Var.H.remove(this);
                if (gw8Var != null) {
                    aaa aaaVar3 = gw8Var.a;
                    aaaVar3.G(true);
                    dy3 dy3Var3 = aaaVar3.h;
                    if (dy3Var3 != null) {
                        dy3Var3.c(null);
                        aaaVar3.h = null;
                        aaaVar3.g = null;
                    }
                }
            }
        }
    }

    @Override // zpa
    public final boolean f() {
        return this.r.d0();
    }

    @Override // caa
    public final void g() {
        ma7 ma7Var = this.r;
        ma7Var.g();
        this.y.C();
        if (ma7Var.d0()) {
            return;
        }
        bg3 bg3Var = this.e;
        fk0 fk0Var = bg3Var.l;
        if (fk0Var != null) {
            throw fk0Var;
        }
        bg3Var.a.g();
    }

    @Override // zpa
    public final long h() {
        if (A()) {
            return this.M;
        }
        if (this.V) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    @Override // caa
    public final boolean j() {
        return !A() && this.y.A(this.V);
    }

    @Override // qn6
    public final void l(tn6 tn6Var, long j, long j2, boolean z) {
        fm2 fm2Var = (fm2) tn6Var;
        this.J = null;
        this.P = null;
        nn6 nn6Var = new nn6(fm2Var.a, fm2Var.b, j);
        rkb rkbVar = fm2Var.r;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        this.n.getClass();
        this.h.p(on6Var, fm2Var.c, this.a, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n);
        if (z) {
            return;
        }
        if (A()) {
            this.y.G(false);
            for (aaa aaaVar : this.H) {
                aaaVar.G(false);
            }
        } else if (fm2Var instanceof lj0) {
            ArrayList arrayList = this.w;
            x(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.M = this.N;
            }
        }
        this.f.R(this);
    }

    @Override // caa
    public final int o(long j) {
        boolean z = !this.S && B();
        if (A() || z || this.T) {
            return 0;
        }
        boolean z2 = this.V;
        aaa aaaVar = this.y;
        int x = aaaVar.x(j, z2);
        lj0 lj0Var = this.P;
        if (lj0Var != null) {
            x = Math.min(x, lj0Var.d(0) - aaaVar.v());
        }
        aaaVar.L(x);
        C();
        return x;
    }

    @Override // caa
    public final int r(yi4 yi4Var, ze3 ze3Var, int i) {
        boolean z = !this.S && B();
        if (A() || z || this.T) {
            return -3;
        }
        lj0 lj0Var = this.P;
        aaa aaaVar = this.y;
        if (lj0Var != null && lj0Var.d(0) <= aaaVar.v()) {
            return -3;
        }
        C();
        return aaaVar.F(yi4Var, ze3Var, i, this.V);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // zpa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(co6 co6Var) {
        long j;
        List list;
        l61 l61Var;
        long j2;
        boolean z;
        zf3[] zf3VarArr;
        long j3;
        ma7 ma7Var;
        l61 l61Var2;
        List list2;
        boolean z2;
        long j4;
        long k;
        long j5;
        Object n03Var;
        ij9 ij9Var;
        long k2;
        boolean z3;
        boolean z4;
        fm2 fm2Var;
        boolean z5;
        long j6;
        if (this.V) {
            return false;
        }
        ma7 ma7Var2 = this.r;
        if (ma7Var2.d0() || ma7Var2.Z()) {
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
        bg3 bg3Var = this.e;
        fk0 fk0Var = bg3Var.l;
        l61 l61Var3 = this.s;
        if (fk0Var == null) {
            l61Var = l61Var3;
            long j7 = co6Var.a;
            long j8 = j - j7;
            j2 = -9223372036854775807L;
            z = A;
            long X = swc.X(bg3Var.j.b(bg3Var.k).b) + swc.X(bg3Var.j.a) + j;
            gw8 gw8Var = bg3Var.g;
            if (gw8Var != null) {
                hw8 hw8Var = gw8Var.e;
                cb3 cb3Var = hw8Var.f;
                ob5 ob5Var = hw8Var.b;
                if (!cb3Var.d) {
                    z3 = false;
                } else if (hw8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = hw8Var.e.ceilingEntry(Long.valueOf(cb3Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= X) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        lb3 lb3Var = (lb3) ob5Var.a;
                        long j9 = lb3Var.P;
                        if (j9 == -9223372036854775807L || j9 < longValue) {
                            lb3Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && hw8Var.h) {
                        hw8Var.n = true;
                        hw8Var.h = false;
                        lb3 lb3Var2 = (lb3) ob5Var.a;
                        lb3Var2.I.removeCallbacks(lb3Var2.x);
                        lb3Var2.D();
                    }
                }
            }
            long X2 = swc.X(swc.G(bg3Var.f));
            cb3 cb3Var2 = bg3Var.j;
            long j10 = cb3Var2.a;
            long X3 = j10 == -9223372036854775807L ? -9223372036854775807L : X2 - swc.X(j10 + cb3Var2.b(bg3Var.k).b);
            rz6 rz6Var = list3.isEmpty() ? null : (rz6) bs1.n(1, list3);
            int length = bg3Var.i.length();
            sz6[] sz6VarArr = new sz6[length];
            int i = 0;
            while (true) {
                zf3VarArr = bg3Var.h;
                if (i >= length) {
                    break;
                }
                zf3 zf3Var = zf3VarArr[i];
                mb3 mb3Var = zf3Var.d;
                long j11 = X3;
                long j12 = zf3Var.f;
                long j13 = zf3Var.e;
                mqf mqfVar = sz6.z;
                if (mb3Var == null) {
                    sz6VarArr[i] = mqfVar;
                } else {
                    mb3Var.getClass();
                    long u = mb3Var.u(j13, X2) + j12;
                    long b = zf3Var.b(X2);
                    if (rz6Var != null) {
                        k2 = rz6Var.b();
                    } else {
                        mb3 mb3Var2 = zf3Var.d;
                        mb3Var2.getClass();
                        k2 = swc.k(mb3Var2.A0(j, j13) + j12, u, b);
                    }
                    long j14 = k2;
                    if (j14 < u) {
                        sz6VarArr[i] = mqfVar;
                    } else {
                        sz6VarArr[i] = new ag3(bg3Var.b(i), j14, b);
                    }
                }
                i++;
                X3 = j11;
            }
            long j15 = X3;
            long j16 = 0;
            if (!bg3Var.j.d || zf3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = zf3VarArr[0].d(zf3VarArr[0].b(X2));
                cb3 cb3Var3 = bg3Var.j;
                long j17 = cb3Var3.a;
                long min = Math.min(j17 == -9223372036854775807L ? -9223372036854775807L : X2 - swc.X(j17 + cb3Var3.b(bg3Var.k).b), d) - j7;
                j16 = 0;
                j3 = Math.max(0L, min);
            }
            ma7Var = ma7Var2;
            l61Var2 = l61Var;
            long j18 = j16;
            bg3Var.i.b(j7, j8, j3, list3, sz6VarArr);
            int d2 = bg3Var.i.d();
            SystemClock.elapsedRealtime();
            zf3 b2 = bg3Var.b(d2);
            long j19 = b2.e;
            long j20 = b2.f;
            mb3 mb3Var3 = b2.d;
            sj0 sj0Var = b2.c;
            m61 m61Var = b2.a;
            ns9 ns9Var = b2.b;
            if (m61Var != null) {
                ij9 ij9Var2 = m61Var.r == null ? ns9Var.e : null;
                if (mb3Var3 == null) {
                    list2 = list3;
                    ij9Var = ns9Var.c();
                } else {
                    list2 = list3;
                    ij9Var = null;
                }
                if (ij9Var2 != null || ij9Var != null) {
                    kc3 kc3Var = bg3Var.e;
                    gx4 n = bg3Var.i.n();
                    int o = bg3Var.i.o();
                    Object r = bg3Var.i.r();
                    if (ij9Var2 != null) {
                        ij9 a = ij9Var2.a(ij9Var, sj0Var.a);
                        if (a != null) {
                            ij9Var2 = a;
                        }
                    } else {
                        ij9Var.getClass();
                        ij9Var2 = ij9Var;
                    }
                    l61Var2.c = new b26(kc3Var, s4f.a(ns9Var, sj0Var.a, ij9Var2, 0), n, o, r, b2.a);
                    z4 = l61Var2.b;
                    fm2Var = (fm2) l61Var2.c;
                    l61Var2.c = null;
                    l61Var2.b = false;
                    if (fm2Var != null) {
                        long j21 = this.U;
                        if (j21 != Long.MIN_VALUE && fm2Var.h >= j21) {
                            z5 = true;
                            if (!z4) {
                                j6 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (fm2Var == null) {
                                        return false;
                                    }
                                    this.J = fm2Var;
                                    boolean z6 = fm2Var instanceof lj0;
                                    la7 la7Var = this.I;
                                    if (z6) {
                                        lj0 lj0Var = (lj0) fm2Var;
                                        if (z) {
                                            long j22 = lj0Var.h;
                                            long j23 = this.M;
                                            if (j22 < j23) {
                                                this.y.t = j23;
                                                for (aaa aaaVar : this.H) {
                                                    aaaVar.t = this.M;
                                                }
                                                this.R = this.Q;
                                            }
                                            this.Q = false;
                                            this.M = j2;
                                        }
                                        lj0Var.y = la7Var;
                                        aaa[] aaaVarArr = (aaa[]) la7Var.c;
                                        int[] iArr = new int[aaaVarArr.length];
                                        for (int i2 = 0; i2 < aaaVarArr.length; i2++) {
                                            iArr[i2] = aaaVarArr[i2].z();
                                        }
                                        lj0Var.H = iArr;
                                        this.w.add(lj0Var);
                                    } else if (fm2Var instanceof b26) {
                                        ((b26) fm2Var).w = la7Var;
                                    }
                                    ma7Var.C0(fm2Var, this, this.n.g(fm2Var.c));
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
            cb3 cb3Var4 = bg3Var.j;
            boolean z7 = cb3Var4.d && bg3Var.k == cb3Var4.l.size() + (-1);
            boolean z8 = (z7 && j19 == -9223372036854775807L) ? false : true;
            if (b2.c() == j18) {
                l61Var2.b = z8;
            } else {
                mb3Var3.getClass();
                boolean z9 = z8;
                long u2 = mb3Var3.u(j19, X2) + j20;
                long b3 = b2.b(X2);
                if (z7) {
                    long d3 = b2.d(b3);
                    z2 = z9 & ((d3 - b2.e(b3)) + d3 >= j19);
                } else {
                    z2 = z9;
                }
                if (rz6Var != null) {
                    k = rz6Var.b();
                    j4 = b3;
                } else {
                    mb3Var3.getClass();
                    j4 = b3;
                    k = swc.k(mb3Var3.A0(j, j19) + j20, u2, j4);
                }
                long j24 = k;
                if (j24 < u2) {
                    bg3Var.l = new fk0();
                } else {
                    if (j24 <= j4) {
                        long j25 = j;
                        if (!bg3Var.m || j24 < j4) {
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
                                kc3 kc3Var2 = bg3Var.e;
                                int i3 = bg3Var.d;
                                gx4 n2 = bg3Var.i.n();
                                int o2 = bg3Var.i.o();
                                Object r2 = bg3Var.i.r();
                                long e = b2.e(j24);
                                mb3Var3.getClass();
                                ij9 M = mb3Var3.M(j24 - j20);
                                if (m61Var == null) {
                                    n03Var = new z4b(kc3Var2, s4f.a(ns9Var, sj0Var.a, M, b2.f(j24, j15) ? 0 : 8), n2, o2, r2, e, b2.d(j24), j24, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        mb3Var3.getClass();
                                        ij9 a2 = M.a(mb3Var3.M((j24 + i4) - j20), sj0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        M = a2;
                                    }
                                    long j28 = (j24 + i5) - j5;
                                    long d4 = b2.d(j28);
                                    n03Var = new n03(kc3Var2, s4f.a(ns9Var, sj0Var.a, M, b2.f(j28, j15) ? 0 : 8), n2, o2, r2, e, d4, j27, (j19 == -9223372036854775807L || j19 > d4) ? -9223372036854775807L : j19, j24, i5, lt7.k(n2.t) ? e : -ns9Var.c, b2.a);
                                }
                                l61Var2.c = n03Var;
                            } else {
                                l61Var2.b = true;
                            }
                        }
                    }
                    l61Var2.b = z2;
                }
            }
            z4 = l61Var2.b;
            fm2Var = (fm2) l61Var2.c;
            l61Var2.c = null;
            l61Var2.b = false;
            if (fm2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.M = j6;
            this.V = true;
            return true;
        }
        z = A;
        l61Var = l61Var3;
        j2 = -9223372036854775807L;
        ma7Var = ma7Var2;
        l61Var2 = l61Var;
        z4 = l61Var2.b;
        fm2Var = (fm2) l61Var2.c;
        l61Var2.c = null;
        l61Var2.b = false;
        if (fm2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.M = j6;
        this.V = true;
        return true;
    }

    @Override // qn6
    public final void u(tn6 tn6Var, long j, long j2) {
        fm2 fm2Var = (fm2) tn6Var;
        this.J = null;
        bg3 bg3Var = this.e;
        zf3[] zf3VarArr = bg3Var.h;
        if (fm2Var instanceof b26) {
            int e = bg3Var.i.e(((b26) fm2Var).d);
            zf3 zf3Var = zf3VarArr[e];
            if (zf3Var.d == null) {
                m61 m61Var = zf3Var.a;
                m61Var.getClass();
                gm2 a = m61Var.a();
                if (a != null) {
                    ns9 ns9Var = zf3Var.b;
                    zf3VarArr[e] = new zf3(zf3Var.e, ns9Var, zf3Var.c, zf3Var.a, zf3Var.f, new nl2(a, ns9Var.c, (byte) 1));
                }
            }
        }
        gw8 gw8Var = bg3Var.g;
        if (gw8Var != null) {
            long j3 = gw8Var.d;
            if (j3 == -9223372036854775807L || fm2Var.n > j3) {
                gw8Var.d = fm2Var.n;
            }
            gw8Var.e.h = true;
        }
        nn6 nn6Var = new nn6(fm2Var.a, fm2Var.b, j);
        rkb rkbVar = fm2Var.r;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        this.n.getClass();
        this.h.r(on6Var, fm2Var.c, this.a, fm2Var.d, fm2Var.e, fm2Var.f, fm2Var.h, fm2Var.n);
        this.f.R(this);
    }

    @Override // zpa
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

    @Override // zpa
    public final void w(long j) {
        boolean z;
        ma7 ma7Var = this.r;
        if (ma7Var.Z() || A()) {
            return;
        }
        boolean d0 = ma7Var.d0();
        List list = this.x;
        bg3 bg3Var = this.e;
        ArrayList arrayList = this.w;
        if (d0) {
            fm2 fm2Var = this.J;
            fm2Var.getClass();
            boolean z2 = fm2Var instanceof lj0;
            if (z2 && z(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.U;
            if (j2 == Long.MIN_VALUE || fm2Var.h < j2) {
                if (!(bg3Var.l == null ? bg3Var.i.g(j, fm2Var, list) : false)) {
                    return;
                }
            }
            ma7Var.p();
            if (z2) {
                this.P = (lj0) fm2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (bg3Var.l != null || bg3Var.i.length() < 2) ? list.size() : bg3Var.i.k(j, list));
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
            tjf.q(!ma7Var.d0());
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
        swc.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(lj0Var.d(0));
        while (true) {
            aaa[] aaaVarArr = this.H;
            if (i2 >= aaaVarArr.length) {
                return lj0Var;
            }
            aaa aaaVar = aaaVarArr[i2];
            i2++;
            aaaVar.o(lj0Var.d(i2));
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
            aaa[] aaaVarArr = this.H;
            if (i2 >= aaaVarArr.length) {
                return false;
            }
            v = aaaVarArr[i2].v();
            i2++;
        } while (v <= lj0Var.d(i2));
        return true;
    }
}
