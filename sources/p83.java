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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class p83 extends bi0 {
    public final HashMap A;
    public bu5 B;
    public rh6 C;
    public final Uri D;
    public o93 E;
    public x27 F;
    public bbc G;
    public IOException H;
    public Handler I;
    public g83 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public my6 R;
    public gy6 S;
    public final boolean i;
    public final m93 j;
    public final jj2 k;
    public final hm7 l;
    public final yt3 m;
    public final wff n;
    public final mga o;
    public final short p;
    public final int q;
    public final jq r;
    public final s58 s;
    public final ou9 t;
    public final Object u;
    public final SparseArray v;
    public final l83 w;
    public final l83 x;
    public final xhd y;
    public final lg6 z;

    static {
        ny6.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [l83] */
    /* JADX WARN: Type inference failed for: r2v9, types: [l83] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public p83(my6 my6Var, m93 m93Var, s58 s58Var, jj2 jj2Var, hm7 hm7Var, yt3 yt3Var, wff wffVar, long j, long j2) {
        this.R = my6Var;
        this.S = my6Var.c;
        Uri uri = my6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = m93Var;
        this.s = s58Var;
        this.k = jj2Var;
        this.m = yt3Var;
        this.n = wffVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = hm7Var;
        this.o = new mga((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = bu5.u(new rh6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new xhd(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new ou9(this, (byte) 28);
        this.z = new a55(this);
        this.w = new Runnable(this) { // from class: l83
            public final /* synthetic */ p83 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                p83 p83Var = this.b;
                switch (b2) {
                    case 0:
                        p83Var.D();
                        break;
                    default:
                        try {
                            p83Var.z(false);
                            break;
                        } catch (Exception e) {
                            p83Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: l83
            public final /* synthetic */ p83 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                p83 p83Var = this.b;
                switch (b22) {
                    case 0:
                        p83Var.D();
                        break;
                    default:
                        try {
                            p83Var.z(false);
                            break;
                        } catch (Exception e) {
                            p83Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(ge8 ge8Var) {
        List list = ge8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ha) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(j5 j5Var, s58 s58Var) {
        o93 o93Var = this.E;
        Uri parse = Uri.parse(j5Var.c);
        Map map = Collections.EMPTY_MAP;
        g5f.l(parse, "The uri must be set.");
        this.F.v0(new t58(o93Var, new u93(parse, 1, null, map, 0L, -1L, null, 1), 5, s58Var), new m83(this), 1);
    }

    public final rh6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        rh6 rh6Var = this.C;
        if (rh6Var != null && !hashMap.containsKey(rh6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                rh6 rh6Var2 = (rh6) this.B.get(i);
                if (rh6Var2.b.equals(this.C.b)) {
                    this.C = rh6Var2;
                    return rh6Var2;
                }
            }
        }
        rh6 rh6Var3 = (rh6) this.B.get(0);
        rh6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            rh6 rh6Var4 = (rh6) this.B.get(i2);
            Long l = (Long) hashMap.get(rh6Var4.b);
            if (l == null) {
                this.C = rh6Var4;
                return rh6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                rh6Var3 = rh6Var4;
            }
        }
        this.C = rh6Var3;
        return rh6Var3;
    }

    public final synchronized void C(gy6 gy6Var) {
        this.S = gy6Var;
    }

    public final void D() {
        rh6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.U()) {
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
        g5f.l(uri, "The uri must be set.");
        t58 t58Var = new t58(this.E, new u93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        ou9 ou9Var = this.t;
        this.n.getClass();
        this.F.v0(t58Var, ou9Var, 3);
    }

    @Override // bi0
    public final boolean a(my6 my6Var) {
        hy6 hy6Var = i().b;
        hy6Var.getClass();
        hy6 hy6Var2 = my6Var.b;
        return hy6Var2 != null && hy6Var2.a.equals(hy6Var.a) && hy6Var2.e.equals(hy6Var.e) && Objects.equals(hy6Var2.c, hy6Var.c);
    }

    @Override // bi0
    public final ez6 c(b57 b57Var, x27 x27Var, long j) {
        int intValue = ((Integer) b57Var.a).intValue() - this.Q;
        jq b = b(b57Var);
        vt3 vt3Var = new vt3(this.d.c, 0, b57Var);
        int i = this.Q + intValue;
        g83 g83Var = this.J;
        bbc bbcVar = this.G;
        long j2 = this.N;
        zn8 zn8Var = this.g;
        zn8Var.getClass();
        k83 k83Var = new k83(i, g83Var, this.o, intValue, this.k, bbcVar, this.m, vt3Var, this.n, b, j2, this.z, x27Var, this.l, this.y, zn8Var);
        this.v.put(i, k83Var);
        return k83Var;
    }

    @Override // bi0
    public final synchronized my6 i() {
        return this.R;
    }

    @Override // bi0
    public final void k() {
        this.z.f();
    }

    @Override // bi0
    public final void m(bbc bbcVar) {
        this.G = bbcVar;
        Looper myLooper = Looper.myLooper();
        zn8 zn8Var = this.g;
        zn8Var.getClass();
        yt3 yt3Var = this.m;
        yt3Var.h(myLooper, zn8Var);
        yt3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new x27("DashMediaSource");
        this.I = nkc.q(null);
        D();
    }

    @Override // bi0
    public final void o(ez6 ez6Var) {
        k83 k83Var = (k83) ez6Var;
        xn8 xn8Var = k83Var.y;
        xn8Var.r = true;
        xn8Var.d.removeCallbacksAndMessages(null);
        for (uj2 uj2Var : k83Var.I) {
            uj2Var.C(k83Var);
        }
        k83Var.H = null;
        this.v.remove(k83Var.a);
    }

    @Override // bi0
    public final void q() {
        this.K = false;
        this.E = null;
        x27 x27Var = this.F;
        if (x27Var != null) {
            x27Var.e0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = bu5.u(new rh6(this.D));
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
        mga mgaVar = this.o;
        ((HashMap) mgaVar.b).clear();
        ((HashMap) mgaVar.c).clear();
        ((HashMap) mgaVar.d).clear();
        this.m.release();
    }

    @Override // bi0
    public final synchronized void t(my6 my6Var) {
        this.R = my6Var;
        this.S = my6Var.c;
    }

    public final synchronized gy6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        x27 x27Var = this.F;
        m83 m83Var = new m83(this);
        synchronized (vqd.b) {
            z = vqd.c;
        }
        if (z) {
            m83Var.a();
            return;
        }
        if (x27Var == null) {
            x27Var = new x27("SntpClient");
        }
        x27Var.v0(new cl5((byte) 26), new fu8(m83Var, (byte) 16), 1);
    }

    public final void x(t58 t58Var, long j, long j2) {
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        hab habVar = t58Var.d;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        this.n.getClass();
        this.r.o(dg6Var, t58Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        hod.d("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        ge8 ge8Var;
        long j;
        long j2;
        p83 p83Var;
        long j3;
        boolean z2;
        long j4;
        g83 g83Var;
        boolean z3;
        long j5;
        long j6;
        ge8 ge8Var2;
        long j7;
        int i;
        long j8;
        gy6 gy6Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        uj2[] uj2VarArr;
        l83 l83Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                k83 k83Var = (k83) sparseArray3.valueAt(i3);
                g83 g83Var2 = this.J;
                int i4 = keyAt - this.Q;
                k83Var.L = g83Var2;
                k83Var.M = i4;
                xn8 xn8Var = k83Var.y;
                xn8Var.n = z5;
                xn8Var.f = g83Var2;
                Iterator it = xn8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < xn8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                uj2[] uj2VarArr2 = k83Var.I;
                if (uj2VarArr2 != null) {
                    int length = uj2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        wc3 wc3Var = uj2VarArr2[i6].e;
                        uc3[] uc3VarArr = wc3Var.h;
                        try {
                            wc3Var.j = g83Var2;
                            wc3Var.k = i4;
                            long d = g83Var2.d(i4);
                            ArrayList a = wc3Var.a();
                            sparseArray2 = sparseArray3;
                            uj2VarArr = uj2VarArr2;
                            int i7 = 0;
                            while (i7 < uc3VarArr.length) {
                                try {
                                    uc3[] uc3VarArr2 = uc3VarArr;
                                    uc3VarArr2[i7] = uc3VarArr2[i7].a(d, (rj9) a.get(wc3Var.i.j(i7)));
                                    i7++;
                                    uc3VarArr = uc3VarArr2;
                                } catch (ti0 e) {
                                    e = e;
                                    wc3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    uj2VarArr2 = uj2VarArr;
                                }
                            }
                        } catch (ti0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            uj2VarArr = uj2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        uj2VarArr2 = uj2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    k83Var.H.f(k83Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                k83Var.N = g83Var2.b(i4).d;
                for (p74 p74Var : k83Var.J) {
                    Iterator it2 = k83Var.N.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            q74 q74Var = (q74) it2.next();
                            if (q74Var.a().equals(p74Var.e.a())) {
                                p74Var.b(q74Var, (g83Var2.d && i4 == g83Var2.l.size() + (-1)) ? z4 : false);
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
        ge8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        ge8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long T = nkc.T(nkc.E(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long T2 = nkc.T(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            ge8Var = b;
            if (i9 >= list.size()) {
                j = 0;
                break;
            }
            ha haVar = (ha) list.get(i9);
            j = 0;
            List list2 = haVar.c;
            int i10 = haVar.b;
            boolean z6 = (i10 == i8 || i10 == 2) ? false : true;
            if ((!v || !z6) && !list2.isEmpty()) {
                q83 b3 = ((rj9) list2.get(0)).b();
                if (b3 == null || b3.U(d3, T) == 0) {
                    break;
                } else {
                    T2 = Math.max(T2, b3.e(b3.l(d3, T)) + T2);
                }
            }
            i9++;
            i8 = 1;
            b = ge8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long T3 = nkc.T(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = T2;
                p83Var = this;
                j3 = j14;
                break;
            }
            ha haVar2 = (ha) list3.get(i11);
            long j15 = T3;
            List list4 = haVar2.c;
            int i12 = haVar2.b;
            boolean z7 = (i12 == 1 || i12 == 2) ? false : true;
            if ((v2 && z7) || list4.isEmpty()) {
                j10 = T2;
            } else {
                q83 b4 = ((rj9) list4.get(0)).b();
                if (b4 == null) {
                    j3 = j15 + d2;
                    p83Var = this;
                    j2 = T2;
                    break;
                }
                long U = b4.U(d2, T);
                if (U == j) {
                    p83Var = this;
                    j2 = T2;
                    j3 = j15;
                    break;
                } else {
                    j10 = T2;
                    long l = (b4.l(d2, T) + U) - 1;
                    j14 = Math.min(j14, b4.j(l, d2) + b4.e(l) + j15);
                }
            }
            i11++;
            T3 = j15;
            T2 = j10;
        }
        if (p83Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                q83 b5 = ((rj9) ((ha) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.J()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = p83Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - nkc.T(j16));
                    long j17 = j3 - j4;
                    g83Var = p83Var.J;
                    if (g83Var.d) {
                        g5f.p(g83Var.a != -9223372036854775807L);
                        long T4 = (T - nkc.T(p83Var.J.a)) - j4;
                        gy6 gy6Var2 = p83Var.i().c;
                        long i0 = nkc.i0(T4);
                        j5 = -9223372036854775807L;
                        long j18 = gy6Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(i0, j18);
                        } else {
                            fy6 fy6Var = p83Var.J.j;
                            if (fy6Var != null) {
                                long j19 = fy6Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(i0, j19);
                                }
                            }
                            j8 = i0;
                        }
                        long i02 = nkc.i0(T4 - j17);
                        if (i02 < j && j8 > j) {
                            i02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = p83Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            i02 = Math.min(i02 + j20, i0);
                        }
                        long j21 = i02;
                        long j22 = gy6Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = nkc.j(j22, j21, i0);
                        } else {
                            fy6 fy6Var2 = p83Var.J.j;
                            if (fy6Var2 != null) {
                                long j23 = fy6Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = nkc.j(j23, j21, i0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            gy6Var = p83Var.S;
                        }
                        long j26 = gy6Var.a;
                        if (j26 == -9223372036854775807L) {
                            g83 g83Var3 = p83Var.J;
                            fy6 fy6Var3 = g83Var3.j;
                            if (fy6Var3 != null) {
                                long j27 = fy6Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = g83Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = p83Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = nkc.j(nkc.i0(T4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = gy6Var2.d;
                        if (f3 == -3.4028235E38f) {
                            fy6 fy6Var4 = p83Var.J.j;
                            f3 = fy6Var4 != null ? fy6Var4.d : -3.4028235E38f;
                        }
                        float f4 = gy6Var2.e;
                        if (f4 == -3.4028235E38f) {
                            fy6 fy6Var5 = p83Var.J.j;
                            f4 = fy6Var5 != null ? fy6Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            fy6 fy6Var6 = p83Var.J.j;
                            j9 = T4;
                            z3 = z8;
                            if (fy6Var6 == null || fy6Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                fy6 fy6Var7 = new fy6();
                                fy6Var7.a = j26;
                                fy6Var7.b = j24;
                                fy6Var7.c = j28;
                                fy6Var7.d = f3;
                                fy6Var7.e = f2;
                                p83Var.C(new gy6(fy6Var7));
                                long i03 = nkc.i0(j4) + p83Var.J.a;
                                long T5 = j9 - nkc.T(p83Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = T5 >= min ? min : T5;
                                j6 = i03;
                                ge8Var2 = ge8Var;
                            }
                        } else {
                            f = f4;
                            j9 = T4;
                            z3 = z8;
                        }
                        f2 = f;
                        fy6 fy6Var72 = new fy6();
                        fy6Var72.a = j26;
                        fy6Var72.b = j24;
                        fy6Var72.c = j28;
                        fy6Var72.d = f3;
                        fy6Var72.e = f2;
                        p83Var.C(new gy6(fy6Var72));
                        long i032 = nkc.i0(j4) + p83Var.J.a;
                        long T52 = j9 - nkc.T(p83Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (T52 >= min2) {
                        }
                        j6 = i032;
                        ge8Var2 = ge8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        ge8Var2 = ge8Var;
                        j7 = j;
                    }
                    long T6 = j4 - nkc.T(ge8Var2.b);
                    g83 g83Var4 = p83Var.J;
                    p83Var.n(new n83(g83Var4.a, j6, p83Var.N, p83Var.Q, T6, j17, j7, g83Var4, p83Var.i(), p83Var.J.d ? p83Var.u() : null));
                    if (p83Var.i) {
                        return;
                    }
                    p83Var.I.removeCallbacks(l83Var);
                    if (z3) {
                        Handler handler = p83Var.I;
                        g83 g83Var5 = p83Var.J;
                        long E = nkc.E(p83Var.N);
                        int size2 = g83Var5.l.size() - 1;
                        ge8 b6 = g83Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long T7 = nkc.T(j29);
                        long d4 = g83Var5.d(size2);
                        long T8 = nkc.T(E);
                        long T9 = nkc.T(g83Var5.a);
                        long T10 = nkc.T(g83Var5.e);
                        if (T10 == j5 || T10 >= 5000000) {
                            T10 = 5000000;
                        }
                        int i14 = 0;
                        while (i14 < list5.size()) {
                            List list6 = ((ha) list5.get(i14)).c;
                            if (list6.isEmpty()) {
                                i = i14;
                            } else {
                                i = i14;
                                q83 b7 = ((rj9) list6.get(0)).b();
                                if (b7 != null) {
                                    long o = (b7.o(d4, T8) + (T9 + T7)) - T8;
                                    if (o > j && (o < T10 - 100000 || (o > T10 && o < T10 + 100000))) {
                                        T10 = o;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(l83Var, w1f.b(T10, 1000L, RoundingMode.CEILING));
                    }
                    if (p83Var.K) {
                        p83Var.D();
                        return;
                    }
                    if (z) {
                        g83 g83Var6 = p83Var.J;
                        if (g83Var6.d) {
                            long j30 = g83Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                p83Var.I.postDelayed(p83Var.w, Math.max(j, (p83Var.L + j30) - SystemClock.elapsedRealtime()));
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
            g83Var = p83Var.J;
            if (g83Var.d) {
            }
            long T62 = j4 - nkc.T(ge8Var2.b);
            g83 g83Var42 = p83Var.J;
            p83Var.n(new n83(g83Var42.a, j6, p83Var.N, p83Var.Q, T62, j172, j7, g83Var42, p83Var.i(), p83Var.J.d ? p83Var.u() : null));
            if (p83Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        g83Var = p83Var.J;
        if (g83Var.d) {
        }
        long T622 = j4 - nkc.T(ge8Var2.b);
        g83 g83Var422 = p83Var.J;
        p83Var.n(new n83(g83Var422.a, j6, p83Var.N, p83Var.Q, T622, j1722, j7, g83Var422, p83Var.i(), p83Var.J.d ? p83Var.u() : null));
        if (p83Var.i) {
        }
    }
}
