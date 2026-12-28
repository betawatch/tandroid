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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qj2 implements f1a, oga, gh6, kh6 {
    public final d1a[] H;
    public final v37 I;
    public lj2 J;
    public dt4 K;
    public d83 L;
    public long M;
    public long N;
    public int O;
    public pi0 P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public long U;
    public boolean V;
    public final int a;
    public final int[] b;
    public final dt4[] c;
    public final boolean[] d;
    public final yc3 e;
    public final d83 f;
    public final wq h;
    public final k4i n;
    public final w37 r;
    public final e51 s;
    public final ArrayList w;
    public final List x;
    public final d1a y;

    public qj2(int i, int[] iArr, dt4[] dt4VarArr, yc3 yc3Var, d83 d83Var, bl2 bl2Var, long j, ev3 ev3Var, bv3 bv3Var, k4i k4iVar, wq wqVar, boolean z, long j2, wh9 wh9Var) {
        this.a = i;
        this.b = iArr;
        this.c = dt4VarArr;
        this.e = yc3Var;
        this.f = d83Var;
        this.h = wqVar;
        this.n = k4iVar;
        this.r = wh9Var != null ? new w37((Object) wh9Var, (byte) 5) : new w37("ChunkSampleStream");
        this.s = new e51((byte) 3);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.H = new d1a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        d1a[] d1aVarArr = new d1a[i2];
        ev3Var.getClass();
        d1a d1aVar = new d1a(bl2Var, ev3Var, bv3Var);
        this.y = d1aVar;
        iArr2[0] = i;
        d1aVarArr[0] = d1aVar;
        int i3 = 0;
        while (i3 < length) {
            d1a d1aVar2 = new d1a(bl2Var, null, null);
            this.H[i3] = d1aVar2;
            int i4 = i3 + 1;
            d1aVarArr[i4] = d1aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.I = new v37(iArr2, d1aVarArr, (byte) 7);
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
        return ((!this.Q && !this.R) || this.V || this.r.Q()) ? false : true;
    }

    public final void B() {
        int C = C(this.y.v(), this.O - 1);
        while (true) {
            int i = this.O;
            if (i > C) {
                return;
            }
            this.O = i + 1;
            pi0 pi0Var = (pi0) this.w.get(i);
            dt4 dt4Var = pi0Var.d;
            if (!dt4Var.equals(this.K)) {
                this.h.i(this.a, dt4Var, pi0Var.e, pi0Var.f, pi0Var.h);
            }
            this.K = dt4Var;
        }
    }

    public final int C(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.w;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((pi0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void D(d83 d83Var) {
        this.L = d83Var;
        d1a d1aVar = this.y;
        d1aVar.l();
        yu3 yu3Var = d1aVar.h;
        if (yu3Var != null) {
            yu3Var.c(d1aVar.e);
            d1aVar.h = null;
            d1aVar.g = null;
        }
        for (d1a d1aVar2 : this.H) {
            d1aVar2.l();
            yu3 yu3Var2 = d1aVar2.h;
            if (yu3Var2 != null) {
                yu3Var2.c(d1aVar2.e);
                d1aVar2.h = null;
                d1aVar2.g = null;
            }
        }
        this.r.Y(this);
    }

    @Override // gh6
    public final void E(jh6 jh6Var, long j, long j2) {
        lj2 lj2Var = (lj2) jh6Var;
        this.J = null;
        yc3 yc3Var = this.e;
        wc3[] wc3VarArr = yc3Var.h;
        if (lj2Var instanceof hw5) {
            int e = yc3Var.i.e(((hw5) lj2Var).d);
            wc3 wc3Var = wc3VarArr[e];
            if (wc3Var.d == null) {
                f51 f51Var = wc3Var.a;
                f51Var.getClass();
                mj2 a = f51Var.a();
                if (a != null) {
                    bk9 bk9Var = wc3Var.b;
                    wc3VarArr[e] = new wc3(wc3Var.e, bk9Var, wc3Var.c, wc3Var.a, wc3Var.f, new ti2(a, bk9Var.c, (byte) 1));
                }
            }
        }
        ro8 ro8Var = yc3Var.g;
        if (ro8Var != null) {
            long j3 = ro8Var.d;
            if (j3 == -9223372036854775807L || lj2Var.n > j3) {
                ro8Var.d = lj2Var.n;
            }
            ro8Var.e.h = true;
        }
        dh6 dh6Var = new dh6(lj2Var.a, lj2Var.b, j);
        cab cabVar = lj2Var.r;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.n.getClass();
        this.h.r(eh6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
        this.f.p(this);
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
                for (d1a d1aVar : this.H) {
                    d1aVar.K(j);
                }
                if (z) {
                    return;
                }
                this.V = false;
                this.f.p(this);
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

    @Override // gh6
    public final void R(jh6 jh6Var, long j, long j2, int i) {
        lj2 lj2Var = (lj2) jh6Var;
        dh6 dh6Var = new dh6(lj2Var.a, lj2Var.b, j);
        if (i != 0) {
            cab cabVar = lj2Var.r;
            dh6Var.d = cabVar.c;
            dh6Var.e = cabVar.d;
            dh6Var.f = j2;
            dh6Var.g = cabVar.b;
        }
        this.h.v(new eh6(dh6Var), lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, i);
    }

    @Override // f1a
    public final int a() {
        if (this.Q) {
            return 2;
        }
        return this.R ? 4 : 0;
    }

    @Override // kh6
    public final void c() {
        d1a d1aVar = this.y;
        d1aVar.G(true);
        yu3 yu3Var = d1aVar.h;
        if (yu3Var != null) {
            yu3Var.c(d1aVar.e);
            d1aVar.h = null;
            d1aVar.g = null;
        }
        for (d1a d1aVar2 : this.H) {
            d1aVar2.G(true);
            yu3 yu3Var2 = d1aVar2.h;
            if (yu3Var2 != null) {
                yu3Var2.c(d1aVar2.e);
                d1aVar2.h = null;
                d1aVar2.g = null;
            }
        }
        for (wc3 wc3Var : this.e.h) {
            f51 f51Var = wc3Var.a;
            if (f51Var != null) {
                f51Var.a.release();
            }
        }
        d83 d83Var = this.L;
        if (d83Var != null) {
            synchronized (d83Var) {
                ro8 ro8Var = (ro8) d83Var.H.remove(this);
                if (ro8Var != null) {
                    d1a d1aVar3 = ro8Var.a;
                    d1aVar3.G(true);
                    yu3 yu3Var3 = d1aVar3.h;
                    if (yu3Var3 != null) {
                        yu3Var3.c(null);
                        d1aVar3.h = null;
                        d1aVar3.g = null;
                    }
                }
            }
        }
    }

    @Override // f1a
    public final boolean d() {
        return !z() && this.y.A(this.V);
    }

    @Override // f1a
    public final void e() {
        w37 w37Var = this.r;
        w37Var.e();
        this.y.C();
        if (w37Var.T()) {
            return;
        }
        yc3 yc3Var = this.e;
        jj0 jj0Var = yc3Var.l;
        if (jj0Var != null) {
            throw jj0Var;
        }
        yc3Var.a.e();
    }

    @Override // oga
    public final boolean f() {
        return this.r.T();
    }

    @Override // gh6
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        lj2 lj2Var = (lj2) jh6Var;
        this.J = null;
        this.P = null;
        dh6 dh6Var = new dh6(lj2Var.a, lj2Var.b, j);
        cab cabVar = lj2Var.r;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.n.getClass();
        this.h.o(eh6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n);
        if (z) {
            return;
        }
        if (z()) {
            this.y.G(false);
            for (d1a d1aVar : this.H) {
                d1aVar.G(false);
            }
        } else if (lj2Var instanceof pi0) {
            ArrayList arrayList = this.w;
            w(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.M = this.N;
            }
        }
        this.f.p(this);
    }

    @Override // oga
    public final long j() {
        if (z()) {
            return this.M;
        }
        if (this.V) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    @Override // f1a
    public final int o(long j) {
        boolean z = !this.S && A();
        if (z() || z || this.T) {
            return 0;
        }
        boolean z2 = this.V;
        d1a d1aVar = this.y;
        int x = d1aVar.x(j, z2);
        pi0 pi0Var = this.P;
        if (pi0Var != null) {
            x = Math.min(x, pi0Var.d(0) - d1aVar.v());
        }
        d1aVar.L(x);
        B();
        return x;
    }

    @Override // f1a
    public final int p(dy3 dy3Var, wb3 wb3Var, int i) {
        boolean z = !this.S && A();
        if (z() || z || this.T) {
            return -3;
        }
        pi0 pi0Var = this.P;
        d1a d1aVar = this.y;
        if (pi0Var != null && pi0Var.d(0) <= d1aVar.v()) {
            return -3;
        }
        B();
        return d1aVar.F(dy3Var, wb3Var, i, this.V);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0298  */
    @Override // gh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hh6 p0(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        k4i k4iVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        hh6 hh6Var;
        boolean a;
        lj2 lj2Var = (lj2) jh6Var;
        cab cabVar = lj2Var.r;
        dt4 dt4Var = lj2Var.d;
        long j4 = lj2Var.h;
        long j5 = cabVar.b;
        boolean z5 = lj2Var instanceof pi0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && y(size)) ? false : true;
        dh6 dh6Var = new dh6(lj2Var.a, lj2Var.b, j);
        cab cabVar2 = lj2Var.r;
        dh6Var.d = cabVar2.c;
        dh6Var.e = cabVar2.d;
        dh6Var.f = j2;
        dh6Var.g = j5;
        eh6 eh6Var = new eh6(dh6Var);
        t7f.n0(j4);
        t7f.n0(lj2Var.n);
        ne neVar = new ne(iOException, i, (byte) 7);
        yc3 yc3Var = this.e;
        wc3[] wc3VarArr = yc3Var.h;
        fha fhaVar = yc3Var.b;
        k4i k4iVar2 = this.n;
        if (z6) {
            ro8 ro8Var = yc3Var.g;
            if (ro8Var != null) {
                long j6 = ro8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                so8 so8Var = ro8Var.e;
                if (so8Var.f.d) {
                    if (!so8Var.n) {
                        if (z7) {
                            if (so8Var.h) {
                                so8Var.n = true;
                                so8Var.h = false;
                                i83 i83Var = (i83) so8Var.b.b;
                                i83Var.I.removeCallbacks(i83Var.x);
                                i83Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    k4iVar = k4iVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            hh6Var = w37.y;
                            if (z2) {
                                evh.q(w(size) == lj2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.M = this.N;
                                }
                            }
                            if (hh6Var == null) {
                                k4iVar.getClass();
                                long g = k4i.g(neVar);
                                hh6Var = g != -9223372036854775807L ? new hh6(0, g) : w37.H;
                            }
                            hh6 hh6Var2 = hh6Var;
                            a = hh6Var2.a();
                            this.h.s(eh6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a);
                            if (!a) {
                                this.J = null;
                                k4iVar.getClass();
                                this.f.p(this);
                            }
                            return hh6Var2;
                        }
                        cdg.g("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    hh6Var = null;
                    if (hh6Var == null) {
                    }
                    hh6 hh6Var22 = hh6Var;
                    a = hh6Var22.a();
                    this.h.s(eh6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return hh6Var22;
                }
            }
            if (!yc3Var.j.d && (lj2Var instanceof at6) && (iOException instanceof ap5) && ((ap5) iOException).c == 404) {
                wc3 wc3Var = wc3VarArr[yc3Var.i.e(lj2Var.d)];
                long c = wc3Var.c();
                if (c != -1 && c != 0) {
                    j83 j83Var = wc3Var.d;
                    j83Var.getClass();
                    if (((at6) lj2Var).b() > ((j83Var.L0() + wc3Var.f) + c) - 1) {
                        yc3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        k4iVar = k4iVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        hh6Var = null;
                        if (hh6Var == null) {
                        }
                        hh6 hh6Var222 = hh6Var;
                        a = hh6Var222.a();
                        this.h.s(eh6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return hh6Var222;
                    }
                }
            }
            wc3 wc3Var2 = wc3VarArr[yc3Var.i.e(dt4Var)];
            bk9 bk9Var = wc3Var2.b;
            wi0 wi0Var = wc3Var2.c;
            wi0 N = fhaVar.N(bk9Var.b);
            if (N == null || wi0Var.equals(N)) {
                ra4 ra4Var = yc3Var.i;
                dv5 dv5Var = wc3Var2.b.b;
                k4iVar = k4iVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = ra4Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (ra4Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < dv5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((wi0) dv5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList f = fhaVar.f(dv5Var);
                for (int i5 = 0; i5 < f.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((wi0) f.get(i5)).c));
                }
                bh6 bh6Var = new bh6(false, size2, size2 - hashSet2.size(), length, i2);
                if (bh6Var.a(2) || bh6Var.a(1)) {
                    k4iVar.getClass();
                    ch6 e = k4i.e(bh6Var, neVar);
                    if (e != null) {
                        long j7 = e.b;
                        byte b = e.a;
                        if (bh6Var.a(b)) {
                            if (b == 2) {
                                ra4 ra4Var2 = yc3Var.i;
                                z4 = ra4Var2.p(ra4Var2.e(dt4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = wi0Var.b;
                                    HashMap hashMap = (HashMap) fhaVar.b;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = t7f.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = wi0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) fhaVar.c;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = t7f.a;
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
                            hh6Var = null;
                            if (hh6Var == null) {
                            }
                            hh6 hh6Var2222 = hh6Var;
                            a = hh6Var2222.a();
                            this.h.s(eh6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return hh6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            k4iVar = k4iVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            hh6Var = null;
            if (hh6Var == null) {
            }
            hh6 hh6Var22222 = hh6Var;
            a = hh6Var22222.a();
            this.h.s(eh6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a);
            if (!a) {
            }
            return hh6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        k4iVar = k4iVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        hh6Var = null;
        if (hh6Var == null) {
        }
        hh6 hh6Var222222 = hh6Var;
        a = hh6Var222222.a();
        this.h.s(eh6Var, lj2Var.c, this.a, lj2Var.d, lj2Var.e, lj2Var.f, lj2Var.h, lj2Var.n, iOException, !a);
        if (!a) {
        }
        return hh6Var222222;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // oga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(sh6 sh6Var) {
        long j;
        List list;
        e51 e51Var;
        long j2;
        boolean z;
        wc3[] wc3VarArr;
        long j3;
        w37 w37Var;
        e51 e51Var2;
        List list2;
        boolean z2;
        long j4;
        long k;
        long j5;
        Object nx2Var;
        cb9 cb9Var;
        long k2;
        boolean z3;
        boolean z4;
        lj2 lj2Var;
        boolean z5;
        long j6;
        if (this.V) {
            return false;
        }
        w37 w37Var2 = this.r;
        if (w37Var2.T() || w37Var2.Q()) {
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
        yc3 yc3Var = this.e;
        jj0 jj0Var = yc3Var.l;
        e51 e51Var3 = this.s;
        if (jj0Var == null) {
            e51Var = e51Var3;
            long j7 = sh6Var.a;
            long j8 = j - j7;
            j2 = -9223372036854775807L;
            z = z6;
            long X = t7f.X(yc3Var.j.b(yc3Var.k).b) + t7f.X(yc3Var.j.a) + j;
            ro8 ro8Var = yc3Var.g;
            if (ro8Var != null) {
                so8 so8Var = ro8Var.e;
                z73 z73Var = so8Var.f;
                i75 i75Var = so8Var.b;
                if (!z73Var.d) {
                    z3 = false;
                } else if (so8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = so8Var.e.ceilingEntry(Long.valueOf(z73Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= X) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        i83 i83Var = (i83) i75Var.b;
                        long j9 = i83Var.P;
                        if (j9 == -9223372036854775807L || j9 < longValue) {
                            i83Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && so8Var.h) {
                        so8Var.n = true;
                        so8Var.h = false;
                        i83 i83Var2 = (i83) i75Var.b;
                        i83Var2.I.removeCallbacks(i83Var2.x);
                        i83Var2.D();
                    }
                }
            }
            long X2 = t7f.X(t7f.G(yc3Var.f));
            z73 z73Var2 = yc3Var.j;
            long j10 = z73Var2.a;
            long X3 = j10 == -9223372036854775807L ? -9223372036854775807L : X2 - t7f.X(j10 + z73Var2.b(yc3Var.k).b);
            at6 at6Var = list3.isEmpty() ? null : (at6) mq1.n(1, list3);
            int length = yc3Var.i.length();
            bt6[] bt6VarArr = new bt6[length];
            int i = 0;
            while (true) {
                wc3VarArr = yc3Var.h;
                if (i >= length) {
                    break;
                }
                wc3 wc3Var = wc3VarArr[i];
                j83 j83Var = wc3Var.d;
                long j11 = X3;
                long j12 = wc3Var.f;
                long j13 = wc3Var.e;
                egi egiVar = bt6.z;
                if (j83Var == null) {
                    bt6VarArr[i] = egiVar;
                } else {
                    j83Var.getClass();
                    long x = j83Var.x(j13, X2) + j12;
                    long b = wc3Var.b(X2);
                    if (at6Var != null) {
                        k2 = at6Var.b();
                    } else {
                        j83 j83Var2 = wc3Var.d;
                        j83Var2.getClass();
                        k2 = t7f.k(j83Var2.p0(j, j13) + j12, x, b);
                    }
                    long j14 = k2;
                    if (j14 < x) {
                        bt6VarArr[i] = egiVar;
                    } else {
                        bt6VarArr[i] = new xc3(yc3Var.b(i), j14, b);
                    }
                }
                i++;
                X3 = j11;
            }
            long j15 = X3;
            long j16 = 0;
            if (!yc3Var.j.d || wc3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = wc3VarArr[0].d(wc3VarArr[0].b(X2));
                z73 z73Var3 = yc3Var.j;
                long j17 = z73Var3.a;
                long min = Math.min(j17 == -9223372036854775807L ? -9223372036854775807L : X2 - t7f.X(j17 + z73Var3.b(yc3Var.k).b), d) - j7;
                j16 = 0;
                j3 = Math.max(0L, min);
            }
            w37Var = w37Var2;
            e51Var2 = e51Var;
            long j18 = j16;
            yc3Var.i.b(j7, j8, j3, list3, bt6VarArr);
            int d2 = yc3Var.i.d();
            SystemClock.elapsedRealtime();
            wc3 b2 = yc3Var.b(d2);
            long j19 = b2.e;
            long j20 = b2.f;
            j83 j83Var3 = b2.d;
            wi0 wi0Var = b2.c;
            f51 f51Var = b2.a;
            bk9 bk9Var = b2.b;
            if (f51Var != null) {
                cb9 cb9Var2 = f51Var.r == null ? bk9Var.e : null;
                if (j83Var3 == null) {
                    list2 = list3;
                    cb9Var = bk9Var.d();
                } else {
                    list2 = list3;
                    cb9Var = null;
                }
                if (cb9Var2 != null || cb9Var != null) {
                    h93 h93Var = yc3Var.e;
                    dt4 n = yc3Var.i.n();
                    int o = yc3Var.i.o();
                    Object r = yc3Var.i.r();
                    if (cb9Var2 != null) {
                        cb9 a = cb9Var2.a(cb9Var, wi0Var.a);
                        if (a != null) {
                            cb9Var2 = a;
                        }
                    } else {
                        cb9Var.getClass();
                        cb9Var2 = cb9Var;
                    }
                    e51Var2.c = new hw5(h93Var, fgh.a(bk9Var, wi0Var.a, cb9Var2, 0), n, o, r, b2.a);
                    z4 = e51Var2.b;
                    lj2Var = (lj2) e51Var2.c;
                    e51Var2.c = null;
                    e51Var2.b = false;
                    if (lj2Var != null) {
                        long j21 = this.U;
                        if (j21 != Long.MIN_VALUE && lj2Var.h >= j21) {
                            z5 = true;
                            if (!z4) {
                                j6 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (lj2Var == null) {
                                        return false;
                                    }
                                    this.J = lj2Var;
                                    boolean z7 = lj2Var instanceof pi0;
                                    v37 v37Var = this.I;
                                    if (z7) {
                                        pi0 pi0Var = (pi0) lj2Var;
                                        if (z) {
                                            long j22 = pi0Var.h;
                                            long j23 = this.M;
                                            if (j22 < j23) {
                                                this.y.t = j23;
                                                for (d1a d1aVar : this.H) {
                                                    d1aVar.t = this.M;
                                                }
                                                this.R = this.Q;
                                            }
                                            this.Q = false;
                                            this.M = j2;
                                        }
                                        pi0Var.y = v37Var;
                                        d1a[] d1aVarArr = (d1a[]) v37Var.c;
                                        int[] iArr = new int[d1aVarArr.length];
                                        for (int i2 = 0; i2 < d1aVarArr.length; i2++) {
                                            iArr[i2] = d1aVarArr[i2].z();
                                        }
                                        pi0Var.H = iArr;
                                        this.w.add(pi0Var);
                                    } else if (lj2Var instanceof hw5) {
                                        ((hw5) lj2Var).w = v37Var;
                                    }
                                    w37Var.q0(lj2Var, this, this.n.f(lj2Var.c));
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
            z73 z73Var4 = yc3Var.j;
            boolean z8 = z73Var4.d && yc3Var.k == z73Var4.l.size() + (-1);
            boolean z9 = (z8 && j19 == -9223372036854775807L) ? false : true;
            if (b2.c() == j18) {
                e51Var2.b = z9;
            } else {
                j83Var3.getClass();
                boolean z10 = z9;
                long x2 = j83Var3.x(j19, X2) + j20;
                long b3 = b2.b(X2);
                if (z8) {
                    long d3 = b2.d(b3);
                    z2 = z10 & ((d3 - b2.e(b3)) + d3 >= j19);
                } else {
                    z2 = z10;
                }
                if (at6Var != null) {
                    k = at6Var.b();
                    j4 = b3;
                } else {
                    j83Var3.getClass();
                    j4 = b3;
                    k = t7f.k(j83Var3.p0(j, j19) + j20, x2, j4);
                }
                long j24 = k;
                if (j24 < x2) {
                    yc3Var.l = new jj0();
                } else {
                    if (j24 <= j4) {
                        long j25 = j;
                        if (!yc3Var.m || j24 < j4) {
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
                                h93 h93Var2 = yc3Var.e;
                                int i3 = yc3Var.d;
                                dt4 n2 = yc3Var.i.n();
                                int o2 = yc3Var.i.o();
                                Object r2 = yc3Var.i.r();
                                long e = b2.e(j24);
                                j83Var3.getClass();
                                cb9 D = j83Var3.D(j24 - j20);
                                if (f51Var == null) {
                                    nx2Var = new qua(h93Var2, fgh.a(bk9Var, wi0Var.a, D, b2.f(j24, j15) ? 0 : 8), n2, o2, r2, e, b2.d(j24), j24, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        j83Var3.getClass();
                                        cb9 a2 = D.a(j83Var3.D((j24 + i4) - j20), wi0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        D = a2;
                                    }
                                    long j28 = (j24 + i5) - j5;
                                    long d4 = b2.d(j28);
                                    nx2Var = new nx2(h93Var2, fgh.a(bk9Var, wi0Var.a, D, b2.f(j28, j15) ? 0 : 8), n2, o2, r2, e, d4, j27, (j19 == -9223372036854775807L || j19 > d4) ? -9223372036854775807L : j19, j24, i5, sm7.k(n2.t) ? e : -bk9Var.c, b2.a);
                                }
                                e51Var2.c = nx2Var;
                            } else {
                                e51Var2.b = true;
                            }
                        }
                    }
                    e51Var2.b = z2;
                }
            }
            z4 = e51Var2.b;
            lj2Var = (lj2) e51Var2.c;
            e51Var2.c = null;
            e51Var2.b = false;
            if (lj2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.M = j6;
            this.V = true;
            return true;
        }
        z = z6;
        e51Var = e51Var3;
        j2 = -9223372036854775807L;
        w37Var = w37Var2;
        e51Var2 = e51Var;
        z4 = e51Var2.b;
        lj2Var = (lj2) e51Var2.c;
        e51Var2.c = null;
        e51Var2.b = false;
        if (lj2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.M = j6;
        this.V = true;
        return true;
    }

    @Override // oga
    public final long u() {
        if (this.V) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.M;
        }
        long j = this.N;
        pi0 x = x();
        if (!x.c()) {
            ArrayList arrayList = this.w;
            x = arrayList.size() > 1 ? (pi0) h50.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // oga
    public final void v(long j) {
        boolean z;
        w37 w37Var = this.r;
        if (w37Var.Q() || z()) {
            return;
        }
        boolean T = w37Var.T();
        List list = this.x;
        yc3 yc3Var = this.e;
        ArrayList arrayList = this.w;
        if (T) {
            lj2 lj2Var = this.J;
            lj2Var.getClass();
            boolean z2 = lj2Var instanceof pi0;
            if (z2 && y(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.U;
            if (j2 == Long.MIN_VALUE || lj2Var.h < j2) {
                if (!(yc3Var.l == null ? yc3Var.i.g(j, lj2Var, list) : false)) {
                    return;
                }
            }
            w37Var.v();
            if (z2) {
                this.P = (pi0) lj2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (yc3Var.l != null || yc3Var.i.length() < 2) ? list.size() : yc3Var.i.k(j, list));
        if (this.U != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((pi0) arrayList.get(min - 1)).h >= this.U) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            evh.q(!w37Var.T());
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
                pi0 w = w(min);
                if (arrayList.isEmpty()) {
                    this.M = this.N;
                }
                this.V = false;
                this.h.B(w.h, this.a, j3);
            }
        }
        if (z) {
            this.M = -9223372036854775807L;
            this.V = true;
        }
    }

    public final pi0 w(int i) {
        ArrayList arrayList = this.w;
        pi0 pi0Var = (pi0) arrayList.get(i);
        t7f.d0(i, arrayList.size(), arrayList);
        this.O = Math.max(this.O, arrayList.size());
        int i2 = 0;
        this.y.o(pi0Var.d(0));
        while (true) {
            d1a[] d1aVarArr = this.H;
            if (i2 >= d1aVarArr.length) {
                return pi0Var;
            }
            d1a d1aVar = d1aVarArr[i2];
            i2++;
            d1aVar.o(pi0Var.d(i2));
        }
    }

    public final pi0 x() {
        return (pi0) h50.g(1, this.w);
    }

    public final boolean y(int i) {
        int v;
        pi0 pi0Var = (pi0) this.w.get(i);
        if (this.y.v() > pi0Var.d(0)) {
            return true;
        }
        int i2 = 0;
        do {
            d1a[] d1aVarArr = this.H;
            if (i2 >= d1aVarArr.length) {
                return false;
            }
            v = d1aVarArr[i2].v();
            i2++;
        } while (v <= pi0Var.d(i2));
        return true;
    }

    public final boolean z() {
        return this.M != -9223372036854775807L;
    }
}
