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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class r63 extends rg0 {
    public final HashMap A;
    public op5 B;
    public ad6 C;
    public final Uri D;
    public q73 E;
    public vy6 F;
    public m5c G;
    public IOException H;
    public Handler I;
    public i63 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public ju6 R;
    public du6 S;
    public final boolean i;
    public final o73 j;
    public final uy6 k;
    public final zh7 l;
    public final zr3 m;
    public final w9f n;
    public final hba o;
    public final short p;
    public final int q;
    public final kp r;
    public final f08 s;
    public final wj6 t;
    public final Object u;
    public final SparseArray v;
    public final n63 w;
    public final n63 x;
    public final t05 y;
    public final vb6 z;

    static {
        ku6.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [n63] */
    /* JADX WARN: Type inference failed for: r2v9, types: [n63] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public r63(ju6 ju6Var, o73 o73Var, f08 f08Var, uy6 uy6Var, zh7 zh7Var, zr3 zr3Var, w9f w9fVar, long j, long j2) {
        this.R = ju6Var;
        this.S = ju6Var.c;
        Uri uri = ju6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = o73Var;
        this.s = f08Var;
        this.k = uy6Var;
        this.m = zr3Var;
        this.n = w9fVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = zh7Var;
        this.o = new hba((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = op5.u(new ad6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new t05(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new wj6(this, (byte) 23);
        this.z = new wbd(this, (byte) 25);
        this.w = new Runnable(this) { // from class: n63
            public final /* synthetic */ r63 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                r63 r63Var = this.b;
                switch (b2) {
                    case 0:
                        r63Var.D();
                        break;
                    default:
                        try {
                            r63Var.z(false);
                            break;
                        } catch (Exception e) {
                            r63Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: n63
            public final /* synthetic */ r63 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                r63 r63Var = this.b;
                switch (b22) {
                    case 0:
                        r63Var.D();
                        break;
                    default:
                        try {
                            r63Var.z(false);
                            break;
                        } catch (Exception e) {
                            r63Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(t88 t88Var) {
        List list = t88Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ea) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(j5 j5Var, f08 f08Var) {
        q73 q73Var = this.E;
        Uri parse = Uri.parse(j5Var.c);
        Map map = Collections.EMPTY_MAP;
        yye.l(parse, "The uri must be set.");
        this.F.w0(new g08(q73Var, new w73(parse, 1, null, map, 0L, -1L, null, 1), 5, f08Var), new o63(this), 1);
    }

    public final ad6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        ad6 ad6Var = this.C;
        if (ad6Var != null && !hashMap.containsKey(ad6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                ad6 ad6Var2 = (ad6) this.B.get(i);
                if (ad6Var2.b.equals(this.C.b)) {
                    this.C = ad6Var2;
                    return ad6Var2;
                }
            }
        }
        ad6 ad6Var3 = (ad6) this.B.get(0);
        ad6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            ad6 ad6Var4 = (ad6) this.B.get(i2);
            Long l = (Long) hashMap.get(ad6Var4.b);
            if (l == null) {
                this.C = ad6Var4;
                return ad6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                ad6Var3 = ad6Var4;
            }
        }
        this.C = ad6Var3;
        return ad6Var3;
    }

    public final synchronized void C(du6 du6Var) {
        this.S = du6Var;
    }

    public final void D() {
        ad6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.U()) {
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
        yye.l(uri, "The uri must be set.");
        g08 g08Var = new g08(this.E, new w73(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        wj6 wj6Var = this.t;
        this.n.getClass();
        this.F.w0(g08Var, wj6Var, 3);
    }

    @Override // rg0
    public final boolean a(ju6 ju6Var) {
        eu6 eu6Var = i().b;
        eu6Var.getClass();
        eu6 eu6Var2 = ju6Var.b;
        return eu6Var2 != null && eu6Var2.a.equals(eu6Var.a) && eu6Var2.e.equals(eu6Var.e) && Objects.equals(eu6Var2.c, eu6Var.c);
    }

    @Override // rg0
    public final bv6 c(z07 z07Var, vy6 vy6Var, long j) {
        int intValue = ((Integer) z07Var.a).intValue() - this.Q;
        kp b = b(z07Var);
        wr3 wr3Var = new wr3(this.d.c, 0, z07Var);
        int i = this.Q + intValue;
        i63 i63Var = this.J;
        m5c m5cVar = this.G;
        long j2 = this.N;
        ki8 ki8Var = this.g;
        ki8Var.getClass();
        m63 m63Var = new m63(i, i63Var, this.o, intValue, this.k, m5cVar, this.m, wr3Var, this.n, b, j2, this.z, vy6Var, this.l, this.y, ki8Var);
        this.v.put(i, m63Var);
        return m63Var;
    }

    @Override // rg0
    public final synchronized ju6 i() {
        return this.R;
    }

    @Override // rg0
    public final void k() {
        this.z.g();
    }

    @Override // rg0
    public final void m(m5c m5cVar) {
        this.G = m5cVar;
        Looper myLooper = Looper.myLooper();
        ki8 ki8Var = this.g;
        ki8Var.getClass();
        zr3 zr3Var = this.m;
        zr3Var.w(myLooper, ki8Var);
        zr3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new vy6("DashMediaSource");
        this.I = xec.q(null);
        D();
    }

    @Override // rg0
    public final void o(bv6 bv6Var) {
        m63 m63Var = (m63) bv6Var;
        ii8 ii8Var = m63Var.y;
        ii8Var.r = true;
        ii8Var.d.removeCallbacksAndMessages(null);
        for (ei2 ei2Var : m63Var.I) {
            ei2Var.C(m63Var);
        }
        m63Var.H = null;
        this.v.remove(m63Var.a);
    }

    @Override // rg0
    public final void q() {
        this.K = false;
        this.E = null;
        vy6 vy6Var = this.F;
        if (vy6Var != null) {
            vy6Var.g0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = op5.u(new ad6(this.D));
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
        hba hbaVar = this.o;
        ((HashMap) hbaVar.a).clear();
        ((HashMap) hbaVar.b).clear();
        ((HashMap) hbaVar.c).clear();
        this.m.release();
    }

    @Override // rg0
    public final synchronized void t(ju6 ju6Var) {
        this.R = ju6Var;
        this.S = ju6Var.c;
    }

    public final synchronized du6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        vy6 vy6Var = this.F;
        o63 o63Var = new o63(this);
        synchronized (okd.b) {
            z = okd.c;
        }
        if (z) {
            o63Var.a();
            return;
        }
        if (vy6Var == null) {
            vy6Var = new vy6("SntpClient");
        }
        vy6Var.w0(new og5((byte) 26), new t29(o63Var, (byte) 11), 1);
    }

    public final void x(g08 g08Var, long j, long j2) {
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        p4b p4bVar = g08Var.d;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        this.n.getClass();
        this.r.o(nb6Var, g08Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        bid.d("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        t88 t88Var;
        long j;
        long j2;
        r63 r63Var;
        long j3;
        boolean z2;
        long j4;
        i63 i63Var;
        boolean z3;
        long j5;
        long j6;
        t88 t88Var2;
        long j7;
        int i;
        long j8;
        du6 du6Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        ei2[] ei2VarArr;
        n63 n63Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                m63 m63Var = (m63) sparseArray3.valueAt(i3);
                i63 i63Var2 = this.J;
                int i4 = keyAt - this.Q;
                m63Var.L = i63Var2;
                m63Var.M = i4;
                ii8 ii8Var = m63Var.y;
                ii8Var.n = z5;
                ii8Var.f = i63Var2;
                Iterator it = ii8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < ii8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                ei2[] ei2VarArr2 = m63Var.I;
                if (ei2VarArr2 != null) {
                    int length = ei2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        ya3 ya3Var = ei2VarArr2[i6].e;
                        wa3[] wa3VarArr = ya3Var.h;
                        try {
                            ya3Var.j = i63Var2;
                            ya3Var.k = i4;
                            long d = i63Var2.d(i4);
                            ArrayList a = ya3Var.a();
                            sparseArray2 = sparseArray3;
                            ei2VarArr = ei2VarArr2;
                            int i7 = 0;
                            while (i7 < wa3VarArr.length) {
                                try {
                                    wa3[] wa3VarArr2 = wa3VarArr;
                                    wa3VarArr2[i7] = wa3VarArr2[i7].a(d, (ee9) a.get(ya3Var.i.j(i7)));
                                    i7++;
                                    wa3VarArr = wa3VarArr2;
                                } catch (kh0 e) {
                                    e = e;
                                    ya3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    ei2VarArr2 = ei2VarArr;
                                }
                            }
                        } catch (kh0 e2) {
                            e = e2;
                            sparseArray2 = sparseArray3;
                            ei2VarArr = ei2VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        ei2VarArr2 = ei2VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    m63Var.H.f(m63Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                m63Var.N = i63Var2.b(i4).d;
                for (q54 q54Var : m63Var.J) {
                    Iterator it2 = m63Var.N.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            r54 r54Var = (r54) it2.next();
                            if (r54Var.a().equals(q54Var.e.a())) {
                                q54Var.b(r54Var, (i63Var2.d && i4 == i63Var2.l.size() + (-1)) ? z4 : false);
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
        t88 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        t88 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long T = xec.T(xec.E(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long T2 = xec.T(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            t88Var = b;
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
                s63 b3 = ((ee9) list2.get(0)).b();
                if (b3 == null || b3.a0(d3, T) == 0) {
                    break;
                } else {
                    T2 = Math.max(T2, b3.f(b3.r(d3, T)) + T2);
                }
            }
            i9++;
            i8 = 1;
            b = t88Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long T3 = xec.T(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = T2;
                r63Var = this;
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
                s63 b4 = ((ee9) list4.get(0)).b();
                if (b4 == null) {
                    j3 = j15 + d2;
                    r63Var = this;
                    j2 = T2;
                    break;
                }
                long a0 = b4.a0(d2, T);
                if (a0 == j) {
                    r63Var = this;
                    j2 = T2;
                    j3 = j15;
                    break;
                } else {
                    j10 = T2;
                    long r = (b4.r(d2, T) + a0) - 1;
                    j14 = Math.min(j14, b4.j(r, d2) + b4.f(r) + j15);
                }
            }
            i11++;
            T3 = j15;
            T2 = j10;
        }
        if (r63Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                s63 b5 = ((ee9) ((ea) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.R()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = r63Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - xec.T(j16));
                    long j17 = j3 - j4;
                    i63Var = r63Var.J;
                    if (i63Var.d) {
                        yye.p(i63Var.a != -9223372036854775807L);
                        long T4 = (T - xec.T(r63Var.J.a)) - j4;
                        du6 du6Var2 = r63Var.i().c;
                        long i0 = xec.i0(T4);
                        j5 = -9223372036854775807L;
                        long j18 = du6Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(i0, j18);
                        } else {
                            cu6 cu6Var = r63Var.J.j;
                            if (cu6Var != null) {
                                long j19 = cu6Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(i0, j19);
                                }
                            }
                            j8 = i0;
                        }
                        long i02 = xec.i0(T4 - j17);
                        if (i02 < j && j8 > j) {
                            i02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = r63Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            i02 = Math.min(i02 + j20, i0);
                        }
                        long j21 = i02;
                        long j22 = du6Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = xec.j(j22, j21, i0);
                        } else {
                            cu6 cu6Var2 = r63Var.J.j;
                            if (cu6Var2 != null) {
                                long j23 = cu6Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = xec.j(j23, j21, i0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            du6Var = r63Var.S;
                        }
                        long j26 = du6Var.a;
                        if (j26 == -9223372036854775807L) {
                            i63 i63Var3 = r63Var.J;
                            cu6 cu6Var3 = i63Var3.j;
                            if (cu6Var3 != null) {
                                long j27 = cu6Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = i63Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = r63Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = xec.j(xec.i0(T4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = du6Var2.d;
                        if (f3 == -3.4028235E38f) {
                            cu6 cu6Var4 = r63Var.J.j;
                            f3 = cu6Var4 != null ? cu6Var4.d : -3.4028235E38f;
                        }
                        float f4 = du6Var2.e;
                        if (f4 == -3.4028235E38f) {
                            cu6 cu6Var5 = r63Var.J.j;
                            f4 = cu6Var5 != null ? cu6Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            cu6 cu6Var6 = r63Var.J.j;
                            j9 = T4;
                            z3 = z8;
                            if (cu6Var6 == null || cu6Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                cu6 cu6Var7 = new cu6();
                                cu6Var7.a = j26;
                                cu6Var7.b = j24;
                                cu6Var7.c = j28;
                                cu6Var7.d = f3;
                                cu6Var7.e = f2;
                                r63Var.C(new du6(cu6Var7));
                                long i03 = xec.i0(j4) + r63Var.J.a;
                                long T5 = j9 - xec.T(r63Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = T5 >= min ? min : T5;
                                j6 = i03;
                                t88Var2 = t88Var;
                            }
                        } else {
                            f = f4;
                            j9 = T4;
                            z3 = z8;
                        }
                        f2 = f;
                        cu6 cu6Var72 = new cu6();
                        cu6Var72.a = j26;
                        cu6Var72.b = j24;
                        cu6Var72.c = j28;
                        cu6Var72.d = f3;
                        cu6Var72.e = f2;
                        r63Var.C(new du6(cu6Var72));
                        long i032 = xec.i0(j4) + r63Var.J.a;
                        long T52 = j9 - xec.T(r63Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (T52 >= min2) {
                        }
                        j6 = i032;
                        t88Var2 = t88Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        t88Var2 = t88Var;
                        j7 = j;
                    }
                    long T6 = j4 - xec.T(t88Var2.b);
                    i63 i63Var4 = r63Var.J;
                    r63Var.n(new p63(i63Var4.a, j6, r63Var.N, r63Var.Q, T6, j17, j7, i63Var4, r63Var.i(), r63Var.J.d ? r63Var.u() : null));
                    if (r63Var.i) {
                        return;
                    }
                    r63Var.I.removeCallbacks(n63Var);
                    if (z3) {
                        Handler handler = r63Var.I;
                        i63 i63Var5 = r63Var.J;
                        long E = xec.E(r63Var.N);
                        int size2 = i63Var5.l.size() - 1;
                        t88 b6 = i63Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long T7 = xec.T(j29);
                        long d4 = i63Var5.d(size2);
                        long T8 = xec.T(E);
                        long T9 = xec.T(i63Var5.a);
                        long T10 = xec.T(i63Var5.e);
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
                                s63 b7 = ((ee9) list6.get(0)).b();
                                if (b7 != null) {
                                    long v3 = (b7.v(d4, T8) + (T9 + T7)) - T8;
                                    if (v3 > j && (v3 < T10 - 100000 || (v3 > T10 && v3 < T10 + 100000))) {
                                        T10 = v3;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(n63Var, nve.b(T10, 1000L, RoundingMode.CEILING));
                    }
                    if (r63Var.K) {
                        r63Var.D();
                        return;
                    }
                    if (z) {
                        i63 i63Var6 = r63Var.J;
                        if (i63Var6.d) {
                            long j30 = i63Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                r63Var.I.postDelayed(r63Var.w, Math.max(j, (r63Var.L + j30) - SystemClock.elapsedRealtime()));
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
            i63Var = r63Var.J;
            if (i63Var.d) {
            }
            long T62 = j4 - xec.T(t88Var2.b);
            i63 i63Var42 = r63Var.J;
            r63Var.n(new p63(i63Var42.a, j6, r63Var.N, r63Var.Q, T62, j172, j7, i63Var42, r63Var.i(), r63Var.J.d ? r63Var.u() : null));
            if (r63Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        i63Var = r63Var.J;
        if (i63Var.d) {
        }
        long T622 = j4 - xec.T(t88Var2.b);
        i63 i63Var422 = r63Var.J;
        r63Var.n(new p63(i63Var422.a, j6, r63Var.N, r63Var.Q, T622, j1722, j7, i63Var422, r63Var.i(), r63Var.J.d ? r63Var.u() : null));
        if (r63Var.i) {
        }
    }
}
