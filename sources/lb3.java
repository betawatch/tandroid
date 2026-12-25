// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class lb3 extends nj0 {
    public final HashMap A;
    public x06 B;
    public cp6 C;
    public final Uri D;
    public kc3 E;
    public ma7 F;
    public kmc G;
    public IOException H;
    public Handler I;
    public cb3 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public d67 R;
    public x57 S;
    public final boolean i;
    public final ic3 j;
    public final zl2 k;
    public final fo2 l;
    public final jy3 m;
    public final jxe n;
    public final qqa o;
    public final short p;
    public final int q;
    public final lr r;
    public final ce8 s;
    public final bw6 t;
    public final Object u;
    public final SparseArray v;
    public final hb3 w;
    public final hb3 x;
    public final ob5 y;
    public final wn6 z;

    static {
        e67.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [hb3] */
    /* JADX WARN: Type inference failed for: r2v9, types: [hb3] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public lb3(d67 d67Var, ic3 ic3Var, ce8 ce8Var, zl2 zl2Var, fo2 fo2Var, jy3 jy3Var, jxe jxeVar, long j, long j2) {
        this.R = d67Var;
        this.S = d67Var.c;
        Uri uri = d67Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = ic3Var;
        this.s = ce8Var;
        this.k = zl2Var;
        this.m = jy3Var;
        this.n = jxeVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = fo2Var;
        this.o = new qqa((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = x06.u(new cp6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new ob5(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new bw6(this);
        this.z = new wvd(this, (byte) 24);
        this.w = new Runnable(this) { // from class: hb3
            public final /* synthetic */ lb3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                lb3 lb3Var = this.b;
                switch (b2) {
                    case 0:
                        lb3Var.D();
                        break;
                    default:
                        try {
                            lb3Var.z(false);
                            break;
                        } catch (Exception e) {
                            lb3Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: hb3
            public final /* synthetic */ lb3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                lb3 lb3Var = this.b;
                switch (b22) {
                    case 0:
                        lb3Var.D();
                        break;
                    default:
                        try {
                            lb3Var.z(false);
                            break;
                        } catch (Exception e) {
                            lb3Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(qm8 qm8Var) {
        List list = qm8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(x53 x53Var, ce8 ce8Var) {
        kc3 kc3Var = this.E;
        Uri parse = Uri.parse(x53Var.c);
        Map map = Collections.EMPTY_MAP;
        tjf.l(parse, "The uri must be set.");
        this.F.C0(new de8(kc3Var, new qc3(parse, 1, null, map, 0L, -1L, null, 1), 5, ce8Var), new ib3(this), 1);
    }

    public final cp6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        cp6 cp6Var = this.C;
        if (cp6Var != null && !hashMap.containsKey(cp6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                cp6 cp6Var2 = (cp6) this.B.get(i);
                if (cp6Var2.b.equals(this.C.b)) {
                    this.C = cp6Var2;
                    return cp6Var2;
                }
            }
        }
        cp6 cp6Var3 = (cp6) this.B.get(0);
        cp6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            cp6 cp6Var4 = (cp6) this.B.get(i2);
            Long l = (Long) hashMap.get(cp6Var4.b);
            if (l == null) {
                this.C = cp6Var4;
                return cp6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                cp6Var3 = cp6Var4;
            }
        }
        this.C = cp6Var3;
        return cp6Var3;
    }

    public final synchronized void C(x57 x57Var) {
        this.S = x57Var;
    }

    public final void D() {
        cp6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.Z()) {
            return;
        }
        if (this.F.d0()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        tjf.l(uri, "The uri must be set.");
        de8 de8Var = new de8(this.E, new qc3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        bw6 bw6Var = this.t;
        this.n.getClass();
        this.F.C0(de8Var, bw6Var, 3);
    }

    @Override // nj0
    public final boolean a(d67 d67Var) {
        y57 y57Var = i().b;
        y57Var.getClass();
        y57 y57Var2 = d67Var.b;
        return y57Var2 != null && y57Var2.a.equals(y57Var.a) && y57Var2.e.equals(y57Var.e) && Objects.equals(y57Var2.c, y57Var.c);
    }

    @Override // nj0
    public final u67 c(qc7 qc7Var, z63 z63Var, long j) {
        int intValue = ((Integer) qc7Var.a).intValue() - this.Q;
        lr b = b(qc7Var);
        gy3 gy3Var = new gy3(this.d.c, 0, qc7Var);
        int i = this.Q + intValue;
        cb3 cb3Var = this.J;
        kmc kmcVar = this.G;
        long j2 = this.N;
        jw8 jw8Var = this.g;
        jw8Var.getClass();
        gb3 gb3Var = new gb3(i, cb3Var, this.o, intValue, this.k, kmcVar, this.m, gy3Var, this.n, b, j2, this.z, z63Var, this.l, this.y, jw8Var);
        this.v.put(i, gb3Var);
        return gb3Var;
    }

    @Override // nj0
    public final synchronized d67 i() {
        return this.R;
    }

    @Override // nj0
    public final void k() {
        this.z.g();
    }

    @Override // nj0
    public final void m(kmc kmcVar) {
        this.G = kmcVar;
        Looper myLooper = Looper.myLooper();
        jw8 jw8Var = this.g;
        jw8Var.getClass();
        jy3 jy3Var = this.m;
        jy3Var.g0(myLooper, jw8Var);
        jy3Var.d();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new ma7("DashMediaSource");
        this.I = swc.r(null);
        D();
    }

    @Override // nj0
    public final void o(u67 u67Var) {
        gb3 gb3Var = (gb3) u67Var;
        hw8 hw8Var = gb3Var.y;
        hw8Var.r = true;
        hw8Var.d.removeCallbacksAndMessages(null);
        for (km2 km2Var : gb3Var.L) {
            km2Var.E(gb3Var);
        }
        gb3Var.K = null;
        this.v.remove(gb3Var.a);
    }

    @Override // nj0
    public final void q() {
        this.K = false;
        this.E = null;
        ma7 ma7Var = this.F;
        if (ma7Var != null) {
            ma7Var.l0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = x06.u(new cp6(this.D));
            this.A.clear();
            this.C = null;
        }
        this.H = null;
        Handler handler = this.I;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.I = null;
        }
        this.N = -9223372036854775807L;
        this.O = 0;
        this.P = -9223372036854775807L;
        this.v.clear();
        qqa qqaVar = this.o;
        ((HashMap) qqaVar.b).clear();
        ((HashMap) qqaVar.c).clear();
        ((HashMap) qqaVar.d).clear();
        this.m.release();
    }

    @Override // nj0
    public final synchronized void t(d67 d67Var) {
        this.R = d67Var;
        this.S = d67Var.c;
    }

    public final synchronized x57 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        ma7 ma7Var = this.F;
        ib3 ib3Var = new ib3(this);
        synchronized (t4e.b) {
            z = t4e.c;
        }
        if (z) {
            ib3Var.a();
            return;
        }
        if (ma7Var == null) {
            ma7Var = new ma7("SntpClient");
        }
        ma7Var.C0(new fo2((byte) 27), new ap8(ib3Var, (byte) 21), 1);
    }

    public final void x(de8 de8Var, long j, long j2) {
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        this.n.getClass();
        this.r.p(on6Var, de8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        b2e.e("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.N = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        z(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0191, code lost:
    
        r14 = r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:253:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(boolean z) {
        qm8 qm8Var;
        long j;
        long j2;
        lb3 lb3Var;
        long j3;
        boolean z2;
        long j4;
        cb3 cb3Var;
        boolean z3;
        long j5;
        long j6;
        qm8 qm8Var2;
        long j7;
        int i;
        long j8;
        x57 x57Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        km2[] km2VarArr;
        hb3 hb3Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                gb3 gb3Var = (gb3) sparseArray3.valueAt(i3);
                cb3 cb3Var2 = this.J;
                int i4 = keyAt - this.Q;
                gb3Var.O = cb3Var2;
                gb3Var.P = i4;
                hw8 hw8Var = gb3Var.y;
                hw8Var.n = z5;
                hw8Var.f = cb3Var2;
                Iterator it = hw8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < hw8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                km2[] km2VarArr2 = gb3Var.L;
                if (km2VarArr2 != null) {
                    int length = km2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        bg3 bg3Var = km2VarArr2[i6].e;
                        zf3[] zf3VarArr = bg3Var.h;
                        try {
                            bg3Var.j = cb3Var2;
                            bg3Var.k = i4;
                            long d = cb3Var2.d(i4);
                            ArrayList a = bg3Var.a();
                            sparseArray2 = sparseArray3;
                            km2VarArr = km2VarArr2;
                            int i7 = 0;
                            while (i7 < zf3VarArr.length) {
                                try {
                                    zf3[] zf3VarArr2 = zf3VarArr;
                                    zf3VarArr2[i7] = zf3VarArr2[i7].a(d, (ns9) a.get(bg3Var.i.j(i7)));
                                    i7++;
                                    zf3VarArr = zf3VarArr2;
                                } catch (fk0 e) {
                                    e = e;
                                    bg3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    km2VarArr2 = km2VarArr;
                                }
                            }
                        } catch (fk0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            km2VarArr = km2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        km2VarArr2 = km2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    gb3Var.K.R(gb3Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                gb3Var.Q = cb3Var2.b(i4).d;
                for (hc4 hc4Var : gb3Var.M) {
                    Iterator it2 = gb3Var.Q.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            ic4 ic4Var = (ic4) it2.next();
                            if (ic4Var.a().equals(hc4Var.e.a())) {
                                hc4Var.b(ic4Var, (cb3Var2.d && i4 == cb3Var2.l.size() + (-1)) ? z4 : false);
                            }
                        }
                    }
                }
            } else {
                sparseArray = sparseArray3;
                i2 = i3;
            }
            i3 = i2 + 1;
            sparseArray3 = sparseArray;
            z5 = false;
        }
        int i8 = 1;
        qm8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        qm8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long X = swc.X(swc.G(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long X2 = swc.X(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            qm8Var = b;
            if (i9 >= list.size()) {
                j = 0;
                break;
            }
            ia iaVar = (ia) list.get(i9);
            j = 0;
            List list2 = iaVar.c;
            int i10 = iaVar.b;
            boolean z6 = (i10 == i8 || i10 == 2) ? false : true;
            if ((!v || !z6) && !list2.isEmpty()) {
                mb3 b3 = ((ns9) list2.get(0)).b();
                if (b3 == null || b3.Y1(d3, X) == 0) {
                    break;
                } else {
                    X2 = Math.max(X2, b3.d(b3.u(d3, X)) + X2);
                }
            }
            i9++;
            i8 = 1;
            b = qm8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long X3 = swc.X(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = X2;
                lb3Var = this;
                j3 = j14;
                break;
            }
            ia iaVar2 = (ia) list3.get(i11);
            long j15 = X3;
            List list4 = iaVar2.c;
            int i12 = iaVar2.b;
            boolean z7 = (i12 == 1 || i12 == 2) ? false : true;
            if ((v2 && z7) || list4.isEmpty()) {
                j10 = X2;
            } else {
                mb3 b4 = ((ns9) list4.get(0)).b();
                if (b4 == null) {
                    j3 = j15 + d2;
                    lb3Var = this;
                    j2 = X2;
                    break;
                }
                long Y1 = b4.Y1(d2, X);
                if (Y1 == j) {
                    lb3Var = this;
                    j2 = X2;
                    j3 = j15;
                    break;
                } else {
                    j10 = X2;
                    long u = (b4.u(d2, X) + Y1) - 1;
                    j14 = Math.min(j14, b4.l(u, d2) + b4.d(u) + j15);
                }
            }
            i11++;
            X3 = j15;
            X2 = j10;
        }
        if (lb3Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                mb3 b5 = ((ns9) ((ia) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.v1()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = lb3Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - swc.X(j16));
                    long j17 = j3 - j4;
                    cb3Var = lb3Var.J;
                    if (cb3Var.d) {
                        tjf.q(cb3Var.a != -9223372036854775807L);
                        long X4 = (X - swc.X(lb3Var.J.a)) - j4;
                        x57 x57Var2 = lb3Var.i().c;
                        long n0 = swc.n0(X4);
                        j5 = -9223372036854775807L;
                        long j18 = x57Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(n0, j18);
                        } else {
                            w57 w57Var = lb3Var.J.j;
                            if (w57Var != null) {
                                long j19 = w57Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(n0, j19);
                                }
                            }
                            j8 = n0;
                        }
                        long n02 = swc.n0(X4 - j17);
                        if (n02 < j && j8 > j) {
                            n02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = lb3Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            n02 = Math.min(n02 + j20, n0);
                        }
                        long j21 = n02;
                        long j22 = x57Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = swc.k(j22, j21, n0);
                        } else {
                            w57 w57Var2 = lb3Var.J.j;
                            if (w57Var2 != null) {
                                long j23 = w57Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = swc.k(j23, j21, n0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            x57Var = lb3Var.S;
                        }
                        long j26 = x57Var.a;
                        if (j26 == -9223372036854775807L) {
                            cb3 cb3Var3 = lb3Var.J;
                            w57 w57Var3 = cb3Var3.j;
                            if (w57Var3 != null) {
                                long j27 = w57Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = cb3Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = lb3Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = swc.k(swc.n0(X4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = x57Var2.d;
                        if (f3 == -3.4028235E38f) {
                            w57 w57Var4 = lb3Var.J.j;
                            f3 = w57Var4 != null ? w57Var4.d : -3.4028235E38f;
                        }
                        float f4 = x57Var2.e;
                        if (f4 == -3.4028235E38f) {
                            w57 w57Var5 = lb3Var.J.j;
                            f4 = w57Var5 != null ? w57Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            w57 w57Var6 = lb3Var.J.j;
                            j9 = X4;
                            z3 = z8;
                            if (w57Var6 == null || w57Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                w57 w57Var7 = new w57();
                                w57Var7.a = j26;
                                w57Var7.b = j24;
                                w57Var7.c = j28;
                                w57Var7.d = f3;
                                w57Var7.e = f2;
                                lb3Var.C(new x57(w57Var7));
                                long n03 = swc.n0(j4) + lb3Var.J.a;
                                long X5 = j9 - swc.X(lb3Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = X5 >= min ? min : X5;
                                j6 = n03;
                                qm8Var2 = qm8Var;
                            }
                        } else {
                            f = f4;
                            j9 = X4;
                            z3 = z8;
                        }
                        f2 = f;
                        w57 w57Var72 = new w57();
                        w57Var72.a = j26;
                        w57Var72.b = j24;
                        w57Var72.c = j28;
                        w57Var72.d = f3;
                        w57Var72.e = f2;
                        lb3Var.C(new x57(w57Var72));
                        long n032 = swc.n0(j4) + lb3Var.J.a;
                        long X52 = j9 - swc.X(lb3Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (X52 >= min2) {
                        }
                        j6 = n032;
                        qm8Var2 = qm8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        qm8Var2 = qm8Var;
                        j7 = j;
                    }
                    long X6 = j4 - swc.X(qm8Var2.b);
                    cb3 cb3Var4 = lb3Var.J;
                    lb3Var.n(new jb3(cb3Var4.a, j6, lb3Var.N, lb3Var.Q, X6, j17, j7, cb3Var4, lb3Var.i(), lb3Var.J.d ? lb3Var.u() : null));
                    if (lb3Var.i) {
                        return;
                    }
                    lb3Var.I.removeCallbacks(hb3Var);
                    if (z3) {
                        Handler handler = lb3Var.I;
                        cb3 cb3Var5 = lb3Var.J;
                        long G = swc.G(lb3Var.N);
                        int size2 = cb3Var5.l.size() - 1;
                        qm8 b6 = cb3Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long X7 = swc.X(j29);
                        long d4 = cb3Var5.d(size2);
                        long X8 = swc.X(G);
                        long X9 = swc.X(cb3Var5.a);
                        long X10 = swc.X(cb3Var5.e);
                        if (X10 == j5 || X10 >= 5000000) {
                            X10 = 5000000;
                        }
                        int i14 = 0;
                        while (i14 < list5.size()) {
                            List list6 = ((ia) list5.get(i14)).c;
                            if (list6.isEmpty()) {
                                i = i14;
                            } else {
                                i = i14;
                                mb3 b7 = ((ns9) list6.get(0)).b();
                                if (b7 != null) {
                                    long K = (b7.K(d4, X8) + (X9 + X7)) - X8;
                                    if (K > j && (K < X10 - 100000 || (K > X10 && K < X10 + 100000))) {
                                        X10 = K;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(hb3Var, xff.b(X10, 1000L, RoundingMode.CEILING));
                    }
                    if (lb3Var.K) {
                        lb3Var.D();
                        return;
                    }
                    if (z) {
                        cb3 cb3Var6 = lb3Var.J;
                        if (cb3Var6.d) {
                            long j30 = cb3Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                lb3Var.I.postDelayed(lb3Var.w, Math.max(j, (lb3Var.L + j30) - SystemClock.elapsedRealtime()));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            j4 = j2;
            long j172 = j3 - j4;
            cb3Var = lb3Var.J;
            if (cb3Var.d) {
            }
            long X62 = j4 - swc.X(qm8Var2.b);
            cb3 cb3Var42 = lb3Var.J;
            lb3Var.n(new jb3(cb3Var42.a, j6, lb3Var.N, lb3Var.Q, X62, j172, j7, cb3Var42, lb3Var.i(), lb3Var.J.d ? lb3Var.u() : null));
            if (lb3Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        cb3Var = lb3Var.J;
        if (cb3Var.d) {
        }
        long X622 = j4 - swc.X(qm8Var2.b);
        cb3 cb3Var422 = lb3Var.J;
        lb3Var.n(new jb3(cb3Var422.a, j6, lb3Var.N, lb3Var.Q, X622, j1722, j7, cb3Var422, lb3Var.i(), lb3Var.J.d ? lb3Var.u() : null));
        if (lb3Var.i) {
        }
    }
}
