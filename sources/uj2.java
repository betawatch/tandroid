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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class uj2 implements x0a, iga, gg6, kg6 {
    public final v0a[] E;
    public final jj2 F;
    public pj2 G;
    public ur4 H;
    public m83 I;
    public long J;
    public long K;
    public int L;
    public yh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final ur4[] c;
    public final boolean[] d;
    public final yc3 e;
    public final m83 f;
    public final jq h;
    public final egf n;
    public final j37 r;
    public final w41 s;
    public final ArrayList w;
    public final List x;
    public final v0a y;

    public uj2(int i, int[] iArr, ur4[] ur4VarArr, yc3 yc3Var, m83 m83Var, j37 j37Var, long j, au3 au3Var, xt3 xt3Var, egf egfVar, jq jqVar, boolean z, long j2, uh9 uh9Var) {
        this.a = i;
        this.b = iArr;
        this.c = ur4VarArr;
        this.e = yc3Var;
        this.f = m83Var;
        this.h = jqVar;
        this.n = egfVar;
        this.r = uh9Var != null ? new j37((Object) uh9Var, (byte) 5) : new j37("ChunkSampleStream");
        this.s = new w41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new v0a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        v0a[] v0aVarArr = new v0a[i2];
        au3Var.getClass();
        v0a v0aVar = new v0a(j37Var, au3Var, xt3Var);
        this.y = v0aVar;
        iArr2[0] = i;
        v0aVarArr[0] = v0aVar;
        int i3 = 0;
        while (i3 < length) {
            v0a v0aVar2 = new v0a(j37Var, null, null);
            this.E[i3] = v0aVar2;
            int i4 = i3 + 1;
            v0aVarArr[i4] = v0aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new jj2((Object) iArr2, (Object) v0aVarArr, (byte) 8);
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
            yh0 yh0Var = (yh0) this.w.get(i);
            ur4 ur4Var = yh0Var.d;
            if (!ur4Var.equals(this.H)) {
                this.h.i(this.a, ur4Var, yh0Var.e, yh0Var.f, yh0Var.h);
            }
            this.H = ur4Var;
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
        } while (((yh0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void C(m83 m83Var) {
        this.I = m83Var;
        v0a v0aVar = this.y;
        v0aVar.l();
        ut3 ut3Var = v0aVar.h;
        if (ut3Var != null) {
            ut3Var.c(v0aVar.e);
            v0aVar.h = null;
            v0aVar.g = null;
        }
        for (v0a v0aVar2 : this.E) {
            v0aVar2.l();
            ut3 ut3Var2 = v0aVar2.h;
            if (ut3Var2 != null) {
                ut3Var2.c(v0aVar2.e);
                v0aVar2.h = null;
                v0aVar2.g = null;
            }
        }
        this.r.h0(this);
    }

    @Override // gg6
    public final void Q0(jg6 jg6Var, long j, long j2, int i) {
        pj2 pj2Var = (pj2) jg6Var;
        dg6 dg6Var = new dg6(pj2Var.a, pj2Var.b, j);
        if (i != 0) {
            mab mabVar = pj2Var.r;
            dg6Var.d = mabVar.c;
            dg6Var.e = mabVar.d;
            dg6Var.f = j2;
            dg6Var.g = mabVar.b;
        }
        this.h.v(new eg6(dg6Var), pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, i);
    }

    @Override // x0a
    public final int a() {
        if (this.N) {
            return 2;
        }
        return this.O ? 4 : 0;
    }

    @Override // kg6
    public final void b() {
        v0a v0aVar = this.y;
        v0aVar.G(true);
        ut3 ut3Var = v0aVar.h;
        if (ut3Var != null) {
            ut3Var.c(v0aVar.e);
            v0aVar.h = null;
            v0aVar.g = null;
        }
        for (v0a v0aVar2 : this.E) {
            v0aVar2.G(true);
            ut3 ut3Var2 = v0aVar2.h;
            if (ut3Var2 != null) {
                ut3Var2.c(v0aVar2.e);
                v0aVar2.h = null;
                v0aVar2.g = null;
            }
        }
        for (wc3 wc3Var : this.e.h) {
            x41 x41Var = wc3Var.a;
            if (x41Var != null) {
                x41Var.a.release();
            }
        }
        m83 m83Var = this.I;
        if (m83Var != null) {
            synchronized (m83Var) {
                go8 go8Var = (go8) m83Var.E.remove(this);
                if (go8Var != null) {
                    v0a v0aVar3 = go8Var.a;
                    v0aVar3.G(true);
                    ut3 ut3Var3 = v0aVar3.h;
                    if (ut3Var3 != null) {
                        ut3Var3.c(null);
                        v0aVar3.h = null;
                        v0aVar3.g = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // gg6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hg6 d2(jg6 jg6Var, long j, long j2, IOException iOException, int i) {
        egf egfVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        hg6 hg6Var;
        boolean a;
        pj2 pj2Var = (pj2) jg6Var;
        mab mabVar = pj2Var.r;
        ur4 ur4Var = pj2Var.d;
        long j4 = pj2Var.h;
        long j5 = mabVar.b;
        boolean z5 = pj2Var instanceof yh0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && x(size)) ? false : true;
        dg6 dg6Var = new dg6(pj2Var.a, pj2Var.b, j);
        mab mabVar2 = pj2Var.r;
        dg6Var.d = mabVar2.c;
        dg6Var.e = mabVar2.d;
        dg6Var.f = j2;
        dg6Var.g = j5;
        eg6 eg6Var = new eg6(dg6Var);
        wkc.i0(j4);
        wkc.i0(pj2Var.n);
        qd qdVar = new qd(iOException, i, (byte) 8);
        yc3 yc3Var = this.e;
        wc3[] wc3VarArr = yc3Var.h;
        uga ugaVar = yc3Var.b;
        egf egfVar2 = this.n;
        if (z6) {
            go8 go8Var = yc3Var.g;
            if (go8Var != null) {
                long j6 = go8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                ho8 ho8Var = go8Var.e;
                if (ho8Var.f.d) {
                    if (!ho8Var.n) {
                        if (z7) {
                            if (ho8Var.h) {
                                ho8Var.n = true;
                                ho8Var.h = false;
                                r83 r83Var = (r83) ho8Var.b.a;
                                r83Var.I.removeCallbacks(r83Var.x);
                                r83Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    egfVar = egfVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            hg6Var = j37.y;
                            if (z2) {
                                p5f.p(v(size) == pj2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.J = this.K;
                                }
                            }
                            if (hg6Var == null) {
                                egfVar.getClass();
                                long v3 = egf.v3(qdVar);
                                hg6Var = v3 != -9223372036854775807L ? new hg6(0, v3) : j37.E;
                            }
                            hg6 hg6Var2 = hg6Var;
                            a = hg6Var2.a();
                            this.h.r(eg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a);
                            if (!a) {
                                this.G = null;
                                egfVar.getClass();
                                this.f.o(this);
                            }
                            return hg6Var2;
                        }
                        ood.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    hg6Var = null;
                    if (hg6Var == null) {
                    }
                    hg6 hg6Var22 = hg6Var;
                    a = hg6Var22.a();
                    this.h.r(eg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return hg6Var22;
                }
            }
            if (!yc3Var.j.d && (pj2Var instanceof bs6) && (iOException instanceof ao5) && ((ao5) iOException).c == 404) {
                wc3 wc3Var = wc3VarArr[yc3Var.i.e(pj2Var.d)];
                long c = wc3Var.c();
                if (c != -1 && c != 0) {
                    s83 s83Var = wc3Var.d;
                    s83Var.getClass();
                    if (((bs6) pj2Var).b() > ((s83Var.U() + wc3Var.f) + c) - 1) {
                        yc3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        egfVar = egfVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        hg6Var = null;
                        if (hg6Var == null) {
                        }
                        hg6 hg6Var222 = hg6Var;
                        a = hg6Var222.a();
                        this.h.r(eg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return hg6Var222;
                    }
                }
            }
            wc3 wc3Var2 = wc3VarArr[yc3Var.i.e(ur4Var)];
            ak9 ak9Var = wc3Var2.b;
            fi0 fi0Var = wc3Var2.c;
            fi0 a0 = ugaVar.a0(ak9Var.b);
            if (a0 == null || fi0Var.equals(a0)) {
                n94 n94Var = yc3Var.i;
                cu5 cu5Var = wc3Var2.b.b;
                egfVar = egfVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = n94Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (n94Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < cu5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((fi0) cu5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList e = ugaVar.e(cu5Var);
                for (int i5 = 0; i5 < e.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((fi0) e.get(i5)).c));
                }
                bg6 bg6Var = new bg6(false, size2, size2 - hashSet2.size(), length, i2);
                if (bg6Var.a(2) || bg6Var.a(1)) {
                    egfVar.getClass();
                    cg6 t3 = egf.t3(bg6Var, qdVar);
                    if (t3 != null) {
                        long j7 = t3.b;
                        byte b = t3.a;
                        if (bg6Var.a(b)) {
                            if (b == 2) {
                                n94 n94Var2 = yc3Var.i;
                                z4 = n94Var2.p(n94Var2.e(ur4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = fi0Var.b;
                                    HashMap hashMap = (HashMap) ugaVar.b;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = wkc.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = fi0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) ugaVar.c;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = wkc.a;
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
                            hg6Var = null;
                            if (hg6Var == null) {
                            }
                            hg6 hg6Var2222 = hg6Var;
                            a = hg6Var2222.a();
                            this.h.r(eg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return hg6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            egfVar = egfVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            hg6Var = null;
            if (hg6Var == null) {
            }
            hg6 hg6Var22222 = hg6Var;
            a = hg6Var22222.a();
            this.h.r(eg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a);
            if (!a) {
            }
            return hg6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        egfVar = egfVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        hg6Var = null;
        if (hg6Var == null) {
        }
        hg6 hg6Var222222 = hg6Var;
        a = hg6Var222222.a();
        this.h.r(eg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n, iOException, !a);
        if (!a) {
        }
        return hg6Var222222;
    }

    @Override // iga
    public final boolean e() {
        return this.r.c0();
    }

    @Override // x0a
    public final void f() {
        j37 j37Var = this.r;
        j37Var.f();
        this.y.C();
        if (j37Var.c0()) {
            return;
        }
        yc3 yc3Var = this.e;
        si0 si0Var = yc3Var.l;
        if (si0Var != null) {
            throw si0Var;
        }
        yc3Var.a.f();
    }

    @Override // gg6
    public final void f0(jg6 jg6Var, long j, long j2) {
        pj2 pj2Var = (pj2) jg6Var;
        this.G = null;
        yc3 yc3Var = this.e;
        wc3[] wc3VarArr = yc3Var.h;
        if (pj2Var instanceof ev5) {
            int e = yc3Var.i.e(((ev5) pj2Var).d);
            wc3 wc3Var = wc3VarArr[e];
            if (wc3Var.d == null) {
                x41 x41Var = wc3Var.a;
                x41Var.getClass();
                qj2 a = x41Var.a();
                if (a != null) {
                    ak9 ak9Var = wc3Var.b;
                    wc3VarArr[e] = new wc3(wc3Var.e, ak9Var, wc3Var.c, wc3Var.a, wc3Var.f, new xi2(a, ak9Var.c, (byte) 1));
                }
            }
        }
        go8 go8Var = yc3Var.g;
        if (go8Var != null) {
            long j3 = go8Var.d;
            if (j3 == -9223372036854775807L || pj2Var.n > j3) {
                go8Var.d = pj2Var.n;
            }
            go8Var.e.h = true;
        }
        dg6 dg6Var = new dg6(pj2Var.a, pj2Var.b, j);
        mab mabVar = pj2Var.r;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        this.n.getClass();
        this.h.q(eg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        this.f.o(this);
    }

    @Override // iga
    public final long g() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return w().n;
    }

    @Override // gg6
    public final void h(jg6 jg6Var, long j, long j2, boolean z) {
        pj2 pj2Var = (pj2) jg6Var;
        this.G = null;
        this.M = null;
        dg6 dg6Var = new dg6(pj2Var.a, pj2Var.b, j);
        mab mabVar = pj2Var.r;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        this.n.getClass();
        this.h.o(eg6Var, pj2Var.c, this.a, pj2Var.d, pj2Var.e, pj2Var.f, pj2Var.h, pj2Var.n);
        if (z) {
            return;
        }
        if (y()) {
            this.y.G(false);
            for (v0a v0aVar : this.E) {
                v0aVar.G(false);
            }
        } else if (pj2Var instanceof yh0) {
            ArrayList arrayList = this.w;
            v(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.J = this.K;
            }
        }
        this.f.o(this);
    }

    @Override // x0a
    public final boolean j() {
        return !y() && this.y.A(this.S);
    }

    @Override // x0a
    public final int n(long j) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        v0a v0aVar = this.y;
        int x = v0aVar.x(j, z2);
        yh0 yh0Var = this.M;
        if (yh0Var != null) {
            x = Math.min(x, yh0Var.e(0) - v0aVar.v());
        }
        v0aVar.L(x);
        A();
        return x;
    }

    @Override // x0a
    public final int o(dq4 dq4Var, bc3 bc3Var, int i) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return -3;
        }
        yh0 yh0Var = this.M;
        v0a v0aVar = this.y;
        if (yh0Var != null && yh0Var.e(0) <= v0aVar.v()) {
            return -3;
        }
        A();
        return v0aVar.F(dq4Var, bc3Var, i, this.S);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // iga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(sg6 sg6Var) {
        long j;
        List list;
        w41 w41Var;
        long j2;
        boolean z;
        wc3[] wc3VarArr;
        long j3;
        j37 j37Var;
        w41 w41Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object yx2Var;
        ua9 ua9Var;
        long j7;
        boolean z3;
        boolean z4;
        pj2 pj2Var;
        boolean z5;
        long j8;
        if (this.S) {
            return false;
        }
        j37 j37Var2 = this.r;
        if (j37Var2.c0() || j37Var2.X()) {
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
        yc3 yc3Var = this.e;
        si0 si0Var = yc3Var.l;
        w41 w41Var3 = this.s;
        if (si0Var == null) {
            w41Var = w41Var3;
            long j9 = sg6Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = y;
            long T = wkc.T(yc3Var.j.b(yc3Var.k).b) + wkc.T(yc3Var.j.a) + j;
            go8 go8Var = yc3Var.g;
            if (go8Var != null) {
                ho8 ho8Var = go8Var.e;
                i83 i83Var = ho8Var.f;
                oo6 oo6Var = ho8Var.b;
                if (!i83Var.d) {
                    z3 = false;
                } else if (ho8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = ho8Var.e.ceilingEntry(Long.valueOf(i83Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        r83 r83Var = (r83) oo6Var.a;
                        long j11 = r83Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            r83Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && ho8Var.h) {
                        ho8Var.n = true;
                        ho8Var.h = false;
                        r83 r83Var2 = (r83) oo6Var.a;
                        r83Var2.I.removeCallbacks(r83Var2.x);
                        r83Var2.D();
                    }
                }
            }
            long T2 = wkc.T(wkc.E(yc3Var.f));
            i83 i83Var2 = yc3Var.j;
            long j12 = i83Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - wkc.T(j12 + i83Var2.b(yc3Var.k).b);
            bs6 bs6Var = list3.isEmpty() ? null : (bs6) nq1.o(1, list3);
            int length = yc3Var.i.length();
            cs6[] cs6VarArr = new cs6[length];
            int i = 0;
            while (true) {
                wc3VarArr = yc3Var.h;
                if (i >= length) {
                    break;
                }
                wc3 wc3Var = wc3VarArr[i];
                s83 s83Var = wc3Var.d;
                long j13 = T3;
                long j14 = wc3Var.f;
                long j15 = wc3Var.e;
                egf egfVar = cs6.z;
                if (s83Var == null) {
                    cs6VarArr[i] = egfVar;
                } else {
                    s83Var.getClass();
                    long r = s83Var.r(j15, T2) + j14;
                    long b = wc3Var.b(T2);
                    if (bs6Var != null) {
                        j7 = bs6Var.b();
                    } else {
                        s83 s83Var2 = wc3Var.d;
                        s83Var2.getClass();
                        j7 = wkc.j(s83Var2.I(j, j15) + j14, r, b);
                    }
                    long j16 = j7;
                    if (j16 < r) {
                        cs6VarArr[i] = egfVar;
                    } else {
                        cs6VarArr[i] = new xc3(yc3Var.b(i), j16, b);
                    }
                }
                i++;
                T3 = j13;
            }
            long j17 = T3;
            long j18 = 0;
            if (!yc3Var.j.d || wc3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = wc3VarArr[0].d(wc3VarArr[0].b(T2));
                i83 i83Var3 = yc3Var.j;
                long j19 = i83Var3.a;
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - wkc.T(j19 + i83Var3.b(yc3Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            j37Var = j37Var2;
            w41Var2 = w41Var;
            long j20 = j18;
            yc3Var.i.b(j9, j10, j3, list3, cs6VarArr);
            int d2 = yc3Var.i.d();
            SystemClock.elapsedRealtime();
            wc3 b2 = yc3Var.b(d2);
            long j21 = b2.e;
            long j22 = b2.f;
            s83 s83Var3 = b2.d;
            fi0 fi0Var = b2.c;
            x41 x41Var = b2.a;
            ak9 ak9Var = b2.b;
            if (x41Var != null) {
                ua9 ua9Var2 = x41Var.r == null ? ak9Var.e : null;
                if (s83Var3 == null) {
                    list2 = list3;
                    ua9Var = ak9Var.c();
                } else {
                    list2 = list3;
                    ua9Var = null;
                }
                if (ua9Var2 != null || ua9Var != null) {
                    q93 q93Var = yc3Var.e;
                    ur4 n = yc3Var.i.n();
                    int o = yc3Var.i.o();
                    Object r2 = yc3Var.i.r();
                    if (ua9Var2 != null) {
                        ua9 a = ua9Var2.a(ua9Var, fi0Var.a);
                        if (a != null) {
                            ua9Var2 = a;
                        }
                    } else {
                        ua9Var.getClass();
                        ua9Var2 = ua9Var;
                    }
                    w41Var2.c = new ev5(q93Var, iqe.a(ak9Var, fi0Var.a, ua9Var2, 0), n, o, r2, b2.a);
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
                                    boolean z6 = pj2Var instanceof yh0;
                                    jj2 jj2Var = this.F;
                                    if (z6) {
                                        yh0 yh0Var = (yh0) pj2Var;
                                        if (z) {
                                            long j24 = yh0Var.h;
                                            long j25 = this.J;
                                            if (j24 < j25) {
                                                this.y.t = j25;
                                                for (v0a v0aVar : this.E) {
                                                    v0aVar.t = this.J;
                                                }
                                                this.O = this.N;
                                            }
                                            this.N = false;
                                            this.J = j2;
                                        }
                                        yh0Var.y = jj2Var;
                                        v0a[] v0aVarArr = (v0a[]) jj2Var.c;
                                        int[] iArr = new int[v0aVarArr.length];
                                        for (int i2 = 0; i2 < v0aVarArr.length; i2++) {
                                            iArr[i2] = v0aVarArr[i2].z();
                                        }
                                        yh0Var.E = iArr;
                                        this.w.add(yh0Var);
                                    } else if (pj2Var instanceof ev5) {
                                        ((ev5) pj2Var).w = jj2Var;
                                    }
                                    j37Var.y0(pj2Var, this, this.n.u3(pj2Var.c));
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
            i83 i83Var4 = yc3Var.j;
            boolean z7 = i83Var4.d && yc3Var.k == i83Var4.l.size() + (-1);
            boolean z8 = (z7 && j21 == -9223372036854775807L) ? false : true;
            if (b2.c() == j20) {
                w41Var2.b = z8;
            } else {
                s83Var3.getClass();
                boolean z9 = z8;
                long r3 = s83Var3.r(j21, T2) + j22;
                long b3 = b2.b(T2);
                if (z7) {
                    long d3 = b2.d(b3);
                    z2 = z9 & ((d3 - b2.e(b3)) + d3 >= j21);
                } else {
                    z2 = z9;
                }
                if (bs6Var != null) {
                    j5 = bs6Var.b();
                    j4 = b3;
                } else {
                    s83Var3.getClass();
                    j4 = b3;
                    j5 = wkc.j(s83Var3.I(j, j21) + j22, r3, j4);
                }
                long j26 = j5;
                if (j26 < r3) {
                    yc3Var.l = new si0();
                } else {
                    if (j26 <= j4) {
                        long j27 = j;
                        if (!yc3Var.m || j26 < j4) {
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
                                q93 q93Var2 = yc3Var.e;
                                int i3 = yc3Var.d;
                                ur4 n2 = yc3Var.i.n();
                                int o2 = yc3Var.i.o();
                                Object r4 = yc3Var.i.r();
                                long e = b2.e(j26);
                                s83Var3.getClass();
                                ua9 v = s83Var3.v(j26 - j22);
                                if (x41Var == null) {
                                    yx2Var = new yua(q93Var2, iqe.a(ak9Var, fi0Var.a, v, b2.f(j26, j17) ? 0 : 8), n2, o2, r4, e, b2.d(j26), j26, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        s83Var3.getClass();
                                        ua9 a2 = v.a(s83Var3.v((j26 + i4) - j22), fi0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        v = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    yx2Var = new yx2(q93Var2, iqe.a(ak9Var, fi0Var.a, v, b2.f(j30, j17) ? 0 : 8), n2, o2, r4, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, gm7.k(n2.t) ? e : -ak9Var.c, b2.a);
                                }
                                w41Var2.c = yx2Var;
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
        j37Var = j37Var2;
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

    @Override // iga
    public final long t() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.J;
        }
        long j = this.K;
        yh0 w = w();
        if (!w.d()) {
            ArrayList arrayList = this.w;
            w = arrayList.size() > 1 ? (yh0) k10.g(2, arrayList) : null;
        }
        if (w != null) {
            j = Math.max(j, w.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // iga
    public final void u(long j) {
        boolean z;
        j37 j37Var = this.r;
        if (j37Var.X() || y()) {
            return;
        }
        boolean c0 = j37Var.c0();
        List list = this.x;
        yc3 yc3Var = this.e;
        ArrayList arrayList = this.w;
        if (c0) {
            pj2 pj2Var = this.G;
            pj2Var.getClass();
            boolean z2 = pj2Var instanceof yh0;
            if (z2 && x(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.R;
            if (j2 == Long.MIN_VALUE || pj2Var.h < j2) {
                if (!(yc3Var.l == null ? yc3Var.i.g(j, pj2Var, list) : false)) {
                    return;
                }
            }
            j37Var.u();
            if (z2) {
                this.M = (yh0) pj2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (yc3Var.l != null || yc3Var.i.length() < 2) ? list.size() : yc3Var.i.k(j, list));
        if (this.R != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((yh0) arrayList.get(min - 1)).h >= this.R) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            p5f.p(!j37Var.c0());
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
                yh0 v = v(min);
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

    public final yh0 v(int i) {
        ArrayList arrayList = this.w;
        yh0 yh0Var = (yh0) arrayList.get(i);
        wkc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(yh0Var.e(0));
        while (true) {
            v0a[] v0aVarArr = this.E;
            if (i2 >= v0aVarArr.length) {
                return yh0Var;
            }
            v0a v0aVar = v0aVarArr[i2];
            i2++;
            v0aVar.o(yh0Var.e(i2));
        }
    }

    public final yh0 w() {
        return (yh0) k10.g(1, this.w);
    }

    public final boolean x(int i) {
        int v;
        yh0 yh0Var = (yh0) this.w.get(i);
        if (this.y.v() > yh0Var.e(0)) {
            return true;
        }
        int i2 = 0;
        do {
            v0a[] v0aVarArr = this.E;
            if (i2 >= v0aVarArr.length) {
                return false;
            }
            v = v0aVarArr[i2].v();
            i2++;
        } while (v <= yh0Var.e(i2));
        return true;
    }

    public final boolean y() {
        return this.J != -9223372036854775807L;
    }

    public final boolean z() {
        return ((!this.N && !this.O) || this.S || this.r.X()) ? false : true;
    }
}
