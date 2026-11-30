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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ei2 implements jv9, vaa, pb6, tb6 {
    public final hv9[] E;
    public final th2 F;
    public zh2 G;
    public ip4 H;
    public m63 I;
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
    public final ip4[] c;
    public final boolean[] d;
    public final ya3 e;
    public final m63 f;
    public final kp h;
    public final w9f n;
    public final vy6 r;
    public final o31 s;
    public final ArrayList w;
    public final List x;
    public final hv9 y;

    public ei2(int i, int[] iArr, ip4[] ip4VarArr, ya3 ya3Var, m63 m63Var, vy6 vy6Var, long j, zr3 zr3Var, wr3 wr3Var, w9f w9fVar, kp kpVar, boolean z, long j2, zb9 zb9Var) {
        this.a = i;
        this.b = iArr;
        this.c = ip4VarArr;
        this.e = ya3Var;
        this.f = m63Var;
        this.h = kpVar;
        this.n = w9fVar;
        this.r = zb9Var != null ? new vy6((Object) zb9Var, (byte) 5) : new vy6("ChunkSampleStream");
        this.s = new o31((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new hv9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        hv9[] hv9VarArr = new hv9[i2];
        zr3Var.getClass();
        hv9 hv9Var = new hv9(vy6Var, zr3Var, wr3Var);
        this.y = hv9Var;
        iArr2[0] = i;
        hv9VarArr[0] = hv9Var;
        int i3 = 0;
        while (i3 < length) {
            hv9 hv9Var2 = new hv9(vy6Var, null, null);
            this.E[i3] = hv9Var2;
            int i4 = i3 + 1;
            hv9VarArr[i4] = hv9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new th2(iArr2, hv9VarArr, (byte) 8);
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
            ip4 ip4Var = pg0Var.d;
            if (!ip4Var.equals(this.H)) {
                this.h.i(this.a, ip4Var, pg0Var.e, pg0Var.f, pg0Var.h);
            }
            this.H = ip4Var;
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

    public final void C(m63 m63Var) {
        this.I = m63Var;
        hv9 hv9Var = this.y;
        hv9Var.l();
        tr3 tr3Var = hv9Var.h;
        if (tr3Var != null) {
            tr3Var.c(hv9Var.e);
            hv9Var.h = null;
            hv9Var.g = null;
        }
        for (hv9 hv9Var2 : this.E) {
            hv9Var2.l();
            tr3 tr3Var2 = hv9Var2.h;
            if (tr3Var2 != null) {
                tr3Var2.c(hv9Var2.e);
                hv9Var2.h = null;
                hv9Var2.g = null;
            }
        }
        this.r.g0(this);
    }

    @Override // pb6
    public final void R0(sb6 sb6Var, long j, long j2, int i) {
        zh2 zh2Var = (zh2) sb6Var;
        mb6 mb6Var = new mb6(zh2Var.a, zh2Var.b, j);
        if (i != 0) {
            p4b p4bVar = zh2Var.r;
            mb6Var.d = p4bVar.c;
            mb6Var.e = p4bVar.d;
            mb6Var.f = j2;
            mb6Var.g = p4bVar.b;
        }
        this.h.v(new nb6(mb6Var), zh2Var.c, this.a, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n, i);
    }

    @Override // jv9
    public final int a() {
        if (this.N) {
            return 2;
        }
        return this.O ? 4 : 0;
    }

    @Override // tb6
    public final void b() {
        hv9 hv9Var = this.y;
        hv9Var.G(true);
        tr3 tr3Var = hv9Var.h;
        if (tr3Var != null) {
            tr3Var.c(hv9Var.e);
            hv9Var.h = null;
            hv9Var.g = null;
        }
        for (hv9 hv9Var2 : this.E) {
            hv9Var2.G(true);
            tr3 tr3Var2 = hv9Var2.h;
            if (tr3Var2 != null) {
                tr3Var2.c(hv9Var2.e);
                hv9Var2.h = null;
                hv9Var2.g = null;
            }
        }
        for (wa3 wa3Var : this.e.h) {
            p31 p31Var = wa3Var.a;
            if (p31Var != null) {
                p31Var.a.release();
            }
        }
        m63 m63Var = this.I;
        if (m63Var != null) {
            synchronized (m63Var) {
                hi8 hi8Var = (hi8) m63Var.E.remove(this);
                if (hi8Var != null) {
                    hv9 hv9Var3 = hi8Var.a;
                    hv9Var3.G(true);
                    tr3 tr3Var3 = hv9Var3.h;
                    if (tr3Var3 != null) {
                        tr3Var3.c(null);
                        hv9Var3.h = null;
                        hv9Var3.g = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // pb6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qb6 c2(sb6 sb6Var, long j, long j2, IOException iOException, int i) {
        w9f w9fVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        qb6 qb6Var;
        boolean a;
        zh2 zh2Var = (zh2) sb6Var;
        p4b p4bVar = zh2Var.r;
        ip4 ip4Var = zh2Var.d;
        long j4 = zh2Var.h;
        long j5 = p4bVar.b;
        boolean z5 = zh2Var instanceof pg0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && x(size)) ? false : true;
        mb6 mb6Var = new mb6(zh2Var.a, zh2Var.b, j);
        p4b p4bVar2 = zh2Var.r;
        mb6Var.d = p4bVar2.c;
        mb6Var.e = p4bVar2.d;
        mb6Var.f = j2;
        mb6Var.g = j5;
        nb6 nb6Var = new nb6(mb6Var);
        xec.i0(j4);
        xec.i0(zh2Var.n);
        dd ddVar = new dd(iOException, i, (byte) 8);
        ya3 ya3Var = this.e;
        wa3[] wa3VarArr = ya3Var.h;
        hba hbaVar = ya3Var.b;
        w9f w9fVar2 = this.n;
        if (z6) {
            hi8 hi8Var = ya3Var.g;
            if (hi8Var != null) {
                long j6 = hi8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                ii8 ii8Var = hi8Var.e;
                if (ii8Var.f.d) {
                    if (!ii8Var.n) {
                        if (z7) {
                            if (ii8Var.h) {
                                ii8Var.n = true;
                                ii8Var.h = false;
                                r63 r63Var = (r63) ii8Var.b.a;
                                r63Var.I.removeCallbacks(r63Var.x);
                                r63Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    w9fVar = w9fVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            qb6Var = vy6.y;
                            if (z2) {
                                yye.p(v(size) == zh2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.J = this.K;
                                }
                            }
                            if (qb6Var == null) {
                                w9fVar.getClass();
                                long w3 = w9f.w3(ddVar);
                                qb6Var = w3 != -9223372036854775807L ? new qb6(0, w3) : vy6.E;
                            }
                            qb6 qb6Var2 = qb6Var;
                            a = qb6Var2.a();
                            this.h.r(nb6Var, zh2Var.c, this.a, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n, iOException, !a);
                            if (!a) {
                                this.G = null;
                                w9fVar.getClass();
                                this.f.f(this);
                            }
                            return qb6Var2;
                        }
                        bid.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    qb6Var = null;
                    if (qb6Var == null) {
                    }
                    qb6 qb6Var22 = qb6Var;
                    a = qb6Var22.a();
                    this.h.r(nb6Var, zh2Var.c, this.a, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return qb6Var22;
                }
            }
            if (!ya3Var.j.d && (zh2Var instanceof kn6) && (iOException instanceof mj5) && ((mj5) iOException).c == 404) {
                wa3 wa3Var = wa3VarArr[ya3Var.i.e(zh2Var.d)];
                long c = wa3Var.c();
                if (c != -1 && c != 0) {
                    s63 s63Var = wa3Var.d;
                    s63Var.getClass();
                    if (((kn6) zh2Var).b() > ((s63Var.V() + wa3Var.f) + c) - 1) {
                        ya3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        w9fVar = w9fVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        qb6Var = null;
                        if (qb6Var == null) {
                        }
                        qb6 qb6Var222 = qb6Var;
                        a = qb6Var222.a();
                        this.h.r(nb6Var, zh2Var.c, this.a, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return qb6Var222;
                    }
                }
            }
            wa3 wa3Var2 = wa3VarArr[ya3Var.i.e(ip4Var)];
            ee9 ee9Var = wa3Var2.b;
            xg0 xg0Var = wa3Var2.c;
            xg0 G = hbaVar.G(ee9Var.b);
            if (G == null || xg0Var.equals(G)) {
                n74 n74Var = ya3Var.i;
                op5 op5Var = wa3Var2.b.b;
                w9fVar = w9fVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = n74Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (n74Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < op5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((xg0) op5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList g = hbaVar.g(op5Var);
                for (int i5 = 0; i5 < g.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((xg0) g.get(i5)).c));
                }
                kb6 kb6Var = new kb6(false, size2, size2 - hashSet2.size(), length, i2);
                if (kb6Var.a(2) || kb6Var.a(1)) {
                    w9fVar.getClass();
                    lb6 u3 = w9f.u3(kb6Var, ddVar);
                    if (u3 != null) {
                        long j7 = u3.b;
                        byte b = u3.a;
                        if (kb6Var.a(b)) {
                            if (b == 2) {
                                n74 n74Var2 = ya3Var.i;
                                z4 = n74Var2.p(n74Var2.e(ip4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = xg0Var.b;
                                    HashMap hashMap = (HashMap) hbaVar.a;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = xec.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = xg0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) hbaVar.b;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = xec.a;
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
                            qb6Var = null;
                            if (qb6Var == null) {
                            }
                            qb6 qb6Var2222 = qb6Var;
                            a = qb6Var2222.a();
                            this.h.r(nb6Var, zh2Var.c, this.a, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return qb6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            w9fVar = w9fVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            qb6Var = null;
            if (qb6Var == null) {
            }
            qb6 qb6Var22222 = qb6Var;
            a = qb6Var22222.a();
            this.h.r(nb6Var, zh2Var.c, this.a, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n, iOException, !a);
            if (!a) {
            }
            return qb6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        w9fVar = w9fVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        qb6Var = null;
        if (qb6Var == null) {
        }
        qb6 qb6Var222222 = qb6Var;
        a = qb6Var222222.a();
        this.h.r(nb6Var, zh2Var.c, this.a, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n, iOException, !a);
        if (!a) {
        }
        return qb6Var222222;
    }

    @Override // vaa
    public final boolean e() {
        return this.r.Z();
    }

    @Override // pb6
    public final void f(sb6 sb6Var, long j, long j2, boolean z) {
        zh2 zh2Var = (zh2) sb6Var;
        this.G = null;
        this.M = null;
        mb6 mb6Var = new mb6(zh2Var.a, zh2Var.b, j);
        p4b p4bVar = zh2Var.r;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        this.n.getClass();
        this.h.o(nb6Var, zh2Var.c, this.a, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n);
        if (z) {
            return;
        }
        if (y()) {
            this.y.G(false);
            for (hv9 hv9Var : this.E) {
                hv9Var.G(false);
            }
        } else if (zh2Var instanceof pg0) {
            ArrayList arrayList = this.w;
            v(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.J = this.K;
            }
        }
        this.f.f(this);
    }

    @Override // pb6
    public final void f0(sb6 sb6Var, long j, long j2) {
        zh2 zh2Var = (zh2) sb6Var;
        this.G = null;
        ya3 ya3Var = this.e;
        wa3[] wa3VarArr = ya3Var.h;
        if (zh2Var instanceof qq5) {
            int e = ya3Var.i.e(((qq5) zh2Var).d);
            wa3 wa3Var = wa3VarArr[e];
            if (wa3Var.d == null) {
                p31 p31Var = wa3Var.a;
                p31Var.getClass();
                ai2 a = p31Var.a();
                if (a != null) {
                    ee9 ee9Var = wa3Var.b;
                    wa3VarArr[e] = new wa3(wa3Var.e, ee9Var, wa3Var.c, wa3Var.a, wa3Var.f, new hh2(a, ee9Var.c, (byte) 1));
                }
            }
        }
        hi8 hi8Var = ya3Var.g;
        if (hi8Var != null) {
            long j3 = hi8Var.d;
            if (j3 == -9223372036854775807L || zh2Var.n > j3) {
                hi8Var.d = zh2Var.n;
            }
            hi8Var.e.h = true;
        }
        mb6 mb6Var = new mb6(zh2Var.a, zh2Var.b, j);
        p4b p4bVar = zh2Var.r;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        this.n.getClass();
        this.h.q(nb6Var, zh2Var.c, this.a, zh2Var.d, zh2Var.e, zh2Var.f, zh2Var.h, zh2Var.n);
        this.f.f(this);
    }

    @Override // jv9
    public final void g() {
        vy6 vy6Var = this.r;
        vy6Var.g();
        this.y.C();
        if (vy6Var.Z()) {
            return;
        }
        ya3 ya3Var = this.e;
        kh0 kh0Var = ya3Var.l;
        if (kh0Var != null) {
            throw kh0Var;
        }
        ya3Var.a.g();
    }

    @Override // vaa
    public final long h() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return w().n;
    }

    @Override // jv9
    public final int i(vn4 vn4Var, ba3 ba3Var, int i) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return -3;
        }
        pg0 pg0Var = this.M;
        hv9 hv9Var = this.y;
        if (pg0Var != null && pg0Var.e(0) <= hv9Var.v()) {
            return -3;
        }
        A();
        return hv9Var.F(vn4Var, ba3Var, i, this.S);
    }

    @Override // jv9
    public final boolean k() {
        return !y() && this.y.A(this.S);
    }

    @Override // jv9
    public final int o(long j) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        hv9 hv9Var = this.y;
        int x = hv9Var.x(j, z2);
        pg0 pg0Var = this.M;
        if (pg0Var != null) {
            x = Math.min(x, pg0Var.e(0) - hv9Var.v());
        }
        hv9Var.L(x);
        A();
        return x;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // vaa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(bc6 bc6Var) {
        long j;
        List list;
        o31 o31Var;
        long j2;
        boolean z;
        wa3[] wa3VarArr;
        long j3;
        vy6 vy6Var;
        o31 o31Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object aw2Var;
        v49 v49Var;
        long j7;
        boolean z3;
        boolean z4;
        zh2 zh2Var;
        boolean z5;
        long j8;
        if (this.S) {
            return false;
        }
        vy6 vy6Var2 = this.r;
        if (vy6Var2.Z() || vy6Var2.U()) {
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
        ya3 ya3Var = this.e;
        kh0 kh0Var = ya3Var.l;
        o31 o31Var3 = this.s;
        if (kh0Var == null) {
            o31Var = o31Var3;
            long j9 = bc6Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = y;
            long T = xec.T(ya3Var.j.b(ya3Var.k).b) + xec.T(ya3Var.j.a) + j;
            hi8 hi8Var = ya3Var.g;
            if (hi8Var != null) {
                ii8 ii8Var = hi8Var.e;
                i63 i63Var = ii8Var.f;
                t05 t05Var = ii8Var.b;
                if (!i63Var.d) {
                    z3 = false;
                } else if (ii8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = ii8Var.e.ceilingEntry(Long.valueOf(i63Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        r63 r63Var = (r63) t05Var.a;
                        long j11 = r63Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            r63Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && ii8Var.h) {
                        ii8Var.n = true;
                        ii8Var.h = false;
                        r63 r63Var2 = (r63) t05Var.a;
                        r63Var2.I.removeCallbacks(r63Var2.x);
                        r63Var2.D();
                    }
                }
            }
            long T2 = xec.T(xec.E(ya3Var.f));
            i63 i63Var2 = ya3Var.j;
            long j12 = i63Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - xec.T(j12 + i63Var2.b(ya3Var.k).b);
            kn6 kn6Var = list3.isEmpty() ? null : (kn6) dp1.m(1, list3);
            int length = ya3Var.i.length();
            ln6[] ln6VarArr = new ln6[length];
            int i = 0;
            while (true) {
                wa3VarArr = ya3Var.h;
                if (i >= length) {
                    break;
                }
                wa3 wa3Var = wa3VarArr[i];
                s63 s63Var = wa3Var.d;
                long j13 = T3;
                long j14 = wa3Var.f;
                long j15 = wa3Var.e;
                w9f w9fVar = ln6.z;
                if (s63Var == null) {
                    ln6VarArr[i] = w9fVar;
                } else {
                    s63Var.getClass();
                    long r = s63Var.r(j15, T2) + j14;
                    long b = wa3Var.b(T2);
                    if (kn6Var != null) {
                        j7 = kn6Var.b();
                    } else {
                        s63 s63Var2 = wa3Var.d;
                        s63Var2.getClass();
                        j7 = xec.j(s63Var2.I(j, j15) + j14, r, b);
                    }
                    long j16 = j7;
                    if (j16 < r) {
                        ln6VarArr[i] = w9fVar;
                    } else {
                        ln6VarArr[i] = new xa3(ya3Var.b(i), j16, b);
                    }
                }
                i++;
                T3 = j13;
            }
            long j17 = T3;
            long j18 = 0;
            if (!ya3Var.j.d || wa3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = wa3VarArr[0].d(wa3VarArr[0].b(T2));
                i63 i63Var3 = ya3Var.j;
                long j19 = i63Var3.a;
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - xec.T(j19 + i63Var3.b(ya3Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            vy6Var = vy6Var2;
            o31Var2 = o31Var;
            long j20 = j18;
            ya3Var.i.b(j9, j10, j3, list3, ln6VarArr);
            int d2 = ya3Var.i.d();
            SystemClock.elapsedRealtime();
            wa3 b2 = ya3Var.b(d2);
            long j21 = b2.e;
            long j22 = b2.f;
            s63 s63Var3 = b2.d;
            xg0 xg0Var = b2.c;
            p31 p31Var = b2.a;
            ee9 ee9Var = b2.b;
            if (p31Var != null) {
                v49 v49Var2 = p31Var.r == null ? ee9Var.e : null;
                if (s63Var3 == null) {
                    list2 = list3;
                    v49Var = ee9Var.c();
                } else {
                    list2 = list3;
                    v49Var = null;
                }
                if (v49Var2 != null || v49Var != null) {
                    q73 q73Var = ya3Var.e;
                    ip4 n = ya3Var.i.n();
                    int o = ya3Var.i.o();
                    Object r2 = ya3Var.i.r();
                    if (v49Var2 != null) {
                        v49 a = v49Var2.a(v49Var, xg0Var.a);
                        if (a != null) {
                            v49Var2 = a;
                        }
                    } else {
                        v49Var.getClass();
                        v49Var2 = v49Var;
                    }
                    o31Var2.c = new qq5(q73Var, yie.a(ee9Var, xg0Var.a, v49Var2, 0), n, o, r2, b2.a);
                    z4 = o31Var2.b;
                    zh2Var = (zh2) o31Var2.c;
                    o31Var2.c = null;
                    o31Var2.b = false;
                    if (zh2Var != null) {
                        long j23 = this.R;
                        if (j23 != Long.MIN_VALUE && zh2Var.h >= j23) {
                            z5 = true;
                            if (!z4) {
                                j8 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (zh2Var == null) {
                                        return false;
                                    }
                                    this.G = zh2Var;
                                    boolean z6 = zh2Var instanceof pg0;
                                    th2 th2Var = this.F;
                                    if (z6) {
                                        pg0 pg0Var = (pg0) zh2Var;
                                        if (z) {
                                            long j24 = pg0Var.h;
                                            long j25 = this.J;
                                            if (j24 < j25) {
                                                this.y.t = j25;
                                                for (hv9 hv9Var : this.E) {
                                                    hv9Var.t = this.J;
                                                }
                                                this.O = this.N;
                                            }
                                            this.N = false;
                                            this.J = j2;
                                        }
                                        pg0Var.y = th2Var;
                                        hv9[] hv9VarArr = (hv9[]) th2Var.c;
                                        int[] iArr = new int[hv9VarArr.length];
                                        for (int i2 = 0; i2 < hv9VarArr.length; i2++) {
                                            iArr[i2] = hv9VarArr[i2].z();
                                        }
                                        pg0Var.E = iArr;
                                        this.w.add(pg0Var);
                                    } else if (zh2Var instanceof qq5) {
                                        ((qq5) zh2Var).w = th2Var;
                                    }
                                    vy6Var.w0(zh2Var, this, this.n.v3(zh2Var.c));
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
            i63 i63Var4 = ya3Var.j;
            boolean z7 = i63Var4.d && ya3Var.k == i63Var4.l.size() + (-1);
            boolean z8 = (z7 && j21 == -9223372036854775807L) ? false : true;
            if (b2.c() == j20) {
                o31Var2.b = z8;
            } else {
                s63Var3.getClass();
                boolean z9 = z8;
                long r3 = s63Var3.r(j21, T2) + j22;
                long b3 = b2.b(T2);
                if (z7) {
                    long d3 = b2.d(b3);
                    z2 = z9 & ((d3 - b2.e(b3)) + d3 >= j21);
                } else {
                    z2 = z9;
                }
                if (kn6Var != null) {
                    j5 = kn6Var.b();
                    j4 = b3;
                } else {
                    s63Var3.getClass();
                    j4 = b3;
                    j5 = xec.j(s63Var3.I(j, j21) + j22, r3, j4);
                }
                long j26 = j5;
                if (j26 < r3) {
                    ya3Var.l = new kh0();
                } else {
                    if (j26 <= j4) {
                        long j27 = j;
                        if (!ya3Var.m || j26 < j4) {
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
                                q73 q73Var2 = ya3Var.e;
                                int i3 = ya3Var.d;
                                ip4 n2 = ya3Var.i.n();
                                int o2 = ya3Var.i.o();
                                Object r4 = ya3Var.i.r();
                                long e = b2.e(j26);
                                s63Var3.getClass();
                                v49 z10 = s63Var3.z(j26 - j22);
                                if (p31Var == null) {
                                    aw2Var = new yoa(q73Var2, yie.a(ee9Var, xg0Var.a, z10, b2.f(j26, j17) ? 0 : 8), n2, o2, r4, e, b2.d(j26), j26, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        s63Var3.getClass();
                                        v49 a2 = z10.a(s63Var3.z((j26 + i4) - j22), xg0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        z10 = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    aw2Var = new aw2(q73Var2, yie.a(ee9Var, xg0Var.a, z10, b2.f(j30, j17) ? 0 : 8), n2, o2, r4, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, lh7.k(n2.t) ? e : -ee9Var.c, b2.a);
                                }
                                o31Var2.c = aw2Var;
                            } else {
                                o31Var2.b = true;
                            }
                        }
                    }
                    o31Var2.b = z2;
                }
            }
            z4 = o31Var2.b;
            zh2Var = (zh2) o31Var2.c;
            o31Var2.c = null;
            o31Var2.b = false;
            if (zh2Var != null) {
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
        vy6Var = vy6Var2;
        o31Var2 = o31Var;
        z4 = o31Var2.b;
        zh2Var = (zh2) o31Var2.c;
        o31Var2.c = null;
        o31Var2.b = false;
        if (zh2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.J = j8;
        this.S = true;
        return true;
    }

    @Override // vaa
    public final long t() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.J;
        }
        long j = this.K;
        pg0 w = w();
        if (!w.d()) {
            ArrayList arrayList = this.w;
            w = arrayList.size() > 1 ? (pg0) b00.g(2, arrayList) : null;
        }
        if (w != null) {
            j = Math.max(j, w.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // vaa
    public final void u(long j) {
        boolean z;
        vy6 vy6Var = this.r;
        if (vy6Var.U() || y()) {
            return;
        }
        boolean Z = vy6Var.Z();
        List list = this.x;
        ya3 ya3Var = this.e;
        ArrayList arrayList = this.w;
        if (Z) {
            zh2 zh2Var = this.G;
            zh2Var.getClass();
            boolean z2 = zh2Var instanceof pg0;
            if (z2 && x(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.R;
            if (j2 == Long.MIN_VALUE || zh2Var.h < j2) {
                if (!(ya3Var.l == null ? ya3Var.i.g(j, zh2Var, list) : false)) {
                    return;
                }
            }
            vy6Var.u();
            if (z2) {
                this.M = (pg0) zh2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (ya3Var.l != null || ya3Var.i.length() < 2) ? list.size() : ya3Var.i.k(j, list));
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
            yye.p(!vy6Var.Z());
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
                pg0 v = v(min);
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

    public final pg0 v(int i) {
        ArrayList arrayList = this.w;
        pg0 pg0Var = (pg0) arrayList.get(i);
        xec.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(pg0Var.e(0));
        while (true) {
            hv9[] hv9VarArr = this.E;
            if (i2 >= hv9VarArr.length) {
                return pg0Var;
            }
            hv9 hv9Var = hv9VarArr[i2];
            i2++;
            hv9Var.o(pg0Var.e(i2));
        }
    }

    public final pg0 w() {
        return (pg0) b00.g(1, this.w);
    }

    public final boolean x(int i) {
        int v;
        pg0 pg0Var = (pg0) this.w.get(i);
        if (this.y.v() > pg0Var.e(0)) {
            return true;
        }
        int i2 = 0;
        do {
            hv9[] hv9VarArr = this.E;
            if (i2 >= hv9VarArr.length) {
                return false;
            }
            v = hv9VarArr[i2].v();
            i2++;
        } while (v <= pg0Var.e(i2));
        return true;
    }

    public final boolean y() {
        return this.J != -9223372036854775807L;
    }

    public final boolean z() {
        return ((!this.N && !this.O) || this.S || this.r.U()) ? false : true;
    }
}
