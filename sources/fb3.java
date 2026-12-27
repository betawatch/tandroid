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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fb3 extends kj0 {
    public final HashMap A;
    public t06 B;
    public yo6 C;
    public final Uri D;
    public ec3 E;
    public ta7 F;
    public w6e G;
    public IOException H;
    public Handler I;
    public wa3 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public l67 R;
    public f67 S;
    public final boolean i;
    public final cc3 j;
    public final sl2 k;
    public final zn2 l;
    public final fy3 m;
    public final yhg n;
    public final ira o;
    public final short p;
    public final int q;
    public final jr r;
    public final xe8 s;
    public final mgf t;
    public final Object u;
    public final SparseArray v;
    public final bb3 w;
    public final bb3 x;
    public final xv6 y;
    public final sn6 z;

    static {
        m67.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [bb3] */
    /* JADX WARN: Type inference failed for: r2v9, types: [bb3] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public fb3(l67 l67Var, cc3 cc3Var, xe8 xe8Var, sl2 sl2Var, zn2 zn2Var, fy3 fy3Var, yhg yhgVar, long j, long j2) {
        this.R = l67Var;
        this.S = l67Var.c;
        Uri uri = l67Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = cc3Var;
        this.s = xe8Var;
        this.k = sl2Var;
        this.m = fy3Var;
        this.n = yhgVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = zn2Var;
        this.o = new ira((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = t06.u(new yo6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new xv6(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new mgf(this, (byte) 26);
        this.z = new g4a(this, (byte) 27);
        this.w = new Runnable(this) { // from class: bb3
            public final /* synthetic */ fb3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                fb3 fb3Var = this.b;
                switch (b2) {
                    case 0:
                        fb3Var.D();
                        break;
                    default:
                        try {
                            fb3Var.z(false);
                            break;
                        } catch (Exception e) {
                            fb3Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: bb3
            public final /* synthetic */ fb3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                fb3 fb3Var = this.b;
                switch (b22) {
                    case 0:
                        fb3Var.D();
                        break;
                    default:
                        try {
                            fb3Var.z(false);
                            break;
                        } catch (Exception e) {
                            fb3Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(mn8 mn8Var) {
        List list = mn8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(r53 r53Var, xe8 xe8Var) {
        ec3 ec3Var = this.E;
        Uri parse = Uri.parse(r53Var.c);
        Map map = Collections.EMPTY_MAP;
        i4h.l(parse, "The uri must be set.");
        this.F.B0(new ye8(ec3Var, new kc3(parse, 1, null, map, 0L, -1L, null, 1), 5, xe8Var), new cb3(this), 1);
    }

    public final yo6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        yo6 yo6Var = this.C;
        if (yo6Var != null && !hashMap.containsKey(yo6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                yo6 yo6Var2 = (yo6) this.B.get(i);
                if (yo6Var2.b.equals(this.C.b)) {
                    this.C = yo6Var2;
                    return yo6Var2;
                }
            }
        }
        yo6 yo6Var3 = (yo6) this.B.get(0);
        yo6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            yo6 yo6Var4 = (yo6) this.B.get(i2);
            Long l = (Long) hashMap.get(yo6Var4.b);
            if (l == null) {
                this.C = yo6Var4;
                return yo6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                yo6Var3 = yo6Var4;
            }
        }
        this.C = yo6Var3;
        return yo6Var3;
    }

    public final synchronized void C(f67 f67Var) {
        this.S = f67Var;
    }

    public final void D() {
        yo6 B;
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
        i4h.l(uri, "The uri must be set.");
        ye8 ye8Var = new ye8(this.E, new kc3(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        mgf mgfVar = this.t;
        this.n.getClass();
        this.F.B0(ye8Var, mgfVar, 3);
    }

    @Override // kj0
    public final boolean a(l67 l67Var) {
        g67 g67Var = i().b;
        g67Var.getClass();
        g67 g67Var2 = l67Var.b;
        return g67Var2 != null && g67Var2.a.equals(g67Var.a) && g67Var2.e.equals(g67Var.e) && Objects.equals(g67Var2.c, g67Var.c);
    }

    @Override // kj0
    public final c77 c(xc7 xc7Var, t63 t63Var, long j) {
        int intValue = ((Integer) xc7Var.a).intValue() - this.Q;
        jr b = b(xc7Var);
        cy3 cy3Var = new cy3(this.d.c, 0, xc7Var);
        int i = this.Q + intValue;
        wa3 wa3Var = this.J;
        w6e w6eVar = this.G;
        long j2 = this.N;
        ex8 ex8Var = this.g;
        ex8Var.getClass();
        ab3 ab3Var = new ab3(i, wa3Var, this.o, intValue, this.k, w6eVar, this.m, cy3Var, this.n, b, j2, this.z, t63Var, this.l, this.y, ex8Var);
        this.v.put(i, ab3Var);
        return ab3Var;
    }

    @Override // kj0
    public final synchronized l67 i() {
        return this.R;
    }

    @Override // kj0
    public final void k() {
        this.z.b();
    }

    @Override // kj0
    public final void m(w6e w6eVar) {
        this.G = w6eVar;
        Looper myLooper = Looper.myLooper();
        ex8 ex8Var = this.g;
        ex8Var.getClass();
        fy3 fy3Var = this.m;
        fy3Var.N(myLooper, ex8Var);
        fy3Var.d();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new ta7("DashMediaSource");
        this.I = ghe.r(null);
        D();
    }

    @Override // kj0
    public final void o(c77 c77Var) {
        ab3 ab3Var = (ab3) c77Var;
        cx8 cx8Var = ab3Var.y;
        cx8Var.r = true;
        cx8Var.d.removeCallbacksAndMessages(null);
        for (em2 em2Var : ab3Var.L) {
            em2Var.D(ab3Var);
        }
        ab3Var.K = null;
        this.v.remove(ab3Var.a);
    }

    @Override // kj0
    public final void q() {
        this.K = false;
        this.E = null;
        ta7 ta7Var = this.F;
        if (ta7Var != null) {
            ta7Var.i0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = t06.u(new yo6(this.D));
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
        ira iraVar = this.o;
        ((HashMap) iraVar.b).clear();
        ((HashMap) iraVar.c).clear();
        ((HashMap) iraVar.d).clear();
        this.m.release();
    }

    @Override // kj0
    public final synchronized void t(l67 l67Var) {
        this.R = l67Var;
        this.S = l67Var.c;
    }

    public final synchronized f67 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        ta7 ta7Var = this.F;
        cb3 cb3Var = new cb3(this);
        synchronized (jpf.b) {
            z = jpf.c;
        }
        if (z) {
            cb3Var.a();
            return;
        }
        if (ta7Var == null) {
            ta7Var = new ta7("SntpClient");
        }
        ta7Var.B0(new zn2((byte) 27), new qs8(cb3Var, (byte) 16), 1);
    }

    public final void x(ye8 ye8Var, long j, long j2) {
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        jlb jlbVar = ye8Var.d;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        this.n.getClass();
        this.r.p(kn6Var, ye8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        rmf.e("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        mn8 mn8Var;
        long j;
        long j2;
        fb3 fb3Var;
        long j3;
        boolean z2;
        long j4;
        wa3 wa3Var;
        boolean z3;
        long j5;
        long j6;
        mn8 mn8Var2;
        long j7;
        int i;
        long j8;
        f67 f67Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        em2[] em2VarArr;
        bb3 bb3Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                ab3 ab3Var = (ab3) sparseArray3.valueAt(i3);
                wa3 wa3Var2 = this.J;
                int i4 = keyAt - this.Q;
                ab3Var.O = wa3Var2;
                ab3Var.P = i4;
                cx8 cx8Var = ab3Var.y;
                cx8Var.n = z5;
                cx8Var.f = wa3Var2;
                Iterator it = cx8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < cx8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                em2[] em2VarArr2 = ab3Var.L;
                if (em2VarArr2 != null) {
                    int length = em2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        vf3 vf3Var = em2VarArr2[i6].e;
                        tf3[] tf3VarArr = vf3Var.h;
                        try {
                            vf3Var.j = wa3Var2;
                            vf3Var.k = i4;
                            long d = wa3Var2.d(i4);
                            ArrayList a = vf3Var.a();
                            sparseArray2 = sparseArray3;
                            em2VarArr = em2VarArr2;
                            int i7 = 0;
                            while (i7 < tf3VarArr.length) {
                                try {
                                    tf3[] tf3VarArr2 = tf3VarArr;
                                    tf3VarArr2[i7] = tf3VarArr2[i7].a(d, (gt9) a.get(vf3Var.i.j(i7)));
                                    i7++;
                                    tf3VarArr = tf3VarArr2;
                                } catch (ck0 e) {
                                    e = e;
                                    vf3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    em2VarArr2 = em2VarArr;
                                }
                            }
                        } catch (ck0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            em2VarArr = em2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        em2VarArr2 = em2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    ab3Var.K.b0(ab3Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                ab3Var.Q = wa3Var2.b(i4).d;
                for (cc4 cc4Var : ab3Var.M) {
                    Iterator it2 = ab3Var.Q.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            dc4 dc4Var = (dc4) it2.next();
                            if (dc4Var.a().equals(cc4Var.e.a())) {
                                cc4Var.c(dc4Var, (wa3Var2.d && i4 == wa3Var2.l.size() + (-1)) ? z4 : false);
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
        mn8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        mn8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long X = ghe.X(ghe.G(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long X2 = ghe.X(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            mn8Var = b;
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
                gb3 b3 = ((gt9) list2.get(0)).b();
                if (b3 == null || b3.b2(d3, X) == 0) {
                    break;
                } else {
                    X2 = Math.max(X2, b3.f(b3.y(d3, X)) + X2);
                }
            }
            i9++;
            i8 = 1;
            b = mn8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long X3 = ghe.X(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = X2;
                fb3Var = this;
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
                gb3 b4 = ((gt9) list4.get(0)).b();
                if (b4 == null) {
                    j3 = j15 + d2;
                    fb3Var = this;
                    j2 = X2;
                    break;
                }
                long b22 = b4.b2(d2, X);
                if (b22 == j) {
                    fb3Var = this;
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
        if (fb3Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                gb3 b5 = ((gt9) ((ia) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.t1()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = fb3Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - ghe.X(j16));
                    long j17 = j3 - j4;
                    wa3Var = fb3Var.J;
                    if (wa3Var.d) {
                        i4h.q(wa3Var.a != -9223372036854775807L);
                        long X4 = (X - ghe.X(fb3Var.J.a)) - j4;
                        f67 f67Var2 = fb3Var.i().c;
                        long n0 = ghe.n0(X4);
                        j5 = -9223372036854775807L;
                        long j18 = f67Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(n0, j18);
                        } else {
                            e67 e67Var = fb3Var.J.j;
                            if (e67Var != null) {
                                long j19 = e67Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(n0, j19);
                                }
                            }
                            j8 = n0;
                        }
                        long n02 = ghe.n0(X4 - j17);
                        if (n02 < j && j8 > j) {
                            n02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = fb3Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            n02 = Math.min(n02 + j20, n0);
                        }
                        long j21 = n02;
                        long j22 = f67Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = ghe.k(j22, j21, n0);
                        } else {
                            e67 e67Var2 = fb3Var.J.j;
                            if (e67Var2 != null) {
                                long j23 = e67Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = ghe.k(j23, j21, n0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            f67Var = fb3Var.S;
                        }
                        long j26 = f67Var.a;
                        if (j26 == -9223372036854775807L) {
                            wa3 wa3Var3 = fb3Var.J;
                            e67 e67Var3 = wa3Var3.j;
                            if (e67Var3 != null) {
                                long j27 = e67Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = wa3Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = fb3Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = ghe.k(ghe.n0(X4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = f67Var2.d;
                        if (f3 == -3.4028235E38f) {
                            e67 e67Var4 = fb3Var.J.j;
                            f3 = e67Var4 != null ? e67Var4.d : -3.4028235E38f;
                        }
                        float f4 = f67Var2.e;
                        if (f4 == -3.4028235E38f) {
                            e67 e67Var5 = fb3Var.J.j;
                            f4 = e67Var5 != null ? e67Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            e67 e67Var6 = fb3Var.J.j;
                            j9 = X4;
                            z3 = z8;
                            if (e67Var6 == null || e67Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                e67 e67Var7 = new e67();
                                e67Var7.a = j26;
                                e67Var7.b = j24;
                                e67Var7.c = j28;
                                e67Var7.d = f3;
                                e67Var7.e = f2;
                                fb3Var.C(new f67(e67Var7));
                                long n03 = ghe.n0(j4) + fb3Var.J.a;
                                long X5 = j9 - ghe.X(fb3Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = X5 >= min ? min : X5;
                                j6 = n03;
                                mn8Var2 = mn8Var;
                            }
                        } else {
                            f = f4;
                            j9 = X4;
                            z3 = z8;
                        }
                        f2 = f;
                        e67 e67Var72 = new e67();
                        e67Var72.a = j26;
                        e67Var72.b = j24;
                        e67Var72.c = j28;
                        e67Var72.d = f3;
                        e67Var72.e = f2;
                        fb3Var.C(new f67(e67Var72));
                        long n032 = ghe.n0(j4) + fb3Var.J.a;
                        long X52 = j9 - ghe.X(fb3Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (X52 >= min2) {
                        }
                        j6 = n032;
                        mn8Var2 = mn8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        mn8Var2 = mn8Var;
                        j7 = j;
                    }
                    long X6 = j4 - ghe.X(mn8Var2.b);
                    wa3 wa3Var4 = fb3Var.J;
                    fb3Var.n(new db3(wa3Var4.a, j6, fb3Var.N, fb3Var.Q, X6, j17, j7, wa3Var4, fb3Var.i(), fb3Var.J.d ? fb3Var.u() : null));
                    if (fb3Var.i) {
                        return;
                    }
                    fb3Var.I.removeCallbacks(bb3Var);
                    if (z3) {
                        Handler handler = fb3Var.I;
                        wa3 wa3Var5 = fb3Var.J;
                        long G = ghe.G(fb3Var.N);
                        int size2 = wa3Var5.l.size() - 1;
                        mn8 b6 = wa3Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long X7 = ghe.X(j29);
                        long d4 = wa3Var5.d(size2);
                        long X8 = ghe.X(G);
                        long X9 = ghe.X(wa3Var5.a);
                        long X10 = ghe.X(wa3Var5.e);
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
                                gb3 b7 = ((gt9) list6.get(0)).b();
                                if (b7 != null) {
                                    long C = (b7.C(d4, X8) + (X9 + X7)) - X8;
                                    if (C > j && (C < X10 - 100000 || (C > X10 && C < X10 + 100000))) {
                                        X10 = C;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(bb3Var, m0h.b(X10, 1000L, RoundingMode.CEILING));
                    }
                    if (fb3Var.K) {
                        fb3Var.D();
                        return;
                    }
                    if (z) {
                        wa3 wa3Var6 = fb3Var.J;
                        if (wa3Var6.d) {
                            long j30 = wa3Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                fb3Var.I.postDelayed(fb3Var.w, Math.max(j, (fb3Var.L + j30) - SystemClock.elapsedRealtime()));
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
            wa3Var = fb3Var.J;
            if (wa3Var.d) {
            }
            long X62 = j4 - ghe.X(mn8Var2.b);
            wa3 wa3Var42 = fb3Var.J;
            fb3Var.n(new db3(wa3Var42.a, j6, fb3Var.N, fb3Var.Q, X62, j172, j7, wa3Var42, fb3Var.i(), fb3Var.J.d ? fb3Var.u() : null));
            if (fb3Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        wa3Var = fb3Var.J;
        if (wa3Var.d) {
        }
        long X622 = j4 - ghe.X(mn8Var2.b);
        wa3 wa3Var422 = fb3Var.J;
        fb3Var.n(new db3(wa3Var422.a, j6, fb3Var.N, fb3Var.Q, X622, j1722, j7, wa3Var422, fb3Var.i(), fb3Var.J.d ? fb3Var.u() : null));
        if (fb3Var.i) {
        }
    }
}
