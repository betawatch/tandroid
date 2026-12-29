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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class j83 extends ri0 {
    public final HashMap A;
    public fv5 B;
    public nj6 C;
    public final Uri D;
    public i93 E;
    public d57 F;
    public b1f G;
    public IOException H;
    public Handler I;
    public a83 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public u07 R;
    public o07 S;
    public final boolean i;
    public final g93 j;
    public final c57 k;
    public final lo7 l;
    public final fv3 m;
    public final d8i n;
    public final zia o;
    public final short p;
    public final int q;
    public final wq r;
    public final v88 s;
    public final kq6 t;
    public final Object u;
    public final SparseArray v;
    public final f83 w;
    public final f83 x;
    public final j75 y;
    public final qh6 z;

    static {
        v07.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [f83] */
    /* JADX WARN: Type inference failed for: r2v9, types: [f83] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public j83(u07 u07Var, g93 g93Var, v88 v88Var, c57 c57Var, lo7 lo7Var, fv3 fv3Var, d8i d8iVar, long j, long j2) {
        this.R = u07Var;
        this.S = u07Var.c;
        Uri uri = u07Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = g93Var;
        this.s = v88Var;
        this.k = c57Var;
        this.m = fv3Var;
        this.n = d8iVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = lo7Var;
        this.o = new zia((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = fv5.u(new nj6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new j75(this, (byte) 28);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new kq6(this, (byte) 27);
        this.z = new oag(this);
        this.w = new Runnable(this) { // from class: f83
            public final /* synthetic */ j83 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                j83 j83Var = this.b;
                switch (b2) {
                    case 0:
                        j83Var.D();
                        break;
                    default:
                        try {
                            j83Var.z(false);
                            break;
                        } catch (Exception e) {
                            j83Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: f83
            public final /* synthetic */ j83 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                j83 j83Var = this.b;
                switch (b22) {
                    case 0:
                        j83Var.D();
                        break;
                    default:
                        try {
                            j83Var.z(false);
                            break;
                        } catch (Exception e) {
                            j83Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(ah8 ah8Var) {
        List list = ah8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ga) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(i5 i5Var, v88 v88Var) {
        i93 i93Var = this.E;
        Uri parse = Uri.parse(i5Var.c);
        Map map = Collections.EMPTY_MAP;
        wyh.l(parse, "The uri must be set.");
        this.F.q0(new w88(i93Var, new o93(parse, 1, null, map, 0L, -1L, null, 1), 5, v88Var), new g83(this), 1);
    }

    public final nj6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        nj6 nj6Var = this.C;
        if (nj6Var != null && !hashMap.containsKey(nj6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                nj6 nj6Var2 = (nj6) this.B.get(i);
                if (nj6Var2.b.equals(this.C.b)) {
                    this.C = nj6Var2;
                    return nj6Var2;
                }
            }
        }
        nj6 nj6Var3 = (nj6) this.B.get(0);
        nj6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            nj6 nj6Var4 = (nj6) this.B.get(i2);
            Long l = (Long) hashMap.get(nj6Var4.b);
            if (l == null) {
                this.C = nj6Var4;
                return nj6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                nj6Var3 = nj6Var4;
            }
        }
        this.C = nj6Var3;
        return nj6Var3;
    }

    public final synchronized void C(o07 o07Var) {
        this.S = o07Var;
    }

    public final void D() {
        nj6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.Q()) {
            return;
        }
        if (this.F.T()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        wyh.l(uri, "The uri must be set.");
        w88 w88Var = new w88(this.E, new o93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        kq6 kq6Var = this.t;
        this.n.getClass();
        this.F.q0(w88Var, kq6Var, 3);
    }

    @Override // ri0
    public final boolean a(u07 u07Var) {
        p07 p07Var = i().b;
        p07Var.getClass();
        p07 p07Var2 = u07Var.b;
        return p07Var2 != null && p07Var2.a.equals(p07Var.a) && p07Var2.e.equals(p07Var.e) && Objects.equals(p07Var2.c, p07Var.c);
    }

    @Override // ri0
    public final m17 c(h77 h77Var, cl2 cl2Var, long j) {
        int intValue = ((Integer) h77Var.a).intValue() - this.Q;
        wq b = b(h77Var);
        cv3 cv3Var = new cv3(this.d.c, 0, h77Var);
        int i = this.Q + intValue;
        a83 a83Var = this.J;
        b1f b1fVar = this.G;
        long j2 = this.N;
        mq8 mq8Var = this.g;
        mq8Var.getClass();
        e83 e83Var = new e83(i, a83Var, this.o, intValue, this.k, b1fVar, this.m, cv3Var, this.n, b, j2, this.z, cl2Var, this.l, this.y, mq8Var);
        this.v.put(i, e83Var);
        return e83Var;
    }

    @Override // ri0
    public final synchronized u07 i() {
        return this.R;
    }

    @Override // ri0
    public final void k() {
        this.z.e();
    }

    @Override // ri0
    public final void m(b1f b1fVar) {
        this.G = b1fVar;
        Looper myLooper = Looper.myLooper();
        mq8 mq8Var = this.g;
        mq8Var.getClass();
        fv3 fv3Var = this.m;
        fv3Var.o(myLooper, mq8Var);
        fv3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new d57("DashMediaSource");
        this.I = lbf.r(null);
        D();
    }

    @Override // ri0
    public final void o(m17 m17Var) {
        e83 e83Var = (e83) m17Var;
        kq8 kq8Var = e83Var.y;
        kq8Var.r = true;
        kq8Var.d.removeCallbacksAndMessages(null);
        for (rj2 rj2Var : e83Var.L) {
            rj2Var.D(e83Var);
        }
        e83Var.K = null;
        this.v.remove(e83Var.a);
    }

    @Override // ri0
    public final void q() {
        this.K = false;
        this.E = null;
        d57 d57Var = this.F;
        if (d57Var != null) {
            d57Var.Y(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = fv5.u(new nj6(this.D));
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
        zia ziaVar = this.o;
        ((HashMap) ziaVar.b).clear();
        ((HashMap) ziaVar.c).clear();
        ((HashMap) ziaVar.d).clear();
        this.m.release();
    }

    @Override // ri0
    public final synchronized void t(u07 u07Var) {
        this.R = u07Var;
        this.S = u07Var.c;
    }

    public final synchronized o07 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        d57 d57Var = this.F;
        g83 g83Var = new g83(this);
        synchronized (jjg.b) {
            z = jjg.c;
        }
        if (z) {
            g83Var.a();
            return;
        }
        if (d57Var == null) {
            d57Var = new d57("SntpClient");
        }
        d57Var.q0(new ach(), new h39(g83Var, (byte) 15), 1);
    }

    public final void x(w88 w88Var, long j, long j2) {
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        this.n.getClass();
        this.r.o(ih6Var, w88Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        tgg.e("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        ah8 ah8Var;
        long j;
        long j2;
        j83 j83Var;
        long j3;
        boolean z2;
        long j4;
        a83 a83Var;
        boolean z3;
        long j5;
        long j6;
        ah8 ah8Var2;
        long j7;
        int i;
        long j8;
        o07 o07Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        rj2[] rj2VarArr;
        f83 f83Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                e83 e83Var = (e83) sparseArray3.valueAt(i3);
                a83 a83Var2 = this.J;
                int i4 = keyAt - this.Q;
                e83Var.O = a83Var2;
                e83Var.P = i4;
                kq8 kq8Var = e83Var.y;
                kq8Var.n = z5;
                kq8Var.f = a83Var2;
                Iterator it = kq8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < kq8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                rj2[] rj2VarArr2 = e83Var.L;
                if (rj2VarArr2 != null) {
                    int length = rj2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        zc3 zc3Var = rj2VarArr2[i6].e;
                        xc3[] xc3VarArr = zc3Var.h;
                        try {
                            zc3Var.j = a83Var2;
                            zc3Var.k = i4;
                            long d = a83Var2.d(i4);
                            ArrayList a = zc3Var.a();
                            sparseArray2 = sparseArray3;
                            rj2VarArr = rj2VarArr2;
                            int i7 = 0;
                            while (i7 < xc3VarArr.length) {
                                try {
                                    xc3[] xc3VarArr2 = xc3VarArr;
                                    xc3VarArr2[i7] = xc3VarArr2[i7].a(d, (tl9) a.get(zc3Var.i.j(i7)));
                                    i7++;
                                    xc3VarArr = xc3VarArr2;
                                } catch (jj0 e) {
                                    e = e;
                                    zc3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    rj2VarArr2 = rj2VarArr;
                                }
                            }
                        } catch (jj0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            rj2VarArr = rj2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        rj2VarArr2 = rj2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    e83Var.K.p(e83Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                e83Var.Q = a83Var2.b(i4).d;
                for (o84 o84Var : e83Var.M) {
                    Iterator it2 = e83Var.Q.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            p84 p84Var = (p84) it2.next();
                            if (p84Var.a().equals(o84Var.e.a())) {
                                o84Var.b(p84Var, (a83Var2.d && i4 == a83Var2.l.size() + (-1)) ? z4 : false);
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
        ah8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        ah8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long X = lbf.X(lbf.G(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long X2 = lbf.X(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            ah8Var = b;
            if (i9 >= list.size()) {
                j = 0;
                break;
            }
            ga gaVar = (ga) list.get(i9);
            j = 0;
            List list2 = gaVar.c;
            int i10 = gaVar.b;
            boolean z6 = (i10 == i8 || i10 == 2) ? false : true;
            if ((!v || !z6) && !list2.isEmpty()) {
                k83 c = ((tl9) list2.get(0)).c();
                if (c == null || c.i1(d3, X) == 0) {
                    break;
                } else {
                    X2 = Math.max(X2, c.b(c.x(d3, X)) + X2);
                }
            }
            i9++;
            i8 = 1;
            b = ah8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long X3 = lbf.X(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = X2;
                j83Var = this;
                j3 = j14;
                break;
            }
            ga gaVar2 = (ga) list3.get(i11);
            long j15 = X3;
            List list4 = gaVar2.c;
            int i12 = gaVar2.b;
            boolean z7 = (i12 == 1 || i12 == 2) ? false : true;
            if ((v2 && z7) || list4.isEmpty()) {
                j10 = X2;
            } else {
                k83 c2 = ((tl9) list4.get(0)).c();
                if (c2 == null) {
                    j3 = j15 + d2;
                    j83Var = this;
                    j2 = X2;
                    break;
                }
                long i1 = c2.i1(d2, X);
                if (i1 == j) {
                    j83Var = this;
                    j2 = X2;
                    j3 = j15;
                    break;
                } else {
                    j10 = X2;
                    long x = (c2.x(d2, X) + i1) - 1;
                    j14 = Math.min(j14, c2.q(x, d2) + c2.b(x) + j15);
                }
            }
            i11++;
            X3 = j15;
            X2 = j10;
        }
        if (j83Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                k83 c3 = ((tl9) ((ga) list3.get(i13)).c.get(0)).c();
                if (c3 != null && !c3.K0()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = j83Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - lbf.X(j16));
                    long j17 = j3 - j4;
                    a83Var = j83Var.J;
                    if (a83Var.d) {
                        wyh.q(a83Var.a != -9223372036854775807L);
                        long X4 = (X - lbf.X(j83Var.J.a)) - j4;
                        o07 o07Var2 = j83Var.i().c;
                        long n0 = lbf.n0(X4);
                        j5 = -9223372036854775807L;
                        long j18 = o07Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(n0, j18);
                        } else {
                            n07 n07Var = j83Var.J.j;
                            if (n07Var != null) {
                                long j19 = n07Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(n0, j19);
                                }
                            }
                            j8 = n0;
                        }
                        long n02 = lbf.n0(X4 - j17);
                        if (n02 < j && j8 > j) {
                            n02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = j83Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            n02 = Math.min(n02 + j20, n0);
                        }
                        long j21 = n02;
                        long j22 = o07Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = lbf.k(j22, j21, n0);
                        } else {
                            n07 n07Var2 = j83Var.J.j;
                            if (n07Var2 != null) {
                                long j23 = n07Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = lbf.k(j23, j21, n0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            o07Var = j83Var.S;
                        }
                        long j26 = o07Var.a;
                        if (j26 == -9223372036854775807L) {
                            a83 a83Var3 = j83Var.J;
                            n07 n07Var3 = a83Var3.j;
                            if (n07Var3 != null) {
                                long j27 = n07Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = a83Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = j83Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = lbf.k(lbf.n0(X4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = o07Var2.d;
                        if (f3 == -3.4028235E38f) {
                            n07 n07Var4 = j83Var.J.j;
                            f3 = n07Var4 != null ? n07Var4.d : -3.4028235E38f;
                        }
                        float f4 = o07Var2.e;
                        if (f4 == -3.4028235E38f) {
                            n07 n07Var5 = j83Var.J.j;
                            f4 = n07Var5 != null ? n07Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            n07 n07Var6 = j83Var.J.j;
                            j9 = X4;
                            z3 = z8;
                            if (n07Var6 == null || n07Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                n07 n07Var7 = new n07();
                                n07Var7.a = j26;
                                n07Var7.b = j24;
                                n07Var7.c = j28;
                                n07Var7.d = f3;
                                n07Var7.e = f2;
                                j83Var.C(new o07(n07Var7));
                                long n03 = lbf.n0(j4) + j83Var.J.a;
                                long X5 = j9 - lbf.X(j83Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = X5 >= min ? min : X5;
                                j6 = n03;
                                ah8Var2 = ah8Var;
                            }
                        } else {
                            f = f4;
                            j9 = X4;
                            z3 = z8;
                        }
                        f2 = f;
                        n07 n07Var72 = new n07();
                        n07Var72.a = j26;
                        n07Var72.b = j24;
                        n07Var72.c = j28;
                        n07Var72.d = f3;
                        n07Var72.e = f2;
                        j83Var.C(new o07(n07Var72));
                        long n032 = lbf.n0(j4) + j83Var.J.a;
                        long X52 = j9 - lbf.X(j83Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (X52 >= min2) {
                        }
                        j6 = n032;
                        ah8Var2 = ah8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        ah8Var2 = ah8Var;
                        j7 = j;
                    }
                    long X6 = j4 - lbf.X(ah8Var2.b);
                    a83 a83Var4 = j83Var.J;
                    j83Var.n(new h83(a83Var4.a, j6, j83Var.N, j83Var.Q, X6, j17, j7, a83Var4, j83Var.i(), j83Var.J.d ? j83Var.u() : null));
                    if (j83Var.i) {
                        return;
                    }
                    j83Var.I.removeCallbacks(f83Var);
                    if (z3) {
                        Handler handler = j83Var.I;
                        a83 a83Var5 = j83Var.J;
                        long G = lbf.G(j83Var.N);
                        int size2 = a83Var5.l.size() - 1;
                        ah8 b3 = a83Var5.b(size2);
                        long j29 = b3.b;
                        List list5 = b3.c;
                        long X7 = lbf.X(j29);
                        long d4 = a83Var5.d(size2);
                        long X8 = lbf.X(G);
                        long X9 = lbf.X(a83Var5.a);
                        long X10 = lbf.X(a83Var5.e);
                        if (X10 == j5 || X10 >= 5000000) {
                            X10 = 5000000;
                        }
                        int i14 = 0;
                        while (i14 < list5.size()) {
                            List list6 = ((ga) list5.get(i14)).c;
                            if (list6.isEmpty()) {
                                i = i14;
                            } else {
                                i = i14;
                                k83 c4 = ((tl9) list6.get(0)).c();
                                if (c4 != null) {
                                    long C = (c4.C(d4, X8) + (X9 + X7)) - X8;
                                    if (C > j && (C < X10 - 100000 || (C > X10 && C < X10 + 100000))) {
                                        X10 = C;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(f83Var, xuh.b(X10, 1000L, RoundingMode.CEILING));
                    }
                    if (j83Var.K) {
                        j83Var.D();
                        return;
                    }
                    if (z) {
                        a83 a83Var6 = j83Var.J;
                        if (a83Var6.d) {
                            long j30 = a83Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                j83Var.I.postDelayed(j83Var.w, Math.max(j, (j83Var.L + j30) - SystemClock.elapsedRealtime()));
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
            a83Var = j83Var.J;
            if (a83Var.d) {
            }
            long X62 = j4 - lbf.X(ah8Var2.b);
            a83 a83Var42 = j83Var.J;
            j83Var.n(new h83(a83Var42.a, j6, j83Var.N, j83Var.Q, X62, j172, j7, a83Var42, j83Var.i(), j83Var.J.d ? j83Var.u() : null));
            if (j83Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        a83Var = j83Var.J;
        if (a83Var.d) {
        }
        long X622 = j4 - lbf.X(ah8Var2.b);
        a83 a83Var422 = j83Var.J;
        j83Var.n(new h83(a83Var422.a, j6, j83Var.N, j83Var.Q, X622, j1722, j7, a83Var422, j83Var.i(), j83Var.J.d ? j83Var.u() : null));
        if (j83Var.i) {
        }
    }
}
