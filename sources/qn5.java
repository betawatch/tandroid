// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qn5 extends bi0 {
    public final ee3 i;
    public final yi9 j;
    public final in7 k;
    public final pu3 l;
    public final aif m;
    public final boolean n;
    public final boolean o;
    public final ie3 p;
    public final long q;
    public fz6 r;
    public ddc s;
    public lz6 t;

    static {
        mz6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qn5(lz6 lz6Var, yi9 yi9Var, ee3 ee3Var, in7 in7Var, pu3 pu3Var, aif aifVar, ie3 ie3Var, long j, boolean z, int i) {
        this.t = lz6Var;
        this.r = lz6Var.c;
        this.j = yi9Var;
        this.i = ee3Var;
        this.k = in7Var;
        this.l = pu3Var;
        this.m = aifVar;
        this.p = ie3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static kn5 u(zu5 zu5Var, long j) {
        kn5 kn5Var = null;
        for (int i = 0; i < zu5Var.size(); i++) {
            kn5 kn5Var2 = (kn5) zu5Var.get(i);
            if (kn5Var2.e > j) {
                break;
            }
            if (kn5Var2.x) {
                kn5Var = kn5Var2;
            }
        }
        return kn5Var;
    }

    @Override // bi0
    public final boolean a(lz6 lz6Var) {
        lz6 i = i();
        gz6 gz6Var = i.b;
        gz6Var.getClass();
        gz6 gz6Var2 = lz6Var.b;
        return gz6Var2 != null && gz6Var2.a.equals(gz6Var.a) && gz6Var2.e.equals(gz6Var.e) && Objects.equals(gz6Var2.c, gz6Var.c) && i.c.equals(lz6Var.c);
    }

    @Override // bi0
    public final d07 c(a67 a67Var, w37 w37Var, long j) {
        kq b = b(a67Var);
        mu3 mu3Var = new mu3(this.d.c, 0, a67Var);
        ddc ddcVar = this.s;
        dp8 dp8Var = this.g;
        dp8Var.getClass();
        return new gn5(this.i, this.p, this.j, ddcVar, this.l, mu3Var, this.m, b, w37Var, this.k, this.n, this.o ? 1 : 0, dp8Var);
    }

    @Override // bi0
    public final synchronized lz6 i() {
        return this.t;
    }

    @Override // bi0
    public final void k() {
        ie3 ie3Var = this.p;
        w37 w37Var = ie3Var.h;
        if (w37Var != null) {
            w37Var.b();
        }
        w68 w68Var = ie3Var.x;
        if (w68Var != null) {
            throw w68Var;
        }
        Uri uri = ie3Var.I;
        if (uri != null) {
            ie3Var.j(uri);
        }
    }

    @Override // bi0
    public final void m(ddc ddcVar) {
        this.s = ddcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        dp8 dp8Var = this.g;
        dp8Var.getClass();
        pu3 pu3Var = this.l;
        pu3Var.n(myLooper, dp8Var);
        pu3Var.a();
        kq b = b(null);
        gz6 gz6Var = i().b;
        gz6Var.getClass();
        Uri uri = gz6Var.a;
        gd3 gd3Var = this.h;
        gd3Var.getClass();
        Handler q = pmc.q(null);
        ie3 ie3Var = this.p;
        ie3Var.n = q;
        ie3Var.f = b;
        ie3Var.r = this;
        ie3Var.s = gd3Var;
        Map map = Collections.EMPTY_MAP;
        m7f.l(uri, "The uri must be set.");
        y68 y68Var = new y68(((aa3) ie3Var.a.a).createDataSource(), new ia3(uri, 1, null, map, 0L, -1L, null, 1), 4, ie3Var.b.c());
        m7f.p(ie3Var.h == null);
        w37 w37Var = new w37("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        ie3Var.h = w37Var;
        w37Var.s0(y68Var, ie3Var, ie3Var.c.v3(y68Var.c));
    }

    @Override // bi0
    public final void q() {
        ie3 ie3Var = this.p;
        HashMap hashMap = ie3Var.d;
        ie3Var.I = null;
        ie3Var.J = null;
        ie3Var.w = null;
        en5 en5Var = ie3Var.y;
        if (en5Var != null) {
            en5Var.f();
        }
        ie3Var.E = null;
        ie3Var.F = null;
        ie3Var.G = null;
        ie3Var.H = null;
        ie3Var.x = null;
        ie3Var.M = -9223372036854775807L;
        ie3Var.h.d0(null);
        ie3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((he3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((ge3) it2.next()).c.d0(null);
            }
        }
        ie3Var.n.removeCallbacksAndMessages(null);
        ie3Var.n = null;
        ie3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // bi0
    public final synchronized void t(lz6 lz6Var) {
        this.t = lz6Var;
    }

    public final void v(pn5 pn5Var) {
        long j;
        yva yvaVar;
        long j2;
        long j3;
        long j4;
        boolean z = pn5Var.p;
        boolean z2 = pn5Var.g;
        zu5 zu5Var = pn5Var.r;
        long j5 = pn5Var.u;
        long j6 = pn5Var.e;
        byte b = pn5Var.d;
        long j7 = pn5Var.h;
        long i0 = z ? pmc.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        ie3 ie3Var = this.p;
        ie3Var.w.getClass();
        aif aifVar = new aif((byte) 20);
        if (ie3Var.L) {
            on5 on5Var = pn5Var.v;
            long j9 = on5Var.c;
            long j10 = on5Var.d;
            long j11 = j7 - ie3Var.M;
            boolean z3 = pn5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = pn5Var.p ? pmc.T(pmc.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = pmc.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || pn5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * pn5Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = pmc.j(j2, T, j14);
            fz6 fz6Var = i().c;
            boolean z4 = false;
            boolean z5 = fz6Var.d == -3.4028235E38f && fz6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            ez6 a = this.r.a();
            a.a = pmc.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            fz6 fz6Var2 = new fz6(a);
            this.r = fz6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - pmc.T(fz6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                kn5 u = u(pn5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (zu5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    mn5 mn5Var = (mn5) zu5Var.get(pmc.d(zu5Var, Long.valueOf(j6), true));
                    kn5 u2 = u(mn5Var.y, j6);
                    j3 = u2 != null ? u2.e : mn5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && pn5Var.f) {
                z4 = true;
            }
            yvaVar = new yva(j8, i0, j12, pn5Var.u, j11, j4, true, !z3, z4, aifVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || zu5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((mn5) zu5Var.get(pmc.d(zu5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = pn5Var.u;
            yvaVar = new yva(j8, i0, j16, j16, 0L, j, true, false, true, aifVar, i(), null);
        }
        n(yvaVar);
    }
}
