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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class h83 extends ph0 {
    public final HashMap A;
    public is5 B;
    public wf6 C;
    public final Uri D;
    public g93 E;
    public n17 F;
    public s8c G;
    public IOException H;
    public Handler I;
    public y73 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public bx6 R;
    public vw6 S;
    public final boolean i;
    public final e93 j;
    public final aj2 k;
    public final wk7 l;
    public final qt3 m;
    public final qdf n;
    public final gea o;
    public final short p;
    public final int q;
    public final wp r;
    public final g38 s;
    public final ks9 t;
    public final Object u;
    public final SparseArray v;
    public final d83 w;
    public final d83 x;
    public final rfd y;
    public final qe6 z;

    static {
        cx6.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [d83] */
    /* JADX WARN: Type inference failed for: r2v9, types: [d83] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public h83(bx6 bx6Var, e93 e93Var, g38 g38Var, aj2 aj2Var, wk7 wk7Var, qt3 qt3Var, qdf qdfVar, long j, long j2) {
        this.R = bx6Var;
        this.S = bx6Var.c;
        Uri uri = bx6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = e93Var;
        this.s = g38Var;
        this.k = aj2Var;
        this.m = qt3Var;
        this.n = qdfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = wk7Var;
        this.o = new gea((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = is5.u(new wf6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new rfd(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new ks9(this, (byte) 25);
        this.z = new uu2(this);
        this.w = new Runnable(this) { // from class: d83
            public final /* synthetic */ h83 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                h83 h83Var = this.b;
                switch (b2) {
                    case 0:
                        h83Var.D();
                        break;
                    default:
                        try {
                            h83Var.z(false);
                            break;
                        } catch (Exception e) {
                            h83Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: d83
            public final /* synthetic */ h83 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                h83 h83Var = this.b;
                switch (b22) {
                    case 0:
                        h83Var.D();
                        break;
                    default:
                        try {
                            h83Var.z(false);
                            break;
                        } catch (Exception e) {
                            h83Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(ub8 ub8Var) {
        List list = ub8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((fa) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(w23 w23Var, g38 g38Var) {
        g93 g93Var = this.E;
        Uri parse = Uri.parse(w23Var.c);
        Map map = Collections.EMPTY_MAP;
        v2f.l(parse, "The uri must be set.");
        this.F.y0(new h38(g93Var, new m93(parse, 1, null, map, 0L, -1L, null, 1), 5, g38Var), new e83(this), 1);
    }

    public final wf6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        wf6 wf6Var = this.C;
        if (wf6Var != null && !hashMap.containsKey(wf6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                wf6 wf6Var2 = (wf6) this.B.get(i);
                if (wf6Var2.b.equals(this.C.b)) {
                    this.C = wf6Var2;
                    return wf6Var2;
                }
            }
        }
        wf6 wf6Var3 = (wf6) this.B.get(0);
        wf6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            wf6 wf6Var4 = (wf6) this.B.get(i2);
            Long l = (Long) hashMap.get(wf6Var4.b);
            if (l == null) {
                this.C = wf6Var4;
                return wf6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                wf6Var3 = wf6Var4;
            }
        }
        this.C = wf6Var3;
        return wf6Var3;
    }

    public final synchronized void C(vw6 vw6Var) {
        this.S = vw6Var;
    }

    public final void D() {
        wf6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.V()) {
            return;
        }
        if (this.F.Z()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        v2f.l(uri, "The uri must be set.");
        h38 h38Var = new h38(this.E, new m93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        ks9 ks9Var = this.t;
        this.n.getClass();
        this.F.y0(h38Var, ks9Var, 3);
    }

    @Override // ph0
    public final boolean a(bx6 bx6Var) {
        ww6 ww6Var = i().b;
        ww6Var.getClass();
        ww6 ww6Var2 = bx6Var.b;
        return ww6Var2 != null && ww6Var2.a.equals(ww6Var.a) && ww6Var2.e.equals(ww6Var.e) && Objects.equals(ww6Var2.c, ww6Var.c);
    }

    @Override // ph0
    public final tx6 c(r37 r37Var, n17 n17Var, long j) {
        int intValue = ((Integer) r37Var.a).intValue() - this.Q;
        wp b = b(r37Var);
        nt3 nt3Var = new nt3(this.d.c, 0, r37Var);
        int i = this.Q + intValue;
        y73 y73Var = this.J;
        s8c s8cVar = this.G;
        long j2 = this.N;
        nl8 nl8Var = this.g;
        nl8Var.getClass();
        c83 c83Var = new c83(i, y73Var, this.o, intValue, this.k, s8cVar, this.m, nt3Var, this.n, b, j2, this.z, n17Var, this.l, this.y, nl8Var);
        this.v.put(i, c83Var);
        return c83Var;
    }

    @Override // ph0
    public final synchronized bx6 i() {
        return this.R;
    }

    @Override // ph0
    public final void k() {
        this.z.g();
    }

    @Override // ph0
    public final void m(s8c s8cVar) {
        this.G = s8cVar;
        Looper myLooper = Looper.myLooper();
        nl8 nl8Var = this.g;
        nl8Var.getClass();
        qt3 qt3Var = this.m;
        qt3Var.s(myLooper, nl8Var);
        qt3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new n17("DashMediaSource");
        this.I = gic.q(null);
        D();
    }

    @Override // ph0
    public final void o(tx6 tx6Var) {
        c83 c83Var = (c83) tx6Var;
        ll8 ll8Var = c83Var.y;
        ll8Var.r = true;
        ll8Var.d.removeCallbacksAndMessages(null);
        for (lj2 lj2Var : c83Var.I) {
            lj2Var.C(c83Var);
        }
        c83Var.H = null;
        this.v.remove(c83Var.a);
    }

    @Override // ph0
    public final void q() {
        this.K = false;
        this.E = null;
        n17 n17Var = this.F;
        if (n17Var != null) {
            n17Var.h0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = is5.u(new wf6(this.D));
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
        gea geaVar = this.o;
        ((HashMap) geaVar.a).clear();
        ((HashMap) geaVar.b).clear();
        ((HashMap) geaVar.c).clear();
        this.m.release();
    }

    @Override // ph0
    public final synchronized void t(bx6 bx6Var) {
        this.R = bx6Var;
        this.S = bx6Var.c;
    }

    public final synchronized vw6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        n17 n17Var = this.F;
        e83 e83Var = new e83(this);
        synchronized (pod.b) {
            z = pod.c;
        }
        if (z) {
            e83Var.a();
            return;
        }
        if (n17Var == null) {
            n17Var = new n17("SntpClient");
        }
        n17Var.y0(new jj5((byte) 26), new u59(e83Var, (byte) 11), 1);
    }

    public final void x(h38 h38Var, long j, long j2) {
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        t7b t7bVar = h38Var.d;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        this.n.getClass();
        this.r.o(ie6Var, h38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        amd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        ub8 ub8Var;
        long j;
        long j2;
        h83 h83Var;
        long j3;
        boolean z2;
        long j4;
        y73 y73Var;
        boolean z3;
        long j5;
        long j6;
        ub8 ub8Var2;
        long j7;
        int i;
        long j8;
        vw6 vw6Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        lj2[] lj2VarArr;
        d83 d83Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                c83 c83Var = (c83) sparseArray3.valueAt(i3);
                y73 y73Var2 = this.J;
                int i4 = keyAt - this.Q;
                c83Var.L = y73Var2;
                c83Var.M = i4;
                ll8 ll8Var = c83Var.y;
                ll8Var.n = z5;
                ll8Var.f = y73Var2;
                Iterator it = ll8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < ll8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                lj2[] lj2VarArr2 = c83Var.I;
                if (lj2VarArr2 != null) {
                    int length = lj2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        oc3 oc3Var = lj2VarArr2[i6].e;
                        mc3[] mc3VarArr = oc3Var.h;
                        try {
                            oc3Var.j = y73Var2;
                            oc3Var.k = i4;
                            long d = y73Var2.d(i4);
                            ArrayList a = oc3Var.a();
                            sparseArray2 = sparseArray3;
                            lj2VarArr = lj2VarArr2;
                            int i7 = 0;
                            while (i7 < mc3VarArr.length) {
                                try {
                                    mc3[] mc3VarArr2 = mc3VarArr;
                                    mc3VarArr2[i7] = mc3VarArr2[i7].a(d, (eh9) a.get(oc3Var.i.j(i7)));
                                    i7++;
                                    mc3VarArr = mc3VarArr2;
                                } catch (hi0 e) {
                                    e = e;
                                    oc3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    lj2VarArr2 = lj2VarArr;
                                }
                            }
                        } catch (hi0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            lj2VarArr = lj2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        lj2VarArr2 = lj2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    c83Var.H.t(c83Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                c83Var.N = y73Var2.b(i4).d;
                for (i74 i74Var : c83Var.J) {
                    Iterator it2 = c83Var.N.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            j74 j74Var = (j74) it2.next();
                            if (j74Var.a().equals(i74Var.e.a())) {
                                i74Var.b(j74Var, (y73Var2.d && i4 == y73Var2.l.size() + (-1)) ? z4 : false);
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
        ub8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        ub8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long T = gic.T(gic.E(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long T2 = gic.T(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            ub8Var = b;
            if (i9 >= list.size()) {
                j = 0;
                break;
            }
            fa faVar = (fa) list.get(i9);
            j = 0;
            List list2 = faVar.c;
            int i10 = faVar.b;
            boolean z6 = (i10 == i8 || i10 == 2) ? false : true;
            if ((!v || !z6) && !list2.isEmpty()) {
                i83 b3 = ((eh9) list2.get(0)).b();
                if (b3 == null || b3.Y(d3, T) == 0) {
                    break;
                } else {
                    T2 = Math.max(T2, b3.f(b3.l(d3, T)) + T2);
                }
            }
            i9++;
            i8 = 1;
            b = ub8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long T3 = gic.T(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = T2;
                h83Var = this;
                j3 = j14;
                break;
            }
            fa faVar2 = (fa) list3.get(i11);
            long j15 = T3;
            List list4 = faVar2.c;
            int i12 = faVar2.b;
            boolean z7 = (i12 == 1 || i12 == 2) ? false : true;
            if ((v2 && z7) || list4.isEmpty()) {
                j10 = T2;
            } else {
                i83 b4 = ((eh9) list4.get(0)).b();
                if (b4 == null) {
                    j3 = j15 + d2;
                    h83Var = this;
                    j2 = T2;
                    break;
                }
                long Y = b4.Y(d2, T);
                if (Y == j) {
                    h83Var = this;
                    j2 = T2;
                    j3 = j15;
                    break;
                } else {
                    j10 = T2;
                    long l = (b4.l(d2, T) + Y) - 1;
                    j14 = Math.min(j14, b4.k(l, d2) + b4.f(l) + j15);
                }
            }
            i11++;
            T3 = j15;
            T2 = j10;
        }
        if (h83Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                i83 b5 = ((eh9) ((fa) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.H()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = h83Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - gic.T(j16));
                    long j17 = j3 - j4;
                    y73Var = h83Var.J;
                    if (y73Var.d) {
                        v2f.p(y73Var.a != -9223372036854775807L);
                        long T4 = (T - gic.T(h83Var.J.a)) - j4;
                        vw6 vw6Var2 = h83Var.i().c;
                        long i0 = gic.i0(T4);
                        j5 = -9223372036854775807L;
                        long j18 = vw6Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(i0, j18);
                        } else {
                            uw6 uw6Var = h83Var.J.j;
                            if (uw6Var != null) {
                                long j19 = uw6Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(i0, j19);
                                }
                            }
                            j8 = i0;
                        }
                        long i02 = gic.i0(T4 - j17);
                        if (i02 < j && j8 > j) {
                            i02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = h83Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            i02 = Math.min(i02 + j20, i0);
                        }
                        long j21 = i02;
                        long j22 = vw6Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = gic.j(j22, j21, i0);
                        } else {
                            uw6 uw6Var2 = h83Var.J.j;
                            if (uw6Var2 != null) {
                                long j23 = uw6Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = gic.j(j23, j21, i0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            vw6Var = h83Var.S;
                        }
                        long j26 = vw6Var.a;
                        if (j26 == -9223372036854775807L) {
                            y73 y73Var3 = h83Var.J;
                            uw6 uw6Var3 = y73Var3.j;
                            if (uw6Var3 != null) {
                                long j27 = uw6Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = y73Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = h83Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = gic.j(gic.i0(T4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = vw6Var2.d;
                        if (f3 == -3.4028235E38f) {
                            uw6 uw6Var4 = h83Var.J.j;
                            f3 = uw6Var4 != null ? uw6Var4.d : -3.4028235E38f;
                        }
                        float f4 = vw6Var2.e;
                        if (f4 == -3.4028235E38f) {
                            uw6 uw6Var5 = h83Var.J.j;
                            f4 = uw6Var5 != null ? uw6Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            uw6 uw6Var6 = h83Var.J.j;
                            j9 = T4;
                            z3 = z8;
                            if (uw6Var6 == null || uw6Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                uw6 uw6Var7 = new uw6();
                                uw6Var7.a = j26;
                                uw6Var7.b = j24;
                                uw6Var7.c = j28;
                                uw6Var7.d = f3;
                                uw6Var7.e = f2;
                                h83Var.C(new vw6(uw6Var7));
                                long i03 = gic.i0(j4) + h83Var.J.a;
                                long T5 = j9 - gic.T(h83Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = T5 >= min ? min : T5;
                                j6 = i03;
                                ub8Var2 = ub8Var;
                            }
                        } else {
                            f = f4;
                            j9 = T4;
                            z3 = z8;
                        }
                        f2 = f;
                        uw6 uw6Var72 = new uw6();
                        uw6Var72.a = j26;
                        uw6Var72.b = j24;
                        uw6Var72.c = j28;
                        uw6Var72.d = f3;
                        uw6Var72.e = f2;
                        h83Var.C(new vw6(uw6Var72));
                        long i032 = gic.i0(j4) + h83Var.J.a;
                        long T52 = j9 - gic.T(h83Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (T52 >= min2) {
                        }
                        j6 = i032;
                        ub8Var2 = ub8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        ub8Var2 = ub8Var;
                        j7 = j;
                    }
                    long T6 = j4 - gic.T(ub8Var2.b);
                    y73 y73Var4 = h83Var.J;
                    h83Var.n(new f83(y73Var4.a, j6, h83Var.N, h83Var.Q, T6, j17, j7, y73Var4, h83Var.i(), h83Var.J.d ? h83Var.u() : null));
                    if (h83Var.i) {
                        return;
                    }
                    h83Var.I.removeCallbacks(d83Var);
                    if (z3) {
                        Handler handler = h83Var.I;
                        y73 y73Var5 = h83Var.J;
                        long E = gic.E(h83Var.N);
                        int size2 = y73Var5.l.size() - 1;
                        ub8 b6 = y73Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long T7 = gic.T(j29);
                        long d4 = y73Var5.d(size2);
                        long T8 = gic.T(E);
                        long T9 = gic.T(y73Var5.a);
                        long T10 = gic.T(y73Var5.e);
                        if (T10 == j5 || T10 >= 5000000) {
                            T10 = 5000000;
                        }
                        int i14 = 0;
                        while (i14 < list5.size()) {
                            List list6 = ((fa) list5.get(i14)).c;
                            if (list6.isEmpty()) {
                                i = i14;
                            } else {
                                i = i14;
                                i83 b7 = ((eh9) list6.get(0)).b();
                                if (b7 != null) {
                                    long o = (b7.o(d4, T8) + (T9 + T7)) - T8;
                                    if (o > j && (o < T10 - 100000 || (o > T10 && o < T10 + 100000))) {
                                        T10 = o;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(d83Var, pze.b(T10, 1000L, RoundingMode.CEILING));
                    }
                    if (h83Var.K) {
                        h83Var.D();
                        return;
                    }
                    if (z) {
                        y73 y73Var6 = h83Var.J;
                        if (y73Var6.d) {
                            long j30 = y73Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                h83Var.I.postDelayed(h83Var.w, Math.max(j, (h83Var.L + j30) - SystemClock.elapsedRealtime()));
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
            y73Var = h83Var.J;
            if (y73Var.d) {
            }
            long T62 = j4 - gic.T(ub8Var2.b);
            y73 y73Var42 = h83Var.J;
            h83Var.n(new f83(y73Var42.a, j6, h83Var.N, h83Var.Q, T62, j172, j7, y73Var42, h83Var.i(), h83Var.J.d ? h83Var.u() : null));
            if (h83Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        y73Var = h83Var.J;
        if (y73Var.d) {
        }
        long T622 = j4 - gic.T(ub8Var2.b);
        y73 y73Var422 = h83Var.J;
        h83Var.n(new f83(y73Var422.a, j6, h83Var.N, h83Var.Q, T622, j1722, j7, y73Var422, h83Var.i(), h83Var.J.d ? h83Var.u() : null));
        if (h83Var.i) {
        }
    }
}
