// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pn5 extends bi0 {
    public final ee3 i;
    public final xi9 j;
    public final hn7 k;
    public final ou3 l;
    public final yhf m;
    public final boolean n;
    public final boolean o;
    public final ie3 p;
    public final long q;
    public ez6 r;
    public bdc s;
    public kz6 t;

    static {
        lz6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public pn5(kz6 kz6Var, xi9 xi9Var, ee3 ee3Var, hn7 hn7Var, ou3 ou3Var, yhf yhfVar, ie3 ie3Var, long j, boolean z, int i) {
        this.t = kz6Var;
        this.r = kz6Var.c;
        this.j = xi9Var;
        this.i = ee3Var;
        this.k = hn7Var;
        this.l = ou3Var;
        this.m = yhfVar;
        this.p = ie3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static jn5 u(yu5 yu5Var, long j) {
        jn5 jn5Var = null;
        for (int i = 0; i < yu5Var.size(); i++) {
            jn5 jn5Var2 = (jn5) yu5Var.get(i);
            if (jn5Var2.e > j) {
                break;
            }
            if (jn5Var2.x) {
                jn5Var = jn5Var2;
            }
        }
        return jn5Var;
    }

    @Override // bi0
    public final boolean a(kz6 kz6Var) {
        kz6 i = i();
        fz6 fz6Var = i.b;
        fz6Var.getClass();
        fz6 fz6Var2 = kz6Var.b;
        return fz6Var2 != null && fz6Var2.a.equals(fz6Var.a) && fz6Var2.e.equals(fz6Var.e) && Objects.equals(fz6Var2.c, fz6Var.c) && i.c.equals(kz6Var.c);
    }

    @Override // bi0
    public final c07 c(z57 z57Var, v37 v37Var, long j) {
        kq b = b(z57Var);
        lu3 lu3Var = new lu3(this.d.c, 0, z57Var);
        bdc bdcVar = this.s;
        cp8 cp8Var = this.g;
        cp8Var.getClass();
        return new fn5(this.i, this.p, this.j, bdcVar, this.l, lu3Var, this.m, b, v37Var, this.k, this.n, this.o ? 1 : 0, cp8Var);
    }

    @Override // bi0
    public final synchronized kz6 i() {
        return this.t;
    }

    @Override // bi0
    public final void k() {
        ie3 ie3Var = this.p;
        v37 v37Var = ie3Var.h;
        if (v37Var != null) {
            v37Var.b();
        }
        v68 v68Var = ie3Var.x;
        if (v68Var != null) {
            throw v68Var;
        }
        Uri uri = ie3Var.I;
        if (uri != null) {
            ie3Var.j(uri);
        }
    }

    @Override // bi0
    public final void m(bdc bdcVar) {
        this.s = bdcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        cp8 cp8Var = this.g;
        cp8Var.getClass();
        ou3 ou3Var = this.l;
        ou3Var.n(myLooper, cp8Var);
        ou3Var.a();
        kq b = b(null);
        fz6 fz6Var = i().b;
        fz6Var.getClass();
        Uri uri = fz6Var.a;
        gd3 gd3Var = this.h;
        gd3Var.getClass();
        Handler q = nmc.q(null);
        ie3 ie3Var = this.p;
        ie3Var.n = q;
        ie3Var.f = b;
        ie3Var.r = this;
        ie3Var.s = gd3Var;
        Map map = Collections.EMPTY_MAP;
        k7f.l(uri, "The uri must be set.");
        x68 x68Var = new x68(((aa3) ie3Var.a.a).createDataSource(), new ia3(uri, 1, null, map, 0L, -1L, null, 1), 4, ie3Var.b.c());
        k7f.p(ie3Var.h == null);
        v37 v37Var = new v37("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        ie3Var.h = v37Var;
        v37Var.s0(x68Var, ie3Var, ie3Var.c.v3(x68Var.c));
    }

    @Override // bi0
    public final void q() {
        ie3 ie3Var = this.p;
        HashMap hashMap = ie3Var.d;
        ie3Var.I = null;
        ie3Var.J = null;
        ie3Var.w = null;
        dn5 dn5Var = ie3Var.y;
        if (dn5Var != null) {
            dn5Var.f();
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
    public final synchronized void t(kz6 kz6Var) {
        this.t = kz6Var;
    }

    public final void v(on5 on5Var) {
        long j;
        xva xvaVar;
        long j2;
        long j3;
        long j4;
        boolean z = on5Var.p;
        boolean z2 = on5Var.g;
        yu5 yu5Var = on5Var.r;
        long j5 = on5Var.u;
        long j6 = on5Var.e;
        byte b = on5Var.d;
        long j7 = on5Var.h;
        long i0 = z ? nmc.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        ie3 ie3Var = this.p;
        ie3Var.w.getClass();
        yhf yhfVar = new yhf((byte) 20);
        if (ie3Var.L) {
            nn5 nn5Var = on5Var.v;
            long j9 = nn5Var.c;
            long j10 = nn5Var.d;
            long j11 = j7 - ie3Var.M;
            boolean z3 = on5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = on5Var.p ? nmc.T(nmc.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = nmc.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || on5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * on5Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = nmc.j(j2, T, j14);
            ez6 ez6Var = i().c;
            boolean z4 = false;
            boolean z5 = ez6Var.d == -3.4028235E38f && ez6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            dz6 a = this.r.a();
            a.a = nmc.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            ez6 ez6Var2 = new ez6(a);
            this.r = ez6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - nmc.T(ez6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                jn5 u = u(on5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (yu5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    ln5 ln5Var = (ln5) yu5Var.get(nmc.d(yu5Var, Long.valueOf(j6), true));
                    jn5 u2 = u(ln5Var.y, j6);
                    j3 = u2 != null ? u2.e : ln5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && on5Var.f) {
                z4 = true;
            }
            xvaVar = new xva(j8, i0, j12, on5Var.u, j11, j4, true, !z3, z4, yhfVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || yu5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((ln5) yu5Var.get(nmc.d(yu5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = on5Var.u;
            xvaVar = new xva(j8, i0, j16, j16, 0L, j, true, false, true, yhfVar, i(), null);
        }
        n(xvaVar);
    }
}
