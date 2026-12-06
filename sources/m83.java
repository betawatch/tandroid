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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class m83 extends uh0 {
    public final HashMap A;
    public ys5 B;
    public ng6 C;
    public final Uri D;
    public l93 E;
    public f27 F;
    public nac G;
    public IOException H;
    public Handler I;
    public d83 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public tx6 R;
    public nx6 S;
    public final boolean i;
    public final j93 j;
    public final fj2 k;
    public final ol7 l;
    public final wt3 m;
    public final lff n;
    public final zfa o;
    public final short p;
    public final int q;
    public final cq r;
    public final v48 s;
    public final mhd t;
    public final Object u;
    public final SparseArray v;
    public final i83 w;
    public final i83 x;
    public final in6 y;
    public final hf6 z;

    static {
        ux6.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [i83] */
    /* JADX WARN: Type inference failed for: r2v9, types: [i83] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public m83(tx6 tx6Var, j93 j93Var, v48 v48Var, fj2 fj2Var, ol7 ol7Var, wt3 wt3Var, lff lffVar, long j, long j2) {
        this.R = tx6Var;
        this.S = tx6Var.c;
        Uri uri = tx6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = j93Var;
        this.s = v48Var;
        this.k = fj2Var;
        this.m = wt3Var;
        this.n = lffVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = ol7Var;
        this.o = new zfa((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = ys5.u(new ng6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new in6(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new mhd(this);
        this.z = new bu9(this, (byte) 19);
        this.w = new Runnable(this) { // from class: i83
            public final /* synthetic */ m83 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                m83 m83Var = this.b;
                switch (b2) {
                    case 0:
                        m83Var.D();
                        break;
                    default:
                        try {
                            m83Var.z(false);
                            break;
                        } catch (Exception e) {
                            m83Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: i83
            public final /* synthetic */ m83 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                m83 m83Var = this.b;
                switch (b22) {
                    case 0:
                        m83Var.D();
                        break;
                    default:
                        try {
                            m83Var.z(false);
                            break;
                        } catch (Exception e) {
                            m83Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(kd8 kd8Var) {
        List list = kd8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ha) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(j5 j5Var, v48 v48Var) {
        l93 l93Var = this.E;
        Uri parse = Uri.parse(j5Var.c);
        Map map = Collections.EMPTY_MAP;
        u4f.l(parse, "The uri must be set.");
        this.F.w0(new w48(l93Var, new r93(parse, 1, null, map, 0L, -1L, null, 1), 5, v48Var), new j83(this), 1);
    }

    public final ng6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        ng6 ng6Var = this.C;
        if (ng6Var != null && !hashMap.containsKey(ng6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                ng6 ng6Var2 = (ng6) this.B.get(i);
                if (ng6Var2.b.equals(this.C.b)) {
                    this.C = ng6Var2;
                    return ng6Var2;
                }
            }
        }
        ng6 ng6Var3 = (ng6) this.B.get(0);
        ng6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            ng6 ng6Var4 = (ng6) this.B.get(i2);
            Long l = (Long) hashMap.get(ng6Var4.b);
            if (l == null) {
                this.C = ng6Var4;
                return ng6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                ng6Var3 = ng6Var4;
            }
        }
        this.C = ng6Var3;
        return ng6Var3;
    }

    public final synchronized void C(nx6 nx6Var) {
        this.S = nx6Var;
    }

    public final void D() {
        ng6 B;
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
        u4f.l(uri, "The uri must be set.");
        w48 w48Var = new w48(this.E, new r93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        mhd mhdVar = this.t;
        this.n.getClass();
        this.F.w0(w48Var, mhdVar, 3);
    }

    @Override // uh0
    public final boolean a(tx6 tx6Var) {
        ox6 ox6Var = i().b;
        ox6Var.getClass();
        ox6 ox6Var2 = tx6Var.b;
        return ox6Var2 != null && ox6Var2.a.equals(ox6Var.a) && ox6Var2.e.equals(ox6Var.e) && Objects.equals(ox6Var2.c, ox6Var.c);
    }

    @Override // uh0
    public final ly6 c(j47 j47Var, f27 f27Var, long j) {
        int intValue = ((Integer) j47Var.a).intValue() - this.Q;
        cq b = b(j47Var);
        tt3 tt3Var = new tt3(this.d.c, 0, j47Var);
        int i = this.Q + intValue;
        d83 d83Var = this.J;
        nac nacVar = this.G;
        long j2 = this.N;
        cn8 cn8Var = this.g;
        cn8Var.getClass();
        h83 h83Var = new h83(i, d83Var, this.o, intValue, this.k, nacVar, this.m, tt3Var, this.n, b, j2, this.z, f27Var, this.l, this.y, cn8Var);
        this.v.put(i, h83Var);
        return h83Var;
    }

    @Override // uh0
    public final synchronized tx6 i() {
        return this.R;
    }

    @Override // uh0
    public final void k() {
        this.z.f();
    }

    @Override // uh0
    public final void m(nac nacVar) {
        this.G = nacVar;
        Looper myLooper = Looper.myLooper();
        cn8 cn8Var = this.g;
        cn8Var.getClass();
        wt3 wt3Var = this.m;
        wt3Var.r(myLooper, cn8Var);
        wt3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new f27("DashMediaSource");
        this.I = dkc.q(null);
        D();
    }

    @Override // uh0
    public final void o(ly6 ly6Var) {
        h83 h83Var = (h83) ly6Var;
        an8 an8Var = h83Var.y;
        an8Var.r = true;
        an8Var.d.removeCallbacksAndMessages(null);
        for (qj2 qj2Var : h83Var.I) {
            qj2Var.C(h83Var);
        }
        h83Var.H = null;
        this.v.remove(h83Var.a);
    }

    @Override // uh0
    public final void q() {
        this.K = false;
        this.E = null;
        f27 f27Var = this.F;
        if (f27Var != null) {
            f27Var.f0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = ys5.u(new ng6(this.D));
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
        zfa zfaVar = this.o;
        ((HashMap) zfaVar.a).clear();
        ((HashMap) zfaVar.b).clear();
        ((HashMap) zfaVar.c).clear();
        this.m.release();
    }

    @Override // uh0
    public final synchronized void t(tx6 tx6Var) {
        this.R = tx6Var;
        this.S = tx6Var.c;
    }

    public final synchronized nx6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        f27 f27Var = this.F;
        j83 j83Var = new j83(this);
        synchronized (jqd.b) {
            z = jqd.c;
        }
        if (z) {
            j83Var.a();
            return;
        }
        if (f27Var == null) {
            f27Var = new f27("SntpClient");
        }
        f27Var.w0(new zj5((byte) 26), new he9(j83Var, (byte) 11), 1);
    }

    public final void x(w48 w48Var, long j, long j2) {
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        this.n.getClass();
        this.r.o(ze6Var, w48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        vnd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        kd8 kd8Var;
        long j;
        long j2;
        m83 m83Var;
        long j3;
        boolean z2;
        long j4;
        d83 d83Var;
        boolean z3;
        long j5;
        long j6;
        kd8 kd8Var2;
        long j7;
        int i;
        long j8;
        nx6 nx6Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        qj2[] qj2VarArr;
        i83 i83Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                h83 h83Var = (h83) sparseArray3.valueAt(i3);
                d83 d83Var2 = this.J;
                int i4 = keyAt - this.Q;
                h83Var.L = d83Var2;
                h83Var.M = i4;
                an8 an8Var = h83Var.y;
                an8Var.n = z5;
                an8Var.f = d83Var2;
                Iterator it = an8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < an8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                qj2[] qj2VarArr2 = h83Var.I;
                if (qj2VarArr2 != null) {
                    int length = qj2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        tc3 tc3Var = qj2VarArr2[i6].e;
                        rc3[] rc3VarArr = tc3Var.h;
                        try {
                            tc3Var.j = d83Var2;
                            tc3Var.k = i4;
                            long d = d83Var2.d(i4);
                            ArrayList a = tc3Var.a();
                            sparseArray2 = sparseArray3;
                            qj2VarArr = qj2VarArr2;
                            int i7 = 0;
                            while (i7 < rc3VarArr.length) {
                                try {
                                    rc3[] rc3VarArr2 = rc3VarArr;
                                    rc3VarArr2[i7] = rc3VarArr2[i7].a(d, (wi9) a.get(tc3Var.i.j(i7)));
                                    i7++;
                                    rc3VarArr = rc3VarArr2;
                                } catch (ni0 e) {
                                    e = e;
                                    tc3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    qj2VarArr2 = qj2VarArr;
                                }
                            }
                        } catch (ni0 e2) {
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
                    h83Var.H.q(h83Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                h83Var.N = d83Var2.b(i4).d;
                for (m74 m74Var : h83Var.J) {
                    Iterator it2 = h83Var.N.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            n74 n74Var = (n74) it2.next();
                            if (n74Var.a().equals(m74Var.e.a())) {
                                m74Var.b(n74Var, (d83Var2.d && i4 == d83Var2.l.size() + (-1)) ? z4 : false);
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
        kd8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        kd8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long T = dkc.T(dkc.E(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long T2 = dkc.T(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            kd8Var = b;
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
                n83 b3 = ((wi9) list2.get(0)).b();
                if (b3 == null || b3.W(d3, T) == 0) {
                    break;
                } else {
                    T2 = Math.max(T2, b3.e(b3.p(d3, T)) + T2);
                }
            }
            i9++;
            i8 = 1;
            b = kd8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long T3 = dkc.T(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = T2;
                m83Var = this;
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
                n83 b4 = ((wi9) list4.get(0)).b();
                if (b4 == null) {
                    j3 = j15 + d2;
                    m83Var = this;
                    j2 = T2;
                    break;
                }
                long W = b4.W(d2, T);
                if (W == j) {
                    m83Var = this;
                    j2 = T2;
                    j3 = j15;
                    break;
                } else {
                    j10 = T2;
                    long p = (b4.p(d2, T) + W) - 1;
                    j14 = Math.min(j14, b4.k(p, d2) + b4.e(p) + j15);
                }
            }
            i11++;
            T3 = j15;
            T2 = j10;
        }
        if (m83Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                n83 b5 = ((wi9) ((ha) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.N()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = m83Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - dkc.T(j16));
                    long j17 = j3 - j4;
                    d83Var = m83Var.J;
                    if (d83Var.d) {
                        u4f.p(d83Var.a != -9223372036854775807L);
                        long T4 = (T - dkc.T(m83Var.J.a)) - j4;
                        nx6 nx6Var2 = m83Var.i().c;
                        long i0 = dkc.i0(T4);
                        j5 = -9223372036854775807L;
                        long j18 = nx6Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(i0, j18);
                        } else {
                            mx6 mx6Var = m83Var.J.j;
                            if (mx6Var != null) {
                                long j19 = mx6Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(i0, j19);
                                }
                            }
                            j8 = i0;
                        }
                        long i02 = dkc.i0(T4 - j17);
                        if (i02 < j && j8 > j) {
                            i02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = m83Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            i02 = Math.min(i02 + j20, i0);
                        }
                        long j21 = i02;
                        long j22 = nx6Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = dkc.j(j22, j21, i0);
                        } else {
                            mx6 mx6Var2 = m83Var.J.j;
                            if (mx6Var2 != null) {
                                long j23 = mx6Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = dkc.j(j23, j21, i0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            nx6Var = m83Var.S;
                        }
                        long j26 = nx6Var.a;
                        if (j26 == -9223372036854775807L) {
                            d83 d83Var3 = m83Var.J;
                            mx6 mx6Var3 = d83Var3.j;
                            if (mx6Var3 != null) {
                                long j27 = mx6Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = d83Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = m83Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = dkc.j(dkc.i0(T4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = nx6Var2.d;
                        if (f3 == -3.4028235E38f) {
                            mx6 mx6Var4 = m83Var.J.j;
                            f3 = mx6Var4 != null ? mx6Var4.d : -3.4028235E38f;
                        }
                        float f4 = nx6Var2.e;
                        if (f4 == -3.4028235E38f) {
                            mx6 mx6Var5 = m83Var.J.j;
                            f4 = mx6Var5 != null ? mx6Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            mx6 mx6Var6 = m83Var.J.j;
                            j9 = T4;
                            z3 = z8;
                            if (mx6Var6 == null || mx6Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                mx6 mx6Var7 = new mx6();
                                mx6Var7.a = j26;
                                mx6Var7.b = j24;
                                mx6Var7.c = j28;
                                mx6Var7.d = f3;
                                mx6Var7.e = f2;
                                m83Var.C(new nx6(mx6Var7));
                                long i03 = dkc.i0(j4) + m83Var.J.a;
                                long T5 = j9 - dkc.T(m83Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = T5 >= min ? min : T5;
                                j6 = i03;
                                kd8Var2 = kd8Var;
                            }
                        } else {
                            f = f4;
                            j9 = T4;
                            z3 = z8;
                        }
                        f2 = f;
                        mx6 mx6Var72 = new mx6();
                        mx6Var72.a = j26;
                        mx6Var72.b = j24;
                        mx6Var72.c = j28;
                        mx6Var72.d = f3;
                        mx6Var72.e = f2;
                        m83Var.C(new nx6(mx6Var72));
                        long i032 = dkc.i0(j4) + m83Var.J.a;
                        long T52 = j9 - dkc.T(m83Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (T52 >= min2) {
                        }
                        j6 = i032;
                        kd8Var2 = kd8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        kd8Var2 = kd8Var;
                        j7 = j;
                    }
                    long T6 = j4 - dkc.T(kd8Var2.b);
                    d83 d83Var4 = m83Var.J;
                    m83Var.n(new k83(d83Var4.a, j6, m83Var.N, m83Var.Q, T6, j17, j7, d83Var4, m83Var.i(), m83Var.J.d ? m83Var.u() : null));
                    if (m83Var.i) {
                        return;
                    }
                    m83Var.I.removeCallbacks(i83Var);
                    if (z3) {
                        Handler handler = m83Var.I;
                        d83 d83Var5 = m83Var.J;
                        long E = dkc.E(m83Var.N);
                        int size2 = d83Var5.l.size() - 1;
                        kd8 b6 = d83Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long T7 = dkc.T(j29);
                        long d4 = d83Var5.d(size2);
                        long T8 = dkc.T(E);
                        long T9 = dkc.T(d83Var5.a);
                        long T10 = dkc.T(d83Var5.e);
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
                                n83 b7 = ((wi9) list6.get(0)).b();
                                if (b7 != null) {
                                    long t = (b7.t(d4, T8) + (T9 + T7)) - T8;
                                    if (t > j && (t < T10 - 100000 || (t > T10 && t < T10 + 100000))) {
                                        T10 = t;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(i83Var, k1f.b(T10, 1000L, RoundingMode.CEILING));
                    }
                    if (m83Var.K) {
                        m83Var.D();
                        return;
                    }
                    if (z) {
                        d83 d83Var6 = m83Var.J;
                        if (d83Var6.d) {
                            long j30 = d83Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                m83Var.I.postDelayed(m83Var.w, Math.max(j, (m83Var.L + j30) - SystemClock.elapsedRealtime()));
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
            d83Var = m83Var.J;
            if (d83Var.d) {
            }
            long T62 = j4 - dkc.T(kd8Var2.b);
            d83 d83Var42 = m83Var.J;
            m83Var.n(new k83(d83Var42.a, j6, m83Var.N, m83Var.Q, T62, j172, j7, d83Var42, m83Var.i(), m83Var.J.d ? m83Var.u() : null));
            if (m83Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        d83Var = m83Var.J;
        if (d83Var.d) {
        }
        long T622 = j4 - dkc.T(kd8Var2.b);
        d83 d83Var422 = m83Var.J;
        m83Var.n(new k83(d83Var422.a, j6, m83Var.N, m83Var.Q, T622, j1722, j7, d83Var422, m83Var.i(), m83Var.J.d ? m83Var.u() : null));
        if (m83Var.i) {
        }
    }
}
