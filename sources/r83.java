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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class r83 extends ai0 {
    public final HashMap A;
    public cu5 B;
    public sh6 C;
    public final Uri D;
    public q93 E;
    public j37 F;
    public hbc G;
    public IOException H;
    public Handler I;
    public i83 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public yy6 R;
    public sy6 S;
    public final boolean i;
    public final o93 j;
    public final jj2 k;
    public final um7 l;
    public final au3 m;
    public final egf n;
    public final uga o;
    public final short p;
    public final int q;
    public final jq r;
    public final d68 s;
    public final fid t;
    public final Object u;
    public final SparseArray v;
    public final n83 w;
    public final n83 x;
    public final oo6 y;
    public final mg6 z;

    static {
        zy6.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [n83] */
    /* JADX WARN: Type inference failed for: r2v9, types: [n83] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public r83(yy6 yy6Var, o93 o93Var, d68 d68Var, jj2 jj2Var, um7 um7Var, au3 au3Var, egf egfVar, long j, long j2) {
        this.R = yy6Var;
        this.S = yy6Var.c;
        Uri uri = yy6Var.b.a;
        this.D = uri;
        this.J = null;
        this.j = o93Var;
        this.s = d68Var;
        this.k = jj2Var;
        this.m = au3Var;
        this.n = egfVar;
        this.p = (int) j;
        this.q = (int) j2;
        this.l = um7Var;
        this.o = new uga((byte) 3);
        final byte b = 0;
        this.i = false;
        this.r = b(null);
        this.u = new Object();
        this.B = cu5.u(new sh6(uri));
        this.A = new HashMap();
        this.v = new SparseArray();
        this.y = new oo6(this);
        this.P = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.t = new fid(this, (byte) 26);
        this.z = new xu9(this, (byte) 21);
        this.w = new Runnable(this) { // from class: n83
            public final /* synthetic */ r83 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                r83 r83Var = this.b;
                switch (b2) {
                    case 0:
                        r83Var.D();
                        break;
                    default:
                        try {
                            r83Var.z(false);
                            break;
                        } catch (Exception e) {
                            r83Var.H = new IOException(e);
                        }
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: n83
            public final /* synthetic */ r83 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                r83 r83Var = this.b;
                switch (b22) {
                    case 0:
                        r83Var.D();
                        break;
                    default:
                        try {
                            r83Var.z(false);
                            break;
                        } catch (Exception e) {
                            r83Var.H = new IOException(e);
                        }
                }
            }
        };
    }

    public static boolean v(pe8 pe8Var) {
        List list = pe8Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((ha) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(j5 j5Var, d68 d68Var) {
        q93 q93Var = this.E;
        Uri parse = Uri.parse(j5Var.c);
        Map map = Collections.EMPTY_MAP;
        p5f.l(parse, "The uri must be set.");
        this.F.y0(new e68(q93Var, new w93(parse, 1, null, map, 0L, -1L, null, 1), 5, d68Var), new o83(this), 1);
    }

    public final sh6 B() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.A;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getValue()).longValue() <= elapsedRealtime) {
                it.remove();
            }
        }
        sh6 sh6Var = this.C;
        if (sh6Var != null && !hashMap.containsKey(sh6Var.b)) {
            for (int i = 0; i < this.B.size(); i++) {
                sh6 sh6Var2 = (sh6) this.B.get(i);
                if (sh6Var2.b.equals(this.C.b)) {
                    this.C = sh6Var2;
                    return sh6Var2;
                }
            }
        }
        sh6 sh6Var3 = (sh6) this.B.get(0);
        sh6Var3.getClass();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            sh6 sh6Var4 = (sh6) this.B.get(i2);
            Long l = (Long) hashMap.get(sh6Var4.b);
            if (l == null) {
                this.C = sh6Var4;
                return sh6Var4;
            }
            if (l.longValue() < j) {
                j = l.longValue();
                sh6Var3 = sh6Var4;
            }
        }
        this.C = sh6Var3;
        return sh6Var3;
    }

    public final synchronized void C(sy6 sy6Var) {
        this.S = sy6Var;
    }

    public final void D() {
        sh6 B;
        this.I.removeCallbacks(this.w);
        if (this.F.X()) {
            return;
        }
        if (this.F.c0()) {
            this.K = true;
            return;
        }
        synchronized (this.u) {
            B = B();
        }
        Uri uri = B.a;
        this.K = false;
        Map map = Collections.EMPTY_MAP;
        p5f.l(uri, "The uri must be set.");
        e68 e68Var = new e68(this.E, new w93(uri, 1, null, map, 0L, -1L, null, 1), 4, this.s);
        fid fidVar = this.t;
        this.n.getClass();
        this.F.y0(e68Var, fidVar, 3);
    }

    @Override // ai0
    public final boolean a(yy6 yy6Var) {
        ty6 ty6Var = i().b;
        ty6Var.getClass();
        ty6 ty6Var2 = yy6Var.b;
        return ty6Var2 != null && ty6Var2.a.equals(ty6Var.a) && ty6Var2.e.equals(ty6Var.e) && Objects.equals(ty6Var2.c, ty6Var.c);
    }

    @Override // ai0
    public final qz6 c(n57 n57Var, j37 j37Var, long j) {
        int intValue = ((Integer) n57Var.a).intValue() - this.Q;
        jq b = b(n57Var);
        xt3 xt3Var = new xt3(this.d.c, 0, n57Var);
        int i = this.Q + intValue;
        i83 i83Var = this.J;
        hbc hbcVar = this.G;
        long j2 = this.N;
        jo8 jo8Var = this.g;
        jo8Var.getClass();
        m83 m83Var = new m83(i, i83Var, this.o, intValue, this.k, hbcVar, this.m, xt3Var, this.n, b, j2, this.z, j37Var, this.l, this.y, jo8Var);
        this.v.put(i, m83Var);
        return m83Var;
    }

    @Override // ai0
    public final synchronized yy6 i() {
        return this.R;
    }

    @Override // ai0
    public final void k() {
        this.z.f();
    }

    @Override // ai0
    public final void m(hbc hbcVar) {
        this.G = hbcVar;
        Looper myLooper = Looper.myLooper();
        jo8 jo8Var = this.g;
        jo8Var.getClass();
        au3 au3Var = this.m;
        au3Var.h(myLooper, jo8Var);
        au3Var.a();
        if (this.i) {
            z(false);
            return;
        }
        this.E = this.j.createDataSource();
        this.F = new j37("DashMediaSource");
        this.I = wkc.q(null);
        D();
    }

    @Override // ai0
    public final void o(qz6 qz6Var) {
        m83 m83Var = (m83) qz6Var;
        ho8 ho8Var = m83Var.y;
        ho8Var.r = true;
        ho8Var.d.removeCallbacksAndMessages(null);
        for (uj2 uj2Var : m83Var.I) {
            uj2Var.C(m83Var);
        }
        m83Var.H = null;
        this.v.remove(m83Var.a);
    }

    @Override // ai0
    public final void q() {
        this.K = false;
        this.E = null;
        j37 j37Var = this.F;
        if (j37Var != null) {
            j37Var.h0(null);
            this.F = null;
        }
        C(i().c);
        this.L = 0L;
        this.M = 0L;
        synchronized (this.u) {
            this.B = cu5.u(new sh6(this.D));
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
        uga ugaVar = this.o;
        ((HashMap) ugaVar.b).clear();
        ((HashMap) ugaVar.c).clear();
        ((HashMap) ugaVar.d).clear();
        this.m.release();
    }

    @Override // ai0
    public final synchronized void t(yy6 yy6Var) {
        this.R = yy6Var;
        this.S = yy6Var.c;
    }

    public final synchronized sy6 u() {
        return this.S;
    }

    public final void w() {
        boolean z;
        j37 j37Var = this.F;
        o83 o83Var = new o83(this);
        synchronized (crd.b) {
            z = crd.c;
        }
        if (z) {
            o83Var.a();
            return;
        }
        if (j37Var == null) {
            j37Var = new j37("SntpClient");
        }
        j37Var.y0(new dl5((byte) 26), new n19(o83Var, (byte) 14), 1);
    }

    public final void x(e68 e68Var, long j, long j2) {
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        mab mabVar = e68Var.d;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        this.n.getClass();
        this.r.o(eg6Var, e68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void y(IOException iOException) {
        ood.d("DashMediaSource", "Failed to resolve time offset.", iOException);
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
        pe8 pe8Var;
        long j;
        long j2;
        r83 r83Var;
        long j3;
        boolean z2;
        long j4;
        i83 i83Var;
        boolean z3;
        long j5;
        long j6;
        pe8 pe8Var2;
        long j7;
        int i;
        long j8;
        sy6 sy6Var;
        float f;
        long j9;
        float f2;
        long j10;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        SparseArray sparseArray2;
        uj2[] uj2VarArr;
        n83 n83Var = this.x;
        long j11 = this.q;
        SparseArray sparseArray3 = this.v;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int keyAt = sparseArray3.keyAt(i3);
            if (keyAt >= this.Q) {
                m83 m83Var = (m83) sparseArray3.valueAt(i3);
                i83 i83Var2 = this.J;
                int i4 = keyAt - this.Q;
                m83Var.L = i83Var2;
                m83Var.M = i4;
                ho8 ho8Var = m83Var.y;
                ho8Var.n = z5;
                ho8Var.f = i83Var2;
                Iterator it = ho8Var.e.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < ho8Var.f.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                uj2[] uj2VarArr2 = m83Var.I;
                if (uj2VarArr2 != null) {
                    int length = uj2VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        yc3 yc3Var = uj2VarArr2[i6].e;
                        wc3[] wc3VarArr = yc3Var.h;
                        try {
                            yc3Var.j = i83Var2;
                            yc3Var.k = i4;
                            long d = i83Var2.d(i4);
                            ArrayList a = yc3Var.a();
                            sparseArray2 = sparseArray3;
                            uj2VarArr = uj2VarArr2;
                            int i7 = 0;
                            while (i7 < wc3VarArr.length) {
                                try {
                                    wc3[] wc3VarArr2 = wc3VarArr;
                                    wc3VarArr2[i7] = wc3VarArr2[i7].a(d, (ak9) a.get(yc3Var.i.j(i7)));
                                    i7++;
                                    wc3VarArr = wc3VarArr2;
                                } catch (si0 e) {
                                    e = e;
                                    yc3Var.l = e;
                                    i6++;
                                    sparseArray3 = sparseArray2;
                                    uj2VarArr2 = uj2VarArr;
                                }
                            }
                        } catch (si0 e2) {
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
                    m83Var.H.o(m83Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                m83Var.N = i83Var2.b(i4).d;
                for (q74 q74Var : m83Var.J) {
                    Iterator it2 = m83Var.N.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            r74 r74Var = (r74) it2.next();
                            if (r74Var.a().equals(q74Var.e.a())) {
                                q74Var.b(r74Var, (i83Var2.d && i4 == i83Var2.l.size() + (-1)) ? z4 : false);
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
        pe8 b = this.J.b(0);
        int size = this.J.l.size() - 1;
        pe8 b2 = this.J.b(size);
        long d2 = this.J.d(size);
        long T = wkc.T(wkc.E(this.N));
        long d3 = this.J.d(0);
        long j12 = b.b;
        List list = b.c;
        long T2 = wkc.T(j12);
        boolean v = v(b);
        int i9 = 0;
        while (true) {
            pe8Var = b;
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
                s83 b3 = ((ak9) list2.get(0)).b();
                if (b3 == null || b3.Z(d3, T) == 0) {
                    break;
                } else {
                    T2 = Math.max(T2, b3.e(b3.r(d3, T)) + T2);
                }
            }
            i9++;
            i8 = 1;
            b = pe8Var;
        }
        long j13 = b2.b;
        List list3 = b2.c;
        long T3 = wkc.T(j13);
        boolean v2 = v(b2);
        long j14 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = T2;
                r83Var = this;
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
                s83 b4 = ((ak9) list4.get(0)).b();
                if (b4 == null) {
                    j3 = j15 + d2;
                    r83Var = this;
                    j2 = T2;
                    break;
                }
                long Z = b4.Z(d2, T);
                if (Z == j) {
                    r83Var = this;
                    j2 = T2;
                    j3 = j15;
                    break;
                } else {
                    j10 = T2;
                    long r = (b4.r(d2, T) + Z) - 1;
                    j14 = Math.min(j14, b4.j(r, d2) + b4.e(r) + j15);
                }
            }
            i11++;
            T3 = j15;
            T2 = j10;
        }
        if (r83Var.J.d) {
            for (int i13 = 0; i13 < list3.size(); i13++) {
                s83 b5 = ((ak9) ((ha) list3.get(i13)).c.get(0)).b();
                if (b5 != null && !b5.R()) {
                }
            }
            z2 = true;
            if (z2) {
                long j16 = r83Var.J.f;
                if (j16 != -9223372036854775807L) {
                    j4 = Math.max(j2, j3 - wkc.T(j16));
                    long j17 = j3 - j4;
                    i83Var = r83Var.J;
                    if (i83Var.d) {
                        p5f.p(i83Var.a != -9223372036854775807L);
                        long T4 = (T - wkc.T(r83Var.J.a)) - j4;
                        sy6 sy6Var2 = r83Var.i().c;
                        long i0 = wkc.i0(T4);
                        j5 = -9223372036854775807L;
                        long j18 = sy6Var2.c;
                        if (j18 != -9223372036854775807L) {
                            j8 = Math.min(i0, j18);
                        } else {
                            ry6 ry6Var = r83Var.J.j;
                            if (ry6Var != null) {
                                long j19 = ry6Var.c;
                                if (j19 != -9223372036854775807L) {
                                    j8 = Math.min(i0, j19);
                                }
                            }
                            j8 = i0;
                        }
                        long i02 = wkc.i0(T4 - j17);
                        if (i02 < j && j8 > j) {
                            i02 = j;
                        }
                        boolean z8 = z2;
                        long j20 = r83Var.J.c;
                        if (j20 != -9223372036854775807L) {
                            i02 = Math.min(i02 + j20, i0);
                        }
                        long j21 = i02;
                        long j22 = sy6Var2.b;
                        if (j22 != -9223372036854775807L) {
                            j21 = wkc.j(j22, j21, i0);
                        } else {
                            ry6 ry6Var2 = r83Var.J.j;
                            if (ry6Var2 != null) {
                                long j23 = ry6Var2.b;
                                if (j23 != -9223372036854775807L) {
                                    j21 = wkc.j(j23, j21, i0);
                                }
                            }
                        }
                        long j24 = j21;
                        long j25 = j24 > j8 ? j24 : j8;
                        synchronized (this) {
                            sy6Var = r83Var.S;
                        }
                        long j26 = sy6Var.a;
                        if (j26 == -9223372036854775807L) {
                            i83 i83Var3 = r83Var.J;
                            ry6 ry6Var3 = i83Var3.j;
                            if (ry6Var3 != null) {
                                long j27 = ry6Var3.a;
                                if (j27 != -9223372036854775807L) {
                                    j26 = j27;
                                }
                            }
                            j26 = i83Var3.g;
                            if (j26 == -9223372036854775807L) {
                                j26 = r83Var.p;
                            }
                        }
                        if (j26 < j24) {
                            j26 = j24;
                        }
                        if (j26 > j25) {
                            j26 = wkc.j(wkc.i0(T4 - Math.min(j11, j17 / 2)), j24, j25);
                        }
                        long j28 = j25;
                        float f3 = sy6Var2.d;
                        if (f3 == -3.4028235E38f) {
                            ry6 ry6Var4 = r83Var.J.j;
                            f3 = ry6Var4 != null ? ry6Var4.d : -3.4028235E38f;
                        }
                        float f4 = sy6Var2.e;
                        if (f4 == -3.4028235E38f) {
                            ry6 ry6Var5 = r83Var.J.j;
                            f4 = ry6Var5 != null ? ry6Var5.e : -3.4028235E38f;
                        }
                        if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                            f = f4;
                            ry6 ry6Var6 = r83Var.J.j;
                            j9 = T4;
                            z3 = z8;
                            if (ry6Var6 == null || ry6Var6.a == -9223372036854775807L) {
                                f3 = 1.0f;
                                f2 = 1.0f;
                                ry6 ry6Var7 = new ry6();
                                ry6Var7.a = j26;
                                ry6Var7.b = j24;
                                ry6Var7.c = j28;
                                ry6Var7.d = f3;
                                ry6Var7.e = f2;
                                r83Var.C(new sy6(ry6Var7));
                                long i03 = wkc.i0(j4) + r83Var.J.a;
                                long T5 = j9 - wkc.T(r83Var.u().a);
                                long min = Math.min(j11, j17 / 2);
                                j7 = T5 >= min ? min : T5;
                                j6 = i03;
                                pe8Var2 = pe8Var;
                            }
                        } else {
                            f = f4;
                            j9 = T4;
                            z3 = z8;
                        }
                        f2 = f;
                        ry6 ry6Var72 = new ry6();
                        ry6Var72.a = j26;
                        ry6Var72.b = j24;
                        ry6Var72.c = j28;
                        ry6Var72.d = f3;
                        ry6Var72.e = f2;
                        r83Var.C(new sy6(ry6Var72));
                        long i032 = wkc.i0(j4) + r83Var.J.a;
                        long T52 = j9 - wkc.T(r83Var.u().a);
                        long min2 = Math.min(j11, j17 / 2);
                        if (T52 >= min2) {
                        }
                        j6 = i032;
                        pe8Var2 = pe8Var;
                    } else {
                        z3 = z2;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        pe8Var2 = pe8Var;
                        j7 = j;
                    }
                    long T6 = j4 - wkc.T(pe8Var2.b);
                    i83 i83Var4 = r83Var.J;
                    r83Var.n(new p83(i83Var4.a, j6, r83Var.N, r83Var.Q, T6, j17, j7, i83Var4, r83Var.i(), r83Var.J.d ? r83Var.u() : null));
                    if (r83Var.i) {
                        return;
                    }
                    r83Var.I.removeCallbacks(n83Var);
                    if (z3) {
                        Handler handler = r83Var.I;
                        i83 i83Var5 = r83Var.J;
                        long E = wkc.E(r83Var.N);
                        int size2 = i83Var5.l.size() - 1;
                        pe8 b6 = i83Var5.b(size2);
                        long j29 = b6.b;
                        List list5 = b6.c;
                        long T7 = wkc.T(j29);
                        long d4 = i83Var5.d(size2);
                        long T8 = wkc.T(E);
                        long T9 = wkc.T(i83Var5.a);
                        long T10 = wkc.T(i83Var5.e);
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
                                s83 b7 = ((ak9) list6.get(0)).b();
                                if (b7 != null) {
                                    long u = (b7.u(d4, T8) + (T9 + T7)) - T8;
                                    if (u > j && (u < T10 - 100000 || (u > T10 && u < T10 + 100000))) {
                                        T10 = u;
                                    }
                                }
                            }
                            i14 = i + 1;
                        }
                        handler.postDelayed(n83Var, f2f.b(T10, 1000L, RoundingMode.CEILING));
                    }
                    if (r83Var.K) {
                        r83Var.D();
                        return;
                    }
                    if (z) {
                        i83 i83Var6 = r83Var.J;
                        if (i83Var6.d) {
                            long j30 = i83Var6.e;
                            if (j30 != j5) {
                                if (j30 == j) {
                                    j30 = 5000;
                                }
                                r83Var.I.postDelayed(r83Var.w, Math.max(j, (r83Var.L + j30) - SystemClock.elapsedRealtime()));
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
            i83Var = r83Var.J;
            if (i83Var.d) {
            }
            long T62 = j4 - wkc.T(pe8Var2.b);
            i83 i83Var42 = r83Var.J;
            r83Var.n(new p83(i83Var42.a, j6, r83Var.N, r83Var.Q, T62, j172, j7, i83Var42, r83Var.i(), r83Var.J.d ? r83Var.u() : null));
            if (r83Var.i) {
            }
        }
        z2 = false;
        if (z2) {
        }
        j4 = j2;
        long j1722 = j3 - j4;
        i83Var = r83Var.J;
        if (i83Var.d) {
        }
        long T622 = j4 - wkc.T(pe8Var2.b);
        i83 i83Var422 = r83Var.J;
        r83Var.n(new p83(i83Var422.a, j6, r83Var.N, r83Var.Q, T622, j1722, j7, i83Var422, r83Var.i(), r83Var.J.d ? r83Var.u() : null));
        if (r83Var.i) {
        }
    }
}
