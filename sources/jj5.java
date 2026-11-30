// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jj5 extends rg0 {
    public final ub3 i;
    public final pdd j;
    public final cj7 k;
    public final cs3 l;
    public final obf m;
    public final boolean n;
    public final boolean o;
    public final yb3 p;
    public final long q;
    public fv6 r;
    public t6c s;
    public lv6 t;

    static {
        mv6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public jj5(lv6 lv6Var, pdd pddVar, ub3 ub3Var, cj7 cj7Var, cs3 cs3Var, obf obfVar, yb3 yb3Var, long j, boolean z, int i) {
        this.t = lv6Var;
        this.r = lv6Var.c;
        this.j = pddVar;
        this.i = ub3Var;
        this.k = cj7Var;
        this.l = cs3Var;
        this.m = obfVar;
        this.p = yb3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static dj5 u(sq5 sq5Var, long j) {
        dj5 dj5Var = null;
        for (int i = 0; i < sq5Var.size(); i++) {
            dj5 dj5Var2 = (dj5) sq5Var.get(i);
            if (dj5Var2.e > j) {
                break;
            }
            if (dj5Var2.x) {
                dj5Var = dj5Var2;
            }
        }
        return dj5Var;
    }

    @Override // rg0
    public final boolean a(lv6 lv6Var) {
        lv6 i = i();
        gv6 gv6Var = i.b;
        gv6Var.getClass();
        gv6 gv6Var2 = lv6Var.b;
        return gv6Var2 != null && gv6Var2.a.equals(gv6Var.a) && gv6Var2.e.equals(gv6Var.e) && Objects.equals(gv6Var2.c, gv6Var.c) && i.c.equals(lv6Var.c);
    }

    @Override // rg0
    public final ew6 c(a27 a27Var, wz6 wz6Var, long j) {
        kp b = b(a27Var);
        zr3 zr3Var = new zr3(this.d.c, 0, a27Var);
        t6c t6cVar = this.s;
        sj8 sj8Var = this.g;
        sj8Var.getClass();
        return new zi5(this.i, this.p, this.j, t6cVar, this.l, zr3Var, this.m, b, wz6Var, this.k, this.n, this.o ? 1 : 0, sj8Var);
    }

    @Override // rg0
    public final synchronized lv6 i() {
        return this.t;
    }

    @Override // rg0
    public final void k() {
        yb3 yb3Var = this.p;
        wz6 wz6Var = yb3Var.h;
        if (wz6Var != null) {
            wz6Var.g();
        }
        l18 l18Var = yb3Var.x;
        if (l18Var != null) {
            throw l18Var;
        }
        Uri uri = yb3Var.I;
        if (uri != null) {
            yb3Var.i(uri);
        }
    }

    @Override // rg0
    public final void m(t6c t6cVar) {
        this.s = t6cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        sj8 sj8Var = this.g;
        sj8Var.getClass();
        cs3 cs3Var = this.l;
        cs3Var.s(myLooper, sj8Var);
        cs3Var.a();
        kp b = b(null);
        gv6 gv6Var = i().b;
        gv6Var.getClass();
        Uri uri = gv6Var.a;
        xa3 xa3Var = this.h;
        xa3Var.getClass();
        Handler q = egc.q(null);
        yb3 yb3Var = this.p;
        yb3Var.n = q;
        yb3Var.f = b;
        yb3Var.r = this;
        yb3Var.s = xa3Var;
        Map map = Collections.EMPTY_MAP;
        u0f.l(uri, "The uri must be set.");
        n18 n18Var = new n18(((r73) yb3Var.a.b).createDataSource(), new z73(uri, 1, null, map, 0L, -1L, null, 1), 4, yb3Var.b.c());
        u0f.p(yb3Var.h == null);
        wz6 wz6Var = new wz6("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        yb3Var.h = wz6Var;
        wz6Var.t0(n18Var, yb3Var, yb3Var.c.v3(n18Var.c));
    }

    @Override // rg0
    public final void q() {
        yb3 yb3Var = this.p;
        HashMap hashMap = yb3Var.d;
        yb3Var.I = null;
        yb3Var.J = null;
        yb3Var.w = null;
        xi5 xi5Var = yb3Var.y;
        if (xi5Var != null) {
            xi5Var.f();
        }
        yb3Var.E = null;
        yb3Var.F = null;
        yb3Var.G = null;
        yb3Var.H = null;
        yb3Var.x = null;
        yb3Var.M = -9223372036854775807L;
        yb3Var.h.c0(null);
        yb3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((xb3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((wb3) it2.next()).c.c0(null);
            }
        }
        yb3Var.n.removeCallbacksAndMessages(null);
        yb3Var.n = null;
        yb3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // rg0
    public final synchronized void t(lv6 lv6Var) {
        this.t = lv6Var;
    }

    public final void v(ij5 ij5Var) {
        long j;
        zpa zpaVar;
        long j2;
        long j3;
        long j4;
        boolean z = ij5Var.p;
        boolean z2 = ij5Var.g;
        sq5 sq5Var = ij5Var.r;
        long j5 = ij5Var.u;
        long j6 = ij5Var.e;
        byte b = ij5Var.d;
        long j7 = ij5Var.h;
        long i0 = z ? egc.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        yb3 yb3Var = this.p;
        yb3Var.w.getClass();
        obf obfVar = new obf((byte) 20);
        if (yb3Var.L) {
            hj5 hj5Var = ij5Var.v;
            long j9 = hj5Var.c;
            long j10 = hj5Var.d;
            long j11 = j7 - yb3Var.M;
            boolean z3 = ij5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = ij5Var.p ? egc.T(egc.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = egc.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || ij5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * ij5Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = egc.j(j2, T, j14);
            fv6 fv6Var = i().c;
            boolean z4 = false;
            boolean z5 = fv6Var.d == -3.4028235E38f && fv6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            ev6 a = this.r.a();
            a.a = egc.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            fv6 fv6Var2 = new fv6(a);
            this.r = fv6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - egc.T(fv6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                dj5 u = u(ij5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (sq5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    fj5 fj5Var = (fj5) sq5Var.get(egc.d(sq5Var, Long.valueOf(j6), true));
                    dj5 u2 = u(fj5Var.y, j6);
                    j3 = u2 != null ? u2.e : fj5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && ij5Var.f) {
                z4 = true;
            }
            zpaVar = new zpa(j8, i0, j12, ij5Var.u, j11, j4, true, !z3, z4, obfVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || sq5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((fj5) sq5Var.get(egc.d(sq5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = ij5Var.u;
            zpaVar = new zpa(j8, i0, j16, j16, 0L, j, true, false, true, obfVar, i(), null);
        }
        n(zpaVar);
    }
}
