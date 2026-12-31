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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class u63 extends li0 {
    public final HashMap A;
    public vr5 B;
    public zf6 C;
    public final Uri D;
    public t73 E;
    public f17 F;
    public l9f G;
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
    public ww6 R;
    public rw6 S;
    public final boolean i;
    public final r73 j;
    public final uh2 k;
    public final fk7 l;
    public final pt3 m;
    public final rfi n;
    public final sca o;
    public final short p;
    public final int q;
    public final yq r;
    public final l48 s;
    public final jt2 t;
    public final Object u;
    public final SparseArray v;
    public final q63 w;
    public final q63 x;
    public final tq9 y;
    public final ce6 z;

    static {
        xw6.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [q63] */
    /* JADX WARN: Type inference failed for: r2v9, types: [q63] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public u63(ww6 ww6Var, r73 r73Var, l48 l48Var, uh2 uh2Var, fk7 fk7Var, pt3 pt3Var, rfi rfiVar, long j, long j2) {
        this.R = ww6Var;
        this.S = ww6Var.c;
        Uri uri = ww6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = r73Var;
        this.s = l48Var;
        this.k = uh2Var;
        this.m = pt3Var;
        this.n = rfiVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = fk7Var;
        this.o = new sca((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = vr5.u(new zf6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new tq9(this, (byte) 27);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new jt2(this, (byte) 29);
        this.z = new tm6(this, (byte) 24);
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

    public static boolean v(ec8 ec8Var) {
        List list = ec8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ia) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(i13 i13Var, l48 l48Var) {
        t73 t73Var = this.E;
        Uri parse = Uri.parse(i13Var.c);
        Map map = Collections.EMPTY_MAP;
        a7i.l(parse, "The uri must be set.");
        this.F.w0(new m48(t73Var, new z73(parse, 1, null, map, 0L, -1L, null, 1), 5, l48Var), new r63(this), 1);
    }

    public final zf6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        zf6 zf6Var = this.C;
        if (zf6Var != null && !hashMap.containsKey(zf6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                zf6 zf6Var2 = (zf6) this.B.get(i);
                if (zf6Var2.b.equals(this.C.b)) {
                    this.C = zf6Var2;
                    return zf6Var2;
                }
            }
        }
        zf6 zf6Var3 = (zf6) this.B.get(0);
        zf6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            zf6 zf6Var4 = (zf6) this.B.get(i2);
            Long l = (Long) hashMap.get(zf6Var4.b);
            if (l == null) {
                this.C = zf6Var4;
                return zf6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                zf6Var3 = zf6Var4;
            }
        }
        this.C = zf6Var3;
        return zf6Var3;
    }

    public final synchronized void C(rw6 rw6Var) {
        this.S = rw6Var;
    }

    public final void D() {
        zf6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.O()) {
            return;
        }
        if (this.F.R()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        a7i.l(uri, "The uri must be set.");
        m48 m48Var = new m48(this.E, new z73(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        jt2 jt2Var = this.t;
        this.n.getClass();
        this.F.w0(m48Var, jt2Var, 3);
    }

    @Override // li0
    public final boolean a(ww6 ww6Var) {
        sw6 sw6Var = i().b;
        sw6Var.getClass();
        sw6 sw6Var2 = ww6Var.b;
        return sw6Var2 != null && sw6Var2.a.equals(sw6Var.a) && sw6Var2.e.equals(sw6Var.e) && Objects.equals(sw6Var2.c, sw6Var.c);
    }

    @Override // li0
    public final px6 c(k37 k37Var, oh2 oh2Var, long j) {
        int intValue = ((Integer) k37Var.a).intValue() - this.Q;
        yq b = b(k37Var);
        mt3 mt3Var = new mt3(this.d.c, 0, k37Var);
        int i = this.Q + intValue;
        l63 l63Var = this.J;
        l9f l9fVar = this.G;
        long j2 = this.N;
        sl8 sl8Var = this.g;
        sl8Var.getClass();
        p63 p63Var = new p63(i, l63Var, this.o, intValue, this.k, l9fVar, this.m, mt3Var, this.n, b, j2, this.z, oh2Var, this.l, this.y, sl8Var);
        this.v.put(i, p63Var);
        return p63Var;
    }

    @Override // li0
    public final synchronized ww6 i() {
        return this.R;
    }

    @Override // li0
    public final void k() {
        this.z.c();
    }

    @Override // li0
    public final void m(l9f l9fVar) {
        this.G = l9fVar;
        Looper myLooper = Looper.myLooper();
        sl8 sl8Var = this.g;
        sl8Var.getClass();
        pt3 pt3Var = this.m;
        pt3Var.r(myLooper, sl8Var);
        pt3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new f17("DashMediaSource");
        this.I = pjf.r(null);
        D();
    }

    @Override // li0
    public final void o(px6 px6Var) {
        p63 p63Var = (p63) px6Var;
        ql8 ql8Var = p63Var.y;
        ql8Var.r = true;
        ql8Var.d.removeCallbacksAndMessages(null);
        for (fi2 fi2Var : p63Var.L) {
            fi2Var.E(p63Var);
        }
        p63Var.K = null;
        this.v.remove(p63Var.a);
    }

    @Override // li0
    public final void q() {
        this.K = false;
        this.E = null;
        f17 f17Var = this.F;
        if (f17Var != null) {
            f17Var.f0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = vr5.u(new zf6(this.D));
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
        sca scaVar = this.o;
        ((HashMap) scaVar.b).clear();
        ((HashMap) scaVar.c).clear();
        ((HashMap) scaVar.d).clear();
        this.m.release();
    }

    @Override // li0
    public final synchronized void t(ww6 ww6Var) {
        this.R = ww6Var;
        this.S = ww6Var.c;
    }

    public final synchronized rw6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        f17 f17Var = this.F;
        r63 r63Var = new r63(this);
        synchronized (brg.b) {
            z = brg.c;
        }
        if (z) {
            r63Var.a();
            return;
        }
        if (f17Var == null) {
            f17Var = new f17("SntpClient");
        }
        f17Var.w0(new rfi(), new je8(r63Var, (byte) 20), 1);
    }

    public final void x(m48 m48Var, long j, long j2) {
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        this.n.getClass();
        this.r.q(ud6Var, m48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        log.e("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        ec8 ec8Var;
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
        ec8 ec8Var2;
        long j7;
        int i;
        long j8;
        rw6 rw6Var;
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
                p63Var.O = l63Var2;
                p63Var.P = i4;
                ql8 ql8Var = p63Var.y;
                ql8Var.n = z5;
                ql8Var.f = l63Var2;
                Iterator it = ql8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < ql8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                fi2[] fi2VarArr2 = p63Var.L;
                if (fi2VarArr2 != null) {
                    int length = fi2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        kb3 kb3Var = fi2VarArr2[i6].e;
                        ib3[] ib3VarArr = kb3Var.h;
                        try {
                            kb3Var.j = l63Var2;
                            kb3Var.k = i4;
                            long d = l63Var2.d(i4);
                            ArrayList a = kb3Var.a();
                            sparseArray2 = sparseArray3;
                            fi2VarArr = fi2VarArr2;
                            int i7 = 0;
                            while (i7 < ib3VarArr.length) {
                                try {
                                    ib3[] ib3VarArr2 = ib3VarArr;
                                    ib3VarArr2[i7] = ib3VarArr2[i7].a(d, (ig9) a.get(kb3Var.i.j(i7)));
                                    i7++;
                                    ib3VarArr = ib3VarArr2;
                                } catch (dj0 e) {
                                    e = e;
                                    kb3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    fi2VarArr2 = fi2VarArr;
                                }
                            }
                        } catch (dj0 e2) {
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
                    p63Var.K.r(p63Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                p63Var.Q = l63Var2.b(i4).d;
                for (n64 n64Var : p63Var.M) {
                    Iterator it2 = p63Var.Q.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            o64 o64Var = (o64) it2.next();
                            if (o64Var.a().equals(n64Var.e.a())) {
                                n64Var.b(o64Var, (l63Var2.d && i4 == l63Var2.l.size() + (-1)) ? z4 : false);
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
        ec8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        ec8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long X = pjf.X(pjf.G(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long X2 = pjf.X(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            ec8Var = b;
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
                v63 c = ((ig9) list2.get(0)).c();
                if (c == null || c.r0(d3, X) == 0) {
                    break;
                } else {
                    X2 = Math.max(X2, c.a(c.n(d3, X)) + X2);
                }
            }
            i9++;
            i8 = 1;
            b = ec8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long X3 = pjf.X(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = X2;
                u63Var = this;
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
                v63 c2 = ((ig9) list4.get(0)).c();
                if (c2 == null) {
                    j3 = j15 + d2;
                    u63Var = this;
                    j2 = X2;
                    break;
                }
                long r0 = c2.r0(d2, X);
                if (r0 == j) {
                    u63Var = this;
                    j2 = X2;
                    j3 = j15;
                    break;
                } else {
                    j10 = X2;
                    long n = (c2.n(d2, X) + r0) - 1;
                    j14 = Math.min(j14, c2.m(n, d2) + c2.a(n) + j15);
                }
            }
            i11++;
            X3 = j15;
            X2 = j10;
        }
        if (u63Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                v63 c3 = ((ig9) ((ia) list3.get(i13)).c.get(0)).c();
                if (c3 != null && !c3.F()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = u63Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - pjf.X(j16));
                    long j17 = j3 - j4;
                    l63Var = u63Var.J;
                    if (l63Var.d) {
                        a7i.q(l63Var.a != -9223372036854775807L);
                        long X4 = (X - pjf.X(u63Var.J.a)) - j4;
                        rw6 rw6Var2 = u63Var.i().c;
                        long n0 = pjf.n0(X4);
                        j5 = -9223372036854775807L;
                        long j18 = rw6Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(n0, j18);
                        } else {
                            qw6 qw6Var = u63Var.J.j;
                            if (qw6Var != null) {
                                long j19 = qw6Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(n0, j19);
                                }
                            }
                            j8 = n0;
                        }
                        long n02 = pjf.n0(X4 - j17);
                        if (n02 < j && j8 > j) {
                            n02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = u63Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            n02 = Math.min(n02 + j20, n0);
                        }
                        long j21 = n02;
                        long j22 = rw6Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = pjf.k(j22, j21, n0);
                        } else {
                            qw6 qw6Var2 = u63Var.J.j;
                            if (qw6Var2 != null) {
                                long j23 = qw6Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = pjf.k(j23, j21, n0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            rw6Var = u63Var.S;
                        }
                        long j26 = rw6Var.a;
                        if (j26 == -9223372036854775807L) {
                            l63 l63Var3 = u63Var.J;
                            qw6 qw6Var3 = l63Var3.j;
                            if (qw6Var3 != null) {
                                long j27 = qw6Var3.a;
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
                            j26 = pjf.k(pjf.n0(X4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = rw6Var2.d;
                        if (f3 == -3.4028235E38f) {
                            qw6 qw6Var4 = u63Var.J.j;
                            f3 = qw6Var4 != null ? qw6Var4.d : -3.4028235E38f;
                        }
                        float f4 = rw6Var2.e;
                        if (f4 == -3.4028235E38f) {
                            qw6 qw6Var5 = u63Var.J.j;
                            f4 = qw6Var5 != null ? qw6Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            qw6 qw6Var6 = u63Var.J.j;
                            j9 = X4;
                            z3 = z8;
                            if (qw6Var6 == null || qw6Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                qw6 qw6Var7 = new qw6();
                                qw6Var7.a = j26;
                                qw6Var7.b = j24;
                                qw6Var7.c = j28;
                                qw6Var7.d = f3;
                                qw6Var7.e = f2;
                                u63Var.C(new rw6(qw6Var7));
                                long n03 = pjf.n0(j4) + u63Var.J.a;
                                long X5 = j9 - pjf.X(u63Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = X5 >= min ? min : X5;
                                j6 = n03;
                                ec8Var2 = ec8Var;
                            }
                        } else {
                            f = f4;
                            j9 = X4;
                            z3 = z8;
                        }
                        f2 = f;
                        qw6 qw6Var72 = new qw6();
                        qw6Var72.a = j26;
                        qw6Var72.b = j24;
                        qw6Var72.c = j28;
                        qw6Var72.d = f3;
                        qw6Var72.e = f2;
                        u63Var.C(new rw6(qw6Var72));
                        long n032 = pjf.n0(j4) + u63Var.J.a;
                        long X52 = j9 - pjf.X(u63Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (X52 >= min2) {
                        }
                        j6 = n032;
                        ec8Var2 = ec8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        ec8Var2 = ec8Var;
                        j7 = j;
                    }
                    long X6 = j4 - pjf.X(ec8Var2.b);
                    l63 l63Var4 = u63Var.J;
                    u63Var.n(new s63(l63Var4.a, j6, u63Var.N, u63Var.Q, X6, j17, j7, l63Var4, u63Var.i(), u63Var.J.d ? u63Var.u() : null));
                    if (u63Var.i) {
                        return;
                    }
                    u63Var.I.removeCallbacks(q63Var);
                    if (z3) {
                        Handler handler = u63Var.I;
                        l63 l63Var5 = u63Var.J;
                        long G = pjf.G(u63Var.N);
                        int size2 = l63Var5.l.size() - 1;
                        ec8 b3 = l63Var5.b(size2);
                        long j29 = b3.b;
                        List list5 = b3.c;
                        long X7 = pjf.X(j29);
                        long d4 = l63Var5.d(size2);
                        long X8 = pjf.X(G);
                        long X9 = pjf.X(l63Var5.a);
                        long X10 = pjf.X(l63Var5.e);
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
                                v63 c4 = ((ig9) list6.get(0)).c();
                                if (c4 != null) {
                                    long o = (c4.o(d4, X8) + (X9 + X7)) - X8;
                                    if (o > j && (o < X10 - 100000 || (o > X10 && o < X10 + 100000))) {
                                        X10 = o;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(q63Var, c3i.a(X10, 1000L, RoundingMode.CEILING));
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
            long X62 = j4 - pjf.X(ec8Var2.b);
            l63 l63Var42 = u63Var.J;
            u63Var.n(new s63(l63Var42.a, j6, u63Var.N, u63Var.Q, X62, j172, j7, l63Var42, u63Var.i(), u63Var.J.d ? u63Var.u() : null));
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
        long X622 = j4 - pjf.X(ec8Var2.b);
        l63 l63Var422 = u63Var.J;
        u63Var.n(new s63(l63Var422.a, j6, u63Var.N, u63Var.Q, X622, j1722, j7, l63Var422, u63Var.i(), u63Var.J.d ? u63Var.u() : null));
        if (u63Var.i) {
        }
    }
}
