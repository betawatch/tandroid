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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class h83 extends ph0 {
    public final HashMap A;
    public js5 B;
    public xf6 C;
    public final Uri D;
    public g93 E;
    public o17 F;
    public t8c G;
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
    public cx6 R;
    public ww6 S;
    public final boolean i;
    public final e93 j;
    public final aj2 k;
    public final xk7 l;
    public final qt3 m;
    public final rdf n;
    public final hea o;
    public final short p;
    public final int q;
    public final wp r;
    public final h38 s;
    public final ls9 t;
    public final Object u;
    public final SparseArray v;
    public final d83 w;
    public final d83 x;
    public final sfd y;
    public final re6 z;

    static {
        dx6.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [d83] */
    /* JADX WARN: Type inference failed for: r2v9, types: [d83] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public h83(cx6 cx6Var, e93 e93Var, h38 h38Var, aj2 aj2Var, xk7 xk7Var, qt3 qt3Var, rdf rdfVar, long j, long j2) {
        this.R = cx6Var;
        this.S = cx6Var.c;
        Uri uri = cx6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = e93Var;
        this.s = h38Var;
        this.k = aj2Var;
        this.m = qt3Var;
        this.n = rdfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = xk7Var;
        this.o = new hea((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = js5.u(new xf6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new sfd(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new ls9(this, (byte) 25);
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

    public static boolean v(vb8 vb8Var) {
        List list = vb8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((fa) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(w23 w23Var, h38 h38Var) {
        g93 g93Var = this.E;
        Uri parse = Uri.parse(w23Var.c);
        Map map = Collections.EMPTY_MAP;
        w2f.l(parse, "The uri must be set.");
        this.F.y0(new i38(g93Var, new m93(parse, 1, null, map, 0L, -1L, null, 1), 5, h38Var), new e83(this), 1);
    }

    public final xf6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        xf6 xf6Var = this.C;
        if (xf6Var != null && !hashMap.containsKey(xf6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                xf6 xf6Var2 = (xf6) this.B.get(i);
                if (xf6Var2.b.equals(this.C.b)) {
                    this.C = xf6Var2;
                    return xf6Var2;
                }
            }
        }
        xf6 xf6Var3 = (xf6) this.B.get(0);
        xf6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            xf6 xf6Var4 = (xf6) this.B.get(i2);
            Long l = (Long) hashMap.get(xf6Var4.b);
            if (l == null) {
                this.C = xf6Var4;
                return xf6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                xf6Var3 = xf6Var4;
            }
        }
        this.C = xf6Var3;
        return xf6Var3;
    }

    public final synchronized void C(ww6 ww6Var) {
        this.S = ww6Var;
    }

    public final void D() {
        xf6 B;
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
        w2f.l(uri, "The uri must be set.");
        i38 i38Var = new i38(this.E, new m93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        ls9 ls9Var = this.t;
        this.n.getClass();
        this.F.y0(i38Var, ls9Var, 3);
    }

    @Override // ph0
    public final boolean a(cx6 cx6Var) {
        xw6 xw6Var = i().b;
        xw6Var.getClass();
        xw6 xw6Var2 = cx6Var.b;
        return xw6Var2 != null && xw6Var2.a.equals(xw6Var.a) && xw6Var2.e.equals(xw6Var.e) && Objects.equals(xw6Var2.c, xw6Var.c);
    }

    @Override // ph0
    public final ux6 c(s37 s37Var, o17 o17Var, long j) {
        int intValue = ((Integer) s37Var.a).intValue() - this.Q;
        wp b = b(s37Var);
        nt3 nt3Var = new nt3(this.d.c, 0, s37Var);
        int i = this.Q + intValue;
        y73 y73Var = this.J;
        t8c t8cVar = this.G;
        long j2 = this.N;
        ol8 ol8Var = this.g;
        ol8Var.getClass();
        c83 c83Var = new c83(i, y73Var, this.o, intValue, this.k, t8cVar, this.m, nt3Var, this.n, b, j2, this.z, o17Var, this.l, this.y, ol8Var);
        this.v.put(i, c83Var);
        return c83Var;
    }

    @Override // ph0
    public final synchronized cx6 i() {
        return this.R;
    }

    @Override // ph0
    public final void k() {
        this.z.g();
    }

    @Override // ph0
    public final void m(t8c t8cVar) {
        this.G = t8cVar;
        Looper myLooper = Looper.myLooper();
        ol8 ol8Var = this.g;
        ol8Var.getClass();
        qt3 qt3Var = this.m;
        qt3Var.s(myLooper, ol8Var);
        qt3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new o17("DashMediaSource");
        this.I = hic.q(null);
        D();
    }

    @Override // ph0
    public final void o(ux6 ux6Var) {
        c83 c83Var = (c83) ux6Var;
        ml8 ml8Var = c83Var.y;
        ml8Var.r = true;
        ml8Var.d.removeCallbacksAndMessages(null);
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
        o17 o17Var = this.F;
        if (o17Var != null) {
            o17Var.h0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = js5.u(new xf6(this.D));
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
        hea heaVar = this.o;
        ((HashMap) heaVar.a).clear();
        ((HashMap) heaVar.b).clear();
        ((HashMap) heaVar.c).clear();
        this.m.release();
    }

    @Override // ph0
    public final synchronized void t(cx6 cx6Var) {
        this.R = cx6Var;
        this.S = cx6Var.c;
    }

    public final synchronized ww6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        o17 o17Var = this.F;
        e83 e83Var = new e83(this);
        synchronized (qod.b) {
            z = qod.c;
        }
        if (z) {
            e83Var.a();
            return;
        }
        if (o17Var == null) {
            o17Var = new o17("SntpClient");
        }
        o17Var.y0(new kj5((byte) 26), new v59(e83Var, (byte) 11), 1);
    }

    public final void x(i38 i38Var, long j, long j2) {
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        this.n.getClass();
        this.r.o(je6Var, i38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        bmd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        vb8 vb8Var;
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
        vb8 vb8Var2;
        long j7;
        int i;
        long j8;
        ww6 ww6Var;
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
                ml8 ml8Var = c83Var.y;
                ml8Var.n = z5;
                ml8Var.f = y73Var2;
                Iterator it = ml8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < ml8Var.f.h) {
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
                                    mc3VarArr2[i7] = mc3VarArr2[i7].a(d, (fh9) a.get(oc3Var.i.j(i7)));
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
        vb8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        vb8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long T = hic.T(hic.E(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long T2 = hic.T(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            vb8Var = b;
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
                i83 b3 = ((fh9) list2.get(0)).b();
                if (b3 == null || b3.Y(d3, T) == 0) {
                    break;
                } else {
                    T2 = Math.max(T2, b3.f(b3.l(d3, T)) + T2);
                }
            }
            i9++;
            i8 = 1;
            b = vb8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long T3 = hic.T(j13);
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
                i83 b4 = ((fh9) list4.get(0)).b();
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
                i83 b5 = ((fh9) ((fa) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.H()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = h83Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - hic.T(j16));
                    long j17 = j3 - j4;
                    y73Var = h83Var.J;
                    if (y73Var.d) {
                        w2f.p(y73Var.a != -9223372036854775807L);
                        long T4 = (T - hic.T(h83Var.J.a)) - j4;
                        ww6 ww6Var2 = h83Var.i().c;
                        long i0 = hic.i0(T4);
                        j5 = -9223372036854775807L;
                        long j18 = ww6Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(i0, j18);
                        } else {
                            vw6 vw6Var = h83Var.J.j;
                            if (vw6Var != null) {
                                long j19 = vw6Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(i0, j19);
                                }
                            }
                            j8 = i0;
                        }
                        long i02 = hic.i0(T4 - j17);
                        if (i02 < j && j8 > j) {
                            i02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = h83Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            i02 = Math.min(i02 + j20, i0);
                        }
                        long j21 = i02;
                        long j22 = ww6Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = hic.j(j22, j21, i0);
                        } else {
                            vw6 vw6Var2 = h83Var.J.j;
                            if (vw6Var2 != null) {
                                long j23 = vw6Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = hic.j(j23, j21, i0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            ww6Var = h83Var.S;
                        }
                        long j26 = ww6Var.a;
                        if (j26 == -9223372036854775807L) {
                            y73 y73Var3 = h83Var.J;
                            vw6 vw6Var3 = y73Var3.j;
                            if (vw6Var3 != null) {
                                long j27 = vw6Var3.a;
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
                            j26 = hic.j(hic.i0(T4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = ww6Var2.d;
                        if (f3 == -3.4028235E38f) {
                            vw6 vw6Var4 = h83Var.J.j;
                            f3 = vw6Var4 != null ? vw6Var4.d : -3.4028235E38f;
                        }
                        float f4 = ww6Var2.e;
                        if (f4 == -3.4028235E38f) {
                            vw6 vw6Var5 = h83Var.J.j;
                            f4 = vw6Var5 != null ? vw6Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            vw6 vw6Var6 = h83Var.J.j;
                            j9 = T4;
                            z3 = z8;
                            if (vw6Var6 == null || vw6Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                vw6 vw6Var7 = new vw6();
                                vw6Var7.a = j26;
                                vw6Var7.b = j24;
                                vw6Var7.c = j28;
                                vw6Var7.d = f3;
                                vw6Var7.e = f2;
                                h83Var.C(new ww6(vw6Var7));
                                long i03 = hic.i0(j4) + h83Var.J.a;
                                long T5 = j9 - hic.T(h83Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = T5 >= min ? min : T5;
                                j6 = i03;
                                vb8Var2 = vb8Var;
                            }
                        } else {
                            f = f4;
                            j9 = T4;
                            z3 = z8;
                        }
                        f2 = f;
                        vw6 vw6Var72 = new vw6();
                        vw6Var72.a = j26;
                        vw6Var72.b = j24;
                        vw6Var72.c = j28;
                        vw6Var72.d = f3;
                        vw6Var72.e = f2;
                        h83Var.C(new ww6(vw6Var72));
                        long i032 = hic.i0(j4) + h83Var.J.a;
                        long T52 = j9 - hic.T(h83Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (T52 >= min2) {
                        }
                        j6 = i032;
                        vb8Var2 = vb8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        vb8Var2 = vb8Var;
                        j7 = j;
                    }
                    long T6 = j4 - hic.T(vb8Var2.b);
                    y73 y73Var4 = h83Var.J;
                    h83Var.n(new f83(y73Var4.a, j6, h83Var.N, h83Var.Q, T6, j17, j7, y73Var4, h83Var.i(), h83Var.J.d ? h83Var.u() : null));
                    if (h83Var.i) {
                        return;
                    }
                    h83Var.I.removeCallbacks(d83Var);
                    if (z3) {
                        Handler handler = h83Var.I;
                        y73 y73Var5 = h83Var.J;
                        long E = hic.E(h83Var.N);
                        int size2 = y73Var5.l.size() - 1;
                        vb8 b6 = y73Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long T7 = hic.T(j29);
                        long d4 = y73Var5.d(size2);
                        long T8 = hic.T(E);
                        long T9 = hic.T(y73Var5.a);
                        long T10 = hic.T(y73Var5.e);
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
                                i83 b7 = ((fh9) list6.get(0)).b();
                                if (b7 != null) {
                                    long o = (b7.o(d4, T8) + (T9 + T7)) - T8;
                                    if (o > j && (o < T10 - 100000 || (o > T10 && o < T10 + 100000))) {
                                        T10 = o;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(d83Var, qze.b(T10, 1000L, RoundingMode.CEILING));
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
            long T62 = j4 - hic.T(vb8Var2.b);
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
        long T622 = j4 - hic.T(vb8Var2.b);
        y73 y73Var422 = h83Var.J;
        h83Var.n(new f83(y73Var422.a, j6, h83Var.N, h83Var.Q, T622, j1722, j7, y73Var422, h83Var.i(), h83Var.J.d ? h83Var.u() : null));
        if (h83Var.i) {
        }
    }
}
