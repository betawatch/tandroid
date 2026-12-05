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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lj2 implements rz9, cfa, we6, af6 {
    public final pz9[] E;
    public final aj2 F;
    public gj2 G;
    public mr4 H;
    public c83 I;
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
    public final mr4[] c;
    public final boolean[] d;
    public final oc3 e;
    public final c83 f;
    public final xp h;
    public final fff n;
    public final z17 r;
    public final m41 s;
    public final ArrayList w;
    public final List x;
    public final pz9 y;

    public lj2(int i, int[] iArr, mr4[] mr4VarArr, oc3 oc3Var, c83 c83Var, z17 z17Var, long j, st3 st3Var, pt3 pt3Var, fff fffVar, xp xpVar, boolean z, long j2, gg9 gg9Var) {
        this.a = i;
        this.b = iArr;
        this.c = mr4VarArr;
        this.e = oc3Var;
        this.f = c83Var;
        this.h = xpVar;
        this.n = fffVar;
        this.r = gg9Var != null ? new z17((Object) gg9Var, (byte) 5) : new z17("ChunkSampleStream");
        this.s = new m41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new pz9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        pz9[] pz9VarArr = new pz9[i2];
        st3Var.getClass();
        pz9 pz9Var = new pz9(z17Var, st3Var, pt3Var);
        this.y = pz9Var;
        iArr2[0] = i;
        pz9VarArr[0] = pz9Var;
        int i3 = 0;
        while (i3 < length) {
            pz9 pz9Var2 = new pz9(z17Var, null, null);
            this.E[i3] = pz9Var2;
            int i4 = i3 + 1;
            pz9VarArr[i4] = pz9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new aj2((Object) iArr2, (Object) pz9VarArr, (byte) 8);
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
            mr4 mr4Var = oh0Var.d;
            if (!mr4Var.equals(this.H)) {
                this.h.i(this.a, mr4Var, oh0Var.e, oh0Var.f, oh0Var.h);
            }
            this.H = mr4Var;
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

    public final void C(c83 c83Var) {
        this.I = c83Var;
        pz9 pz9Var = this.y;
        pz9Var.l();
        mt3 mt3Var = pz9Var.h;
        if (mt3Var != null) {
            mt3Var.c(pz9Var.e);
            pz9Var.h = null;
            pz9Var.g = null;
        }
        for (pz9 pz9Var2 : this.E) {
            pz9Var2.l();
            mt3 mt3Var2 = pz9Var2.h;
            if (mt3Var2 != null) {
                mt3Var2.c(pz9Var2.e);
                pz9Var2.h = null;
                pz9Var2.g = null;
            }
        }
        this.r.h0(this);
    }

    @Override // we6
    public final void S0(ze6 ze6Var, long j, long j2, int i) {
        gj2 gj2Var = (gj2) ze6Var;
        te6 te6Var = new te6(gj2Var.a, gj2Var.b, j);
        if (i != 0) {
            h9b h9bVar = gj2Var.r;
            te6Var.d = h9bVar.c;
            te6Var.e = h9bVar.d;
            te6Var.f = j2;
            te6Var.g = h9bVar.b;
        }
        this.h.v(new ue6(te6Var), gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, i);
    }

    @Override // rz9
    public final int a() {
        if (this.N) {
            return 2;
        }
        return this.O ? 4 : 0;
    }

    @Override // af6
    public final void b() {
        pz9 pz9Var = this.y;
        pz9Var.G(true);
        mt3 mt3Var = pz9Var.h;
        if (mt3Var != null) {
            mt3Var.c(pz9Var.e);
            pz9Var.h = null;
            pz9Var.g = null;
        }
        for (pz9 pz9Var2 : this.E) {
            pz9Var2.G(true);
            mt3 mt3Var2 = pz9Var2.h;
            if (mt3Var2 != null) {
                mt3Var2.c(pz9Var2.e);
                pz9Var2.h = null;
                pz9Var2.g = null;
            }
        }
        for (mc3 mc3Var : this.e.h) {
            n41 n41Var = mc3Var.a;
            if (n41Var != null) {
                n41Var.a.release();
            }
        }
        c83 c83Var = this.I;
        if (c83Var != null) {
            synchronized (c83Var) {
                sm8 sm8Var = (sm8) c83Var.E.remove(this);
                if (sm8Var != null) {
                    pz9 pz9Var3 = sm8Var.a;
                    pz9Var3.G(true);
                    mt3 mt3Var3 = pz9Var3.h;
                    if (mt3Var3 != null) {
                        mt3Var3.c(null);
                        pz9Var3.h = null;
                        pz9Var3.g = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // we6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xe6 d2(ze6 ze6Var, long j, long j2, IOException iOException, int i) {
        fff fffVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        xe6 xe6Var;
        boolean a;
        gj2 gj2Var = (gj2) ze6Var;
        h9b h9bVar = gj2Var.r;
        mr4 mr4Var = gj2Var.d;
        long j4 = gj2Var.h;
        long j5 = h9bVar.b;
        boolean z5 = gj2Var instanceof oh0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && x(size)) ? false : true;
        te6 te6Var = new te6(gj2Var.a, gj2Var.b, j);
        h9b h9bVar2 = gj2Var.r;
        te6Var.d = h9bVar2.c;
        te6Var.e = h9bVar2.d;
        te6Var.f = j2;
        te6Var.g = j5;
        ue6 ue6Var = new ue6(te6Var);
        wjc.i0(j4);
        wjc.i0(gj2Var.n);
        md mdVar = new md(iOException, i, (byte) 8);
        oc3 oc3Var = this.e;
        mc3[] mc3VarArr = oc3Var.h;
        ofa ofaVar = oc3Var.b;
        fff fffVar2 = this.n;
        if (z6) {
            sm8 sm8Var = oc3Var.g;
            if (sm8Var != null) {
                long j6 = sm8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                tm8 tm8Var = sm8Var.e;
                if (tm8Var.f.d) {
                    if (!tm8Var.n) {
                        if (z7) {
                            if (tm8Var.h) {
                                tm8Var.n = true;
                                tm8Var.h = false;
                                h83 h83Var = (h83) tm8Var.b.a;
                                h83Var.I.removeCallbacks(h83Var.x);
                                h83Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    fffVar = fffVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            xe6Var = z17.y;
                            if (z2) {
                                q4f.p(u(size) == gj2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.J = this.K;
                                }
                            }
                            if (xe6Var == null) {
                                fffVar.getClass();
                                long w3 = fff.w3(mdVar);
                                xe6Var = w3 != -9223372036854775807L ? new xe6(0, w3) : z17.E;
                            }
                            xe6 xe6Var2 = xe6Var;
                            a = xe6Var2.a();
                            this.h.s(ue6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
                            if (!a) {
                                this.G = null;
                                fffVar.getClass();
                                this.f.g(this);
                            }
                            return xe6Var2;
                        }
                        qnd.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    xe6Var = null;
                    if (xe6Var == null) {
                    }
                    xe6 xe6Var22 = xe6Var;
                    a = xe6Var22.a();
                    this.h.s(ue6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return xe6Var22;
                }
            }
            if (!oc3Var.j.d && (gj2Var instanceof qq6) && (iOException instanceof qm5) && ((qm5) iOException).c == 404) {
                mc3 mc3Var = mc3VarArr[oc3Var.i.e(gj2Var.d)];
                long c = mc3Var.c();
                if (c != -1 && c != 0) {
                    i83 i83Var = mc3Var.d;
                    i83Var.getClass();
                    if (((qq6) gj2Var).b() > ((i83Var.S() + mc3Var.f) + c) - 1) {
                        oc3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        fffVar = fffVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        xe6Var = null;
                        if (xe6Var == null) {
                        }
                        xe6 xe6Var222 = xe6Var;
                        a = xe6Var222.a();
                        this.h.s(ue6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return xe6Var222;
                    }
                }
            }
            mc3 mc3Var2 = mc3VarArr[oc3Var.i.e(mr4Var)];
            li9 li9Var = mc3Var2.b;
            vh0 vh0Var = mc3Var2.c;
            vh0 G = ofaVar.G(li9Var.b);
            if (G == null || vh0Var.equals(G)) {
                f94 f94Var = oc3Var.i;
                rs5 rs5Var = mc3Var2.b.b;
                fffVar = fffVar2;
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
                for (int i4 = 0; i4 < rs5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((vh0) rs5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList g = ofaVar.g(rs5Var);
                for (int i5 = 0; i5 < g.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((vh0) g.get(i5)).c));
                }
                re6 re6Var = new re6(false, size2, size2 - hashSet2.size(), length, i2);
                if (re6Var.a(2) || re6Var.a(1)) {
                    fffVar.getClass();
                    se6 u3 = fff.u3(re6Var, mdVar);
                    if (u3 != null) {
                        long j7 = u3.b;
                        byte b = u3.a;
                        if (re6Var.a(b)) {
                            if (b == 2) {
                                f94 f94Var2 = oc3Var.i;
                                z4 = f94Var2.p(f94Var2.e(mr4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = vh0Var.b;
                                    HashMap hashMap = (HashMap) ofaVar.a;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = wjc.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = vh0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) ofaVar.b;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = wjc.a;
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
                            xe6Var = null;
                            if (xe6Var == null) {
                            }
                            xe6 xe6Var2222 = xe6Var;
                            a = xe6Var2222.a();
                            this.h.s(ue6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return xe6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            fffVar = fffVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            xe6Var = null;
            if (xe6Var == null) {
            }
            xe6 xe6Var22222 = xe6Var;
            a = xe6Var22222.a();
            this.h.s(ue6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
            if (!a) {
            }
            return xe6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        fffVar = fffVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        xe6Var = null;
        if (xe6Var == null) {
        }
        xe6 xe6Var222222 = xe6Var;
        a = xe6Var222222.a();
        this.h.s(ue6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
        if (!a) {
        }
        return xe6Var222222;
    }

    @Override // cfa
    public final long e() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return w().n;
    }

    @Override // cfa
    public final boolean f() {
        return this.r.Z();
    }

    @Override // we6
    public final void f0(ze6 ze6Var, long j, long j2) {
        gj2 gj2Var = (gj2) ze6Var;
        this.G = null;
        oc3 oc3Var = this.e;
        mc3[] mc3VarArr = oc3Var.h;
        if (gj2Var instanceof tt5) {
            int e = oc3Var.i.e(((tt5) gj2Var).d);
            mc3 mc3Var = mc3VarArr[e];
            if (mc3Var.d == null) {
                n41 n41Var = mc3Var.a;
                n41Var.getClass();
                hj2 a = n41Var.a();
                if (a != null) {
                    li9 li9Var = mc3Var.b;
                    mc3VarArr[e] = new mc3(mc3Var.e, li9Var, mc3Var.c, mc3Var.a, mc3Var.f, new oi2(a, li9Var.c, (byte) 1));
                }
            }
        }
        sm8 sm8Var = oc3Var.g;
        if (sm8Var != null) {
            long j3 = sm8Var.d;
            if (j3 == -9223372036854775807L || gj2Var.n > j3) {
                sm8Var.d = gj2Var.n;
            }
            sm8Var.e.h = true;
        }
        te6 te6Var = new te6(gj2Var.a, gj2Var.b, j);
        h9b h9bVar = gj2Var.r;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        this.n.getClass();
        this.h.r(ue6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        this.f.g(this);
    }

    @Override // rz9
    public final void g() {
        z17 z17Var = this.r;
        z17Var.g();
        this.y.C();
        if (z17Var.Z()) {
            return;
        }
        oc3 oc3Var = this.e;
        ii0 ii0Var = oc3Var.l;
        if (ii0Var != null) {
            throw ii0Var;
        }
        oc3Var.a.g();
    }

    @Override // rz9
    public final boolean i() {
        return !y() && this.y.A(this.S);
    }

    @Override // rz9
    public final int m(long j) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        pz9 pz9Var = this.y;
        int x = pz9Var.x(j, z2);
        oh0 oh0Var = this.M;
        if (oh0Var != null) {
            x = Math.min(x, oh0Var.d(0) - pz9Var.v());
        }
        pz9Var.L(x);
        A();
        return x;
    }

    @Override // rz9
    public final int p(nm4 nm4Var, rb3 rb3Var, int i) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return -3;
        }
        oh0 oh0Var = this.M;
        pz9 pz9Var = this.y;
        if (oh0Var != null && oh0Var.d(0) <= pz9Var.v()) {
            return -3;
        }
        A();
        return pz9Var.F(nm4Var, rb3Var, i, this.S);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // cfa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(if6 if6Var) {
        long j;
        List list;
        m41 m41Var;
        long j2;
        boolean z;
        mc3[] mc3VarArr;
        long j3;
        z17 z17Var;
        m41 m41Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object ox2Var;
        g99 g99Var;
        long j7;
        boolean z3;
        boolean z4;
        gj2 gj2Var;
        boolean z5;
        long j8;
        if (this.S) {
            return false;
        }
        z17 z17Var2 = this.r;
        if (z17Var2.Z() || z17Var2.V()) {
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
        oc3 oc3Var = this.e;
        ii0 ii0Var = oc3Var.l;
        m41 m41Var3 = this.s;
        if (ii0Var == null) {
            m41Var = m41Var3;
            long j9 = if6Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = y;
            long T = wjc.T(oc3Var.j.b(oc3Var.k).b) + wjc.T(oc3Var.j.a) + j;
            sm8 sm8Var = oc3Var.g;
            if (sm8Var != null) {
                tm8 tm8Var = sm8Var.e;
                y73 y73Var = tm8Var.f;
                ghd ghdVar = tm8Var.b;
                if (!y73Var.d) {
                    z3 = false;
                } else if (tm8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = tm8Var.e.ceilingEntry(Long.valueOf(y73Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        h83 h83Var = (h83) ghdVar.a;
                        long j11 = h83Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            h83Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && tm8Var.h) {
                        tm8Var.n = true;
                        tm8Var.h = false;
                        h83 h83Var2 = (h83) ghdVar.a;
                        h83Var2.I.removeCallbacks(h83Var2.x);
                        h83Var2.D();
                    }
                }
            }
            long T2 = wjc.T(wjc.E(oc3Var.f));
            y73 y73Var2 = oc3Var.j;
            long j12 = y73Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - wjc.T(j12 + y73Var2.b(oc3Var.k).b);
            qq6 qq6Var = list3.isEmpty() ? null : (qq6) cq1.n(1, list3);
            int length = oc3Var.i.length();
            rq6[] rq6VarArr = new rq6[length];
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
                fff fffVar = rq6.z;
                if (i83Var == null) {
                    rq6VarArr[i] = fffVar;
                } else {
                    i83Var.getClass();
                    long l = i83Var.l(j15, T2) + j14;
                    long b = mc3Var.b(T2);
                    if (qq6Var != null) {
                        j7 = qq6Var.b();
                    } else {
                        i83 i83Var2 = mc3Var.d;
                        i83Var2.getClass();
                        j7 = wjc.j(i83Var2.C(j, j15) + j14, l, b);
                    }
                    long j16 = j7;
                    if (j16 < l) {
                        rq6VarArr[i] = fffVar;
                    } else {
                        rq6VarArr[i] = new nc3(oc3Var.b(i), j16, b);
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
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - wjc.T(j19 + y73Var3.b(oc3Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            z17Var = z17Var2;
            m41Var2 = m41Var;
            long j20 = j18;
            oc3Var.i.b(j9, j10, j3, list3, rq6VarArr);
            int d2 = oc3Var.i.d();
            SystemClock.elapsedRealtime();
            mc3 b2 = oc3Var.b(d2);
            long j21 = b2.e;
            long j22 = b2.f;
            i83 i83Var3 = b2.d;
            vh0 vh0Var = b2.c;
            n41 n41Var = b2.a;
            li9 li9Var = b2.b;
            if (n41Var != null) {
                g99 g99Var2 = n41Var.r == null ? li9Var.e : null;
                if (i83Var3 == null) {
                    list2 = list3;
                    g99Var = li9Var.c();
                } else {
                    list2 = list3;
                    g99Var = null;
                }
                if (g99Var2 != null || g99Var != null) {
                    g93 g93Var = oc3Var.e;
                    mr4 n = oc3Var.i.n();
                    int o = oc3Var.i.o();
                    Object r = oc3Var.i.r();
                    if (g99Var2 != null) {
                        g99 a = g99Var2.a(g99Var, vh0Var.a);
                        if (a != null) {
                            g99Var2 = a;
                        }
                    } else {
                        g99Var.getClass();
                        g99Var2 = g99Var;
                    }
                    m41Var2.c = new tt5(g93Var, kpe.a(li9Var, vh0Var.a, g99Var2, 0), n, o, r, b2.a);
                    z4 = m41Var2.b;
                    gj2Var = (gj2) m41Var2.c;
                    m41Var2.c = null;
                    m41Var2.b = false;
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
                                    boolean z6 = gj2Var instanceof oh0;
                                    aj2 aj2Var = this.F;
                                    if (z6) {
                                        oh0 oh0Var = (oh0) gj2Var;
                                        if (z) {
                                            long j24 = oh0Var.h;
                                            long j25 = this.J;
                                            if (j24 < j25) {
                                                this.y.t = j25;
                                                for (pz9 pz9Var : this.E) {
                                                    pz9Var.t = this.J;
                                                }
                                                this.O = this.N;
                                            }
                                            this.N = false;
                                            this.J = j2;
                                        }
                                        oh0Var.y = aj2Var;
                                        pz9[] pz9VarArr = (pz9[]) aj2Var.c;
                                        int[] iArr = new int[pz9VarArr.length];
                                        for (int i2 = 0; i2 < pz9VarArr.length; i2++) {
                                            iArr[i2] = pz9VarArr[i2].z();
                                        }
                                        oh0Var.E = iArr;
                                        this.w.add(oh0Var);
                                    } else if (gj2Var instanceof tt5) {
                                        ((tt5) gj2Var).w = aj2Var;
                                    }
                                    z17Var.y0(gj2Var, this, this.n.v3(gj2Var.c));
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
                m41Var2.b = z8;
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
                if (qq6Var != null) {
                    j5 = qq6Var.b();
                    j4 = b3;
                } else {
                    i83Var3.getClass();
                    j4 = b3;
                    j5 = wjc.j(i83Var3.C(j, j21) + j22, l2, j4);
                }
                long j26 = j5;
                if (j26 < l2) {
                    oc3Var.l = new ii0();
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
                                mr4 n2 = oc3Var.i.n();
                                int o2 = oc3Var.i.o();
                                Object r2 = oc3Var.i.r();
                                long e = b2.e(j26);
                                i83Var3.getClass();
                                g99 v = i83Var3.v(j26 - j22);
                                if (n41Var == null) {
                                    ox2Var = new ota(g93Var2, kpe.a(li9Var, vh0Var.a, v, b2.f(j26, j17) ? 0 : 8), n2, o2, r2, e, b2.d(j26), j26, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        i83Var3.getClass();
                                        g99 a2 = v.a(i83Var3.v((j26 + i4) - j22), vh0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        v = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    ox2Var = new ox2(g93Var2, kpe.a(li9Var, vh0Var.a, v, b2.f(j30, j17) ? 0 : 8), n2, o2, r2, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, uk7.k(n2.t) ? e : -li9Var.c, b2.a);
                                }
                                m41Var2.c = ox2Var;
                            } else {
                                m41Var2.b = true;
                            }
                        }
                    }
                    m41Var2.b = z2;
                }
            }
            z4 = m41Var2.b;
            gj2Var = (gj2) m41Var2.c;
            m41Var2.c = null;
            m41Var2.b = false;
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
        m41Var = m41Var3;
        j2 = -9223372036854775807L;
        z17Var = z17Var2;
        m41Var2 = m41Var;
        z4 = m41Var2.b;
        gj2Var = (gj2) m41Var2.c;
        m41Var2.c = null;
        m41Var2.b = false;
        if (gj2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.J = j8;
        this.S = true;
        return true;
    }

    @Override // cfa
    public final long s() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.J;
        }
        long j = this.K;
        oh0 w = w();
        if (!w.c()) {
            ArrayList arrayList = this.w;
            w = arrayList.size() > 1 ? (oh0) a10.g(2, arrayList) : null;
        }
        if (w != null) {
            j = Math.max(j, w.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // cfa
    public final void t(long j) {
        boolean z;
        z17 z17Var = this.r;
        if (z17Var.V() || y()) {
            return;
        }
        boolean Z = z17Var.Z();
        List list = this.x;
        oc3 oc3Var = this.e;
        ArrayList arrayList = this.w;
        if (Z) {
            gj2 gj2Var = this.G;
            gj2Var.getClass();
            boolean z2 = gj2Var instanceof oh0;
            if (z2 && x(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.R;
            if (j2 == Long.MIN_VALUE || gj2Var.h < j2) {
                if (!(oc3Var.l == null ? oc3Var.i.g(j, gj2Var, list) : false)) {
                    return;
                }
            }
            z17Var.w();
            if (z2) {
                this.M = (oh0) gj2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (oc3Var.l != null || oc3Var.i.length() < 2) ? list.size() : oc3Var.i.k(j, list));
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
            q4f.p(!z17Var.Z());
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
                oh0 u = u(min);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
                this.S = false;
                this.h.B(u.h, this.a, j3);
            }
        }
        if (z) {
            this.J = -9223372036854775807L;
            this.S = true;
        }
    }

    public final oh0 u(int i) {
        ArrayList arrayList = this.w;
        oh0 oh0Var = (oh0) arrayList.get(i);
        wjc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(oh0Var.d(0));
        while (true) {
            pz9[] pz9VarArr = this.E;
            if (i2 >= pz9VarArr.length) {
                return oh0Var;
            }
            pz9 pz9Var = pz9VarArr[i2];
            i2++;
            pz9Var.o(oh0Var.d(i2));
        }
    }

    @Override // we6
    public final void v(ze6 ze6Var, long j, long j2, boolean z) {
        gj2 gj2Var = (gj2) ze6Var;
        this.G = null;
        this.M = null;
        te6 te6Var = new te6(gj2Var.a, gj2Var.b, j);
        h9b h9bVar = gj2Var.r;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        this.n.getClass();
        this.h.p(ue6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (z) {
            return;
        }
        if (y()) {
            this.y.G(false);
            for (pz9 pz9Var : this.E) {
                pz9Var.G(false);
            }
        } else if (gj2Var instanceof oh0) {
            ArrayList arrayList = this.w;
            u(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.J = this.K;
            }
        }
        this.f.g(this);
    }

    public final oh0 w() {
        return (oh0) a10.g(1, this.w);
    }

    public final boolean x(int i) {
        int v;
        oh0 oh0Var = (oh0) this.w.get(i);
        if (this.y.v() > oh0Var.d(0)) {
            return true;
        }
        int i2 = 0;
        do {
            pz9[] pz9VarArr = this.E;
            if (i2 >= pz9VarArr.length) {
                return false;
            }
            v = pz9VarArr[i2].v();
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
