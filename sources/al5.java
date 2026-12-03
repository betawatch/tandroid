// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class al5 extends ph0 {
    public final hd3 i;
    public final uu2 j;
    public final wk7 k;
    public final qt3 l;
    public final qdf m;
    public final boolean n;
    public final boolean o;
    public final ld3 p;
    public final long q;
    public vw6 r;
    public s8c s;
    public bx6 t;

    static {
        cx6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public al5(bx6 bx6Var, uu2 uu2Var, hd3 hd3Var, wk7 wk7Var, qt3 qt3Var, qdf qdfVar, ld3 ld3Var, long j, boolean z, int i) {
        this.t = bx6Var;
        this.r = bx6Var.c;
        this.j = uu2Var;
        this.i = hd3Var;
        this.k = wk7Var;
        this.l = qt3Var;
        this.m = qdfVar;
        this.p = ld3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static uk5 u(is5 is5Var, long j) {
        uk5 uk5Var = null;
        for (int i = 0; i < is5Var.size(); i++) {
            uk5 uk5Var2 = (uk5) is5Var.get(i);
            if (uk5Var2.e > j) {
                break;
            }
            if (uk5Var2.x) {
                uk5Var = uk5Var2;
            }
        }
        return uk5Var;
    }

    @Override // ph0
    public final boolean a(bx6 bx6Var) {
        bx6 i = i();
        ww6 ww6Var = i.b;
        ww6Var.getClass();
        ww6 ww6Var2 = bx6Var.b;
        return ww6Var2 != null && ww6Var2.a.equals(ww6Var.a) && ww6Var2.e.equals(ww6Var.e) && Objects.equals(ww6Var2.c, ww6Var.c) && i.c.equals(bx6Var.c);
    }

    @Override // ph0
    public final tx6 c(r37 r37Var, n17 n17Var, long j) {
        wp b = b(r37Var);
        nt3 nt3Var = new nt3(this.d.c, 0, r37Var);
        s8c s8cVar = this.s;
        nl8 nl8Var = this.g;
        nl8Var.getClass();
        return new qk5(this.i, this.p, this.j, s8cVar, this.l, nt3Var, this.m, b, n17Var, this.k, this.n, this.o ? 1 : 0, nl8Var);
    }

    @Override // ph0
    public final synchronized bx6 i() {
        return this.t;
    }

    @Override // ph0
    public final void k() {
        ld3 ld3Var = this.p;
        n17 n17Var = ld3Var.h;
        if (n17Var != null) {
            n17Var.g();
        }
        f38 f38Var = ld3Var.x;
        if (f38Var != null) {
            throw f38Var;
        }
        Uri uri = ld3Var.I;
        if (uri != null) {
            ld3Var.i(uri);
        }
    }

    @Override // ph0
    public final void m(s8c s8cVar) {
        this.s = s8cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        nl8 nl8Var = this.g;
        nl8Var.getClass();
        qt3 qt3Var = this.l;
        qt3Var.s(myLooper, nl8Var);
        qt3Var.a();
        wp b = b(null);
        ww6 ww6Var = i().b;
        ww6Var.getClass();
        Uri uri = ww6Var.a;
        kc3 kc3Var = this.h;
        kc3Var.getClass();
        Handler q = gic.q(null);
        ld3 ld3Var = this.p;
        ld3Var.n = q;
        ld3Var.f = b;
        ld3Var.r = this;
        ld3Var.s = kc3Var;
        Map map = Collections.EMPTY_MAP;
        v2f.l(uri, "The uri must be set.");
        h38 h38Var = new h38(((e93) ld3Var.a.a).createDataSource(), new m93(uri, 1, null, map, 0L, -1L, null, 1), 4, ld3Var.b.q());
        v2f.p(ld3Var.h == null);
        n17 n17Var = new n17("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        ld3Var.h = n17Var;
        n17Var.y0(h38Var, ld3Var, ld3Var.c.v3(h38Var.c));
    }

    @Override // ph0
    public final void q() {
        ld3 ld3Var = this.p;
        HashMap hashMap = ld3Var.d;
        ld3Var.I = null;
        ld3Var.J = null;
        ld3Var.w = null;
        ok5 ok5Var = ld3Var.y;
        if (ok5Var != null) {
            ok5Var.f();
        }
        ld3Var.E = null;
        ld3Var.F = null;
        ld3Var.G = null;
        ld3Var.H = null;
        ld3Var.x = null;
        ld3Var.M = -9223372036854775807L;
        ld3Var.h.h0(null);
        ld3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((kd3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((jd3) it2.next()).c.h0(null);
            }
        }
        ld3Var.n.removeCallbacksAndMessages(null);
        ld3Var.n = null;
        ld3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // ph0
    public final synchronized void t(bx6 bx6Var) {
        this.t = bx6Var;
    }

    public final void v(zk5 zk5Var) {
        long j;
        vra vraVar;
        long j2;
        long j3;
        long j4;
        boolean z = zk5Var.p;
        boolean z2 = zk5Var.g;
        is5 is5Var = zk5Var.r;
        long j5 = zk5Var.u;
        long j6 = zk5Var.e;
        byte b = zk5Var.d;
        long j7 = zk5Var.h;
        long i0 = z ? gic.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        ld3 ld3Var = this.p;
        ld3Var.w.getClass();
        qdf qdfVar = new qdf((byte) 20);
        if (ld3Var.L) {
            yk5 yk5Var = zk5Var.v;
            long j9 = yk5Var.c;
            long j10 = yk5Var.d;
            long j11 = j7 - ld3Var.M;
            boolean z3 = zk5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = zk5Var.p ? gic.T(gic.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = gic.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || zk5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * zk5Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = gic.j(j2, T, j14);
            vw6 vw6Var = i().c;
            boolean z4 = false;
            boolean z5 = vw6Var.d == -3.4028235E38f && vw6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            uw6 a = this.r.a();
            a.a = gic.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            vw6 vw6Var2 = new vw6(a);
            this.r = vw6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - gic.T(vw6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                uk5 u = u(zk5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (is5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    wk5 wk5Var = (wk5) is5Var.get(gic.d(is5Var, Long.valueOf(j6), true));
                    uk5 u2 = u(wk5Var.y, j6);
                    j3 = u2 != null ? u2.e : wk5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && zk5Var.f) {
                z4 = true;
            }
            vraVar = new vra(j8, i0, j12, zk5Var.u, j11, j4, true, !z3, z4, qdfVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || is5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((wk5) is5Var.get(gic.d(is5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = zk5Var.u;
            vraVar = new vra(j8, i0, j16, j16, 0L, j, true, false, true, qdfVar, i(), null);
        }
        n(vraVar);
    }
}
