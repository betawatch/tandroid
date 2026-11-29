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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class q73 extends sh0 {
    public final HashMap A;
    public kq5 B;
    public vd6 C;
    public final Uri D;
    public p83 E;
    public oz6 F;
    public w5c G;
    public IOException H;
    public Handler I;
    public h73 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public dv6 R;
    public xu6 S;
    public final boolean i;
    public final n83 j;
    public final si2 k;
    public final vi7 l;
    public final xs3 m;
    public final iaf n;
    public final nba o;
    public final short p;
    public final int q;
    public final kq r;
    public final r08 s;
    public final rk6 t;
    public final Object u;
    public final SparseArray v;
    public final m73 w;
    public final m73 x;
    public final p15 y;
    public final qc6 z;

    static {
        ev6.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [m73] */
    /* JADX WARN: Type inference failed for: r2v9, types: [m73] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public q73(dv6 dv6Var, n83 n83Var, r08 r08Var, si2 si2Var, vi7 vi7Var, xs3 xs3Var, iaf iafVar, long j, long j2) {
        this.R = dv6Var;
        this.S = dv6Var.c;
        Uri uri = dv6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = n83Var;
        this.s = r08Var;
        this.k = si2Var;
        this.m = xs3Var;
        this.n = iafVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = vi7Var;
        this.o = new nba((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = kq5.u(new vd6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new p15(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new rk6(this, (byte) 22);
        this.z = new jcd(this, (byte) 24);
        this.w = new Runnable(this) { // from class: m73
            public final /* synthetic */ q73 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                q73 q73Var = this.b;
                switch (b2) {
                    case 0:
                        q73Var.D();
                        break;
                    default:
                        try {
                            q73Var.z(false);
                            break;
                        } catch (Exception e) {
                            q73Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: m73
            public final /* synthetic */ q73 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                q73 q73Var = this.b;
                switch (b22) {
                    case 0:
                        q73Var.D();
                        break;
                    default:
                        try {
                            q73Var.z(false);
                            break;
                        } catch (Exception e) {
                            q73Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(e98 e98Var) {
        List list = e98Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((fa) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(f23 f23Var, r08 r08Var) {
        p83 p83Var = this.E;
        Uri parse = Uri.parse(f23Var.c);
        Map map = Collections.EMPTY_MAP;
        kze.l(parse, "The uri must be set.");
        this.F.t0(new s08(p83Var, new v83(parse, 1, null, map, 0L, -1L, null, 1), 5, r08Var), new n73(this), 1);
    }

    public final vd6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        vd6 vd6Var = this.C;
        if (vd6Var != null && !hashMap.containsKey(vd6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                vd6 vd6Var2 = (vd6) this.B.get(i);
                if (vd6Var2.b.equals(this.C.b)) {
                    this.C = vd6Var2;
                    return vd6Var2;
                }
            }
        }
        vd6 vd6Var3 = (vd6) this.B.get(0);
        vd6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            vd6 vd6Var4 = (vd6) this.B.get(i2);
            Long l = (Long) hashMap.get(vd6Var4.b);
            if (l == null) {
                this.C = vd6Var4;
                return vd6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                vd6Var3 = vd6Var4;
            }
        }
        this.C = vd6Var3;
        return vd6Var3;
    }

    public final synchronized void C(xu6 xu6Var) {
        this.S = xu6Var;
    }

    public final void D() {
        vd6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.T()) {
            return;
        }
        if (this.F.X()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        kze.l(uri, "The uri must be set.");
        s08 s08Var = new s08(this.E, new v83(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        rk6 rk6Var = this.t;
        this.n.getClass();
        this.F.t0(s08Var, rk6Var, 3);
    }

    @Override // sh0
    public final boolean a(dv6 dv6Var) {
        yu6 yu6Var = i().b;
        yu6Var.getClass();
        yu6 yu6Var2 = dv6Var.b;
        return yu6Var2 != null && yu6Var2.a.equals(yu6Var.a) && yu6Var2.e.equals(yu6Var.e) && Objects.equals(yu6Var2.c, yu6Var.c);
    }

    @Override // sh0
    public final vv6 c(s17 s17Var, oz6 oz6Var, long j) {
        int intValue = ((Integer) s17Var.a).intValue() - this.Q;
        kq b = b(s17Var);
        us3 us3Var = new us3(this.d.c, 0, s17Var);
        int i = this.Q + intValue;
        h73 h73Var = this.J;
        w5c w5cVar = this.G;
        long j2 = this.N;
        ti8 ti8Var = this.g;
        ti8Var.getClass();
        l73 l73Var = new l73(i, h73Var, this.o, intValue, this.k, w5cVar, this.m, us3Var, this.n, b, j2, this.z, oz6Var, this.l, this.y, ti8Var);
        this.v.put(i, l73Var);
        return l73Var;
    }

    @Override // sh0
    public final synchronized dv6 i() {
        return this.R;
    }

    @Override // sh0
    public final void k() {
        this.z.g();
    }

    @Override // sh0
    public final void m(w5c w5cVar) {
        this.G = w5cVar;
        Looper myLooper = Looper.myLooper();
        ti8 ti8Var = this.g;
        ti8Var.getClass();
        xs3 xs3Var = this.m;
        xs3Var.w(myLooper, ti8Var);
        xs3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new oz6("DashMediaSource");
        this.I = ifc.q(null);
        D();
    }

    @Override // sh0
    public final void o(vv6 vv6Var) {
        l73 l73Var = (l73) vv6Var;
        ri8 ri8Var = l73Var.y;
        ri8Var.r = true;
        ri8Var.d.removeCallbacksAndMessages(null);
        for (dj2 dj2Var : l73Var.I) {
            dj2Var.C(l73Var);
        }
        l73Var.H = null;
        this.v.remove(l73Var.a);
    }

    @Override // sh0
    public final void q() {
        this.K = false;
        this.E = null;
        oz6 oz6Var = this.F;
        if (oz6Var != null) {
            oz6Var.c0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = kq5.u(new vd6(this.D));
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
        nba nbaVar = this.o;
        ((HashMap) nbaVar.a).clear();
        ((HashMap) nbaVar.b).clear();
        ((HashMap) nbaVar.c).clear();
        this.m.release();
    }

    @Override // sh0
    public final synchronized void t(dv6 dv6Var) {
        this.R = dv6Var;
        this.S = dv6Var.c;
    }

    public final synchronized xu6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        oz6 oz6Var = this.F;
        n73 n73Var = new n73(this);
        synchronized (bld.b) {
            z = bld.c;
        }
        if (z) {
            n73Var.a();
            return;
        }
        if (oz6Var == null) {
            oz6Var = new oz6("SntpClient");
        }
        oz6Var.t0(new jh5((byte) 26), new e29(n73Var, (byte) 12), 1);
    }

    public final void x(s08 s08Var, long j, long j2) {
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        v4b v4bVar = s08Var.d;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        this.n.getClass();
        this.r.o(ic6Var, s08Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        rid.d("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        e98 e98Var;
        long j;
        long j2;
        q73 q73Var;
        long j3;
        boolean z2;
        long j4;
        h73 h73Var;
        boolean z3;
        long j5;
        long j6;
        e98 e98Var2;
        long j7;
        int i;
        long j8;
        xu6 xu6Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        dj2[] dj2VarArr;
        m73 m73Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                l73 l73Var = (l73) sparseArray3.valueAt(i3);
                h73 h73Var2 = this.J;
                int i4 = keyAt - this.Q;
                l73Var.L = h73Var2;
                l73Var.M = i4;
                ri8 ri8Var = l73Var.y;
                ri8Var.n = z5;
                ri8Var.f = h73Var2;
                Iterator it = ri8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < ri8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                dj2[] dj2VarArr2 = l73Var.I;
                if (dj2VarArr2 != null) {
                    int length = dj2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        xb3 xb3Var = dj2VarArr2[i6].e;
                        vb3[] vb3VarArr = xb3Var.h;
                        try {
                            xb3Var.j = h73Var2;
                            xb3Var.k = i4;
                            long d = h73Var2.d(i4);
                            ArrayList a = xb3Var.a();
                            sparseArray2 = sparseArray3;
                            dj2VarArr = dj2VarArr2;
                            int i7 = 0;
                            while (i7 < vb3VarArr.length) {
                                try {
                                    vb3[] vb3VarArr2 = vb3VarArr;
                                    vb3VarArr2[i7] = vb3VarArr2[i7].a(d, (oe9) a.get(xb3Var.i.j(i7)));
                                    i7++;
                                    vb3VarArr = vb3VarArr2;
                                } catch (ki0 e) {
                                    e = e;
                                    xb3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    dj2VarArr2 = dj2VarArr;
                                }
                            }
                        } catch (ki0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            dj2VarArr = dj2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        dj2VarArr2 = dj2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    l73Var.H.r(l73Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                l73Var.N = h73Var2.b(i4).d;
                for (l64 l64Var : l73Var.J) {
                    Iterator it2 = l73Var.N.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            m64 m64Var = (m64) it2.next();
                            if (m64Var.a().equals(l64Var.e.a())) {
                                l64Var.b(m64Var, (h73Var2.d && i4 == h73Var2.l.size() + (-1)) ? z4 : false);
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
        e98 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        e98 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long T = ifc.T(ifc.E(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long T2 = ifc.T(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            e98Var = b;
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
                r73 b3 = ((oe9) list2.get(0)).b();
                if (b3 == null || b3.Z(d3, T) == 0) {
                    break;
                } else {
                    T2 = Math.max(T2, b3.f(b3.p(d3, T)) + T2);
                }
            }
            i9++;
            i8 = 1;
            b = e98Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long T3 = ifc.T(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = T2;
                q73Var = this;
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
                r73 b4 = ((oe9) list4.get(0)).b();
                if (b4 == null) {
                    j3 = j15 + d2;
                    q73Var = this;
                    j2 = T2;
                    break;
                }
                long Z = b4.Z(d2, T);
                if (Z == j) {
                    q73Var = this;
                    j2 = T2;
                    j3 = j15;
                    break;
                } else {
                    j10 = T2;
                    long p = (b4.p(d2, T) + Z) - 1;
                    j14 = Math.min(j14, b4.k(p, d2) + b4.f(p) + j15);
                }
            }
            i11++;
            T3 = j15;
            T2 = j10;
        }
        if (q73Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                r73 b5 = ((oe9) ((fa) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.N()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = q73Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - ifc.T(j16));
                    long j17 = j3 - j4;
                    h73Var = q73Var.J;
                    if (h73Var.d) {
                        kze.p(h73Var.a != -9223372036854775807L);
                        long T4 = (T - ifc.T(q73Var.J.a)) - j4;
                        xu6 xu6Var2 = q73Var.i().c;
                        long i0 = ifc.i0(T4);
                        j5 = -9223372036854775807L;
                        long j18 = xu6Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(i0, j18);
                        } else {
                            wu6 wu6Var = q73Var.J.j;
                            if (wu6Var != null) {
                                long j19 = wu6Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(i0, j19);
                                }
                            }
                            j8 = i0;
                        }
                        long i02 = ifc.i0(T4 - j17);
                        if (i02 < j && j8 > j) {
                            i02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = q73Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            i02 = Math.min(i02 + j20, i0);
                        }
                        long j21 = i02;
                        long j22 = xu6Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = ifc.j(j22, j21, i0);
                        } else {
                            wu6 wu6Var2 = q73Var.J.j;
                            if (wu6Var2 != null) {
                                long j23 = wu6Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = ifc.j(j23, j21, i0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            xu6Var = q73Var.S;
                        }
                        long j26 = xu6Var.a;
                        if (j26 == -9223372036854775807L) {
                            h73 h73Var3 = q73Var.J;
                            wu6 wu6Var3 = h73Var3.j;
                            if (wu6Var3 != null) {
                                long j27 = wu6Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = h73Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = q73Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = ifc.j(ifc.i0(T4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = xu6Var2.d;
                        if (f3 == -3.4028235E38f) {
                            wu6 wu6Var4 = q73Var.J.j;
                            f3 = wu6Var4 != null ? wu6Var4.d : -3.4028235E38f;
                        }
                        float f4 = xu6Var2.e;
                        if (f4 == -3.4028235E38f) {
                            wu6 wu6Var5 = q73Var.J.j;
                            f4 = wu6Var5 != null ? wu6Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            wu6 wu6Var6 = q73Var.J.j;
                            j9 = T4;
                            z3 = z8;
                            if (wu6Var6 == null || wu6Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                wu6 wu6Var7 = new wu6();
                                wu6Var7.a = j26;
                                wu6Var7.b = j24;
                                wu6Var7.c = j28;
                                wu6Var7.d = f3;
                                wu6Var7.e = f2;
                                q73Var.C(new xu6(wu6Var7));
                                long i03 = ifc.i0(j4) + q73Var.J.a;
                                long T5 = j9 - ifc.T(q73Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = T5 >= min ? min : T5;
                                j6 = i03;
                                e98Var2 = e98Var;
                            }
                        } else {
                            f = f4;
                            j9 = T4;
                            z3 = z8;
                        }
                        f2 = f;
                        wu6 wu6Var72 = new wu6();
                        wu6Var72.a = j26;
                        wu6Var72.b = j24;
                        wu6Var72.c = j28;
                        wu6Var72.d = f3;
                        wu6Var72.e = f2;
                        q73Var.C(new xu6(wu6Var72));
                        long i032 = ifc.i0(j4) + q73Var.J.a;
                        long T52 = j9 - ifc.T(q73Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (T52 >= min2) {
                        }
                        j6 = i032;
                        e98Var2 = e98Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        e98Var2 = e98Var;
                        j7 = j;
                    }
                    long T6 = j4 - ifc.T(e98Var2.b);
                    h73 h73Var4 = q73Var.J;
                    q73Var.n(new o73(h73Var4.a, j6, q73Var.N, q73Var.Q, T6, j17, j7, h73Var4, q73Var.i(), q73Var.J.d ? q73Var.u() : null));
                    if (q73Var.i) {
                        return;
                    }
                    q73Var.I.removeCallbacks(m73Var);
                    if (z3) {
                        Handler handler = q73Var.I;
                        h73 h73Var5 = q73Var.J;
                        long E = ifc.E(q73Var.N);
                        int size2 = h73Var5.l.size() - 1;
                        e98 b6 = h73Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long T7 = ifc.T(j29);
                        long d4 = h73Var5.d(size2);
                        long T8 = ifc.T(E);
                        long T9 = ifc.T(h73Var5.a);
                        long T10 = ifc.T(h73Var5.e);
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
                                r73 b7 = ((oe9) list6.get(0)).b();
                                if (b7 != null) {
                                    long s = (b7.s(d4, T8) + (T9 + T7)) - T8;
                                    if (s > j && (s < T10 - 100000 || (s > T10 && s < T10 + 100000))) {
                                        T10 = s;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(m73Var, cwe.b(T10, 1000L, RoundingMode.CEILING));
                    }
                    if (q73Var.K) {
                        q73Var.D();
                        return;
                    }
                    if (z) {
                        h73 h73Var6 = q73Var.J;
                        if (h73Var6.d) {
                            long j30 = h73Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                q73Var.I.postDelayed(q73Var.w, Math.max(j, (q73Var.L + j30) - SystemClock.elapsedRealtime()));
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
            h73Var = q73Var.J;
            if (h73Var.d) {
            }
            long T62 = j4 - ifc.T(e98Var2.b);
            h73 h73Var42 = q73Var.J;
            q73Var.n(new o73(h73Var42.a, j6, q73Var.N, q73Var.Q, T62, j172, j7, h73Var42, q73Var.i(), q73Var.J.d ? q73Var.u() : null));
            if (q73Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        h73Var = q73Var.J;
        if (h73Var.d) {
        }
        long T622 = j4 - ifc.T(e98Var2.b);
        h73 h73Var422 = q73Var.J;
        q73Var.n(new o73(h73Var422.a, j6, q73Var.N, q73Var.Q, T622, j1722, j7, h73Var422, q73Var.i(), q73Var.J.d ? q73Var.u() : null));
        if (q73Var.i) {
        }
    }
}
