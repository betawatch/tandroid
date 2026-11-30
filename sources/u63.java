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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class u63 extends rg0 {
    public final HashMap A;
    public sq5 B;
    public fe6 C;
    public final Uri D;
    public t73 E;
    public wz6 F;
    public t6c G;
    public IOException H;
    public Handler I;
    public l63 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public lv6 R;
    public fv6 S;
    public final boolean i;
    public final r73 j;
    public final vz6 k;
    public final cj7 l;
    public final cs3 m;
    public final obf n;
    public final nca o;
    public final short p;
    public final int q;
    public final kp r;
    public final m18 s;
    public final al6 t;
    public final Object u;
    public final SparseArray v;
    public final q63 w;
    public final q63 x;
    public final o15 y;
    public final zc6 z;

    static {
        mv6.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [q63] */
    /* JADX WARN: Type inference failed for: r2v9, types: [q63] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public u63(lv6 lv6Var, r73 r73Var, m18 m18Var, vz6 vz6Var, cj7 cj7Var, cs3 cs3Var, obf obfVar, long j, long j2) {
        this.R = lv6Var;
        this.S = lv6Var.c;
        Uri uri = lv6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = r73Var;
        this.s = m18Var;
        this.k = vz6Var;
        this.m = cs3Var;
        this.n = obfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = cj7Var;
        this.o = new nca((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = sq5.u(new fe6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new o15(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new al6(this, (byte) 22);
        this.z = new pdd(this, (byte) 24);
        this.w = new Runnable(this) { // from class: q63
            public final /* synthetic */ u63 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                u63 u63Var = this.b;
                switch (b2) {
                    case 0:
                        u63Var.D();
                        break;
                    default:
                        try {
                            u63Var.z(false);
                            break;
                        } catch (Exception e) {
                            u63Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: q63
            public final /* synthetic */ u63 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                u63 u63Var = this.b;
                switch (b22) {
                    case 0:
                        u63Var.D();
                        break;
                    default:
                        try {
                            u63Var.z(false);
                            break;
                        } catch (Exception e) {
                            u63Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(aa8 aa8Var) {
        List list = aa8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((fa) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(j5 j5Var, m18 m18Var) {
        t73 t73Var = this.E;
        Uri parse = Uri.parse(j5Var.c);
        Map map = Collections.EMPTY_MAP;
        u0f.l(parse, "The uri must be set.");
        this.F.t0(new n18(t73Var, new z73(parse, 1, null, map, 0L, -1L, null, 1), 5, m18Var), new r63(this), 1);
    }

    public final fe6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        fe6 fe6Var = this.C;
        if (fe6Var != null && !hashMap.containsKey(fe6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                fe6 fe6Var2 = (fe6) this.B.get(i);
                if (fe6Var2.b.equals(this.C.b)) {
                    this.C = fe6Var2;
                    return fe6Var2;
                }
            }
        }
        fe6 fe6Var3 = (fe6) this.B.get(0);
        fe6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            fe6 fe6Var4 = (fe6) this.B.get(i2);
            Long l = (Long) hashMap.get(fe6Var4.b);
            if (l == null) {
                this.C = fe6Var4;
                return fe6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                fe6Var3 = fe6Var4;
            }
        }
        this.C = fe6Var3;
        return fe6Var3;
    }

    public final synchronized void C(fv6 fv6Var) {
        this.S = fv6Var;
    }

    public final void D() {
        fe6 B;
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
        u0f.l(uri, "The uri must be set.");
        n18 n18Var = new n18(this.E, new z73(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        al6 al6Var = this.t;
        this.n.getClass();
        this.F.t0(n18Var, al6Var, 3);
    }

    @Override // rg0
    public final boolean a(lv6 lv6Var) {
        gv6 gv6Var = i().b;
        gv6Var.getClass();
        gv6 gv6Var2 = lv6Var.b;
        return gv6Var2 != null && gv6Var2.a.equals(gv6Var.a) && gv6Var2.e.equals(gv6Var.e) && Objects.equals(gv6Var2.c, gv6Var.c);
    }

    @Override // rg0
    public final ew6 c(a27 a27Var, wz6 wz6Var, long j) {
        int intValue = ((Integer) a27Var.a).intValue() - this.Q;
        kp b = b(a27Var);
        zr3 zr3Var = new zr3(this.d.c, 0, a27Var);
        int i = this.Q + intValue;
        l63 l63Var = this.J;
        t6c t6cVar = this.G;
        long j2 = this.N;
        sj8 sj8Var = this.g;
        sj8Var.getClass();
        p63 p63Var = new p63(i, l63Var, this.o, intValue, this.k, t6cVar, this.m, zr3Var, this.n, b, j2, this.z, wz6Var, this.l, this.y, sj8Var);
        this.v.put(i, p63Var);
        return p63Var;
    }

    @Override // rg0
    public final synchronized lv6 i() {
        return this.R;
    }

    @Override // rg0
    public final void k() {
        this.z.g();
    }

    @Override // rg0
    public final void m(t6c t6cVar) {
        this.G = t6cVar;
        Looper myLooper = Looper.myLooper();
        sj8 sj8Var = this.g;
        sj8Var.getClass();
        cs3 cs3Var = this.m;
        cs3Var.s(myLooper, sj8Var);
        cs3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new wz6("DashMediaSource");
        this.I = egc.q(null);
        D();
    }

    @Override // rg0
    public final void o(ew6 ew6Var) {
        p63 p63Var = (p63) ew6Var;
        qj8 qj8Var = p63Var.y;
        qj8Var.r = true;
        qj8Var.d.removeCallbacksAndMessages(null);
        for (fi2 fi2Var : p63Var.I) {
            fi2Var.C(p63Var);
        }
        p63Var.H = null;
        this.v.remove(p63Var.a);
    }

    @Override // rg0
    public final void q() {
        this.K = false;
        this.E = null;
        wz6 wz6Var = this.F;
        if (wz6Var != null) {
            wz6Var.c0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = sq5.u(new fe6(this.D));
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
        nca ncaVar = this.o;
        ((HashMap) ncaVar.a).clear();
        ((HashMap) ncaVar.b).clear();
        ((HashMap) ncaVar.c).clear();
        this.m.release();
    }

    @Override // rg0
    public final synchronized void t(lv6 lv6Var) {
        this.R = lv6Var;
        this.S = lv6Var.c;
    }

    public final synchronized fv6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        wz6 wz6Var = this.F;
        r63 r63Var = new r63(this);
        synchronized (lmd.b) {
            z = lmd.c;
        }
        if (z) {
            r63Var.a();
            return;
        }
        if (wz6Var == null) {
            wz6Var = new wz6("SntpClient");
        }
        wz6Var.t0(new sh5((byte) 26), new d39(r63Var, (byte) 12), 1);
    }

    public final void x(n18 n18Var, long j, long j2) {
        qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
        v5b v5bVar = n18Var.d;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        this.n.getClass();
        this.r.o(rc6Var, n18Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        xjd.d("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        aa8 aa8Var;
        long j;
        long j2;
        u63 u63Var;
        long j3;
        boolean z2;
        long j4;
        l63 l63Var;
        boolean z3;
        long j5;
        long j6;
        aa8 aa8Var2;
        long j7;
        int i;
        long j8;
        fv6 fv6Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        fi2[] fi2VarArr;
        q63 q63Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                p63 p63Var = (p63) sparseArray3.valueAt(i3);
                l63 l63Var2 = this.J;
                int i4 = keyAt - this.Q;
                p63Var.L = l63Var2;
                p63Var.M = i4;
                qj8 qj8Var = p63Var.y;
                qj8Var.n = z5;
                qj8Var.f = l63Var2;
                Iterator it = qj8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < qj8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                fi2[] fi2VarArr2 = p63Var.I;
                if (fi2VarArr2 != null) {
                    int length = fi2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        bb3 bb3Var = fi2VarArr2[i6].e;
                        za3[] za3VarArr = bb3Var.h;
                        try {
                            bb3Var.j = l63Var2;
                            bb3Var.k = i4;
                            long d = l63Var2.d(i4);
                            ArrayList a = bb3Var.a();
                            sparseArray2 = sparseArray3;
                            fi2VarArr = fi2VarArr2;
                            int i7 = 0;
                            while (i7 < za3VarArr.length) {
                                try {
                                    za3[] za3VarArr2 = za3VarArr;
                                    za3VarArr2[i7] = za3VarArr2[i7].a(d, (lf9) a.get(bb3Var.i.j(i7)));
                                    i7++;
                                    za3VarArr = za3VarArr2;
                                } catch (kh0 e) {
                                    e = e;
                                    bb3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    fi2VarArr2 = fi2VarArr;
                                }
                            }
                        } catch (kh0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            fi2VarArr = fi2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        fi2VarArr2 = fi2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    p63Var.H.h(p63Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                p63Var.N = l63Var2.b(i4).d;
                for (s54 s54Var : p63Var.J) {
                    Iterator it2 = p63Var.N.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            t54 t54Var = (t54) it2.next();
                            if (t54Var.a().equals(s54Var.e.a())) {
                                s54Var.b(t54Var, (l63Var2.d && i4 == l63Var2.l.size() + (-1)) ? z4 : false);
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
        aa8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        aa8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long T = egc.T(egc.E(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long T2 = egc.T(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            aa8Var = b;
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
                v63 b3 = ((lf9) list2.get(0)).b();
                if (b3 == null || b3.Z(d3, T) == 0) {
                    break;
                } else {
                    T2 = Math.max(T2, b3.f(b3.p(d3, T)) + T2);
                }
            }
            i9++;
            i8 = 1;
            b = aa8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long T3 = egc.T(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = T2;
                u63Var = this;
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
                v63 b4 = ((lf9) list4.get(0)).b();
                if (b4 == null) {
                    j3 = j15 + d2;
                    u63Var = this;
                    j2 = T2;
                    break;
                }
                long Z = b4.Z(d2, T);
                if (Z == j) {
                    u63Var = this;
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
        if (u63Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                v63 b5 = ((lf9) ((fa) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.N()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = u63Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - egc.T(j16));
                    long j17 = j3 - j4;
                    l63Var = u63Var.J;
                    if (l63Var.d) {
                        u0f.p(l63Var.a != -9223372036854775807L);
                        long T4 = (T - egc.T(u63Var.J.a)) - j4;
                        fv6 fv6Var2 = u63Var.i().c;
                        long i0 = egc.i0(T4);
                        j5 = -9223372036854775807L;
                        long j18 = fv6Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(i0, j18);
                        } else {
                            ev6 ev6Var = u63Var.J.j;
                            if (ev6Var != null) {
                                long j19 = ev6Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(i0, j19);
                                }
                            }
                            j8 = i0;
                        }
                        long i02 = egc.i0(T4 - j17);
                        if (i02 < j && j8 > j) {
                            i02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = u63Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            i02 = Math.min(i02 + j20, i0);
                        }
                        long j21 = i02;
                        long j22 = fv6Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = egc.j(j22, j21, i0);
                        } else {
                            ev6 ev6Var2 = u63Var.J.j;
                            if (ev6Var2 != null) {
                                long j23 = ev6Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = egc.j(j23, j21, i0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            fv6Var = u63Var.S;
                        }
                        long j26 = fv6Var.a;
                        if (j26 == -9223372036854775807L) {
                            l63 l63Var3 = u63Var.J;
                            ev6 ev6Var3 = l63Var3.j;
                            if (ev6Var3 != null) {
                                long j27 = ev6Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = l63Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = u63Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = egc.j(egc.i0(T4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = fv6Var2.d;
                        if (f3 == -3.4028235E38f) {
                            ev6 ev6Var4 = u63Var.J.j;
                            f3 = ev6Var4 != null ? ev6Var4.d : -3.4028235E38f;
                        }
                        float f4 = fv6Var2.e;
                        if (f4 == -3.4028235E38f) {
                            ev6 ev6Var5 = u63Var.J.j;
                            f4 = ev6Var5 != null ? ev6Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            ev6 ev6Var6 = u63Var.J.j;
                            j9 = T4;
                            z3 = z8;
                            if (ev6Var6 == null || ev6Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                ev6 ev6Var7 = new ev6();
                                ev6Var7.a = j26;
                                ev6Var7.b = j24;
                                ev6Var7.c = j28;
                                ev6Var7.d = f3;
                                ev6Var7.e = f2;
                                u63Var.C(new fv6(ev6Var7));
                                long i03 = egc.i0(j4) + u63Var.J.a;
                                long T5 = j9 - egc.T(u63Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = T5 >= min ? min : T5;
                                j6 = i03;
                                aa8Var2 = aa8Var;
                            }
                        } else {
                            f = f4;
                            j9 = T4;
                            z3 = z8;
                        }
                        f2 = f;
                        ev6 ev6Var72 = new ev6();
                        ev6Var72.a = j26;
                        ev6Var72.b = j24;
                        ev6Var72.c = j28;
                        ev6Var72.d = f3;
                        ev6Var72.e = f2;
                        u63Var.C(new fv6(ev6Var72));
                        long i032 = egc.i0(j4) + u63Var.J.a;
                        long T52 = j9 - egc.T(u63Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (T52 >= min2) {
                        }
                        j6 = i032;
                        aa8Var2 = aa8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        aa8Var2 = aa8Var;
                        j7 = j;
                    }
                    long T6 = j4 - egc.T(aa8Var2.b);
                    l63 l63Var4 = u63Var.J;
                    u63Var.n(new s63(l63Var4.a, j6, u63Var.N, u63Var.Q, T6, j17, j7, l63Var4, u63Var.i(), u63Var.J.d ? u63Var.u() : null));
                    if (u63Var.i) {
                        return;
                    }
                    u63Var.I.removeCallbacks(q63Var);
                    if (z3) {
                        Handler handler = u63Var.I;
                        l63 l63Var5 = u63Var.J;
                        long E = egc.E(u63Var.N);
                        int size2 = l63Var5.l.size() - 1;
                        aa8 b6 = l63Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long T7 = egc.T(j29);
                        long d4 = l63Var5.d(size2);
                        long T8 = egc.T(E);
                        long T9 = egc.T(l63Var5.a);
                        long T10 = egc.T(l63Var5.e);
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
                                v63 b7 = ((lf9) list6.get(0)).b();
                                if (b7 != null) {
                                    long s = (b7.s(d4, T8) + (T9 + T7)) - T8;
                                    if (s > j && (s < T10 - 100000 || (s > T10 && s < T10 + 100000))) {
                                        T10 = s;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(q63Var, kxe.b(T10, 1000L, RoundingMode.CEILING));
                    }
                    if (u63Var.K) {
                        u63Var.D();
                        return;
                    }
                    if (z) {
                        l63 l63Var6 = u63Var.J;
                        if (l63Var6.d) {
                            long j30 = l63Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                u63Var.I.postDelayed(u63Var.w, Math.max(j, (u63Var.L + j30) - SystemClock.elapsedRealtime()));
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
            l63Var = u63Var.J;
            if (l63Var.d) {
            }
            long T62 = j4 - egc.T(aa8Var2.b);
            l63 l63Var42 = u63Var.J;
            u63Var.n(new s63(l63Var42.a, j6, u63Var.N, u63Var.Q, T62, j172, j7, l63Var42, u63Var.i(), u63Var.J.d ? u63Var.u() : null));
            if (u63Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        l63Var = u63Var.J;
        if (l63Var.d) {
        }
        long T622 = j4 - egc.T(aa8Var2.b);
        l63 l63Var422 = u63Var.J;
        u63Var.n(new s63(l63Var422.a, j6, u63Var.N, u63Var.Q, T622, j1722, j7, l63Var422, u63Var.i(), u63Var.J.d ? u63Var.u() : null));
        if (u63Var.i) {
        }
    }
}
