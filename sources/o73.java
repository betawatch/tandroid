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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class o73 extends ch0 {
    public final HashMap A;
    public or5 B;
    public cf6 C;
    public final Uri D;
    public n83 E;
    public u07 F;
    public a8c G;
    public IOException H;
    public Handler I;
    public f73 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public iw6 R;
    public cw6 S;
    public final boolean i;
    public final l83 j;
    public final ni2 k;
    public final dk7 l;
    public final ws3 m;
    public final rcf n;
    public final sda o;
    public final short p;
    public final int q;
    public final jp r;
    public final r28 s;
    public final vr9 t;
    public final Object u;
    public final SparseArray v;
    public final k73 w;
    public final k73 x;
    public final sed y;
    public final wd6 z;

    static {
        jw6.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [k73] */
    /* JADX WARN: Type inference failed for: r2v9, types: [k73] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public o73(iw6 iw6Var, l83 l83Var, r28 r28Var, ni2 ni2Var, dk7 dk7Var, ws3 ws3Var, rcf rcfVar, long j, long j2) {
        this.R = iw6Var;
        this.S = iw6Var.c;
        Uri uri = iw6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = l83Var;
        this.s = r28Var;
        this.k = ni2Var;
        this.m = ws3Var;
        this.n = rcfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = dk7Var;
        this.o = new sda((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = or5.u(new cf6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new sed(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new vr9(this, (byte) 26);
        this.z = new l25(this);
        this.w = new Runnable(this) { // from class: k73
            public final /* synthetic */ o73 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                o73 o73Var = this.b;
                switch (b2) {
                    case 0:
                        o73Var.D();
                        break;
                    default:
                        try {
                            o73Var.z(false);
                            break;
                        } catch (Exception e) {
                            o73Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: k73
            public final /* synthetic */ o73 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                o73 o73Var = this.b;
                switch (b22) {
                    case 0:
                        o73Var.D();
                        break;
                    default:
                        try {
                            o73Var.z(false);
                            break;
                        } catch (Exception e) {
                            o73Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(fb8 fb8Var) {
        List list = fb8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ea) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(d23 d23Var, r28 r28Var) {
        n83 n83Var = this.E;
        Uri parse = Uri.parse(d23Var.c);
        Map map = Collections.EMPTY_MAP;
        y1f.l(parse, "The uri must be set.");
        this.F.x0(new s28(n83Var, new t83(parse, 1, null, map, 0L, -1L, null, 1), 5, r28Var), new l73(this), 1);
    }

    public final cf6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        cf6 cf6Var = this.C;
        if (cf6Var != null && !hashMap.containsKey(cf6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                cf6 cf6Var2 = (cf6) this.B.get(i);
                if (cf6Var2.b.equals(this.C.b)) {
                    this.C = cf6Var2;
                    return cf6Var2;
                }
            }
        }
        cf6 cf6Var3 = (cf6) this.B.get(0);
        cf6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            cf6 cf6Var4 = (cf6) this.B.get(i2);
            Long l = (Long) hashMap.get(cf6Var4.b);
            if (l == null) {
                this.C = cf6Var4;
                return cf6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                cf6Var3 = cf6Var4;
            }
        }
        this.C = cf6Var3;
        return cf6Var3;
    }

    public final synchronized void C(cw6 cw6Var) {
        this.S = cw6Var;
    }

    public final void D() {
        cf6 B;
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
        y1f.l(uri, "The uri must be set.");
        s28 s28Var = new s28(this.E, new t83(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        vr9 vr9Var = this.t;
        this.n.getClass();
        this.F.x0(s28Var, vr9Var, 3);
    }

    @Override // ch0
    public final boolean a(iw6 iw6Var) {
        dw6 dw6Var = i().b;
        dw6Var.getClass();
        dw6 dw6Var2 = iw6Var.b;
        return dw6Var2 != null && dw6Var2.a.equals(dw6Var.a) && dw6Var2.e.equals(dw6Var.e) && Objects.equals(dw6Var2.c, dw6Var.c);
    }

    @Override // ch0
    public final bx6 c(y27 y27Var, u07 u07Var, long j) {
        int intValue = ((Integer) y27Var.a).intValue() - this.Q;
        jp b = b(y27Var);
        ts3 ts3Var = new ts3(this.d.c, 0, y27Var);
        int i = this.Q + intValue;
        f73 f73Var = this.J;
        a8c a8cVar = this.G;
        long j2 = this.N;
        yk8 yk8Var = this.g;
        yk8Var.getClass();
        j73 j73Var = new j73(i, f73Var, this.o, intValue, this.k, a8cVar, this.m, ts3Var, this.n, b, j2, this.z, u07Var, this.l, this.y, yk8Var);
        this.v.put(i, j73Var);
        return j73Var;
    }

    @Override // ch0
    public final synchronized iw6 i() {
        return this.R;
    }

    @Override // ch0
    public final void k() {
        this.z.g();
    }

    @Override // ch0
    public final void m(a8c a8cVar) {
        this.G = a8cVar;
        Looper myLooper = Looper.myLooper();
        yk8 yk8Var = this.g;
        yk8Var.getClass();
        ws3 ws3Var = this.m;
        ws3Var.w(myLooper, yk8Var);
        ws3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new u07("DashMediaSource");
        this.I = mhc.q(null);
        D();
    }

    @Override // ch0
    public final void o(bx6 bx6Var) {
        j73 j73Var = (j73) bx6Var;
        wk8 wk8Var = j73Var.y;
        wk8Var.r = true;
        wk8Var.d.removeCallbacksAndMessages(null);
        for (yi2 yi2Var : j73Var.I) {
            yi2Var.C(j73Var);
        }
        j73Var.H = null;
        this.v.remove(j73Var.a);
    }

    @Override // ch0
    public final void q() {
        this.K = false;
        this.E = null;
        u07 u07Var = this.F;
        if (u07Var != null) {
            u07Var.g0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = or5.u(new cf6(this.D));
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
        sda sdaVar = this.o;
        ((HashMap) sdaVar.a).clear();
        ((HashMap) sdaVar.b).clear();
        ((HashMap) sdaVar.c).clear();
        this.m.release();
    }

    @Override // ch0
    public final synchronized void t(iw6 iw6Var) {
        this.R = iw6Var;
        this.S = iw6Var.c;
    }

    public final synchronized cw6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        u07 u07Var = this.F;
        l73 l73Var = new l73(this);
        synchronized (qnd.b) {
            z = qnd.c;
        }
        if (z) {
            l73Var.a();
            return;
        }
        if (u07Var == null) {
            u07Var = new u07("SntpClient");
        }
        u07Var.x0(new pi5((byte) 26), new ru8(l73Var, (byte) 14), 1);
    }

    public final void x(s28 s28Var, long j, long j2) {
        nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
        b7b b7bVar = s28Var.d;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        this.n.getClass();
        this.r.o(od6Var, s28Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        bld.d("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        fb8 fb8Var;
        long j;
        long j2;
        o73 o73Var;
        long j3;
        boolean z2;
        long j4;
        f73 f73Var;
        boolean z3;
        long j5;
        long j6;
        fb8 fb8Var2;
        long j7;
        int i;
        long j8;
        cw6 cw6Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        yi2[] yi2VarArr;
        k73 k73Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                j73 j73Var = (j73) sparseArray3.valueAt(i3);
                f73 f73Var2 = this.J;
                int i4 = keyAt - this.Q;
                j73Var.L = f73Var2;
                j73Var.M = i4;
                wk8 wk8Var = j73Var.y;
                wk8Var.n = z5;
                wk8Var.f = f73Var2;
                Iterator it = wk8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < wk8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                yi2[] yi2VarArr2 = j73Var.I;
                if (yi2VarArr2 != null) {
                    int length = yi2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        vb3 vb3Var = yi2VarArr2[i6].e;
                        tb3[] tb3VarArr = vb3Var.h;
                        try {
                            vb3Var.j = f73Var2;
                            vb3Var.k = i4;
                            long d = f73Var2.d(i4);
                            ArrayList a = vb3Var.a();
                            sparseArray2 = sparseArray3;
                            yi2VarArr = yi2VarArr2;
                            int i7 = 0;
                            while (i7 < tb3VarArr.length) {
                                try {
                                    tb3[] tb3VarArr2 = tb3VarArr;
                                    tb3VarArr2[i7] = tb3VarArr2[i7].a(d, (pg9) a.get(vb3Var.i.j(i7)));
                                    i7++;
                                    tb3VarArr = tb3VarArr2;
                                } catch (uh0 e) {
                                    e = e;
                                    vb3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    yi2VarArr2 = yi2VarArr;
                                }
                            }
                        } catch (uh0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            yi2VarArr = yi2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        yi2VarArr2 = yi2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    j73Var.H.z(j73Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                j73Var.N = f73Var2.b(i4).d;
                for (n64 n64Var : j73Var.J) {
                    Iterator it2 = j73Var.N.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            o64 o64Var = (o64) it2.next();
                            if (o64Var.a().equals(n64Var.e.a())) {
                                n64Var.b(o64Var, (f73Var2.d && i4 == f73Var2.l.size() + (-1)) ? z4 : false);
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
        fb8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        fb8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long T = mhc.T(mhc.E(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long T2 = mhc.T(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            fb8Var = b;
            if (i9 >= list.size()) {
                j = 0;
                break;
            }
            ea eaVar = (ea) list.get(i9);
            j = 0;
            List list2 = eaVar.c;
            int i10 = eaVar.b;
            boolean z6 = (i10 == i8 || i10 == 2) ? false : true;
            if ((!v || !z6) && !list2.isEmpty()) {
                p73 b3 = ((pg9) list2.get(0)).b();
                if (b3 == null || b3.g0(d3, T) == 0) {
                    break;
                } else {
                    T2 = Math.max(T2, b3.f(b3.l(d3, T)) + T2);
                }
            }
            i9++;
            i8 = 1;
            b = fb8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long T3 = mhc.T(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = T2;
                o73Var = this;
                j3 = j14;
                break;
            }
            ea eaVar2 = (ea) list3.get(i11);
            long j15 = T3;
            List list4 = eaVar2.c;
            int i12 = eaVar2.b;
            boolean z7 = (i12 == 1 || i12 == 2) ? false : true;
            if ((v2 && z7) || list4.isEmpty()) {
                j10 = T2;
            } else {
                p73 b4 = ((pg9) list4.get(0)).b();
                if (b4 == null) {
                    j3 = j15 + d2;
                    o73Var = this;
                    j2 = T2;
                    break;
                }
                long g0 = b4.g0(d2, T);
                if (g0 == j) {
                    o73Var = this;
                    j2 = T2;
                    j3 = j15;
                    break;
                } else {
                    j10 = T2;
                    long l = (b4.l(d2, T) + g0) - 1;
                    j14 = Math.min(j14, b4.j(l, d2) + b4.f(l) + j15);
                }
            }
            i11++;
            T3 = j15;
            T2 = j10;
        }
        if (o73Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                p73 b5 = ((pg9) ((ea) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.U()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = o73Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - mhc.T(j16));
                    long j17 = j3 - j4;
                    f73Var = o73Var.J;
                    if (f73Var.d) {
                        y1f.p(f73Var.a != -9223372036854775807L);
                        long T4 = (T - mhc.T(o73Var.J.a)) - j4;
                        cw6 cw6Var2 = o73Var.i().c;
                        long i0 = mhc.i0(T4);
                        j5 = -9223372036854775807L;
                        long j18 = cw6Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(i0, j18);
                        } else {
                            bw6 bw6Var = o73Var.J.j;
                            if (bw6Var != null) {
                                long j19 = bw6Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(i0, j19);
                                }
                            }
                            j8 = i0;
                        }
                        long i02 = mhc.i0(T4 - j17);
                        if (i02 < j && j8 > j) {
                            i02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = o73Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            i02 = Math.min(i02 + j20, i0);
                        }
                        long j21 = i02;
                        long j22 = cw6Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = mhc.j(j22, j21, i0);
                        } else {
                            bw6 bw6Var2 = o73Var.J.j;
                            if (bw6Var2 != null) {
                                long j23 = bw6Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = mhc.j(j23, j21, i0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            cw6Var = o73Var.S;
                        }
                        long j26 = cw6Var.a;
                        if (j26 == -9223372036854775807L) {
                            f73 f73Var3 = o73Var.J;
                            bw6 bw6Var3 = f73Var3.j;
                            if (bw6Var3 != null) {
                                long j27 = bw6Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = f73Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = o73Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = mhc.j(mhc.i0(T4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = cw6Var2.d;
                        if (f3 == -3.4028235E38f) {
                            bw6 bw6Var4 = o73Var.J.j;
                            f3 = bw6Var4 != null ? bw6Var4.d : -3.4028235E38f;
                        }
                        float f4 = cw6Var2.e;
                        if (f4 == -3.4028235E38f) {
                            bw6 bw6Var5 = o73Var.J.j;
                            f4 = bw6Var5 != null ? bw6Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            bw6 bw6Var6 = o73Var.J.j;
                            j9 = T4;
                            z3 = z8;
                            if (bw6Var6 == null || bw6Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                bw6 bw6Var7 = new bw6();
                                bw6Var7.a = j26;
                                bw6Var7.b = j24;
                                bw6Var7.c = j28;
                                bw6Var7.d = f3;
                                bw6Var7.e = f2;
                                o73Var.C(new cw6(bw6Var7));
                                long i03 = mhc.i0(j4) + o73Var.J.a;
                                long T5 = j9 - mhc.T(o73Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = T5 >= min ? min : T5;
                                j6 = i03;
                                fb8Var2 = fb8Var;
                            }
                        } else {
                            f = f4;
                            j9 = T4;
                            z3 = z8;
                        }
                        f2 = f;
                        bw6 bw6Var72 = new bw6();
                        bw6Var72.a = j26;
                        bw6Var72.b = j24;
                        bw6Var72.c = j28;
                        bw6Var72.d = f3;
                        bw6Var72.e = f2;
                        o73Var.C(new cw6(bw6Var72));
                        long i032 = mhc.i0(j4) + o73Var.J.a;
                        long T52 = j9 - mhc.T(o73Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (T52 >= min2) {
                        }
                        j6 = i032;
                        fb8Var2 = fb8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        fb8Var2 = fb8Var;
                        j7 = j;
                    }
                    long T6 = j4 - mhc.T(fb8Var2.b);
                    f73 f73Var4 = o73Var.J;
                    o73Var.n(new m73(f73Var4.a, j6, o73Var.N, o73Var.Q, T6, j17, j7, f73Var4, o73Var.i(), o73Var.J.d ? o73Var.u() : null));
                    if (o73Var.i) {
                        return;
                    }
                    o73Var.I.removeCallbacks(k73Var);
                    if (z3) {
                        Handler handler = o73Var.I;
                        f73 f73Var5 = o73Var.J;
                        long E = mhc.E(o73Var.N);
                        int size2 = f73Var5.l.size() - 1;
                        fb8 b6 = f73Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long T7 = mhc.T(j29);
                        long d4 = f73Var5.d(size2);
                        long T8 = mhc.T(E);
                        long T9 = mhc.T(f73Var5.a);
                        long T10 = mhc.T(f73Var5.e);
                        if (T10 == j5 || T10 >= 5000000) {
                            T10 = 5000000;
                        }
                        int i14 = 0;
                        while (i14 < list5.size()) {
                            List list6 = ((ea) list5.get(i14)).c;
                            if (list6.isEmpty()) {
                                i = i14;
                            } else {
                                i = i14;
                                p73 b7 = ((pg9) list6.get(0)).b();
                                if (b7 != null) {
                                    long v3 = (b7.v(d4, T8) + (T9 + T7)) - T8;
                                    if (v3 > j && (v3 < T10 - 100000 || (v3 > T10 && v3 < T10 + 100000))) {
                                        T10 = v3;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(k73Var, sye.b(T10, 1000L, RoundingMode.CEILING));
                    }
                    if (o73Var.K) {
                        o73Var.D();
                        return;
                    }
                    if (z) {
                        f73 f73Var6 = o73Var.J;
                        if (f73Var6.d) {
                            long j30 = f73Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                o73Var.I.postDelayed(o73Var.w, Math.max(j, (o73Var.L + j30) - SystemClock.elapsedRealtime()));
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
            f73Var = o73Var.J;
            if (f73Var.d) {
            }
            long T62 = j4 - mhc.T(fb8Var2.b);
            f73 f73Var42 = o73Var.J;
            o73Var.n(new m73(f73Var42.a, j6, o73Var.N, o73Var.Q, T62, j172, j7, f73Var42, o73Var.i(), o73Var.J.d ? o73Var.u() : null));
            if (o73Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        f73Var = o73Var.J;
        if (f73Var.d) {
        }
        long T622 = j4 - mhc.T(fb8Var2.b);
        f73 f73Var422 = o73Var.J;
        o73Var.n(new m73(f73Var422.a, j6, o73Var.N, o73Var.Q, T622, j1722, j7, f73Var422, o73Var.i(), o73Var.J.d ? o73Var.u() : null));
        if (o73Var.i) {
        }
    }
}
