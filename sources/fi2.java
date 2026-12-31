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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fi2 implements ax9, bca, wd6, ae6 {
    public final yw9[] H;
    public final e17 I;
    public ai2 J;
    public qq4 K;
    public p63 L;
    public long M;
    public long N;
    public int O;
    public ji0 P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public long U;
    public boolean V;
    public final int a;
    public final int[] b;
    public final qq4[] c;
    public final boolean[] d;
    public final kb3 e;
    public final p63 f;
    public final yq h;
    public final rfi n;
    public final f17 r;
    public final t41 s;
    public final ArrayList w;
    public final List x;
    public final yw9 y;

    public fi2(int i, int[] iArr, qq4[] qq4VarArr, kb3 kb3Var, p63 p63Var, oh2 oh2Var, long j, pt3 pt3Var, mt3 mt3Var, rfi rfiVar, yq yqVar, boolean z, long j2, ee9 ee9Var) {
        this.a = i;
        this.b = iArr;
        this.c = qq4VarArr;
        this.e = kb3Var;
        this.f = p63Var;
        this.h = yqVar;
        this.n = rfiVar;
        this.r = ee9Var != null ? new f17((Object) ee9Var, (byte) 5) : new f17("ChunkSampleStream");
        this.s = new t41((byte) 3);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new yw9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        yw9[] yw9VarArr = new yw9[i2];
        pt3Var.getClass();
        yw9 yw9Var = new yw9(oh2Var, pt3Var, mt3Var);
        this.y = yw9Var;
        iArr2[0] = i;
        yw9VarArr[0] = yw9Var;
        int i3 = 0;
        while (i3 < length) {
            yw9 yw9Var2 = new yw9(oh2Var, null, null);
            this.H[i3] = yw9Var2;
            int i4 = i3 + 1;
            yw9VarArr[i4] = yw9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new e17(iArr2, yw9VarArr, (byte) 7);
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

    @Override // wd6
    public final void A(zd6 zd6Var, long j, long j2) {
        ai2 ai2Var = (ai2) zd6Var;
        this.J = null;
        kb3 kb3Var = this.e;
        ib3[] ib3VarArr = kb3Var.h;
        byte b = 1;
        if (ai2Var instanceof zs5) {
            int e = kb3Var.i.e(((zs5) ai2Var).d);
            ib3 ib3Var = ib3VarArr[e];
            if (ib3Var.d == null) {
                u41 u41Var = ib3Var.a;
                u41Var.getClass();
                bi2 a = u41Var.a();
                if (a != null) {
                    ig9 ig9Var = ib3Var.b;
                    ib3VarArr[e] = new ib3(ib3Var.e, ig9Var, ib3Var.c, ib3Var.a, ib3Var.f, new hh2(a, ig9Var.c, b));
                }
            }
        }
        pl8 pl8Var = kb3Var.g;
        if (pl8Var != null) {
            long j3 = pl8Var.d;
            if (j3 == -9223372036854775807L || ai2Var.n > j3) {
                pl8Var.d = ai2Var.n;
            }
            pl8Var.e.h = true;
        }
        td6 td6Var = new td6(ai2Var.a, ai2Var.b, j);
        w4b w4bVar = ai2Var.r;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        this.n.getClass();
        this.h.s(ud6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        this.f.r(this);
    }

    public final boolean B() {
        return ((!this.Q && !this.R) || this.V || this.r.O()) ? false : true;
    }

    public final void C() {
        int D = D(this.y.v(), this.O - 1);
        while (true) {
            int i = this.O;
            if (i > D) {
                return;
            }
            this.O = i + 1;
            ji0 ji0Var = (ji0) this.w.get(i);
            qq4 qq4Var = ji0Var.d;
            if (!qq4Var.equals(this.K)) {
                this.h.j(this.a, qq4Var, ji0Var.e, ji0Var.f, ji0Var.h);
            }
            this.K = qq4Var;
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
        } while (((ji0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void E(p63 p63Var) {
        this.L = p63Var;
        yw9 yw9Var = this.y;
        yw9Var.l();
        jt3 jt3Var = yw9Var.h;
        if (jt3Var != null) {
            jt3Var.c(yw9Var.e);
            yw9Var.h = null;
            yw9Var.g = null;
        }
        for (yw9 yw9Var2 : this.H) {
            yw9Var2.l();
            jt3 jt3Var2 = yw9Var2.h;
            if (jt3Var2 != null) {
                jt3Var2.c(yw9Var2.e);
                yw9Var2.h = null;
                yw9Var2.g = null;
            }
        }
        this.r.f0(this);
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
                for (yw9 yw9Var : this.H) {
                    yw9Var.K(j);
                }
                if (z) {
                    return;
                }
                this.V = false;
                this.f.r(this);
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

    @Override // wd6
    public final void Q(zd6 zd6Var, long j, long j2, int i) {
        ai2 ai2Var = (ai2) zd6Var;
        td6 td6Var = new td6(ai2Var.a, ai2Var.b, j);
        if (i != 0) {
            w4b w4bVar = ai2Var.r;
            td6Var.d = w4bVar.c;
            td6Var.e = w4bVar.d;
            td6Var.f = j2;
            td6Var.g = w4bVar.b;
        }
        this.h.w(new ud6(td6Var), ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, i);
    }

    @Override // ax9
    public final int a() {
        if (this.Q) {
            return 2;
        }
        return this.R ? 4 : 0;
    }

    @Override // ax9
    public final void c() {
        f17 f17Var = this.r;
        f17Var.c();
        this.y.C();
        if (f17Var.R()) {
            return;
        }
        kb3 kb3Var = this.e;
        dj0 dj0Var = kb3Var.l;
        if (dj0Var != null) {
            throw dj0Var;
        }
        kb3Var.a.c();
    }

    @Override // bca
    public final boolean d() {
        return this.r.R();
    }

    @Override // ae6
    public final void e() {
        yw9 yw9Var = this.y;
        yw9Var.G(true);
        jt3 jt3Var = yw9Var.h;
        if (jt3Var != null) {
            jt3Var.c(yw9Var.e);
            yw9Var.h = null;
            yw9Var.g = null;
        }
        for (yw9 yw9Var2 : this.H) {
            yw9Var2.G(true);
            jt3 jt3Var2 = yw9Var2.h;
            if (jt3Var2 != null) {
                jt3Var2.c(yw9Var2.e);
                yw9Var2.h = null;
                yw9Var2.g = null;
            }
        }
        for (ib3 ib3Var : this.e.h) {
            u41 u41Var = ib3Var.a;
            if (u41Var != null) {
                u41Var.a.release();
            }
        }
        p63 p63Var = this.L;
        if (p63Var != null) {
            synchronized (p63Var) {
                pl8 pl8Var = (pl8) p63Var.H.remove(this);
                if (pl8Var != null) {
                    yw9 yw9Var3 = pl8Var.a;
                    yw9Var3.G(true);
                    jt3 jt3Var3 = yw9Var3.h;
                    if (jt3Var3 != null) {
                        jt3Var3.c(null);
                        yw9Var3.h = null;
                        yw9Var3.g = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // wd6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xd6 g0(zd6 zd6Var, long j, long j2, IOException iOException, int i) {
        rfi rfiVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        xd6 xd6Var;
        boolean a;
        ai2 ai2Var = (ai2) zd6Var;
        w4b w4bVar = ai2Var.r;
        qq4 qq4Var = ai2Var.d;
        long j4 = ai2Var.h;
        long j5 = w4bVar.b;
        boolean z5 = ai2Var instanceof ji0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && y(size)) ? false : true;
        td6 td6Var = new td6(ai2Var.a, ai2Var.b, j);
        w4b w4bVar2 = ai2Var.r;
        td6Var.d = w4bVar2.c;
        td6Var.e = w4bVar2.d;
        td6Var.f = j2;
        td6Var.g = j5;
        ud6 ud6Var = new ud6(td6Var);
        pjf.n0(j4);
        pjf.n0(ai2Var.n);
        pe peVar = new pe((Object) iOException, i, (byte) 8);
        kb3 kb3Var = this.e;
        ib3[] ib3VarArr = kb3Var.h;
        sca scaVar = kb3Var.b;
        rfi rfiVar2 = this.n;
        if (z6) {
            pl8 pl8Var = kb3Var.g;
            if (pl8Var != null) {
                long j6 = pl8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                ql8 ql8Var = pl8Var.e;
                if (ql8Var.f.d) {
                    if (!ql8Var.n) {
                        if (z7) {
                            if (ql8Var.h) {
                                ql8Var.n = true;
                                ql8Var.h = false;
                                u63 u63Var = (u63) ql8Var.b.b;
                                u63Var.I.removeCallbacks(u63Var.x);
                                u63Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    rfiVar = rfiVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            xd6Var = f17.y;
                            if (z2) {
                                a7i.q(r(size) == ai2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.M = this.N;
                                }
                            }
                            if (xd6Var == null) {
                                rfiVar.getClass();
                                long f = rfi.f(peVar);
                                xd6Var = f != -9223372036854775807L ? new xd6(0, f) : f17.H;
                            }
                            xd6 xd6Var2 = xd6Var;
                            a = xd6Var2.a();
                            this.h.t(ud6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a);
                            if (!a) {
                                this.J = null;
                                rfiVar.getClass();
                                this.f.r(this);
                            }
                            return xd6Var2;
                        }
                        log.g("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    xd6Var = null;
                    if (xd6Var == null) {
                    }
                    xd6 xd6Var22 = xd6Var;
                    a = xd6Var22.a();
                    this.h.t(ud6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return xd6Var22;
                }
            }
            if (!kb3Var.j.d && (ai2Var instanceof kq6) && (iOException instanceof yl5) && ((yl5) iOException).c == 404) {
                ib3 ib3Var = ib3VarArr[kb3Var.i.e(ai2Var.d)];
                long c = ib3Var.c();
                if (c != -1 && c != 0) {
                    v63 v63Var = ib3Var.d;
                    v63Var.getClass();
                    if (((kq6) ai2Var).c() > ((v63Var.g0() + ib3Var.f) + c) - 1) {
                        kb3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        rfiVar = rfiVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        xd6Var = null;
                        if (xd6Var == null) {
                        }
                        xd6 xd6Var222 = xd6Var;
                        a = xd6Var222.a();
                        this.h.t(ud6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return xd6Var222;
                    }
                }
            }
            ib3 ib3Var2 = ib3VarArr[kb3Var.i.e(qq4Var)];
            ig9 ig9Var = ib3Var2.b;
            qi0 qi0Var = ib3Var2.c;
            qi0 H = scaVar.H(ig9Var.b);
            if (H == null || qi0Var.equals(H)) {
                r84 r84Var = kb3Var.i;
                vr5 vr5Var = ib3Var2.b.b;
                rfiVar = rfiVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = r84Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (r84Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < vr5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((qi0) vr5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList c2 = scaVar.c(vr5Var);
                for (int i5 = 0; i5 < c2.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((qi0) c2.get(i5)).c));
                }
                rd6 rd6Var = new rd6(false, size2, size2 - hashSet2.size(), length, i2);
                if (rd6Var.a(2) || rd6Var.a(1)) {
                    rfiVar.getClass();
                    sd6 d = rfi.d(rd6Var, peVar);
                    if (d != null) {
                        long j7 = d.b;
                        byte b = d.a;
                        if (rd6Var.a(b)) {
                            if (b == 2) {
                                r84 r84Var2 = kb3Var.i;
                                z4 = r84Var2.p(r84Var2.e(qq4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = qi0Var.b;
                                    HashMap hashMap = (HashMap) scaVar.b;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = pjf.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = qi0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) scaVar.c;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = pjf.a;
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
                            xd6Var = null;
                            if (xd6Var == null) {
                            }
                            xd6 xd6Var2222 = xd6Var;
                            a = xd6Var2222.a();
                            this.h.t(ud6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return xd6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            rfiVar = rfiVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            xd6Var = null;
            if (xd6Var == null) {
            }
            xd6 xd6Var22222 = xd6Var;
            a = xd6Var22222.a();
            this.h.t(ud6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a);
            if (!a) {
            }
            return xd6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        rfiVar = rfiVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        xd6Var = null;
        if (xd6Var == null) {
        }
        xd6 xd6Var222222 = xd6Var;
        a = xd6Var222222.a();
        this.h.t(ud6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a);
        if (!a) {
        }
        return xd6Var222222;
    }

    @Override // bca
    public final long h() {
        if (z()) {
            return this.M;
        }
        if (this.V) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    @Override // ax9
    public final boolean j() {
        return !z() && this.y.A(this.V);
    }

    @Override // ax9
    public final int n(long j) {
        boolean z = !this.S && B();
        if (z() || z || this.T) {
            return 0;
        }
        boolean z2 = this.V;
        yw9 yw9Var = this.y;
        int x = yw9Var.x(j, z2);
        ji0 ji0Var = this.P;
        if (ji0Var != null) {
            x = Math.min(x, ji0Var.e(0) - yw9Var.v());
        }
        yw9Var.L(x);
        C();
        return x;
    }

    @Override // ax9
    public final int p(oj3 oj3Var, ia3 ia3Var, int i) {
        boolean z = !this.S && B();
        if (z() || z || this.T) {
            return -3;
        }
        ji0 ji0Var = this.P;
        yw9 yw9Var = this.y;
        if (ji0Var != null && ji0Var.e(0) <= yw9Var.v()) {
            return -3;
        }
        C();
        return yw9Var.F(oj3Var, ia3Var, i, this.V);
    }

    public final ji0 r(int i) {
        ArrayList arrayList = this.w;
        ji0 ji0Var = (ji0) arrayList.get(i);
        pjf.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(ji0Var.e(0));
        while (true) {
            yw9[] yw9VarArr = this.H;
            if (i2 >= yw9VarArr.length) {
                return ji0Var;
            }
            yw9 yw9Var = yw9VarArr[i2];
            i2++;
            yw9Var.o(ji0Var.e(i2));
        }
    }

    @Override // wd6
    public final void t(zd6 zd6Var, long j, long j2, boolean z) {
        ai2 ai2Var = (ai2) zd6Var;
        this.J = null;
        this.P = null;
        td6 td6Var = new td6(ai2Var.a, ai2Var.b, j);
        w4b w4bVar = ai2Var.r;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        this.n.getClass();
        this.h.q(ud6Var, ai2Var.c, this.a, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        if (z) {
            return;
        }
        if (z()) {
            this.y.G(false);
            for (yw9 yw9Var : this.H) {
                yw9Var.G(false);
            }
        } else if (ai2Var instanceof ji0) {
            ArrayList arrayList = this.w;
            r(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.M = this.N;
            }
        }
        this.f.r(this);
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
    public final boolean u(ie6 ie6Var) {
        long j;
        List list;
        t41 t41Var;
        long j2;
        boolean z;
        ib3[] ib3VarArr;
        long j3;
        f17 f17Var;
        t41 t41Var2;
        List list2;
        boolean z2;
        long j4;
        long k;
        long j5;
        Object aw2Var;
        n79 n79Var;
        long k2;
        boolean z3;
        boolean z4;
        ai2 ai2Var;
        boolean z5;
        long j6;
        if (this.V) {
            return false;
        }
        f17 f17Var2 = this.r;
        if (f17Var2.R() || f17Var2.O()) {
            return false;
        }
        boolean z6 = z();
        if (z6) {
            list = Collections.EMPTY_LIST;
            j = this.M;
        } else {
            j = x().n;
            list = this.x;
        }
        List list3 = list;
        kb3 kb3Var = this.e;
        dj0 dj0Var = kb3Var.l;
        t41 t41Var3 = this.s;
        if (dj0Var == null) {
            t41Var = t41Var3;
            long j7 = ie6Var.a;
            long j8 = j - j7;
            j2 = -9223372036854775807L;
            z = z6;
            long X = pjf.X(kb3Var.j.b(kb3Var.k).b) + pjf.X(kb3Var.j.a) + j;
            pl8 pl8Var = kb3Var.g;
            if (pl8Var != null) {
                ql8 ql8Var = pl8Var.e;
                l63 l63Var = ql8Var.f;
                tq9 tq9Var = ql8Var.b;
                if (!l63Var.d) {
                    z3 = false;
                } else if (ql8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = ql8Var.e.ceilingEntry(Long.valueOf(l63Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= X) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        u63 u63Var = (u63) tq9Var.b;
                        long j9 = u63Var.P;
                        if (j9 == -9223372036854775807L || j9 < longValue) {
                            u63Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && ql8Var.h) {
                        ql8Var.n = true;
                        ql8Var.h = false;
                        u63 u63Var2 = (u63) tq9Var.b;
                        u63Var2.I.removeCallbacks(u63Var2.x);
                        u63Var2.D();
                    }
                }
            }
            long X2 = pjf.X(pjf.G(kb3Var.f));
            l63 l63Var2 = kb3Var.j;
            long j10 = l63Var2.a;
            long X3 = j10 == -9223372036854775807L ? -9223372036854775807L : X2 - pjf.X(j10 + l63Var2.b(kb3Var.k).b);
            kq6 kq6Var = list3.isEmpty() ? null : (kq6) vp1.n(1, list3);
            int length = kb3Var.i.length();
            lq6[] lq6VarArr = new lq6[length];
            int i = 0;
            while (true) {
                ib3VarArr = kb3Var.h;
                if (i >= length) {
                    break;
                }
                ib3 ib3Var = ib3VarArr[i];
                v63 v63Var = ib3Var.d;
                long j11 = X3;
                long j12 = ib3Var.f;
                long j13 = ib3Var.e;
                hsi hsiVar = lq6.z;
                if (v63Var == null) {
                    lq6VarArr[i] = hsiVar;
                } else {
                    v63Var.getClass();
                    long n = v63Var.n(j13, X2) + j12;
                    long b = ib3Var.b(X2);
                    if (kq6Var != null) {
                        k2 = kq6Var.c();
                    } else {
                        v63 v63Var2 = ib3Var.d;
                        v63Var2.getClass();
                        k2 = pjf.k(v63Var2.y(j, j13) + j12, n, b);
                    }
                    long j14 = k2;
                    if (j14 < n) {
                        lq6VarArr[i] = hsiVar;
                    } else {
                        lq6VarArr[i] = new jb3(kb3Var.b(i), j14, b);
                    }
                }
                i++;
                X3 = j11;
            }
            long j15 = X3;
            long j16 = 0;
            if (!kb3Var.j.d || ib3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = ib3VarArr[0].d(ib3VarArr[0].b(X2));
                l63 l63Var3 = kb3Var.j;
                long j17 = l63Var3.a;
                long min = Math.min(j17 == -9223372036854775807L ? -9223372036854775807L : X2 - pjf.X(j17 + l63Var3.b(kb3Var.k).b), d) - j7;
                j16 = 0;
                j3 = Math.max(0L, min);
            }
            f17Var = f17Var2;
            t41Var2 = t41Var;
            long j18 = j16;
            kb3Var.i.b(j7, j8, j3, list3, lq6VarArr);
            int d2 = kb3Var.i.d();
            SystemClock.elapsedRealtime();
            ib3 b2 = kb3Var.b(d2);
            long j19 = b2.e;
            long j20 = b2.f;
            v63 v63Var3 = b2.d;
            qi0 qi0Var = b2.c;
            u41 u41Var = b2.a;
            ig9 ig9Var = b2.b;
            if (u41Var != null) {
                n79 n79Var2 = u41Var.r == null ? ig9Var.e : null;
                if (v63Var3 == null) {
                    list2 = list3;
                    n79Var = ig9Var.d();
                } else {
                    list2 = list3;
                    n79Var = null;
                }
                if (n79Var2 != null || n79Var != null) {
                    t73 t73Var = kb3Var.e;
                    qq4 n2 = kb3Var.i.n();
                    int o = kb3Var.i.o();
                    Object r = kb3Var.i.r();
                    if (n79Var2 != null) {
                        n79 a = n79Var2.a(n79Var, qi0Var.a);
                        if (a != null) {
                            n79Var2 = a;
                        }
                    } else {
                        n79Var.getClass();
                        n79Var2 = n79Var;
                    }
                    t41Var2.c = new zs5(t73Var, esh.a(ig9Var, qi0Var.a, n79Var2, 0), n2, o, r, b2.a);
                    z4 = t41Var2.b;
                    ai2Var = (ai2) t41Var2.c;
                    t41Var2.c = null;
                    t41Var2.b = false;
                    if (ai2Var != null) {
                        long j21 = this.U;
                        if (j21 != Long.MIN_VALUE && ai2Var.h >= j21) {
                            z5 = true;
                            if (!z4) {
                                j6 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (ai2Var == null) {
                                        return false;
                                    }
                                    this.J = ai2Var;
                                    boolean z7 = ai2Var instanceof ji0;
                                    e17 e17Var = this.I;
                                    if (z7) {
                                        ji0 ji0Var = (ji0) ai2Var;
                                        if (z) {
                                            long j22 = ji0Var.h;
                                            long j23 = this.M;
                                            if (j22 < j23) {
                                                this.y.t = j23;
                                                for (yw9 yw9Var : this.H) {
                                                    yw9Var.t = this.M;
                                                }
                                                this.R = this.Q;
                                            }
                                            this.Q = false;
                                            this.M = j2;
                                        }
                                        ji0Var.y = e17Var;
                                        yw9[] yw9VarArr = (yw9[]) e17Var.c;
                                        int[] iArr = new int[yw9VarArr.length];
                                        for (int i2 = 0; i2 < yw9VarArr.length; i2++) {
                                            iArr[i2] = yw9VarArr[i2].z();
                                        }
                                        ji0Var.H = iArr;
                                        this.w.add(ji0Var);
                                    } else if (ai2Var instanceof zs5) {
                                        ((zs5) ai2Var).w = e17Var;
                                    }
                                    f17Var.w0(ai2Var, this, this.n.e(ai2Var.c));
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
            l63 l63Var4 = kb3Var.j;
            boolean z8 = l63Var4.d && kb3Var.k == l63Var4.l.size() + (-1);
            boolean z9 = (z8 && j19 == -9223372036854775807L) ? false : true;
            if (b2.c() == j18) {
                t41Var2.b = z9;
            } else {
                v63Var3.getClass();
                boolean z10 = z9;
                long n3 = v63Var3.n(j19, X2) + j20;
                long b3 = b2.b(X2);
                if (z8) {
                    long d3 = b2.d(b3);
                    z2 = z10 & ((d3 - b2.e(b3)) + d3 >= j19);
                } else {
                    z2 = z10;
                }
                if (kq6Var != null) {
                    k = kq6Var.c();
                    j4 = b3;
                } else {
                    v63Var3.getClass();
                    j4 = b3;
                    k = pjf.k(v63Var3.y(j, j19) + j20, n3, j4);
                }
                long j24 = k;
                if (j24 < n3) {
                    kb3Var.l = new dj0();
                } else {
                    if (j24 <= j4) {
                        long j25 = j;
                        if (!kb3Var.m || j24 < j4) {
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
                                t73 t73Var2 = kb3Var.e;
                                int i3 = kb3Var.d;
                                qq4 n4 = kb3Var.i.n();
                                int o2 = kb3Var.i.o();
                                Object r2 = kb3Var.i.r();
                                long e = b2.e(j24);
                                v63Var3.getClass();
                                n79 r3 = v63Var3.r(j24 - j20);
                                if (u41Var == null) {
                                    aw2Var = new tpa(t73Var2, esh.a(ig9Var, qi0Var.a, r3, b2.f(j24, j15) ? 0 : 8), n4, o2, r2, e, b2.d(j24), j24, i3, n4);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n4 = n4;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        v63Var3.getClass();
                                        n79 a2 = r3.a(v63Var3.r((j24 + i4) - j20), qi0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        r3 = a2;
                                    }
                                    long j28 = (j24 + i5) - j5;
                                    long d4 = b2.d(j28);
                                    aw2Var = new aw2(t73Var2, esh.a(ig9Var, qi0Var.a, r3, b2.f(j28, j15) ? 0 : 8), n4, o2, r2, e, d4, j27, (j19 == -9223372036854775807L || j19 > d4) ? -9223372036854775807L : j19, j24, i5, rj7.k(n4.t) ? e : -ig9Var.c, b2.a);
                                }
                                t41Var2.c = aw2Var;
                            } else {
                                t41Var2.b = true;
                            }
                        }
                    }
                    t41Var2.b = z2;
                }
            }
            z4 = t41Var2.b;
            ai2Var = (ai2) t41Var2.c;
            t41Var2.c = null;
            t41Var2.b = false;
            if (ai2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.M = j6;
            this.V = true;
            return true;
        }
        z = z6;
        t41Var = t41Var3;
        j2 = -9223372036854775807L;
        f17Var = f17Var2;
        t41Var2 = t41Var;
        z4 = t41Var2.b;
        ai2Var = (ai2) t41Var2.c;
        t41Var2.c = null;
        t41Var2.b = false;
        if (ai2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.M = j6;
        this.V = true;
        return true;
    }

    @Override // bca
    public final long v() {
        if (this.V) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.M;
        }
        long j = this.N;
        ji0 x = x();
        if (!x.d()) {
            ArrayList arrayList = this.w;
            x = arrayList.size() > 1 ? (ji0) c50.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // bca
    public final void w(long j) {
        boolean z;
        f17 f17Var = this.r;
        if (f17Var.O() || z()) {
            return;
        }
        boolean R = f17Var.R();
        List list = this.x;
        kb3 kb3Var = this.e;
        ArrayList arrayList = this.w;
        if (R) {
            ai2 ai2Var = this.J;
            ai2Var.getClass();
            boolean z2 = ai2Var instanceof ji0;
            if (z2 && y(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.U;
            if (j2 == Long.MIN_VALUE || ai2Var.h < j2) {
                if (!(kb3Var.l == null ? kb3Var.i.g(j, ai2Var, list) : false)) {
                    return;
                }
            }
            f17Var.o();
            if (z2) {
                this.P = (ji0) ai2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (kb3Var.l != null || kb3Var.i.length() < 2) ? list.size() : kb3Var.i.k(j, list));
        if (this.U != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((ji0) arrayList.get(min - 1)).h >= this.U) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            a7i.q(!f17Var.R());
            int size = arrayList.size();
            while (true) {
                if (min >= size) {
                    min = -1;
                    break;
                } else if (!y(min)) {
                    break;
                } else {
                    min++;
                }
            }
            if (min != -1) {
                long j3 = x().n;
                ji0 r = r(min);
                if (arrayList.isEmpty()) {
                    this.M = this.N;
                }
                this.V = false;
                this.h.E(r.h, this.a, j3);
            }
        }
        if (z) {
            this.M = -9223372036854775807L;
            this.V = true;
        }
    }

    public final ji0 x() {
        return (ji0) c50.g(1, this.w);
    }

    public final boolean y(int i) {
        int v;
        ji0 ji0Var = (ji0) this.w.get(i);
        if (this.y.v() > ji0Var.e(0)) {
            return true;
        }
        int i2 = 0;
        do {
            yw9[] yw9VarArr = this.H;
            if (i2 >= yw9VarArr.length) {
                return false;
            }
            v = yw9VarArr[i2].v();
            i2++;
        } while (v <= ji0Var.e(i2));
        return true;
    }

    public final boolean z() {
        return this.M != -9223372036854775807L;
    }
}
