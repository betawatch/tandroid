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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class d93 extends bi0 {
    public final HashMap A;
    public wu5 B;
    public ni6 C;
    public final Uri D;
    public ca3 E;
    public s37 F;
    public ucc G;
    public IOException H;
    public Handler I;
    public u83 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public hz6 R;
    public bz6 S;
    public final boolean i;
    public final aa3 j;
    public final vj2 k;
    public final en7 l;
    public final mu3 m;
    public final ohf n;
    public final wha o;
    public final short p;
    public final int q;
    public final kq r;
    public final t68 s;
    public final pv2 t;
    public final Object u;
    public final SparseArray v;
    public final z83 w;
    public final z83 x;
    public final vv9 y;
    public final hh6 z;

    static {
        iz6.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [z83] */
    /* JADX WARN: Type inference failed for: r2v9, types: [z83] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public d93(hz6 hz6Var, aa3 aa3Var, t68 t68Var, vj2 vj2Var, en7 en7Var, mu3 mu3Var, ohf ohfVar, long j, long j2) {
        this.R = hz6Var;
        this.S = hz6Var.c;
        Uri uri = hz6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = aa3Var;
        this.s = t68Var;
        this.k = vj2Var;
        this.m = mu3Var;
        this.n = ohfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = en7Var;
        this.o = new wha((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = wu5.u(new ni6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new vv9(this, (byte) 28);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new pv2(this);
        this.z = new ui9(this);
        this.w = new Runnable(this) { // from class: z83
            public final /* synthetic */ d93 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                d93 d93Var = this.b;
                switch (b2) {
                    case 0:
                        d93Var.D();
                        break;
                    default:
                        try {
                            d93Var.z(false);
                            break;
                        } catch (Exception e) {
                            d93Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: z83
            public final /* synthetic */ d93 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                d93 d93Var = this.b;
                switch (b22) {
                    case 0:
                        d93Var.D();
                        break;
                    default:
                        try {
                            d93Var.z(false);
                            break;
                        } catch (Exception e) {
                            d93Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(if8 if8Var) {
        List list = if8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(j5 j5Var, t68 t68Var) {
        ca3 ca3Var = this.E;
        Uri parse = Uri.parse(j5Var.c);
        Map map = Collections.EMPTY_MAP;
        a7f.l(parse, "The uri must be set.");
        this.F.s0(new u68(ca3Var, new ia3(parse, 1, null, map, 0L, -1L, null, 1), 5, t68Var), new a93(this), 1);
    }

    public final ni6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        ni6 ni6Var = this.C;
        if (ni6Var != null && !hashMap.containsKey(ni6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                ni6 ni6Var2 = (ni6) this.B.get(i);
                if (ni6Var2.b.equals(this.C.b)) {
                    this.C = ni6Var2;
                    return ni6Var2;
                }
            }
        }
        ni6 ni6Var3 = (ni6) this.B.get(0);
        ni6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            ni6 ni6Var4 = (ni6) this.B.get(i2);
            Long l = (Long) hashMap.get(ni6Var4.b);
            if (l == null) {
                this.C = ni6Var4;
                return ni6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                ni6Var3 = ni6Var4;
            }
        }
        this.C = ni6Var3;
        return ni6Var3;
    }

    public final synchronized void C(bz6 bz6Var) {
        this.S = bz6Var;
    }

    public final void D() {
        ni6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.T()) {
            return;
        }
        if (this.F.Y()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        a7f.l(uri, "The uri must be set.");
        u68 u68Var = new u68(this.E, new ia3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        pv2 pv2Var = this.t;
        this.n.getClass();
        this.F.s0(u68Var, pv2Var, 3);
    }

    @Override // bi0
    public final boolean a(hz6 hz6Var) {
        cz6 cz6Var = i().b;
        cz6Var.getClass();
        cz6 cz6Var2 = hz6Var.b;
        return cz6Var2 != null && cz6Var2.a.equals(cz6Var.a) && cz6Var2.e.equals(cz6Var.e) && Objects.equals(cz6Var2.c, cz6Var.c);
    }

    @Override // bi0
    public final zz6 c(w57 w57Var, s37 s37Var, long j) {
        int intValue = ((Integer) w57Var.a).intValue() - this.Q;
        kq b = b(w57Var);
        ju3 ju3Var = new ju3(this.d.c, 0, w57Var);
        int i = this.Q + intValue;
        u83 u83Var = this.J;
        ucc uccVar = this.G;
        long j2 = this.N;
        zo8 zo8Var = this.g;
        zo8Var.getClass();
        y83 y83Var = new y83(i, u83Var, this.o, intValue, this.k, uccVar, this.m, ju3Var, this.n, b, j2, this.z, s37Var, this.l, this.y, zo8Var);
        this.v.put(i, y83Var);
        return y83Var;
    }

    @Override // bi0
    public final synchronized hz6 i() {
        return this.R;
    }

    @Override // bi0
    public final void k() {
        this.z.b();
    }

    @Override // bi0
    public final void m(ucc uccVar) {
        this.G = uccVar;
        Looper myLooper = Looper.myLooper();
        zo8 zo8Var = this.g;
        zo8Var.getClass();
        mu3 mu3Var = this.m;
        mu3Var.n(myLooper, zo8Var);
        mu3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new s37("DashMediaSource");
        this.I = gmc.q(null);
        D();
    }

    @Override // bi0
    public final void o(zz6 zz6Var) {
        y83 y83Var = (y83) zz6Var;
        xo8 xo8Var = y83Var.y;
        xo8Var.r = true;
        xo8Var.d.removeCallbacksAndMessages(null);
        for (gk2 gk2Var : y83Var.I) {
            gk2Var.F(y83Var);
        }
        y83Var.H = null;
        this.v.remove(y83Var.a);
    }

    @Override // bi0
    public final void q() {
        this.K = false;
        this.E = null;
        s37 s37Var = this.F;
        if (s37Var != null) {
            s37Var.d0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = wu5.u(new ni6(this.D));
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
        wha whaVar = this.o;
        ((HashMap) whaVar.b).clear();
        ((HashMap) whaVar.c).clear();
        ((HashMap) whaVar.d).clear();
        this.m.release();
    }

    @Override // bi0
    public final synchronized void t(hz6 hz6Var) {
        this.R = hz6Var;
        this.S = hz6Var.c;
    }

    public final synchronized bz6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        s37 s37Var = this.F;
        a93 a93Var = new a93(this);
        synchronized (nsd.b) {
            z = nsd.c;
        }
        if (z) {
            a93Var.a();
            return;
        }
        if (s37Var == null) {
            s37Var = new s37("SntpClient");
        }
        s37Var.s0(new xl5((byte) 26), new o89(a93Var, (byte) 12), 1);
    }

    public final void x(u68 u68Var, long j, long j2) {
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        ubb ubbVar = u68Var.d;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        this.n.getClass();
        this.r.o(zg6Var, u68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        zpd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        if8 if8Var;
        long j;
        long j2;
        d93 d93Var;
        long j3;
        boolean z2;
        long j4;
        u83 u83Var;
        boolean z3;
        long j5;
        long j6;
        if8 if8Var2;
        long j7;
        int i;
        long j8;
        bz6 bz6Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        gk2[] gk2VarArr;
        z83 z83Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                y83 y83Var = (y83) sparseArray3.valueAt(i3);
                u83 u83Var2 = this.J;
                int i4 = keyAt - this.Q;
                y83Var.L = u83Var2;
                y83Var.M = i4;
                xo8 xo8Var = y83Var.y;
                xo8Var.n = z5;
                xo8Var.f = u83Var2;
                Iterator it = xo8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < xo8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                gk2[] gk2VarArr2 = y83Var.I;
                if (gk2VarArr2 != null) {
                    int length = gk2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        kd3 kd3Var = gk2VarArr2[i6].e;
                        id3[] id3VarArr = kd3Var.h;
                        try {
                            kd3Var.j = u83Var2;
                            kd3Var.k = i4;
                            long d = u83Var2.d(i4);
                            ArrayList a = kd3Var.a();
                            sparseArray2 = sparseArray3;
                            gk2VarArr = gk2VarArr2;
                            int i7 = 0;
                            while (i7 < id3VarArr.length) {
                                try {
                                    id3[] id3VarArr2 = id3VarArr;
                                    id3VarArr2[i7] = id3VarArr2[i7].a(d, (sk9) a.get(kd3Var.i.j(i7)));
                                    i7++;
                                    id3VarArr = id3VarArr2;
                                } catch (ti0 e) {
                                    e = e;
                                    kd3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    gk2VarArr2 = gk2VarArr;
                                }
                            }
                        } catch (ti0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            gk2VarArr = gk2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        gk2VarArr2 = gk2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    y83Var.H.c(y83Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                y83Var.N = u83Var2.b(i4).d;
                for (d84 d84Var : y83Var.J) {
                    Iterator it2 = y83Var.N.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            e84 e84Var = (e84) it2.next();
                            if (e84Var.a().equals(d84Var.e.a())) {
                                d84Var.c(e84Var, (u83Var2.d && i4 == u83Var2.l.size() + (-1)) ? z4 : false);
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
        if8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        if8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long T = gmc.T(gmc.E(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long T2 = gmc.T(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            if8Var = b;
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
                e93 b3 = ((sk9) list2.get(0)).b();
                if (b3 == null || b3.g2(d3, T) == 0) {
                    break;
                } else {
                    T2 = Math.max(T2, b3.c(b3.F(d3, T)) + T2);
                }
            }
            i9++;
            i8 = 1;
            b = if8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long T3 = gmc.T(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = T2;
                d93Var = this;
                j3 = j14;
                break;
            }
            ia iaVar2 = (ia) list3.get(i11);
            long j15 = T3;
            List list4 = iaVar2.c;
            int i12 = iaVar2.b;
            boolean z7 = (i12 == 1 || i12 == 2) ? false : true;
            if ((v2 && z7) || list4.isEmpty()) {
                j10 = T2;
            } else {
                e93 b4 = ((sk9) list4.get(0)).b();
                if (b4 == null) {
                    j3 = j15 + d2;
                    d93Var = this;
                    j2 = T2;
                    break;
                }
                long g2 = b4.g2(d2, T);
                if (g2 == j) {
                    d93Var = this;
                    j2 = T2;
                    j3 = j15;
                    break;
                } else {
                    j10 = T2;
                    long F = (b4.F(d2, T) + g2) - 1;
                    j14 = Math.min(j14, b4.y(F, d2) + b4.c(F) + j15);
                }
            }
            i11++;
            T3 = j15;
            T2 = j10;
        }
        if (d93Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                e93 b5 = ((sk9) ((ia) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.i1()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = d93Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - gmc.T(j16));
                    long j17 = j3 - j4;
                    u83Var = d93Var.J;
                    if (u83Var.d) {
                        a7f.p(u83Var.a != -9223372036854775807L);
                        long T4 = (T - gmc.T(d93Var.J.a)) - j4;
                        bz6 bz6Var2 = d93Var.i().c;
                        long i0 = gmc.i0(T4);
                        j5 = -9223372036854775807L;
                        long j18 = bz6Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(i0, j18);
                        } else {
                            az6 az6Var = d93Var.J.j;
                            if (az6Var != null) {
                                long j19 = az6Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(i0, j19);
                                }
                            }
                            j8 = i0;
                        }
                        long i02 = gmc.i0(T4 - j17);
                        if (i02 < j && j8 > j) {
                            i02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = d93Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            i02 = Math.min(i02 + j20, i0);
                        }
                        long j21 = i02;
                        long j22 = bz6Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = gmc.j(j22, j21, i0);
                        } else {
                            az6 az6Var2 = d93Var.J.j;
                            if (az6Var2 != null) {
                                long j23 = az6Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = gmc.j(j23, j21, i0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            bz6Var = d93Var.S;
                        }
                        long j26 = bz6Var.a;
                        if (j26 == -9223372036854775807L) {
                            u83 u83Var3 = d93Var.J;
                            az6 az6Var3 = u83Var3.j;
                            if (az6Var3 != null) {
                                long j27 = az6Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = u83Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = d93Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = gmc.j(gmc.i0(T4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = bz6Var2.d;
                        if (f3 == -3.4028235E38f) {
                            az6 az6Var4 = d93Var.J.j;
                            f3 = az6Var4 != null ? az6Var4.d : -3.4028235E38f;
                        }
                        float f4 = bz6Var2.e;
                        if (f4 == -3.4028235E38f) {
                            az6 az6Var5 = d93Var.J.j;
                            f4 = az6Var5 != null ? az6Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            az6 az6Var6 = d93Var.J.j;
                            j9 = T4;
                            z3 = z8;
                            if (az6Var6 == null || az6Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                az6 az6Var7 = new az6();
                                az6Var7.a = j26;
                                az6Var7.b = j24;
                                az6Var7.c = j28;
                                az6Var7.d = f3;
                                az6Var7.e = f2;
                                d93Var.C(new bz6(az6Var7));
                                long i03 = gmc.i0(j4) + d93Var.J.a;
                                long T5 = j9 - gmc.T(d93Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = T5 >= min ? min : T5;
                                j6 = i03;
                                if8Var2 = if8Var;
                            }
                        } else {
                            f = f4;
                            j9 = T4;
                            z3 = z8;
                        }
                        f2 = f;
                        az6 az6Var72 = new az6();
                        az6Var72.a = j26;
                        az6Var72.b = j24;
                        az6Var72.c = j28;
                        az6Var72.d = f3;
                        az6Var72.e = f2;
                        d93Var.C(new bz6(az6Var72));
                        long i032 = gmc.i0(j4) + d93Var.J.a;
                        long T52 = j9 - gmc.T(d93Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (T52 >= min2) {
                        }
                        j6 = i032;
                        if8Var2 = if8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        if8Var2 = if8Var;
                        j7 = j;
                    }
                    long T6 = j4 - gmc.T(if8Var2.b);
                    u83 u83Var4 = d93Var.J;
                    d93Var.n(new b93(u83Var4.a, j6, d93Var.N, d93Var.Q, T6, j17, j7, u83Var4, d93Var.i(), d93Var.J.d ? d93Var.u() : null));
                    if (d93Var.i) {
                        return;
                    }
                    d93Var.I.removeCallbacks(z83Var);
                    if (z3) {
                        Handler handler = d93Var.I;
                        u83 u83Var5 = d93Var.J;
                        long E = gmc.E(d93Var.N);
                        int size2 = u83Var5.l.size() - 1;
                        if8 b6 = u83Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long T7 = gmc.T(j29);
                        long d4 = u83Var5.d(size2);
                        long T8 = gmc.T(E);
                        long T9 = gmc.T(u83Var5.a);
                        long T10 = gmc.T(u83Var5.e);
                        if (T10 == j5 || T10 >= 5000000) {
                            T10 = 5000000;
                        }
                        int i14 = 0;
                        while (i14 < list5.size()) {
                            List list6 = ((ia) list5.get(i14)).c;
                            if (list6.isEmpty()) {
                                i = i14;
                            } else {
                                i = i14;
                                e93 b7 = ((sk9) list6.get(0)).b();
                                if (b7 != null) {
                                    long T11 = (b7.T(d4, T8) + (T9 + T7)) - T8;
                                    if (T11 > j && (T11 < T10 - 100000 || (T11 > T10 && T11 < T10 + 100000))) {
                                        T10 = T11;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(z83Var, s3f.b(T10, 1000L, RoundingMode.CEILING));
                    }
                    if (d93Var.K) {
                        d93Var.D();
                        return;
                    }
                    if (z) {
                        u83 u83Var6 = d93Var.J;
                        if (u83Var6.d) {
                            long j30 = u83Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                d93Var.I.postDelayed(d93Var.w, Math.max(j, (d93Var.L + j30) - SystemClock.elapsedRealtime()));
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
            u83Var = d93Var.J;
            if (u83Var.d) {
            }
            long T62 = j4 - gmc.T(if8Var2.b);
            u83 u83Var42 = d93Var.J;
            d93Var.n(new b93(u83Var42.a, j6, d93Var.N, d93Var.Q, T62, j172, j7, u83Var42, d93Var.i(), d93Var.J.d ? d93Var.u() : null));
            if (d93Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        u83Var = d93Var.J;
        if (u83Var.d) {
        }
        long T622 = j4 - gmc.T(if8Var2.b);
        u83 u83Var422 = d93Var.J;
        d93Var.n(new b93(u83Var422.a, j6, d93Var.N, d93Var.Q, T622, j1722, j7, u83Var422, d93Var.i(), d93Var.J.d ? d93Var.u() : null));
        if (d93Var.i) {
        }
    }
}
