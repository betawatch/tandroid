// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class sn5 extends bi0 {
    public final ee3 i;
    public final aj9 j;
    public final kn7 k;
    public final pu3 l;
    public final cif m;
    public final boolean n;
    public final boolean o;
    public final ie3 p;
    public final long q;
    public hz6 r;
    public fdc s;
    public nz6 t;

    static {
        oz6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public sn5(nz6 nz6Var, aj9 aj9Var, ee3 ee3Var, kn7 kn7Var, pu3 pu3Var, cif cifVar, ie3 ie3Var, long j, boolean z, int i) {
        this.t = nz6Var;
        this.r = nz6Var.c;
        this.j = aj9Var;
        this.i = ee3Var;
        this.k = kn7Var;
        this.l = pu3Var;
        this.m = cifVar;
        this.p = ie3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static mn5 u(bv5 bv5Var, long j) {
        mn5 mn5Var = null;
        for (int i = 0; i < bv5Var.size(); i++) {
            mn5 mn5Var2 = (mn5) bv5Var.get(i);
            if (mn5Var2.e > j) {
                break;
            }
            if (mn5Var2.x) {
                mn5Var = mn5Var2;
            }
        }
        return mn5Var;
    }

    @Override // bi0
    public final boolean a(nz6 nz6Var) {
        nz6 i = i();
        iz6 iz6Var = i.b;
        iz6Var.getClass();
        iz6 iz6Var2 = nz6Var.b;
        return iz6Var2 != null && iz6Var2.a.equals(iz6Var.a) && iz6Var2.e.equals(iz6Var.e) && Objects.equals(iz6Var2.c, iz6Var.c) && i.c.equals(nz6Var.c);
    }

    @Override // bi0
    public final f07 c(c67 c67Var, y37 y37Var, long j) {
        kq b = b(c67Var);
        mu3 mu3Var = new mu3(this.d.c, 0, c67Var);
        fdc fdcVar = this.s;
        fp8 fp8Var = this.g;
        fp8Var.getClass();
        return new in5(this.i, this.p, this.j, fdcVar, this.l, mu3Var, this.m, b, y37Var, this.k, this.n, this.o ? 1 : 0, fp8Var);
    }

    @Override // bi0
    public final synchronized nz6 i() {
        return this.t;
    }

    @Override // bi0
    public final void k() {
        ie3 ie3Var = this.p;
        y37 y37Var = ie3Var.h;
        if (y37Var != null) {
            y37Var.b();
        }
        y68 y68Var = ie3Var.x;
        if (y68Var != null) {
            throw y68Var;
        }
        Uri uri = ie3Var.I;
        if (uri != null) {
            ie3Var.j(uri);
        }
    }

    @Override // bi0
    public final void m(fdc fdcVar) {
        this.s = fdcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        fp8 fp8Var = this.g;
        fp8Var.getClass();
        pu3 pu3Var = this.l;
        pu3Var.n(myLooper, fp8Var);
        pu3Var.a();
        kq b = b(null);
        iz6 iz6Var = i().b;
        iz6Var.getClass();
        Uri uri = iz6Var.a;
        gd3 gd3Var = this.h;
        gd3Var.getClass();
        Handler q = smc.q(null);
        ie3 ie3Var = this.p;
        ie3Var.n = q;
        ie3Var.f = b;
        ie3Var.r = this;
        ie3Var.s = gd3Var;
        Map map = Collections.EMPTY_MAP;
        o7f.l(uri, "The uri must be set.");
        a78 a78Var = new a78(((aa3) ie3Var.a.a).createDataSource(), new ia3(uri, 1, null, map, 0L, -1L, null, 1), 4, ie3Var.b.c());
        o7f.p(ie3Var.h == null);
        y37 y37Var = new y37("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        ie3Var.h = y37Var;
        y37Var.s0(a78Var, ie3Var, ie3Var.c.v3(a78Var.c));
    }

    @Override // bi0
    public final void q() {
        ie3 ie3Var = this.p;
        HashMap hashMap = ie3Var.d;
        ie3Var.I = null;
        ie3Var.J = null;
        ie3Var.w = null;
        gn5 gn5Var = ie3Var.y;
        if (gn5Var != null) {
            gn5Var.f();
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
    public final synchronized void t(nz6 nz6Var) {
        this.t = nz6Var;
    }

    public final void v(rn5 rn5Var) {
        long j;
        awa awaVar;
        long j2;
        long j3;
        long j4;
        boolean z = rn5Var.p;
        boolean z2 = rn5Var.g;
        bv5 bv5Var = rn5Var.r;
        long j5 = rn5Var.u;
        long j6 = rn5Var.e;
        byte b = rn5Var.d;
        long j7 = rn5Var.h;
        long i0 = z ? smc.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        ie3 ie3Var = this.p;
        ie3Var.w.getClass();
        cif cifVar = new cif((byte) 20);
        if (ie3Var.L) {
            qn5 qn5Var = rn5Var.v;
            long j9 = qn5Var.c;
            long j10 = qn5Var.d;
            long j11 = j7 - ie3Var.M;
            boolean z3 = rn5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = rn5Var.p ? smc.T(smc.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = smc.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || rn5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * rn5Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = smc.j(j2, T, j14);
            hz6 hz6Var = i().c;
            boolean z4 = false;
            boolean z5 = hz6Var.d == -3.4028235E38f && hz6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            gz6 a = this.r.a();
            a.a = smc.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            hz6 hz6Var2 = new hz6(a);
            this.r = hz6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - smc.T(hz6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                mn5 u = u(rn5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (bv5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    on5 on5Var = (on5) bv5Var.get(smc.d(bv5Var, Long.valueOf(j6), true));
                    mn5 u2 = u(on5Var.y, j6);
                    j3 = u2 != null ? u2.e : on5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && rn5Var.f) {
                z4 = true;
            }
            awaVar = new awa(j8, i0, j12, rn5Var.u, j11, j4, true, !z3, z4, cifVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || bv5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((on5) bv5Var.get(smc.d(bv5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = rn5Var.u;
            awaVar = new awa(j8, i0, j16, j16, 0L, j, true, false, true, cifVar, i(), null);
        }
        n(awaVar);
    }
}
