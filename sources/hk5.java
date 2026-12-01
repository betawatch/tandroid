// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hk5 extends ch0 {
    public final oc3 i;
    public final m25 j;
    public final dk7 k;
    public final xs3 l;
    public final qcf m;
    public final boolean n;
    public final boolean o;
    public final sc3 p;
    public final long q;
    public dw6 r;
    public y7c s;
    public jw6 t;

    static {
        kw6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hk5(jw6 jw6Var, m25 m25Var, oc3 oc3Var, dk7 dk7Var, xs3 xs3Var, qcf qcfVar, sc3 sc3Var, long j, boolean z, int i) {
        this.t = jw6Var;
        this.r = jw6Var.c;
        this.j = m25Var;
        this.i = oc3Var;
        this.k = dk7Var;
        this.l = xs3Var;
        this.m = qcfVar;
        this.p = sc3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static bk5 u(pr5 pr5Var, long j) {
        bk5 bk5Var = null;
        for (int i = 0; i < pr5Var.size(); i++) {
            bk5 bk5Var2 = (bk5) pr5Var.get(i);
            if (bk5Var2.e > j) {
                break;
            }
            if (bk5Var2.x) {
                bk5Var = bk5Var2;
            }
        }
        return bk5Var;
    }

    @Override // ch0
    public final boolean a(jw6 jw6Var) {
        jw6 i = i();
        ew6 ew6Var = i.b;
        ew6Var.getClass();
        ew6 ew6Var2 = jw6Var.b;
        return ew6Var2 != null && ew6Var2.a.equals(ew6Var.a) && ew6Var2.e.equals(ew6Var.e) && Objects.equals(ew6Var2.c, ew6Var.c) && i.c.equals(jw6Var.c);
    }

    @Override // ch0
    public final cx6 c(z27 z27Var, v07 v07Var, long j) {
        jp b = b(z27Var);
        us3 us3Var = new us3(this.d.c, 0, z27Var);
        y7c y7cVar = this.s;
        wk8 wk8Var = this.g;
        wk8Var.getClass();
        return new xj5(this.i, this.p, this.j, y7cVar, this.l, us3Var, this.m, b, v07Var, this.k, this.n, this.o ? 1 : 0, wk8Var);
    }

    @Override // ch0
    public final synchronized jw6 i() {
        return this.t;
    }

    @Override // ch0
    public final void k() {
        sc3 sc3Var = this.p;
        v07 v07Var = sc3Var.h;
        if (v07Var != null) {
            v07Var.g();
        }
        p28 p28Var = sc3Var.x;
        if (p28Var != null) {
            throw p28Var;
        }
        Uri uri = sc3Var.I;
        if (uri != null) {
            sc3Var.i(uri);
        }
    }

    @Override // ch0
    public final void m(y7c y7cVar) {
        this.s = y7cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        wk8 wk8Var = this.g;
        wk8Var.getClass();
        xs3 xs3Var = this.l;
        xs3Var.w(myLooper, wk8Var);
        xs3Var.a();
        jp b = b(null);
        ew6 ew6Var = i().b;
        ew6Var.getClass();
        Uri uri = ew6Var.a;
        rb3 rb3Var = this.h;
        rb3Var.getClass();
        Handler q = jhc.q(null);
        sc3 sc3Var = this.p;
        sc3Var.n = q;
        sc3Var.f = b;
        sc3Var.r = this;
        sc3Var.s = rb3Var;
        Map map = Collections.EMPTY_MAP;
        x1f.l(uri, "The uri must be set.");
        r28 r28Var = new r28(((l83) sc3Var.a.a).createDataSource(), new t83(uri, 1, null, map, 0L, -1L, null, 1), 4, sc3Var.b.f());
        x1f.p(sc3Var.h == null);
        v07 v07Var = new v07("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        sc3Var.h = v07Var;
        v07Var.x0(r28Var, sc3Var, sc3Var.c.v3(r28Var.c));
    }

    @Override // ch0
    public final void q() {
        sc3 sc3Var = this.p;
        HashMap hashMap = sc3Var.d;
        sc3Var.I = null;
        sc3Var.J = null;
        sc3Var.w = null;
        vj5 vj5Var = sc3Var.y;
        if (vj5Var != null) {
            vj5Var.f();
        }
        sc3Var.E = null;
        sc3Var.F = null;
        sc3Var.G = null;
        sc3Var.H = null;
        sc3Var.x = null;
        sc3Var.M = -9223372036854775807L;
        sc3Var.h.g0(null);
        sc3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((rc3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((qc3) it2.next()).c.g0(null);
            }
        }
        sc3Var.n.removeCallbacksAndMessages(null);
        sc3Var.n = null;
        sc3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // ch0
    public final synchronized void t(jw6 jw6Var) {
        this.t = jw6Var;
    }

    public final void v(gk5 gk5Var) {
        long j;
        fra fraVar;
        long j2;
        long j3;
        long j4;
        boolean z = gk5Var.p;
        boolean z2 = gk5Var.g;
        pr5 pr5Var = gk5Var.r;
        long j5 = gk5Var.u;
        long j6 = gk5Var.e;
        byte b = gk5Var.d;
        long j7 = gk5Var.h;
        long i0 = z ? jhc.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        sc3 sc3Var = this.p;
        sc3Var.w.getClass();
        qcf qcfVar = new qcf((byte) 20);
        if (sc3Var.L) {
            fk5 fk5Var = gk5Var.v;
            long j9 = fk5Var.c;
            long j10 = fk5Var.d;
            long j11 = j7 - sc3Var.M;
            boolean z3 = gk5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = gk5Var.p ? jhc.T(jhc.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = jhc.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || gk5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * gk5Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = jhc.j(j2, T, j14);
            dw6 dw6Var = i().c;
            boolean z4 = false;
            boolean z5 = dw6Var.d == -3.4028235E38f && dw6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            cw6 a = this.r.a();
            a.a = jhc.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            dw6 dw6Var2 = new dw6(a);
            this.r = dw6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - jhc.T(dw6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                bk5 u = u(gk5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (pr5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    dk5 dk5Var = (dk5) pr5Var.get(jhc.d(pr5Var, Long.valueOf(j6), true));
                    bk5 u2 = u(dk5Var.y, j6);
                    j3 = u2 != null ? u2.e : dk5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && gk5Var.f) {
                z4 = true;
            }
            fraVar = new fra(j8, i0, j12, gk5Var.u, j11, j4, true, !z3, z4, qcfVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || pr5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((dk5) pr5Var.get(jhc.d(pr5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = gk5Var.u;
            fraVar = new fra(j8, i0, j16, j16, 0L, j, true, false, true, qcfVar, i(), null);
        }
        n(fraVar);
    }
}
