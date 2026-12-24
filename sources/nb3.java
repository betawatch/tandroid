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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nb3 extends nj0 {
    public final HashMap A;
    public b16 B;
    public fp6 C;
    public final Uri D;
    public mc3 E;
    public bb7 F;
    public snc G;
    public IOException H;
    public Handler I;
    public eb3 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public s67 R;
    public m67 S;
    public final boolean i;
    public final kc3 j;
    public final bm2 k;
    public final ho2 l;
    public final ly3 m;
    public final sye n;
    public final qra o;
    public final short p;
    public final int q;
    public final lr r;
    public final cf8 s;
    public final ew6 t;
    public final Object u;
    public final SparseArray v;
    public final jb3 w;
    public final jb3 x;
    public final qb5 y;
    public final zn6 z;

    static {
        t67.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [jb3] */
    /* JADX WARN: Type inference failed for: r2v9, types: [jb3] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public nb3(s67 s67Var, kc3 kc3Var, cf8 cf8Var, bm2 bm2Var, ho2 ho2Var, ly3 ly3Var, sye syeVar, long j, long j2) {
        this.R = s67Var;
        this.S = s67Var.c;
        Uri uri = s67Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = kc3Var;
        this.s = cf8Var;
        this.k = bm2Var;
        this.m = ly3Var;
        this.n = syeVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = ho2Var;
        this.o = new qra((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = b16.u(new fp6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new qb5(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new ew6(this);
        this.z = new fxd(this, (byte) 24);
        this.w = new Runnable(this) { // from class: jb3
            public final /* synthetic */ nb3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                nb3 nb3Var = this.b;
                switch (b2) {
                    case 0:
                        nb3Var.D();
                        break;
                    default:
                        try {
                            nb3Var.z(false);
                            break;
                        } catch (Exception e) {
                            nb3Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: jb3
            public final /* synthetic */ nb3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                nb3 nb3Var = this.b;
                switch (b22) {
                    case 0:
                        nb3Var.D();
                        break;
                    default:
                        try {
                            nb3Var.z(false);
                            break;
                        } catch (Exception e) {
                            nb3Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(qn8 qn8Var) {
        List list = qn8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(z53 z53Var, cf8 cf8Var) {
        mc3 mc3Var = this.E;
        Uri parse = Uri.parse(z53Var.c);
        Map map = Collections.EMPTY_MAP;
        alf.l(parse, "The uri must be set.");
        this.F.C0(new df8(mc3Var, new sc3(parse, 1, null, map, 0L, -1L, null, 1), 5, cf8Var), new kb3(this), 1);
    }

    public final fp6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        fp6 fp6Var = this.C;
        if (fp6Var != null && !hashMap.containsKey(fp6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                fp6 fp6Var2 = (fp6) this.B.get(i);
                if (fp6Var2.b.equals(this.C.b)) {
                    this.C = fp6Var2;
                    return fp6Var2;
                }
            }
        }
        fp6 fp6Var3 = (fp6) this.B.get(0);
        fp6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            fp6 fp6Var4 = (fp6) this.B.get(i2);
            Long l = (Long) hashMap.get(fp6Var4.b);
            if (l == null) {
                this.C = fp6Var4;
                return fp6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                fp6Var3 = fp6Var4;
            }
        }
        this.C = fp6Var3;
        return fp6Var3;
    }

    public final synchronized void C(m67 m67Var) {
        this.S = m67Var;
    }

    public final void D() {
        fp6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.Y()) {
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
        alf.l(uri, "The uri must be set.");
        df8 df8Var = new df8(this.E, new sc3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        ew6 ew6Var = this.t;
        this.n.getClass();
        this.F.C0(df8Var, ew6Var, 3);
    }

    @Override // nj0
    public final boolean a(s67 s67Var) {
        n67 n67Var = i().b;
        n67Var.getClass();
        n67 n67Var2 = s67Var.b;
        return n67Var2 != null && n67Var2.a.equals(n67Var.a) && n67Var2.e.equals(n67Var.e) && Objects.equals(n67Var2.c, n67Var.c);
    }

    @Override // nj0
    public final j77 c(fd7 fd7Var, b73 b73Var, long j) {
        int intValue = ((Integer) fd7Var.a).intValue() - this.Q;
        lr b = b(fd7Var);
        iy3 iy3Var = new iy3(this.d.c, 0, fd7Var);
        int i = this.Q + intValue;
        eb3 eb3Var = this.J;
        snc sncVar = this.G;
        long j2 = this.N;
        jx8 jx8Var = this.g;
        jx8Var.getClass();
        ib3 ib3Var = new ib3(i, eb3Var, this.o, intValue, this.k, sncVar, this.m, iy3Var, this.n, b, j2, this.z, b73Var, this.l, this.y, jx8Var);
        this.v.put(i, ib3Var);
        return ib3Var;
    }

    @Override // nj0
    public final synchronized s67 i() {
        return this.R;
    }

    @Override // nj0
    public final void k() {
        this.z.g();
    }

    @Override // nj0
    public final void m(snc sncVar) {
        this.G = sncVar;
        Looper myLooper = Looper.myLooper();
        jx8 jx8Var = this.g;
        jx8Var.getClass();
        ly3 ly3Var = this.m;
        ly3Var.h0(myLooper, jx8Var);
        ly3Var.d();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new bb7("DashMediaSource");
        this.I = ayc.r(null);
        D();
    }

    @Override // nj0
    public final void o(j77 j77Var) {
        ib3 ib3Var = (ib3) j77Var;
        hx8 hx8Var = ib3Var.y;
        hx8Var.r = true;
        hx8Var.d.removeCallbacksAndMessages(null);
        for (mm2 mm2Var : ib3Var.L) {
            mm2Var.E(ib3Var);
        }
        ib3Var.K = null;
        this.v.remove(ib3Var.a);
    }

    @Override // nj0
    public final void q() {
        this.K = false;
        this.E = null;
        bb7 bb7Var = this.F;
        if (bb7Var != null) {
            bb7Var.l0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = b16.u(new fp6(this.D));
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
        qra qraVar = this.o;
        ((HashMap) qraVar.b).clear();
        ((HashMap) qraVar.c).clear();
        ((HashMap) qraVar.d).clear();
        this.m.release();
    }

    @Override // nj0
    public final synchronized void t(s67 s67Var) {
        this.R = s67Var;
        this.S = s67Var.c;
    }

    public final synchronized m67 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        bb7 bb7Var = this.F;
        kb3 kb3Var = new kb3(this);
        synchronized (x5e.b) {
            z = x5e.c;
        }
        if (z) {
            kb3Var.a();
            return;
        }
        if (bb7Var == null) {
            bb7Var = new bb7("SntpClient");
        }
        bb7Var.C0(new ho2((byte) 27), new zp8(kb3Var, (byte) 21), 1);
    }

    public final void x(df8 df8Var, long j, long j2) {
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        this.n.getClass();
        this.r.p(rn6Var, df8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        j3e.e("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        qn8 qn8Var;
        long j;
        long j2;
        nb3 nb3Var;
        long j3;
        boolean z2;
        long j4;
        eb3 eb3Var;
        boolean z3;
        long j5;
        long j6;
        qn8 qn8Var2;
        long j7;
        int i;
        long j8;
        m67 m67Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        mm2[] mm2VarArr;
        jb3 jb3Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                ib3 ib3Var = (ib3) sparseArray3.valueAt(i3);
                eb3 eb3Var2 = this.J;
                int i4 = keyAt - this.Q;
                ib3Var.O = eb3Var2;
                ib3Var.P = i4;
                hx8 hx8Var = ib3Var.y;
                hx8Var.n = z5;
                hx8Var.f = eb3Var2;
                Iterator it = hx8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < hx8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                mm2[] mm2VarArr2 = ib3Var.L;
                if (mm2VarArr2 != null) {
                    int length = mm2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        dg3 dg3Var = mm2VarArr2[i6].e;
                        bg3[] bg3VarArr = dg3Var.h;
                        try {
                            dg3Var.j = eb3Var2;
                            dg3Var.k = i4;
                            long d = eb3Var2.d(i4);
                            ArrayList a = dg3Var.a();
                            sparseArray2 = sparseArray3;
                            mm2VarArr = mm2VarArr2;
                            int i7 = 0;
                            while (i7 < bg3VarArr.length) {
                                try {
                                    bg3[] bg3VarArr2 = bg3VarArr;
                                    bg3VarArr2[i7] = bg3VarArr2[i7].a(d, (nt9) a.get(dg3Var.i.j(i7)));
                                    i7++;
                                    bg3VarArr = bg3VarArr2;
                                } catch (fk0 e) {
                                    e = e;
                                    dg3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    mm2VarArr2 = mm2VarArr;
                                }
                            }
                        } catch (fk0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            mm2VarArr = mm2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        mm2VarArr2 = mm2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    ib3Var.K.R(ib3Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                ib3Var.Q = eb3Var2.b(i4).d;
                for (jc4 jc4Var : ib3Var.M) {
                    Iterator it2 = ib3Var.Q.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            kc4 kc4Var = (kc4) it2.next();
                            if (kc4Var.a().equals(jc4Var.e.a())) {
                                jc4Var.b(kc4Var, (eb3Var2.d && i4 == eb3Var2.l.size() + (-1)) ? z4 : false);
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
        qn8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        qn8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long X = ayc.X(ayc.G(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long X2 = ayc.X(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            qn8Var = b;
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
                ob3 b3 = ((nt9) list2.get(0)).b();
                if (b3 == null || b3.Y1(d3, X) == 0) {
                    break;
                } else {
                    X2 = Math.max(X2, b3.d(b3.u(d3, X)) + X2);
                }
            }
            i9++;
            i8 = 1;
            b = qn8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long X3 = ayc.X(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = X2;
                nb3Var = this;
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
                ob3 b4 = ((nt9) list4.get(0)).b();
                if (b4 == null) {
                    j3 = j15 + d2;
                    nb3Var = this;
                    j2 = X2;
                    break;
                }
                long Y1 = b4.Y1(d2, X);
                if (Y1 == j) {
                    nb3Var = this;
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
        if (nb3Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                ob3 b5 = ((nt9) ((ia) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.w1()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = nb3Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - ayc.X(j16));
                    long j17 = j3 - j4;
                    eb3Var = nb3Var.J;
                    if (eb3Var.d) {
                        alf.q(eb3Var.a != -9223372036854775807L);
                        long X4 = (X - ayc.X(nb3Var.J.a)) - j4;
                        m67 m67Var2 = nb3Var.i().c;
                        long n0 = ayc.n0(X4);
                        j5 = -9223372036854775807L;
                        long j18 = m67Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(n0, j18);
                        } else {
                            l67 l67Var = nb3Var.J.j;
                            if (l67Var != null) {
                                long j19 = l67Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(n0, j19);
                                }
                            }
                            j8 = n0;
                        }
                        long n02 = ayc.n0(X4 - j17);
                        if (n02 < j && j8 > j) {
                            n02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = nb3Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            n02 = Math.min(n02 + j20, n0);
                        }
                        long j21 = n02;
                        long j22 = m67Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = ayc.k(j22, j21, n0);
                        } else {
                            l67 l67Var2 = nb3Var.J.j;
                            if (l67Var2 != null) {
                                long j23 = l67Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = ayc.k(j23, j21, n0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            m67Var = nb3Var.S;
                        }
                        long j26 = m67Var.a;
                        if (j26 == -9223372036854775807L) {
                            eb3 eb3Var3 = nb3Var.J;
                            l67 l67Var3 = eb3Var3.j;
                            if (l67Var3 != null) {
                                long j27 = l67Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = eb3Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = nb3Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = ayc.k(ayc.n0(X4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = m67Var2.d;
                        if (f3 == -3.4028235E38f) {
                            l67 l67Var4 = nb3Var.J.j;
                            f3 = l67Var4 != null ? l67Var4.d : -3.4028235E38f;
                        }
                        float f4 = m67Var2.e;
                        if (f4 == -3.4028235E38f) {
                            l67 l67Var5 = nb3Var.J.j;
                            f4 = l67Var5 != null ? l67Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            l67 l67Var6 = nb3Var.J.j;
                            j9 = X4;
                            z3 = z8;
                            if (l67Var6 == null || l67Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                l67 l67Var7 = new l67();
                                l67Var7.a = j26;
                                l67Var7.b = j24;
                                l67Var7.c = j28;
                                l67Var7.d = f3;
                                l67Var7.e = f2;
                                nb3Var.C(new m67(l67Var7));
                                long n03 = ayc.n0(j4) + nb3Var.J.a;
                                long X5 = j9 - ayc.X(nb3Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = X5 >= min ? min : X5;
                                j6 = n03;
                                qn8Var2 = qn8Var;
                            }
                        } else {
                            f = f4;
                            j9 = X4;
                            z3 = z8;
                        }
                        f2 = f;
                        l67 l67Var72 = new l67();
                        l67Var72.a = j26;
                        l67Var72.b = j24;
                        l67Var72.c = j28;
                        l67Var72.d = f3;
                        l67Var72.e = f2;
                        nb3Var.C(new m67(l67Var72));
                        long n032 = ayc.n0(j4) + nb3Var.J.a;
                        long X52 = j9 - ayc.X(nb3Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (X52 >= min2) {
                        }
                        j6 = n032;
                        qn8Var2 = qn8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        qn8Var2 = qn8Var;
                        j7 = j;
                    }
                    long X6 = j4 - ayc.X(qn8Var2.b);
                    eb3 eb3Var4 = nb3Var.J;
                    nb3Var.n(new lb3(eb3Var4.a, j6, nb3Var.N, nb3Var.Q, X6, j17, j7, eb3Var4, nb3Var.i(), nb3Var.J.d ? nb3Var.u() : null));
                    if (nb3Var.i) {
                        return;
                    }
                    nb3Var.I.removeCallbacks(jb3Var);
                    if (z3) {
                        Handler handler = nb3Var.I;
                        eb3 eb3Var5 = nb3Var.J;
                        long G = ayc.G(nb3Var.N);
                        int size2 = eb3Var5.l.size() - 1;
                        qn8 b6 = eb3Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long X7 = ayc.X(j29);
                        long d4 = eb3Var5.d(size2);
                        long X8 = ayc.X(G);
                        long X9 = ayc.X(eb3Var5.a);
                        long X10 = ayc.X(eb3Var5.e);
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
                                ob3 b7 = ((nt9) list6.get(0)).b();
                                if (b7 != null) {
                                    long K = (b7.K(d4, X8) + (X9 + X7)) - X8;
                                    if (K > j && (K < X10 - 100000 || (K > X10 && K < X10 + 100000))) {
                                        X10 = K;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(jb3Var, fhf.b(X10, 1000L, RoundingMode.CEILING));
                    }
                    if (nb3Var.K) {
                        nb3Var.D();
                        return;
                    }
                    if (z) {
                        eb3 eb3Var6 = nb3Var.J;
                        if (eb3Var6.d) {
                            long j30 = eb3Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                nb3Var.I.postDelayed(nb3Var.w, Math.max(j, (nb3Var.L + j30) - SystemClock.elapsedRealtime()));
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
            eb3Var = nb3Var.J;
            if (eb3Var.d) {
            }
            long X62 = j4 - ayc.X(qn8Var2.b);
            eb3 eb3Var42 = nb3Var.J;
            nb3Var.n(new lb3(eb3Var42.a, j6, nb3Var.N, nb3Var.Q, X62, j172, j7, eb3Var42, nb3Var.i(), nb3Var.J.d ? nb3Var.u() : null));
            if (nb3Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        eb3Var = nb3Var.J;
        if (eb3Var.d) {
        }
        long X622 = j4 - ayc.X(qn8Var2.b);
        eb3 eb3Var422 = nb3Var.J;
        nb3Var.n(new lb3(eb3Var422.a, j6, nb3Var.N, nb3Var.Q, X622, j1722, j7, eb3Var422, nb3Var.i(), nb3Var.J.d ? nb3Var.u() : null));
        if (nb3Var.i) {
        }
    }
}
