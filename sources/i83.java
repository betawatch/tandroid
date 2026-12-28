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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class i83 extends ri0 {
    public final HashMap A;
    public dv5 B;
    public si6 C;
    public final Uri D;
    public h93 E;
    public w37 F;
    public yxe G;
    public IOException H;
    public Handler I;
    public z73 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public nz6 R;
    public hz6 S;
    public final boolean i;
    public final f93 j;
    public final v37 k;
    public final gn7 l;
    public final ev3 m;
    public final k4i n;
    public final fha o;
    public final short p;
    public final int q;
    public final wq r;
    public final d78 s;
    public final pp6 t;
    public final Object u;
    public final SparseArray v;
    public final e83 w;
    public final e83 x;
    public final i75 y;
    public final mh6 z;

    static {
        oz6.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [e83] */
    /* JADX WARN: Type inference failed for: r2v9, types: [e83] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public i83(nz6 nz6Var, f93 f93Var, d78 d78Var, v37 v37Var, gn7 gn7Var, ev3 ev3Var, k4i k4iVar, long j, long j2) {
        this.R = nz6Var;
        this.S = nz6Var.c;
        Uri uri = nz6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = f93Var;
        this.s = d78Var;
        this.k = v37Var;
        this.m = ev3Var;
        this.n = k4iVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = gn7Var;
        this.o = new fha((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = dv5.u(new si6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new i75(this, (byte) 28);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new pp6(this, (byte) 27);
        this.z = new u6g(this);
        this.w = new Runnable(this) { // from class: e83
            public final /* synthetic */ i83 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                i83 i83Var = this.b;
                switch (b2) {
                    case 0:
                        i83Var.D();
                        break;
                    default:
                        try {
                            i83Var.z(false);
                            break;
                        } catch (Exception e) {
                            i83Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: e83
            public final /* synthetic */ i83 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                i83 i83Var = this.b;
                switch (b22) {
                    case 0:
                        i83Var.D();
                        break;
                    default:
                        try {
                            i83Var.z(false);
                            break;
                        } catch (Exception e) {
                            i83Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(if8 if8Var) {
        List list = if8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ga) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(i5 i5Var, d78 d78Var) {
        h93 h93Var = this.E;
        Uri parse = Uri.parse(i5Var.c);
        Map map = Collections.EMPTY_MAP;
        evh.l(parse, "The uri must be set.");
        this.F.q0(new e78(h93Var, new n93(parse, 1, null, map, 0L, -1L, null, 1), 5, d78Var), new f83(this), 1);
    }

    public final si6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        si6 si6Var = this.C;
        if (si6Var != null && !hashMap.containsKey(si6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                si6 si6Var2 = (si6) this.B.get(i);
                if (si6Var2.b.equals(this.C.b)) {
                    this.C = si6Var2;
                    return si6Var2;
                }
            }
        }
        si6 si6Var3 = (si6) this.B.get(0);
        si6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            si6 si6Var4 = (si6) this.B.get(i2);
            Long l = (Long) hashMap.get(si6Var4.b);
            if (l == null) {
                this.C = si6Var4;
                return si6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                si6Var3 = si6Var4;
            }
        }
        this.C = si6Var3;
        return si6Var3;
    }

    public final synchronized void C(hz6 hz6Var) {
        this.S = hz6Var;
    }

    public final void D() {
        si6 B;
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
        evh.l(uri, "The uri must be set.");
        e78 e78Var = new e78(this.E, new n93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        pp6 pp6Var = this.t;
        this.n.getClass();
        this.F.q0(e78Var, pp6Var, 3);
    }

    @Override // ri0
    public final boolean a(nz6 nz6Var) {
        iz6 iz6Var = i().b;
        iz6Var.getClass();
        iz6 iz6Var2 = nz6Var.b;
        return iz6Var2 != null && iz6Var2.a.equals(iz6Var.a) && iz6Var2.e.equals(iz6Var.e) && Objects.equals(iz6Var2.c, iz6Var.c);
    }

    @Override // ri0
    public final f07 c(a67 a67Var, bl2 bl2Var, long j) {
        int intValue = ((Integer) a67Var.a).intValue() - this.Q;
        wq b = b(a67Var);
        bv3 bv3Var = new bv3(this.d.c, 0, a67Var);
        int i = this.Q + intValue;
        z73 z73Var = this.J;
        yxe yxeVar = this.G;
        long j2 = this.N;
        uo8 uo8Var = this.g;
        uo8Var.getClass();
        d83 d83Var = new d83(i, z73Var, this.o, intValue, this.k, yxeVar, this.m, bv3Var, this.n, b, j2, this.z, bl2Var, this.l, this.y, uo8Var);
        this.v.put(i, d83Var);
        return d83Var;
    }

    @Override // ri0
    public final synchronized nz6 i() {
        return this.R;
    }

    @Override // ri0
    public final void k() {
        this.z.e();
    }

    @Override // ri0
    public final void m(yxe yxeVar) {
        this.G = yxeVar;
        Looper myLooper = Looper.myLooper();
        uo8 uo8Var = this.g;
        uo8Var.getClass();
        ev3 ev3Var = this.m;
        ev3Var.o(myLooper, uo8Var);
        ev3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new w37("DashMediaSource");
        this.I = t7f.r(null);
        D();
    }

    @Override // ri0
    public final void o(f07 f07Var) {
        d83 d83Var = (d83) f07Var;
        so8 so8Var = d83Var.y;
        so8Var.r = true;
        so8Var.d.removeCallbacksAndMessages(null);
        for (qj2 qj2Var : d83Var.L) {
            qj2Var.D(d83Var);
        }
        d83Var.K = null;
        this.v.remove(d83Var.a);
    }

    @Override // ri0
    public final void q() {
        this.K = false;
        this.E = null;
        w37 w37Var = this.F;
        if (w37Var != null) {
            w37Var.Y(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = dv5.u(new si6(this.D));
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
        fha fhaVar = this.o;
        ((HashMap) fhaVar.b).clear();
        ((HashMap) fhaVar.c).clear();
        ((HashMap) fhaVar.d).clear();
        this.m.release();
    }

    @Override // ri0
    public final synchronized void t(nz6 nz6Var) {
        this.R = nz6Var;
        this.S = nz6Var.c;
    }

    public final synchronized hz6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        w37 w37Var = this.F;
        f83 f83Var = new f83(this);
        synchronized (qfg.b) {
            z = qfg.c;
        }
        if (z) {
            f83Var.a();
            return;
        }
        if (w37Var == null) {
            w37Var = new w37("SntpClient");
        }
        w37Var.q0(new g8h(), new q19(f83Var, (byte) 15), 1);
    }

    public final void x(e78 e78Var, long j, long j2) {
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        this.n.getClass();
        this.r.o(eh6Var, e78Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        cdg.e("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        i83 i83Var;
        long j3;
        boolean z2;
        long j4;
        z73 z73Var;
        boolean z3;
        long j5;
        long j6;
        if8 if8Var2;
        long j7;
        int i;
        long j8;
        hz6 hz6Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        qj2[] qj2VarArr;
        e83 e83Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                d83 d83Var = (d83) sparseArray3.valueAt(i3);
                z73 z73Var2 = this.J;
                int i4 = keyAt - this.Q;
                d83Var.O = z73Var2;
                d83Var.P = i4;
                so8 so8Var = d83Var.y;
                so8Var.n = z5;
                so8Var.f = z73Var2;
                Iterator it = so8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < so8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                qj2[] qj2VarArr2 = d83Var.L;
                if (qj2VarArr2 != null) {
                    int length = qj2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        yc3 yc3Var = qj2VarArr2[i6].e;
                        wc3[] wc3VarArr = yc3Var.h;
                        try {
                            yc3Var.j = z73Var2;
                            yc3Var.k = i4;
                            long d = z73Var2.d(i4);
                            ArrayList a = yc3Var.a();
                            sparseArray2 = sparseArray3;
                            qj2VarArr = qj2VarArr2;
                            int i7 = 0;
                            while (i7 < wc3VarArr.length) {
                                try {
                                    wc3[] wc3VarArr2 = wc3VarArr;
                                    wc3VarArr2[i7] = wc3VarArr2[i7].a(d, (bk9) a.get(yc3Var.i.j(i7)));
                                    i7++;
                                    wc3VarArr = wc3VarArr2;
                                } catch (jj0 e) {
                                    e = e;
                                    yc3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    qj2VarArr2 = qj2VarArr;
                                }
                            }
                        } catch (jj0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            qj2VarArr = qj2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        qj2VarArr2 = qj2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    d83Var.K.p(d83Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                d83Var.Q = z73Var2.b(i4).d;
                for (n84 n84Var : d83Var.M) {
                    Iterator it2 = d83Var.Q.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            o84 o84Var = (o84) it2.next();
                            if (o84Var.a().equals(n84Var.e.a())) {
                                n84Var.b(o84Var, (z73Var2.d && i4 == z73Var2.l.size() + (-1)) ? z4 : false);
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
        long X = t7f.X(t7f.G(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long X2 = t7f.X(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            if8Var = b;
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
                j83 c = ((bk9) list2.get(0)).c();
                if (c == null || c.h1(d3, X) == 0) {
                    break;
                } else {
                    X2 = Math.max(X2, c.b(c.x(d3, X)) + X2);
                }
            }
            i9++;
            i8 = 1;
            b = if8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long X3 = t7f.X(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = X2;
                i83Var = this;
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
                j83 c2 = ((bk9) list4.get(0)).c();
                if (c2 == null) {
                    j3 = j15 + d2;
                    i83Var = this;
                    j2 = X2;
                    break;
                }
                long h1 = c2.h1(d2, X);
                if (h1 == j) {
                    i83Var = this;
                    j2 = X2;
                    j3 = j15;
                    break;
                } else {
                    j10 = X2;
                    long x = (c2.x(d2, X) + h1) - 1;
                    j14 = Math.min(j14, c2.q(x, d2) + c2.b(x) + j15);
                }
            }
            i11++;
            X3 = j15;
            X2 = j10;
        }
        if (i83Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                j83 c3 = ((bk9) ((ga) list3.get(i13)).c.get(0)).c();
                if (c3 != null && !c3.F0()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = i83Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - t7f.X(j16));
                    long j17 = j3 - j4;
                    z73Var = i83Var.J;
                    if (z73Var.d) {
                        evh.q(z73Var.a != -9223372036854775807L);
                        long X4 = (X - t7f.X(i83Var.J.a)) - j4;
                        hz6 hz6Var2 = i83Var.i().c;
                        long n0 = t7f.n0(X4);
                        j5 = -9223372036854775807L;
                        long j18 = hz6Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(n0, j18);
                        } else {
                            gz6 gz6Var = i83Var.J.j;
                            if (gz6Var != null) {
                                long j19 = gz6Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(n0, j19);
                                }
                            }
                            j8 = n0;
                        }
                        long n02 = t7f.n0(X4 - j17);
                        if (n02 < j && j8 > j) {
                            n02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = i83Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            n02 = Math.min(n02 + j20, n0);
                        }
                        long j21 = n02;
                        long j22 = hz6Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = t7f.k(j22, j21, n0);
                        } else {
                            gz6 gz6Var2 = i83Var.J.j;
                            if (gz6Var2 != null) {
                                long j23 = gz6Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = t7f.k(j23, j21, n0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            hz6Var = i83Var.S;
                        }
                        long j26 = hz6Var.a;
                        if (j26 == -9223372036854775807L) {
                            z73 z73Var3 = i83Var.J;
                            gz6 gz6Var3 = z73Var3.j;
                            if (gz6Var3 != null) {
                                long j27 = gz6Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = z73Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = i83Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = t7f.k(t7f.n0(X4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = hz6Var2.d;
                        if (f3 == -3.4028235E38f) {
                            gz6 gz6Var4 = i83Var.J.j;
                            f3 = gz6Var4 != null ? gz6Var4.d : -3.4028235E38f;
                        }
                        float f4 = hz6Var2.e;
                        if (f4 == -3.4028235E38f) {
                            gz6 gz6Var5 = i83Var.J.j;
                            f4 = gz6Var5 != null ? gz6Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            gz6 gz6Var6 = i83Var.J.j;
                            j9 = X4;
                            z3 = z8;
                            if (gz6Var6 == null || gz6Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                gz6 gz6Var7 = new gz6();
                                gz6Var7.a = j26;
                                gz6Var7.b = j24;
                                gz6Var7.c = j28;
                                gz6Var7.d = f3;
                                gz6Var7.e = f2;
                                i83Var.C(new hz6(gz6Var7));
                                long n03 = t7f.n0(j4) + i83Var.J.a;
                                long X5 = j9 - t7f.X(i83Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = X5 >= min ? min : X5;
                                j6 = n03;
                                if8Var2 = if8Var;
                            }
                        } else {
                            f = f4;
                            j9 = X4;
                            z3 = z8;
                        }
                        f2 = f;
                        gz6 gz6Var72 = new gz6();
                        gz6Var72.a = j26;
                        gz6Var72.b = j24;
                        gz6Var72.c = j28;
                        gz6Var72.d = f3;
                        gz6Var72.e = f2;
                        i83Var.C(new hz6(gz6Var72));
                        long n032 = t7f.n0(j4) + i83Var.J.a;
                        long X52 = j9 - t7f.X(i83Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (X52 >= min2) {
                        }
                        j6 = n032;
                        if8Var2 = if8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        if8Var2 = if8Var;
                        j7 = j;
                    }
                    long X6 = j4 - t7f.X(if8Var2.b);
                    z73 z73Var4 = i83Var.J;
                    i83Var.n(new g83(z73Var4.a, j6, i83Var.N, i83Var.Q, X6, j17, j7, z73Var4, i83Var.i(), i83Var.J.d ? i83Var.u() : null));
                    if (i83Var.i) {
                        return;
                    }
                    i83Var.I.removeCallbacks(e83Var);
                    if (z3) {
                        Handler handler = i83Var.I;
                        z73 z73Var5 = i83Var.J;
                        long G = t7f.G(i83Var.N);
                        int size2 = z73Var5.l.size() - 1;
                        if8 b3 = z73Var5.b(size2);
                        long j29 = b3.b;
                        List list5 = b3.c;
                        long X7 = t7f.X(j29);
                        long d4 = z73Var5.d(size2);
                        long X8 = t7f.X(G);
                        long X9 = t7f.X(z73Var5.a);
                        long X10 = t7f.X(z73Var5.e);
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
                                j83 c4 = ((bk9) list6.get(0)).c();
                                if (c4 != null) {
                                    long C = (c4.C(d4, X8) + (X9 + X7)) - X8;
                                    if (C > j && (C < X10 - 100000 || (C > X10 && C < X10 + 100000))) {
                                        X10 = C;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(e83Var, erh.b(X10, 1000L, RoundingMode.CEILING));
                    }
                    if (i83Var.K) {
                        i83Var.D();
                        return;
                    }
                    if (z) {
                        z73 z73Var6 = i83Var.J;
                        if (z73Var6.d) {
                            long j30 = z73Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                i83Var.I.postDelayed(i83Var.w, Math.max(j, (i83Var.L + j30) - SystemClock.elapsedRealtime()));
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
            z73Var = i83Var.J;
            if (z73Var.d) {
            }
            long X62 = j4 - t7f.X(if8Var2.b);
            z73 z73Var42 = i83Var.J;
            i83Var.n(new g83(z73Var42.a, j6, i83Var.N, i83Var.Q, X62, j172, j7, z73Var42, i83Var.i(), i83Var.J.d ? i83Var.u() : null));
            if (i83Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        z73Var = i83Var.J;
        if (z73Var.d) {
        }
        long X622 = j4 - t7f.X(if8Var2.b);
        z73 z73Var422 = i83Var.J;
        i83Var.n(new g83(z73Var422.a, j6, i83Var.N, i83Var.Q, X622, j1722, j7, z73Var422, i83Var.i(), i83Var.J.d ? i83Var.u() : null));
        if (i83Var.i) {
        }
    }
}
