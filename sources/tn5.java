// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tn5 extends ri0 {
    public final zd3 i;
    public final yd3 j;
    public final gn7 k;
    public final ev3 l;
    public final k4i m;
    public final boolean n;
    public final boolean o;
    public final ee3 p;
    public final long q;
    public hz6 r;
    public yxe s;
    public nz6 t;

    static {
        oz6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tn5(nz6 nz6Var, yd3 yd3Var, zd3 zd3Var, gn7 gn7Var, ev3 ev3Var, k4i k4iVar, ee3 ee3Var, long j, boolean z, int i) {
        this.t = nz6Var;
        this.r = nz6Var.c;
        this.j = yd3Var;
        this.i = zd3Var;
        this.k = gn7Var;
        this.l = ev3Var;
        this.m = k4iVar;
        this.p = ee3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static nn5 u(dv5 dv5Var, long j) {
        nn5 nn5Var = null;
        for (int i = 0; i < dv5Var.size(); i++) {
            nn5 nn5Var2 = (nn5) dv5Var.get(i);
            if (nn5Var2.e > j) {
                break;
            }
            if (nn5Var2.x) {
                nn5Var = nn5Var2;
            }
        }
        return nn5Var;
    }

    @Override // ri0
    public final boolean a(nz6 nz6Var) {
        nz6 i = i();
        iz6 iz6Var = i.b;
        iz6Var.getClass();
        iz6 iz6Var2 = nz6Var.b;
        return iz6Var2 != null && iz6Var2.a.equals(iz6Var.a) && iz6Var2.e.equals(iz6Var.e) && Objects.equals(iz6Var2.c, iz6Var.c) && i.c.equals(nz6Var.c);
    }

    @Override // ri0
    public final f07 c(a67 a67Var, bl2 bl2Var, long j) {
        wq b = b(a67Var);
        bv3 bv3Var = new bv3(this.d.c, 0, a67Var);
        yxe yxeVar = this.s;
        uo8 uo8Var = this.g;
        uo8Var.getClass();
        return new jn5(this.i, this.p, this.j, yxeVar, this.l, bv3Var, this.m, b, bl2Var, this.k, this.n, this.o ? 1 : 0, uo8Var);
    }

    @Override // ri0
    public final synchronized nz6 i() {
        return this.t;
    }

    @Override // ri0
    public final void k() {
        ee3 ee3Var = this.p;
        w37 w37Var = ee3Var.h;
        if (w37Var != null) {
            w37Var.e();
        }
        c78 c78Var = ee3Var.x;
        if (c78Var != null) {
            throw c78Var;
        }
        Uri uri = ee3Var.L;
        if (uri != null) {
            ee3Var.j(uri);
        }
    }

    @Override // ri0
    public final void m(yxe yxeVar) {
        this.s = yxeVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        uo8 uo8Var = this.g;
        uo8Var.getClass();
        ev3 ev3Var = this.l;
        ev3Var.o(myLooper, uo8Var);
        ev3Var.a();
        wq b = b(null);
        iz6 iz6Var = i().b;
        iz6Var.getClass();
        Uri uri = iz6Var.a;
        tc3 tc3Var = this.h;
        tc3Var.getClass();
        Handler r = t7f.r(null);
        ee3 ee3Var = this.p;
        ee3Var.n = r;
        ee3Var.f = b;
        ee3Var.r = this;
        ee3Var.s = tc3Var;
        Map map = Collections.EMPTY_MAP;
        evh.l(uri, "The uri must be set.");
        e78 e78Var = new e78(((f93) ee3Var.a.b).createDataSource(), new n93(uri, 1, null, map, 0L, -1L, null, 1), 4, ee3Var.b.c());
        evh.q(ee3Var.h == null);
        w37 w37Var = new w37("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        ee3Var.h = w37Var;
        w37Var.q0(e78Var, ee3Var, ee3Var.c.f(e78Var.c));
    }

    @Override // ri0
    public final void q() {
        ee3 ee3Var = this.p;
        HashMap hashMap = ee3Var.d;
        ee3Var.L = null;
        ee3Var.M = null;
        ee3Var.w = null;
        hn5 hn5Var = ee3Var.y;
        if (hn5Var != null) {
            hn5Var.f();
        }
        ee3Var.H = null;
        ee3Var.I = null;
        ee3Var.J = null;
        ee3Var.K = null;
        ee3Var.x = null;
        ee3Var.P = -9223372036854775807L;
        ee3Var.h.Y(null);
        ee3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((de3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((ce3) it2.next()).c.Y(null);
            }
        }
        ee3Var.n.removeCallbacksAndMessages(null);
        ee3Var.n = null;
        ee3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // ri0
    public final synchronized void t(nz6 nz6Var) {
        this.t = nz6Var;
    }

    public final void v(sn5 sn5Var) {
        long j;
        kua kuaVar;
        long j2;
        long j3;
        long j4;
        boolean z = sn5Var.p;
        boolean z2 = sn5Var.g;
        dv5 dv5Var = sn5Var.r;
        long j5 = sn5Var.u;
        long j6 = sn5Var.e;
        byte b = sn5Var.d;
        long j7 = sn5Var.h;
        long n0 = z ? t7f.n0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? n0 : -9223372036854775807L;
        ee3 ee3Var = this.p;
        ee3Var.w.getClass();
        egi egiVar = new egi((byte) 21);
        if (ee3Var.O) {
            rn5 rn5Var = sn5Var.v;
            long j9 = rn5Var.c;
            long j10 = rn5Var.d;
            long j11 = j7 - ee3Var.P;
            boolean z3 = sn5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long X = sn5Var.p ? t7f.X(t7f.G(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = t7f.X(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || sn5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * sn5Var.m : j10) + X;
            }
            long j14 = j5 + X;
            long k = t7f.k(j2, X, j14);
            hz6 hz6Var = i().c;
            boolean z4 = false;
            boolean z5 = hz6Var.d == -3.4028235E38f && hz6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            gz6 a = this.r.a();
            a.a = t7f.n0(k);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            hz6 hz6Var2 = new hz6(a);
            this.r = hz6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - t7f.X(hz6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                nn5 u = u(sn5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (dv5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    pn5 pn5Var = (pn5) dv5Var.get(t7f.d(dv5Var, Long.valueOf(j6), true));
                    nn5 u2 = u(pn5Var.y, j6);
                    j3 = u2 != null ? u2.e : pn5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && sn5Var.f) {
                z4 = true;
            }
            kuaVar = new kua(j8, n0, j12, sn5Var.u, j11, j4, true, !z3, z4, egiVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || dv5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((pn5) dv5Var.get(t7f.d(dv5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j15 = sn5Var.u;
            kuaVar = new kua(j8, n0, j15, j15, 0L, j, true, false, true, egiVar, i(), null);
        }
        n(kuaVar);
    }
}
