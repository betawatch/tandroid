// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class aj5 extends sh0 {
    public final qc3 i;
    public final jcd j;
    public final vi7 k;
    public final xs3 l;
    public final iaf m;
    public final boolean n;
    public final boolean o;
    public final uc3 p;
    public final long q;
    public xu6 r;
    public w5c s;
    public dv6 t;

    static {
        ev6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public aj5(dv6 dv6Var, jcd jcdVar, qc3 qc3Var, vi7 vi7Var, xs3 xs3Var, iaf iafVar, uc3 uc3Var, long j, boolean z, int i) {
        this.t = dv6Var;
        this.r = dv6Var.c;
        this.j = jcdVar;
        this.i = qc3Var;
        this.k = vi7Var;
        this.l = xs3Var;
        this.m = iafVar;
        this.p = uc3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static ui5 u(kq5 kq5Var, long j) {
        ui5 ui5Var = null;
        for (int i = 0; i < kq5Var.size(); i++) {
            ui5 ui5Var2 = (ui5) kq5Var.get(i);
            if (ui5Var2.e > j) {
                break;
            }
            if (ui5Var2.x) {
                ui5Var = ui5Var2;
            }
        }
        return ui5Var;
    }

    @Override // sh0
    public final boolean a(dv6 dv6Var) {
        dv6 i = i();
        yu6 yu6Var = i.b;
        yu6Var.getClass();
        yu6 yu6Var2 = dv6Var.b;
        return yu6Var2 != null && yu6Var2.a.equals(yu6Var.a) && yu6Var2.e.equals(yu6Var.e) && Objects.equals(yu6Var2.c, yu6Var.c) && i.c.equals(dv6Var.c);
    }

    @Override // sh0
    public final vv6 c(s17 s17Var, oz6 oz6Var, long j) {
        kq b = b(s17Var);
        us3 us3Var = new us3(this.d.c, 0, s17Var);
        w5c w5cVar = this.s;
        ti8 ti8Var = this.g;
        ti8Var.getClass();
        return new qi5(this.i, this.p, this.j, w5cVar, this.l, us3Var, this.m, b, oz6Var, this.k, this.n, this.o ? 1 : 0, ti8Var);
    }

    @Override // sh0
    public final synchronized dv6 i() {
        return this.t;
    }

    @Override // sh0
    public final void k() {
        uc3 uc3Var = this.p;
        oz6 oz6Var = uc3Var.h;
        if (oz6Var != null) {
            oz6Var.g();
        }
        q08 q08Var = uc3Var.x;
        if (q08Var != null) {
            throw q08Var;
        }
        Uri uri = uc3Var.I;
        if (uri != null) {
            uc3Var.i(uri);
        }
    }

    @Override // sh0
    public final void m(w5c w5cVar) {
        this.s = w5cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ti8 ti8Var = this.g;
        ti8Var.getClass();
        xs3 xs3Var = this.l;
        xs3Var.w(myLooper, ti8Var);
        xs3Var.a();
        kq b = b(null);
        yu6 yu6Var = i().b;
        yu6Var.getClass();
        Uri uri = yu6Var.a;
        tb3 tb3Var = this.h;
        tb3Var.getClass();
        Handler q = ifc.q(null);
        uc3 uc3Var = this.p;
        uc3Var.n = q;
        uc3Var.f = b;
        uc3Var.r = this;
        uc3Var.s = tb3Var;
        Map map = Collections.EMPTY_MAP;
        kze.l(uri, "The uri must be set.");
        s08 s08Var = new s08(((n83) uc3Var.a.b).createDataSource(), new v83(uri, 1, null, map, 0L, -1L, null, 1), 4, uc3Var.b.v());
        kze.p(uc3Var.h == null);
        oz6 oz6Var = new oz6("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        uc3Var.h = oz6Var;
        oz6Var.t0(s08Var, uc3Var, uc3Var.c.v3(s08Var.c));
    }

    @Override // sh0
    public final void q() {
        uc3 uc3Var = this.p;
        HashMap hashMap = uc3Var.d;
        uc3Var.I = null;
        uc3Var.J = null;
        uc3Var.w = null;
        oi5 oi5Var = uc3Var.y;
        if (oi5Var != null) {
            oi5Var.f();
        }
        uc3Var.E = null;
        uc3Var.F = null;
        uc3Var.G = null;
        uc3Var.H = null;
        uc3Var.x = null;
        uc3Var.M = -9223372036854775807L;
        uc3Var.h.c0(null);
        uc3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((tc3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((sc3) it2.next()).c.c0(null);
            }
        }
        uc3Var.n.removeCallbacksAndMessages(null);
        uc3Var.n = null;
        uc3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // sh0
    public final synchronized void t(dv6 dv6Var) {
        this.t = dv6Var;
    }

    public final void v(zi5 zi5Var) {
        long j;
        apa apaVar;
        long j2;
        long j3;
        long j4;
        boolean z = zi5Var.p;
        boolean z2 = zi5Var.g;
        kq5 kq5Var = zi5Var.r;
        long j5 = zi5Var.u;
        long j6 = zi5Var.e;
        byte b = zi5Var.d;
        long j7 = zi5Var.h;
        long i0 = z ? ifc.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        uc3 uc3Var = this.p;
        uc3Var.w.getClass();
        iaf iafVar = new iaf((byte) 20);
        if (uc3Var.L) {
            yi5 yi5Var = zi5Var.v;
            long j9 = yi5Var.c;
            long j10 = yi5Var.d;
            long j11 = j7 - uc3Var.M;
            boolean z3 = zi5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = zi5Var.p ? ifc.T(ifc.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = ifc.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || zi5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * zi5Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = ifc.j(j2, T, j14);
            xu6 xu6Var = i().c;
            boolean z4 = false;
            boolean z5 = xu6Var.d == -3.4028235E38f && xu6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            wu6 a = this.r.a();
            a.a = ifc.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            xu6 xu6Var2 = new xu6(a);
            this.r = xu6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - ifc.T(xu6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                ui5 u = u(zi5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (kq5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    wi5 wi5Var = (wi5) kq5Var.get(ifc.d(kq5Var, Long.valueOf(j6), true));
                    ui5 u2 = u(wi5Var.y, j6);
                    j3 = u2 != null ? u2.e : wi5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && zi5Var.f) {
                z4 = true;
            }
            apaVar = new apa(j8, i0, j12, zi5Var.u, j11, j4, true, !z3, z4, iafVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || kq5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((wi5) kq5Var.get(ifc.d(kq5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = zi5Var.u;
            apaVar = new apa(j8, i0, j16, j16, 0L, j, true, false, true, iafVar, i(), null);
        }
        n(apaVar);
    }
}
