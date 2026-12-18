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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ja3 extends ni0 {
    public final HashMap A;
    public uz5 B;
    public wn6 C;
    public final Uri D;
    public ib3 E;
    public p97 F;
    public olc G;
    public IOException H;
    public Handler I;
    public aa3 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public g57 R;
    public a57 S;
    public final boolean i;
    public final gb3 j;
    public final o97 k;
    public final en2 l;
    public final dx3 m;
    public final ewe n;
    public final zpa o;
    public final short p;
    public final int q;
    public final lq r;
    public final nd8 s;
    public final uu6 t;
    public final Object u;
    public final SparseArray v;
    public final fa3 w;
    public final fa3 x;
    public final ha5 y;
    public final qm6 z;

    static {
        h57.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [fa3] */
    /* JADX WARN: Type inference failed for: r2v9, types: [fa3] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public ja3(g57 g57Var, gb3 gb3Var, nd8 nd8Var, o97 o97Var, en2 en2Var, dx3 dx3Var, ewe eweVar, long j, long j2) {
        this.R = g57Var;
        this.S = g57Var.c;
        Uri uri = g57Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = gb3Var;
        this.s = nd8Var;
        this.k = o97Var;
        this.m = dx3Var;
        this.n = eweVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = en2Var;
        this.o = new zpa((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = uz5.u(new wn6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new ha5(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new uu6(this);
        this.z = new sud(this, (byte) 24);
        this.w = new Runnable(this) { // from class: fa3
            public final /* synthetic */ ja3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ja3 ja3Var = this.b;
                switch (b2) {
                    case 0:
                        ja3Var.D();
                        break;
                    default:
                        try {
                            ja3Var.z(false);
                            break;
                        } catch (Exception e) {
                            ja3Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: fa3
            public final /* synthetic */ ja3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                ja3 ja3Var = this.b;
                switch (b22) {
                    case 0:
                        ja3Var.D();
                        break;
                    default:
                        try {
                            ja3Var.z(false);
                            break;
                        } catch (Exception e) {
                            ja3Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(em8 em8Var) {
        List list = em8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(pa5 pa5Var, nd8 nd8Var) {
        ib3 ib3Var = this.E;
        Uri parse = Uri.parse(pa5Var.c);
        Map map = Collections.EMPTY_MAP;
        nif.l(parse, "The uri must be set.");
        this.F.A0(new od8(ib3Var, new ob3(parse, 1, null, map, 0L, -1L, null, 1), 5, nd8Var), new ga3(this), 1);
    }

    public final wn6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        wn6 wn6Var = this.C;
        if (wn6Var != null && !hashMap.containsKey(wn6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                wn6 wn6Var2 = (wn6) this.B.get(i);
                if (wn6Var2.b.equals(this.C.b)) {
                    this.C = wn6Var2;
                    return wn6Var2;
                }
            }
        }
        wn6 wn6Var3 = (wn6) this.B.get(0);
        wn6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            wn6 wn6Var4 = (wn6) this.B.get(i2);
            Long l = (Long) hashMap.get(wn6Var4.b);
            if (l == null) {
                this.C = wn6Var4;
                return wn6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                wn6Var3 = wn6Var4;
            }
        }
        this.C = wn6Var3;
        return wn6Var3;
    }

    public final synchronized void C(a57 a57Var) {
        this.S = a57Var;
    }

    public final void D() {
        wn6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.Y()) {
            return;
        }
        if (this.F.c0()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        nif.l(uri, "The uri must be set.");
        od8 od8Var = new od8(this.E, new ob3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        uu6 uu6Var = this.t;
        this.n.getClass();
        this.F.A0(od8Var, uu6Var, 3);
    }

    @Override // ni0
    public final boolean a(g57 g57Var) {
        b57 b57Var = i().b;
        b57Var.getClass();
        b57 b57Var2 = g57Var.b;
        return b57Var2 != null && b57Var2.a.equals(b57Var.a) && b57Var2.e.equals(b57Var.e) && Objects.equals(b57Var2.c, b57Var.c);
    }

    @Override // ni0
    public final x57 c(sb7 sb7Var, re3 re3Var, long j) {
        int intValue = ((Integer) sb7Var.a).intValue() - this.Q;
        lq b = b(sb7Var);
        ax3 ax3Var = new ax3(this.d.c, 0, sb7Var);
        int i = this.Q + intValue;
        aa3 aa3Var = this.J;
        olc olcVar = this.G;
        long j2 = this.N;
        wv8 wv8Var = this.g;
        wv8Var.getClass();
        ea3 ea3Var = new ea3(i, aa3Var, this.o, intValue, this.k, olcVar, this.m, ax3Var, this.n, b, j2, this.z, re3Var, this.l, this.y, wv8Var);
        this.v.put(i, ea3Var);
        return ea3Var;
    }

    @Override // ni0
    public final synchronized g57 i() {
        return this.R;
    }

    @Override // ni0
    public final void k() {
        this.z.g();
    }

    @Override // ni0
    public final void m(olc olcVar) {
        this.G = olcVar;
        Looper myLooper = Looper.myLooper();
        wv8 wv8Var = this.g;
        wv8Var.getClass();
        dx3 dx3Var = this.m;
        dx3Var.i0(myLooper, wv8Var);
        dx3Var.d();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new p97("DashMediaSource");
        this.I = ovc.r(null);
        D();
    }

    @Override // ni0
    public final void o(x57 x57Var) {
        ea3 ea3Var = (ea3) x57Var;
        uv8 uv8Var = ea3Var.y;
        uv8Var.r = true;
        uv8Var.d.removeCallbacksAndMessages(null);
        for (jl2 jl2Var : ea3Var.L) {
            jl2Var.E(ea3Var);
        }
        ea3Var.K = null;
        this.v.remove(ea3Var.a);
    }

    @Override // ni0
    public final void q() {
        this.K = false;
        this.E = null;
        p97 p97Var = this.F;
        if (p97Var != null) {
            p97Var.i0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = uz5.u(new wn6(this.D));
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
        zpa zpaVar = this.o;
        ((HashMap) zpaVar.b).clear();
        ((HashMap) zpaVar.c).clear();
        ((HashMap) zpaVar.d).clear();
        this.m.release();
    }

    @Override // ni0
    public final synchronized void t(g57 g57Var) {
        this.R = g57Var;
        this.S = g57Var.c;
    }

    public final synchronized a57 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        p97 p97Var = this.F;
        ga3 ga3Var = new ga3(this);
        synchronized (i3e.b) {
            z = i3e.c;
        }
        if (z) {
            ga3Var.a();
            return;
        }
        if (p97Var == null) {
            p97Var = new p97("SntpClient");
        }
        p97Var.A0(new en2((byte) 27), new pf9(ga3Var, (byte) 12), 1);
    }

    public final void x(od8 od8Var, long j, long j2) {
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        this.n.getClass();
        this.r.p(im6Var, od8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        v0e.e("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        em8 em8Var;
        long j;
        long j2;
        ja3 ja3Var;
        long j3;
        boolean z2;
        long j4;
        aa3 aa3Var;
        boolean z3;
        long j5;
        long j6;
        em8 em8Var2;
        long j7;
        int i;
        long j8;
        a57 a57Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        jl2[] jl2VarArr;
        fa3 fa3Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                ea3 ea3Var = (ea3) sparseArray3.valueAt(i3);
                aa3 aa3Var2 = this.J;
                int i4 = keyAt - this.Q;
                ea3Var.O = aa3Var2;
                ea3Var.P = i4;
                uv8 uv8Var = ea3Var.y;
                uv8Var.n = z5;
                uv8Var.f = aa3Var2;
                Iterator it = uv8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < uv8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                jl2[] jl2VarArr2 = ea3Var.L;
                if (jl2VarArr2 != null) {
                    int length = jl2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        af3 af3Var = jl2VarArr2[i6].e;
                        ye3[] ye3VarArr = af3Var.h;
                        try {
                            af3Var.j = aa3Var2;
                            af3Var.k = i4;
                            long d = aa3Var2.d(i4);
                            ArrayList a = af3Var.a();
                            sparseArray2 = sparseArray3;
                            jl2VarArr = jl2VarArr2;
                            int i7 = 0;
                            while (i7 < ye3VarArr.length) {
                                try {
                                    ye3[] ye3VarArr2 = ye3VarArr;
                                    ye3VarArr2[i7] = ye3VarArr2[i7].a(d, (vr9) a.get(af3Var.i.j(i7)));
                                    i7++;
                                    ye3VarArr = ye3VarArr2;
                                } catch (fj0 e) {
                                    e = e;
                                    af3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    jl2VarArr2 = jl2VarArr;
                                }
                            }
                        } catch (fj0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            jl2VarArr = jl2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        jl2VarArr2 = jl2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    ea3Var.K.V(ea3Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                ea3Var.Q = aa3Var2.b(i4).d;
                for (db4 db4Var : ea3Var.M) {
                    Iterator it2 = ea3Var.Q.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            eb4 eb4Var = (eb4) it2.next();
                            if (eb4Var.a().equals(db4Var.e.a())) {
                                db4Var.c(eb4Var, (aa3Var2.d && i4 == aa3Var2.l.size() + (-1)) ? z4 : false);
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
        em8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        em8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long X = ovc.X(ovc.G(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long X2 = ovc.X(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            em8Var = b;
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
                ka3 b3 = ((vr9) list2.get(0)).b();
                if (b3 == null || b3.o1(d3, X) == 0) {
                    break;
                } else {
                    X2 = Math.max(X2, b3.d(b3.C(d3, X)) + X2);
                }
            }
            i9++;
            i8 = 1;
            b = em8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long X3 = ovc.X(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = X2;
                ja3Var = this;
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
                ka3 b4 = ((vr9) list4.get(0)).b();
                if (b4 == null) {
                    j3 = j15 + d2;
                    ja3Var = this;
                    j2 = X2;
                    break;
                }
                long o1 = b4.o1(d2, X);
                if (o1 == j) {
                    ja3Var = this;
                    j2 = X2;
                    j3 = j15;
                    break;
                } else {
                    j10 = X2;
                    long C = (b4.C(d2, X) + o1) - 1;
                    j14 = Math.min(j14, b4.o(C, d2) + b4.d(C) + j15);
                }
            }
            i11++;
            X3 = j15;
            X2 = j10;
        }
        if (ja3Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                ka3 b5 = ((vr9) ((ia) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.G0()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = ja3Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - ovc.X(j16));
                    long j17 = j3 - j4;
                    aa3Var = ja3Var.J;
                    if (aa3Var.d) {
                        nif.q(aa3Var.a != -9223372036854775807L);
                        long X4 = (X - ovc.X(ja3Var.J.a)) - j4;
                        a57 a57Var2 = ja3Var.i().c;
                        long n0 = ovc.n0(X4);
                        j5 = -9223372036854775807L;
                        long j18 = a57Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(n0, j18);
                        } else {
                            z47 z47Var = ja3Var.J.j;
                            if (z47Var != null) {
                                long j19 = z47Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(n0, j19);
                                }
                            }
                            j8 = n0;
                        }
                        long n02 = ovc.n0(X4 - j17);
                        if (n02 < j && j8 > j) {
                            n02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = ja3Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            n02 = Math.min(n02 + j20, n0);
                        }
                        long j21 = n02;
                        long j22 = a57Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = ovc.k(j22, j21, n0);
                        } else {
                            z47 z47Var2 = ja3Var.J.j;
                            if (z47Var2 != null) {
                                long j23 = z47Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = ovc.k(j23, j21, n0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            a57Var = ja3Var.S;
                        }
                        long j26 = a57Var.a;
                        if (j26 == -9223372036854775807L) {
                            aa3 aa3Var3 = ja3Var.J;
                            z47 z47Var3 = aa3Var3.j;
                            if (z47Var3 != null) {
                                long j27 = z47Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = aa3Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = ja3Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = ovc.k(ovc.n0(X4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = a57Var2.d;
                        if (f3 == -3.4028235E38f) {
                            z47 z47Var4 = ja3Var.J.j;
                            f3 = z47Var4 != null ? z47Var4.d : -3.4028235E38f;
                        }
                        float f4 = a57Var2.e;
                        if (f4 == -3.4028235E38f) {
                            z47 z47Var5 = ja3Var.J.j;
                            f4 = z47Var5 != null ? z47Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            z47 z47Var6 = ja3Var.J.j;
                            j9 = X4;
                            z3 = z8;
                            if (z47Var6 == null || z47Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                z47 z47Var7 = new z47();
                                z47Var7.a = j26;
                                z47Var7.b = j24;
                                z47Var7.c = j28;
                                z47Var7.d = f3;
                                z47Var7.e = f2;
                                ja3Var.C(new a57(z47Var7));
                                long n03 = ovc.n0(j4) + ja3Var.J.a;
                                long X5 = j9 - ovc.X(ja3Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = X5 >= min ? min : X5;
                                j6 = n03;
                                em8Var2 = em8Var;
                            }
                        } else {
                            f = f4;
                            j9 = X4;
                            z3 = z8;
                        }
                        f2 = f;
                        z47 z47Var72 = new z47();
                        z47Var72.a = j26;
                        z47Var72.b = j24;
                        z47Var72.c = j28;
                        z47Var72.d = f3;
                        z47Var72.e = f2;
                        ja3Var.C(new a57(z47Var72));
                        long n032 = ovc.n0(j4) + ja3Var.J.a;
                        long X52 = j9 - ovc.X(ja3Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (X52 >= min2) {
                        }
                        j6 = n032;
                        em8Var2 = em8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        em8Var2 = em8Var;
                        j7 = j;
                    }
                    long X6 = j4 - ovc.X(em8Var2.b);
                    aa3 aa3Var4 = ja3Var.J;
                    ja3Var.n(new ha3(aa3Var4.a, j6, ja3Var.N, ja3Var.Q, X6, j17, j7, aa3Var4, ja3Var.i(), ja3Var.J.d ? ja3Var.u() : null));
                    if (ja3Var.i) {
                        return;
                    }
                    ja3Var.I.removeCallbacks(fa3Var);
                    if (z3) {
                        Handler handler = ja3Var.I;
                        aa3 aa3Var5 = ja3Var.J;
                        long G = ovc.G(ja3Var.N);
                        int size2 = aa3Var5.l.size() - 1;
                        em8 b6 = aa3Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long X7 = ovc.X(j29);
                        long d4 = aa3Var5.d(size2);
                        long X8 = ovc.X(G);
                        long X9 = ovc.X(aa3Var5.a);
                        long X10 = ovc.X(aa3Var5.e);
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
                                ka3 b7 = ((vr9) list6.get(0)).b();
                                if (b7 != null) {
                                    long M = (b7.M(d4, X8) + (X9 + X7)) - X8;
                                    if (M > j && (M < X10 - 100000 || (M > X10 && M < X10 + 100000))) {
                                        X10 = M;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(fa3Var, sef.b(X10, 1000L, RoundingMode.CEILING));
                    }
                    if (ja3Var.K) {
                        ja3Var.D();
                        return;
                    }
                    if (z) {
                        aa3 aa3Var6 = ja3Var.J;
                        if (aa3Var6.d) {
                            long j30 = aa3Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                ja3Var.I.postDelayed(ja3Var.w, Math.max(j, (ja3Var.L + j30) - SystemClock.elapsedRealtime()));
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
            aa3Var = ja3Var.J;
            if (aa3Var.d) {
            }
            long X62 = j4 - ovc.X(em8Var2.b);
            aa3 aa3Var42 = ja3Var.J;
            ja3Var.n(new ha3(aa3Var42.a, j6, ja3Var.N, ja3Var.Q, X62, j172, j7, aa3Var42, ja3Var.i(), ja3Var.J.d ? ja3Var.u() : null));
            if (ja3Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        aa3Var = ja3Var.J;
        if (aa3Var.d) {
        }
        long X622 = j4 - ovc.X(em8Var2.b);
        aa3 aa3Var422 = ja3Var.J;
        ja3Var.n(new ha3(aa3Var422.a, j6, ja3Var.N, ja3Var.Q, X622, j1722, j7, aa3Var422, ja3Var.i(), ja3Var.J.d ? ja3Var.u() : null));
        if (ja3Var.i) {
        }
    }
}
