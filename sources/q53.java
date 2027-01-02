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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class q53 extends ki0 {
    public final HashMap A;
    public xp5 B;
    public ud6 C;
    public final Uri D;
    public p63 E;
    public yy6 F;
    public m9f G;
    public IOException H;
    public Handler I;
    public g53 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public pu6 R;
    public ju6 S;
    public final boolean i;
    public final n63 j;
    public final xy6 k;
    public final qh7 l;
    public final fs3 m;
    public final kfi n;
    public final f8a o;
    public final short p;
    public final int q;
    public final yq r;
    public final v18 s;
    public final pk6 t;
    public final Object u;
    public final SparseArray v;
    public final l53 w;
    public final l53 x;
    public final o53 y;
    public final ac6 z;

    static {
        qu6.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [l53] */
    /* JADX WARN: Type inference failed for: r2v9, types: [l53] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public q53(pu6 pu6Var, n63 n63Var, v18 v18Var, xy6 xy6Var, qh7 qh7Var, fs3 fs3Var, kfi kfiVar, long j, long j2) {
        this.R = pu6Var;
        this.S = pu6Var.c;
        Uri uri = pu6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = n63Var;
        this.s = v18Var;
        this.k = xy6Var;
        this.m = fs3Var;
        this.n = kfiVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = qh7Var;
        this.o = new f8a((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = xp5.u(new ud6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new o53(this, (byte) 0);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new pk6(this, (byte) 26);
        this.z = new yhg(this, (byte) 24);
        this.w = new Runnable(this) { // from class: l53
            public final /* synthetic */ q53 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                q53 q53Var = this.b;
                switch (b2) {
                    case 0:
                        q53Var.D();
                        break;
                    default:
                        try {
                            q53Var.z(false);
                            break;
                        } catch (Exception e) {
                            q53Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: l53
            public final /* synthetic */ q53 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                q53 q53Var = this.b;
                switch (b22) {
                    case 0:
                        q53Var.D();
                        break;
                    default:
                        try {
                            q53Var.z(false);
                            break;
                        } catch (Exception e) {
                            q53Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(m98 m98Var) {
        List list = m98Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(r24 r24Var, v18 v18Var) {
        p63 p63Var = this.E;
        Uri parse = Uri.parse(r24Var.c);
        Map map = Collections.EMPTY_MAP;
        d7i.l(parse, "The uri must be set.");
        this.F.v0(new w18(p63Var, new v63(parse, 1, null, map, 0L, -1L, null, 1), 5, v18Var), new m53(this), 1);
    }

    public final ud6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        ud6 ud6Var = this.C;
        if (ud6Var != null && !hashMap.containsKey(ud6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                ud6 ud6Var2 = (ud6) this.B.get(i);
                if (ud6Var2.b.equals(this.C.b)) {
                    this.C = ud6Var2;
                    return ud6Var2;
                }
            }
        }
        ud6 ud6Var3 = (ud6) this.B.get(0);
        ud6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            ud6 ud6Var4 = (ud6) this.B.get(i2);
            Long l = (Long) hashMap.get(ud6Var4.b);
            if (l == null) {
                this.C = ud6Var4;
                return ud6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                ud6Var3 = ud6Var4;
            }
        }
        this.C = ud6Var3;
        return ud6Var3;
    }

    public final synchronized void C(ju6 ju6Var) {
        this.S = ju6Var;
    }

    public final void D() {
        ud6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.S()) {
            return;
        }
        if (this.F.V()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        d7i.l(uri, "The uri must be set.");
        w18 w18Var = new w18(this.E, new v63(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        pk6 pk6Var = this.t;
        this.n.getClass();
        this.F.v0(w18Var, pk6Var, 3);
    }

    @Override // ki0
    public final boolean a(pu6 pu6Var) {
        ku6 ku6Var = i().b;
        ku6Var.getClass();
        ku6 ku6Var2 = pu6Var.b;
        return ku6Var2 != null && ku6Var2.a.equals(ku6Var.a) && ku6Var2.e.equals(ku6Var.e) && Objects.equals(ku6Var2.c, ku6Var.c);
    }

    @Override // ki0
    public final hv6 c(c17 c17Var, qg2 qg2Var, long j) {
        int intValue = ((Integer) c17Var.a).intValue() - this.Q;
        yq b = b(c17Var);
        cs3 cs3Var = new cs3(this.d.c, 0, c17Var);
        int i = this.Q + intValue;
        g53 g53Var = this.J;
        m9f m9fVar = this.G;
        long j2 = this.N;
        yi8 yi8Var = this.g;
        yi8Var.getClass();
        k53 k53Var = new k53(i, g53Var, this.o, intValue, this.k, m9fVar, this.m, cs3Var, this.n, b, j2, this.z, qg2Var, this.l, this.y, yi8Var);
        this.v.put(i, k53Var);
        return k53Var;
    }

    @Override // ki0
    public final synchronized pu6 i() {
        return this.R;
    }

    @Override // ki0
    public final void k() {
        this.z.e();
    }

    @Override // ki0
    public final void m(m9f m9fVar) {
        this.G = m9fVar;
        Looper myLooper = Looper.myLooper();
        yi8 yi8Var = this.g;
        yi8Var.getClass();
        fs3 fs3Var = this.m;
        fs3Var.h(myLooper, yi8Var);
        fs3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new yy6("DashMediaSource");
        this.I = ojf.r(null);
        D();
    }

    @Override // ki0
    public final void o(hv6 hv6Var) {
        k53 k53Var = (k53) hv6Var;
        wi8 wi8Var = k53Var.y;
        wi8Var.r = true;
        wi8Var.d.removeCallbacksAndMessages(null);
        for (jh2 jh2Var : k53Var.L) {
            jh2Var.D(k53Var);
        }
        k53Var.K = null;
        this.v.remove(k53Var.a);
    }

    @Override // ki0
    public final void q() {
        this.K = false;
        this.E = null;
        yy6 yy6Var = this.F;
        if (yy6Var != null) {
            yy6Var.h0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = xp5.u(new ud6(this.D));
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
        f8a f8aVar = this.o;
        ((HashMap) f8aVar.a).clear();
        ((HashMap) f8aVar.b).clear();
        ((HashMap) f8aVar.c).clear();
        this.m.release();
    }

    @Override // ki0
    public final synchronized void t(pu6 pu6Var) {
        this.R = pu6Var;
        this.S = pu6Var.c;
    }

    public final synchronized ju6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        yy6 yy6Var = this.F;
        m53 m53Var = new m53(this);
        synchronized (uqg.b) {
            z = uqg.c;
        }
        if (z) {
            m53Var.a();
            return;
        }
        if (yy6Var == null) {
            yy6Var = new yy6("SntpClient");
        }
        yy6Var.v0(new kfi(), new dk8(m53Var, (byte) 21), 1);
    }

    public final void x(w18 w18Var, long j, long j2) {
        rb6 rb6Var = new rb6(w18Var.a, w18Var.b, j);
        wza wzaVar = w18Var.d;
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        sb6 sb6Var = new sb6(rb6Var);
        this.n.getClass();
        this.r.y(sb6Var, w18Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        dog.e("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        m98 m98Var;
        long j;
        long j2;
        q53 q53Var;
        long j3;
        boolean z2;
        long j4;
        g53 g53Var;
        boolean z3;
        long j5;
        long j6;
        m98 m98Var2;
        long j7;
        int i;
        long j8;
        ju6 ju6Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        jh2[] jh2VarArr;
        l53 l53Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                k53 k53Var = (k53) sparseArray3.valueAt(i3);
                g53 g53Var2 = this.J;
                int i4 = keyAt - this.Q;
                k53Var.O = g53Var2;
                k53Var.P = i4;
                wi8 wi8Var = k53Var.y;
                wi8Var.n = z5;
                wi8Var.f = g53Var2;
                Iterator it = wi8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < wi8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                jh2[] jh2VarArr2 = k53Var.L;
                if (jh2VarArr2 != null) {
                    int length = jh2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        fa3 fa3Var = jh2VarArr2[i6].e;
                        da3[] da3VarArr = fa3Var.h;
                        try {
                            fa3Var.j = g53Var2;
                            fa3Var.k = i4;
                            long d = g53Var2.d(i4);
                            ArrayList a = fa3Var.a();
                            sparseArray2 = sparseArray3;
                            jh2VarArr = jh2VarArr2;
                            int i7 = 0;
                            while (i7 < da3VarArr.length) {
                                try {
                                    da3[] da3VarArr2 = da3VarArr;
                                    da3VarArr2[i7] = da3VarArr2[i7].a(d, (pc9) a.get(fa3Var.i.j(i7)));
                                    i7++;
                                    da3VarArr = da3VarArr2;
                                } catch (cj0 e) {
                                    e = e;
                                    fa3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    jh2VarArr2 = jh2VarArr;
                                }
                            }
                        } catch (cj0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            jh2VarArr = jh2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        jh2VarArr2 = jh2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    k53Var.K.n(k53Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                k53Var.Q = g53Var2.b(i4).d;
                for (v44 v44Var : k53Var.M) {
                    Iterator it2 = k53Var.Q.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            w44 w44Var = (w44) it2.next();
                            if (w44Var.a().equals(v44Var.e.a())) {
                                v44Var.b(w44Var, (g53Var2.d && i4 == g53Var2.l.size() + (-1)) ? z4 : false);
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
        m98 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        m98 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long X = ojf.X(ojf.G(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long X2 = ojf.X(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            m98Var = b;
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
                r53 b3 = ((pc9) list2.get(0)).b();
                if (b3 == null || b3.j0(d3, X) == 0) {
                    break;
                } else {
                    X2 = Math.max(X2, b3.c(b3.n(d3, X)) + X2);
                }
            }
            i9++;
            i8 = 1;
            b = m98Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long X3 = ojf.X(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = X2;
                q53Var = this;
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
                r53 b4 = ((pc9) list4.get(0)).b();
                if (b4 == null) {
                    j3 = j15 + d2;
                    q53Var = this;
                    j2 = X2;
                    break;
                }
                long j0 = b4.j0(d2, X);
                if (j0 == j) {
                    q53Var = this;
                    j2 = X2;
                    j3 = j15;
                    break;
                } else {
                    j10 = X2;
                    long n = (b4.n(d2, X) + j0) - 1;
                    j14 = Math.min(j14, b4.l(n, d2) + b4.c(n) + j15);
                }
            }
            i11++;
            X3 = j15;
            X2 = j10;
        }
        if (q53Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                r53 b5 = ((pc9) ((ia) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.e0()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = q53Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - ojf.X(j16));
                    long j17 = j3 - j4;
                    g53Var = q53Var.J;
                    if (g53Var.d) {
                        d7i.q(g53Var.a != -9223372036854775807L);
                        long X4 = (X - ojf.X(q53Var.J.a)) - j4;
                        ju6 ju6Var2 = q53Var.i().c;
                        long n0 = ojf.n0(X4);
                        j5 = -9223372036854775807L;
                        long j18 = ju6Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(n0, j18);
                        } else {
                            iu6 iu6Var = q53Var.J.j;
                            if (iu6Var != null) {
                                long j19 = iu6Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(n0, j19);
                                }
                            }
                            j8 = n0;
                        }
                        long n02 = ojf.n0(X4 - j17);
                        if (n02 < j && j8 > j) {
                            n02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = q53Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            n02 = Math.min(n02 + j20, n0);
                        }
                        long j21 = n02;
                        long j22 = ju6Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = ojf.k(j22, j21, n0);
                        } else {
                            iu6 iu6Var2 = q53Var.J.j;
                            if (iu6Var2 != null) {
                                long j23 = iu6Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = ojf.k(j23, j21, n0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            ju6Var = q53Var.S;
                        }
                        long j26 = ju6Var.a;
                        if (j26 == -9223372036854775807L) {
                            g53 g53Var3 = q53Var.J;
                            iu6 iu6Var3 = g53Var3.j;
                            if (iu6Var3 != null) {
                                long j27 = iu6Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = g53Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = q53Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = ojf.k(ojf.n0(X4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = ju6Var2.d;
                        if (f3 == -3.4028235E38f) {
                            iu6 iu6Var4 = q53Var.J.j;
                            f3 = iu6Var4 != null ? iu6Var4.d : -3.4028235E38f;
                        }
                        float f4 = ju6Var2.e;
                        if (f4 == -3.4028235E38f) {
                            iu6 iu6Var5 = q53Var.J.j;
                            f4 = iu6Var5 != null ? iu6Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            iu6 iu6Var6 = q53Var.J.j;
                            j9 = X4;
                            z3 = z8;
                            if (iu6Var6 == null || iu6Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                iu6 iu6Var7 = new iu6();
                                iu6Var7.a = j26;
                                iu6Var7.b = j24;
                                iu6Var7.c = j28;
                                iu6Var7.d = f3;
                                iu6Var7.e = f2;
                                q53Var.C(new ju6(iu6Var7));
                                long n03 = ojf.n0(j4) + q53Var.J.a;
                                long X5 = j9 - ojf.X(q53Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = X5 >= min ? min : X5;
                                j6 = n03;
                                m98Var2 = m98Var;
                            }
                        } else {
                            f = f4;
                            j9 = X4;
                            z3 = z8;
                        }
                        f2 = f;
                        iu6 iu6Var72 = new iu6();
                        iu6Var72.a = j26;
                        iu6Var72.b = j24;
                        iu6Var72.c = j28;
                        iu6Var72.d = f3;
                        iu6Var72.e = f2;
                        q53Var.C(new ju6(iu6Var72));
                        long n032 = ojf.n0(j4) + q53Var.J.a;
                        long X52 = j9 - ojf.X(q53Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (X52 >= min2) {
                        }
                        j6 = n032;
                        m98Var2 = m98Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        m98Var2 = m98Var;
                        j7 = j;
                    }
                    long X6 = j4 - ojf.X(m98Var2.b);
                    g53 g53Var4 = q53Var.J;
                    q53Var.n(new n53(g53Var4.a, j6, q53Var.N, q53Var.Q, X6, j17, j7, g53Var4, q53Var.i(), q53Var.J.d ? q53Var.u() : null));
                    if (q53Var.i) {
                        return;
                    }
                    q53Var.I.removeCallbacks(l53Var);
                    if (z3) {
                        Handler handler = q53Var.I;
                        g53 g53Var5 = q53Var.J;
                        long G = ojf.G(q53Var.N);
                        int size2 = g53Var5.l.size() - 1;
                        m98 b6 = g53Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long X7 = ojf.X(j29);
                        long d4 = g53Var5.d(size2);
                        long X8 = ojf.X(G);
                        long X9 = ojf.X(g53Var5.a);
                        long X10 = ojf.X(g53Var5.e);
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
                                r53 b7 = ((pc9) list6.get(0)).b();
                                if (b7 != null) {
                                    long p = (b7.p(d4, X8) + (X9 + X7)) - X8;
                                    if (p > j && (p < X10 - 100000 || (p > X10 && p < X10 + 100000))) {
                                        X10 = p;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(l53Var, f3i.a(X10, 1000L, RoundingMode.CEILING));
                    }
                    if (q53Var.K) {
                        q53Var.D();
                        return;
                    }
                    if (z) {
                        g53 g53Var6 = q53Var.J;
                        if (g53Var6.d) {
                            long j30 = g53Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                q53Var.I.postDelayed(q53Var.w, Math.max(j, (q53Var.L + j30) - SystemClock.elapsedRealtime()));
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
            g53Var = q53Var.J;
            if (g53Var.d) {
            }
            long X62 = j4 - ojf.X(m98Var2.b);
            g53 g53Var42 = q53Var.J;
            q53Var.n(new n53(g53Var42.a, j6, q53Var.N, q53Var.Q, X62, j172, j7, g53Var42, q53Var.i(), q53Var.J.d ? q53Var.u() : null));
            if (q53Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        g53Var = q53Var.J;
        if (g53Var.d) {
        }
        long X622 = j4 - ojf.X(m98Var2.b);
        g53 g53Var422 = q53Var.J;
        q53Var.n(new n53(g53Var422.a, j6, q53Var.N, q53Var.Q, X622, j1722, j7, g53Var422, q53Var.i(), q53Var.J.d ? q53Var.u() : null));
        if (q53Var.i) {
        }
    }
}
