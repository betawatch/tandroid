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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class eb3 extends kj0 {
    public final HashMap A;
    public r06 B;
    public wo6 C;
    public final Uri D;
    public dc3 E;
    public fa7 F;
    public k5e G;
    public IOException H;
    public Handler I;
    public va3 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public x57 R;
    public r57 S;
    public final boolean i;
    public final bc3 j;
    public final rl2 k;
    public final yn2 l;
    public final ey3 m;
    public final jgg n;
    public final jqa o;
    public final short p;
    public final int q;
    public final jr r;
    public final xd8 s;
    public final xef t;
    public final Object u;
    public final SparseArray v;
    public final ab3 w;
    public final ab3 x;
    public final vv6 y;
    public final qn6 z;

    static {
        y57.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [ab3] */
    /* JADX WARN: Type inference failed for: r2v9, types: [ab3] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public eb3(x57 x57Var, bc3 bc3Var, xd8 xd8Var, rl2 rl2Var, yn2 yn2Var, ey3 ey3Var, jgg jggVar, long j, long j2) {
        this.R = x57Var;
        this.S = x57Var.c;
        Uri uri = x57Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = bc3Var;
        this.s = xd8Var;
        this.k = rl2Var;
        this.m = ey3Var;
        this.n = jggVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = yn2Var;
        this.o = new jqa((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = r06.u(new wo6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new vv6(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new xef(this, (byte) 26);
        this.z = new h3a(this, (byte) 27);
        this.w = new Runnable(this) { // from class: ab3
            public final /* synthetic */ eb3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                eb3 eb3Var = this.b;
                switch (b2) {
                    case 0:
                        eb3Var.D();
                        break;
                    default:
                        try {
                            eb3Var.z(false);
                            break;
                        } catch (Exception e) {
                            eb3Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: ab3
            public final /* synthetic */ eb3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                eb3 eb3Var = this.b;
                switch (b22) {
                    case 0:
                        eb3Var.D();
                        break;
                    default:
                        try {
                            eb3Var.z(false);
                            break;
                        } catch (Exception e) {
                            eb3Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(mm8 mm8Var) {
        List list = mm8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(q53 q53Var, xd8 xd8Var) {
        dc3 dc3Var = this.E;
        Uri parse = Uri.parse(q53Var.c);
        Map map = Collections.EMPTY_MAP;
        v2h.l(parse, "The uri must be set.");
        this.F.B0(new yd8(dc3Var, new jc3(parse, 1, null, map, 0L, -1L, null, 1), 5, xd8Var), new bb3(this), 1);
    }

    public final wo6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        wo6 wo6Var = this.C;
        if (wo6Var != null && !hashMap.containsKey(wo6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                wo6 wo6Var2 = (wo6) this.B.get(i);
                if (wo6Var2.b.equals(this.C.b)) {
                    this.C = wo6Var2;
                    return wo6Var2;
                }
            }
        }
        wo6 wo6Var3 = (wo6) this.B.get(0);
        wo6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            wo6 wo6Var4 = (wo6) this.B.get(i2);
            Long l = (Long) hashMap.get(wo6Var4.b);
            if (l == null) {
                this.C = wo6Var4;
                return wo6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                wo6Var3 = wo6Var4;
            }
        }
        this.C = wo6Var3;
        return wo6Var3;
    }

    public final synchronized void C(r57 r57Var) {
        this.S = r57Var;
    }

    public final void D() {
        wo6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.X()) {
            return;
        }
        if (this.F.b0()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        v2h.l(uri, "The uri must be set.");
        yd8 yd8Var = new yd8(this.E, new jc3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        xef xefVar = this.t;
        this.n.getClass();
        this.F.B0(yd8Var, xefVar, 3);
    }

    @Override // kj0
    public final boolean a(x57 x57Var) {
        s57 s57Var = i().b;
        s57Var.getClass();
        s57 s57Var2 = x57Var.b;
        return s57Var2 != null && s57Var2.a.equals(s57Var.a) && s57Var2.e.equals(s57Var.e) && Objects.equals(s57Var2.c, s57Var.c);
    }

    @Override // kj0
    public final o67 c(jc7 jc7Var, s63 s63Var, long j) {
        int intValue = ((Integer) jc7Var.a).intValue() - this.Q;
        jr b = b(jc7Var);
        by3 by3Var = new by3(this.d.c, 0, jc7Var);
        int i = this.Q + intValue;
        va3 va3Var = this.J;
        k5e k5eVar = this.G;
        long j2 = this.N;
        ew8 ew8Var = this.g;
        ew8Var.getClass();
        za3 za3Var = new za3(i, va3Var, this.o, intValue, this.k, k5eVar, this.m, by3Var, this.n, b, j2, this.z, s63Var, this.l, this.y, ew8Var);
        this.v.put(i, za3Var);
        return za3Var;
    }

    @Override // kj0
    public final synchronized x57 i() {
        return this.R;
    }

    @Override // kj0
    public final void k() {
        this.z.b();
    }

    @Override // kj0
    public final void m(k5e k5eVar) {
        this.G = k5eVar;
        Looper myLooper = Looper.myLooper();
        ew8 ew8Var = this.g;
        ew8Var.getClass();
        ey3 ey3Var = this.m;
        ey3Var.N(myLooper, ew8Var);
        ey3Var.d();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new fa7("DashMediaSource");
        this.I = ufe.r(null);
        D();
    }

    @Override // kj0
    public final void o(o67 o67Var) {
        za3 za3Var = (za3) o67Var;
        cw8 cw8Var = za3Var.y;
        cw8Var.r = true;
        cw8Var.d.removeCallbacksAndMessages(null);
        for (dm2 dm2Var : za3Var.L) {
            dm2Var.D(za3Var);
        }
        za3Var.K = null;
        this.v.remove(za3Var.a);
    }

    @Override // kj0
    public final void q() {
        this.K = false;
        this.E = null;
        fa7 fa7Var = this.F;
        if (fa7Var != null) {
            fa7Var.i0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = r06.u(new wo6(this.D));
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
        jqa jqaVar = this.o;
        ((HashMap) jqaVar.b).clear();
        ((HashMap) jqaVar.c).clear();
        ((HashMap) jqaVar.d).clear();
        this.m.release();
    }

    @Override // kj0
    public final synchronized void t(x57 x57Var) {
        this.R = x57Var;
        this.S = x57Var.c;
    }

    public final synchronized r57 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        fa7 fa7Var = this.F;
        bb3 bb3Var = new bb3(this);
        synchronized (vnf.b) {
            z = vnf.c;
        }
        if (z) {
            bb3Var.a();
            return;
        }
        if (fa7Var == null) {
            fa7Var = new fa7("SntpClient");
        }
        fa7Var.B0(new yn2((byte) 27), new qr8(bb3Var, (byte) 16), 1);
    }

    public final void x(yd8 yd8Var, long j, long j2) {
        hn6 hn6Var = new hn6(yd8Var.a, yd8Var.b, j);
        kkb kkbVar = yd8Var.d;
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        in6 in6Var = new in6(hn6Var);
        this.n.getClass();
        this.r.p(in6Var, yd8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        flf.e("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        mm8 mm8Var;
        long j;
        long j2;
        eb3 eb3Var;
        long j3;
        boolean z2;
        long j4;
        va3 va3Var;
        boolean z3;
        long j5;
        long j6;
        mm8 mm8Var2;
        long j7;
        int i;
        long j8;
        r57 r57Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        dm2[] dm2VarArr;
        ab3 ab3Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                za3 za3Var = (za3) sparseArray3.valueAt(i3);
                va3 va3Var2 = this.J;
                int i4 = keyAt - this.Q;
                za3Var.O = va3Var2;
                za3Var.P = i4;
                cw8 cw8Var = za3Var.y;
                cw8Var.n = z5;
                cw8Var.f = va3Var2;
                Iterator it = cw8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < cw8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                dm2[] dm2VarArr2 = za3Var.L;
                if (dm2VarArr2 != null) {
                    int length = dm2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        uf3 uf3Var = dm2VarArr2[i6].e;
                        sf3[] sf3VarArr = uf3Var.h;
                        try {
                            uf3Var.j = va3Var2;
                            uf3Var.k = i4;
                            long d = va3Var2.d(i4);
                            ArrayList a = uf3Var.a();
                            sparseArray2 = sparseArray3;
                            dm2VarArr = dm2VarArr2;
                            int i7 = 0;
                            while (i7 < sf3VarArr.length) {
                                try {
                                    sf3[] sf3VarArr2 = sf3VarArr;
                                    sf3VarArr2[i7] = sf3VarArr2[i7].a(d, (hs9) a.get(uf3Var.i.j(i7)));
                                    i7++;
                                    sf3VarArr = sf3VarArr2;
                                } catch (ck0 e) {
                                    e = e;
                                    uf3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    dm2VarArr2 = dm2VarArr;
                                }
                            }
                        } catch (ck0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            dm2VarArr = dm2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        dm2VarArr2 = dm2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    za3Var.K.c0(za3Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                za3Var.Q = va3Var2.b(i4).d;
                for (bc4 bc4Var : za3Var.M) {
                    Iterator it2 = za3Var.Q.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            cc4 cc4Var = (cc4) it2.next();
                            if (cc4Var.a().equals(bc4Var.e.a())) {
                                bc4Var.c(cc4Var, (va3Var2.d && i4 == va3Var2.l.size() + (-1)) ? z4 : false);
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
        mm8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        mm8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long X = ufe.X(ufe.G(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long X2 = ufe.X(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            mm8Var = b;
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
                fb3 b3 = ((hs9) list2.get(0)).b();
                if (b3 == null || b3.b2(d3, X) == 0) {
                    break;
                } else {
                    X2 = Math.max(X2, b3.f(b3.y(d3, X)) + X2);
                }
            }
            i9++;
            i8 = 1;
            b = mm8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long X3 = ufe.X(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = X2;
                eb3Var = this;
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
                fb3 b4 = ((hs9) list4.get(0)).b();
                if (b4 == null) {
                    j3 = j15 + d2;
                    eb3Var = this;
                    j2 = X2;
                    break;
                }
                long b22 = b4.b2(d2, X);
                if (b22 == j) {
                    eb3Var = this;
                    j2 = X2;
                    j3 = j15;
                    break;
                } else {
                    j10 = X2;
                    long y = (b4.y(d2, X) + b22) - 1;
                    j14 = Math.min(j14, b4.t(y, d2) + b4.f(y) + j15);
                }
            }
            i11++;
            X3 = j15;
            X2 = j10;
        }
        if (eb3Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                fb3 b5 = ((hs9) ((ia) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.s1()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = eb3Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - ufe.X(j16));
                    long j17 = j3 - j4;
                    va3Var = eb3Var.J;
                    if (va3Var.d) {
                        v2h.q(va3Var.a != -9223372036854775807L);
                        long X4 = (X - ufe.X(eb3Var.J.a)) - j4;
                        r57 r57Var2 = eb3Var.i().c;
                        long n0 = ufe.n0(X4);
                        j5 = -9223372036854775807L;
                        long j18 = r57Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(n0, j18);
                        } else {
                            q57 q57Var = eb3Var.J.j;
                            if (q57Var != null) {
                                long j19 = q57Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(n0, j19);
                                }
                            }
                            j8 = n0;
                        }
                        long n02 = ufe.n0(X4 - j17);
                        if (n02 < j && j8 > j) {
                            n02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = eb3Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            n02 = Math.min(n02 + j20, n0);
                        }
                        long j21 = n02;
                        long j22 = r57Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = ufe.k(j22, j21, n0);
                        } else {
                            q57 q57Var2 = eb3Var.J.j;
                            if (q57Var2 != null) {
                                long j23 = q57Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = ufe.k(j23, j21, n0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            r57Var = eb3Var.S;
                        }
                        long j26 = r57Var.a;
                        if (j26 == -9223372036854775807L) {
                            va3 va3Var3 = eb3Var.J;
                            q57 q57Var3 = va3Var3.j;
                            if (q57Var3 != null) {
                                long j27 = q57Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = va3Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = eb3Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = ufe.k(ufe.n0(X4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = r57Var2.d;
                        if (f3 == -3.4028235E38f) {
                            q57 q57Var4 = eb3Var.J.j;
                            f3 = q57Var4 != null ? q57Var4.d : -3.4028235E38f;
                        }
                        float f4 = r57Var2.e;
                        if (f4 == -3.4028235E38f) {
                            q57 q57Var5 = eb3Var.J.j;
                            f4 = q57Var5 != null ? q57Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            q57 q57Var6 = eb3Var.J.j;
                            j9 = X4;
                            z3 = z8;
                            if (q57Var6 == null || q57Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                q57 q57Var7 = new q57();
                                q57Var7.a = j26;
                                q57Var7.b = j24;
                                q57Var7.c = j28;
                                q57Var7.d = f3;
                                q57Var7.e = f2;
                                eb3Var.C(new r57(q57Var7));
                                long n03 = ufe.n0(j4) + eb3Var.J.a;
                                long X5 = j9 - ufe.X(eb3Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = X5 >= min ? min : X5;
                                j6 = n03;
                                mm8Var2 = mm8Var;
                            }
                        } else {
                            f = f4;
                            j9 = X4;
                            z3 = z8;
                        }
                        f2 = f;
                        q57 q57Var72 = new q57();
                        q57Var72.a = j26;
                        q57Var72.b = j24;
                        q57Var72.c = j28;
                        q57Var72.d = f3;
                        q57Var72.e = f2;
                        eb3Var.C(new r57(q57Var72));
                        long n032 = ufe.n0(j4) + eb3Var.J.a;
                        long X52 = j9 - ufe.X(eb3Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (X52 >= min2) {
                        }
                        j6 = n032;
                        mm8Var2 = mm8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        mm8Var2 = mm8Var;
                        j7 = j;
                    }
                    long X6 = j4 - ufe.X(mm8Var2.b);
                    va3 va3Var4 = eb3Var.J;
                    eb3Var.n(new cb3(va3Var4.a, j6, eb3Var.N, eb3Var.Q, X6, j17, j7, va3Var4, eb3Var.i(), eb3Var.J.d ? eb3Var.u() : null));
                    if (eb3Var.i) {
                        return;
                    }
                    eb3Var.I.removeCallbacks(ab3Var);
                    if (z3) {
                        Handler handler = eb3Var.I;
                        va3 va3Var5 = eb3Var.J;
                        long G = ufe.G(eb3Var.N);
                        int size2 = va3Var5.l.size() - 1;
                        mm8 b6 = va3Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long X7 = ufe.X(j29);
                        long d4 = va3Var5.d(size2);
                        long X8 = ufe.X(G);
                        long X9 = ufe.X(va3Var5.a);
                        long X10 = ufe.X(va3Var5.e);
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
                                fb3 b7 = ((hs9) list6.get(0)).b();
                                if (b7 != null) {
                                    long C = (b7.C(d4, X8) + (X9 + X7)) - X8;
                                    if (C > j && (C < X10 - 100000 || (C > X10 && C < X10 + 100000))) {
                                        X10 = C;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(ab3Var, bzg.b(X10, 1000L, RoundingMode.CEILING));
                    }
                    if (eb3Var.K) {
                        eb3Var.D();
                        return;
                    }
                    if (z) {
                        va3 va3Var6 = eb3Var.J;
                        if (va3Var6.d) {
                            long j30 = va3Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                eb3Var.I.postDelayed(eb3Var.w, Math.max(j, (eb3Var.L + j30) - SystemClock.elapsedRealtime()));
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
            va3Var = eb3Var.J;
            if (va3Var.d) {
            }
            long X62 = j4 - ufe.X(mm8Var2.b);
            va3 va3Var42 = eb3Var.J;
            eb3Var.n(new cb3(va3Var42.a, j6, eb3Var.N, eb3Var.Q, X62, j172, j7, va3Var42, eb3Var.i(), eb3Var.J.d ? eb3Var.u() : null));
            if (eb3Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        va3Var = eb3Var.J;
        if (va3Var.d) {
        }
        long X622 = j4 - ufe.X(mm8Var2.b);
        va3 va3Var422 = eb3Var.J;
        eb3Var.n(new cb3(va3Var422.a, j6, eb3Var.N, eb3Var.Q, X622, j1722, j7, va3Var422, eb3Var.i(), eb3Var.J.d ? eb3Var.u() : null));
        if (eb3Var.i) {
        }
    }
}
