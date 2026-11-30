// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fi5 extends rg0 {
    public final rb3 i;
    public final wbd j;
    public final zh7 k;
    public final zr3 l;
    public final w9f m;
    public final boolean n;
    public final boolean o;
    public final vb3 p;
    public final long q;
    public du6 r;
    public m5c s;
    public ju6 t;

    static {
        ku6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fi5(ju6 ju6Var, wbd wbdVar, rb3 rb3Var, zh7 zh7Var, zr3 zr3Var, w9f w9fVar, vb3 vb3Var, long j, boolean z, int i) {
        this.t = ju6Var;
        this.r = ju6Var.c;
        this.j = wbdVar;
        this.i = rb3Var;
        this.k = zh7Var;
        this.l = zr3Var;
        this.m = w9fVar;
        this.p = vb3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static zh5 u(op5 op5Var, long j) {
        zh5 zh5Var = null;
        for (int i = 0; i < op5Var.size(); i++) {
            zh5 zh5Var2 = (zh5) op5Var.get(i);
            if (zh5Var2.e > j) {
                break;
            }
            if (zh5Var2.x) {
                zh5Var = zh5Var2;
            }
        }
        return zh5Var;
    }

    @Override // rg0
    public final boolean a(ju6 ju6Var) {
        ju6 i = i();
        eu6 eu6Var = i.b;
        eu6Var.getClass();
        eu6 eu6Var2 = ju6Var.b;
        return eu6Var2 != null && eu6Var2.a.equals(eu6Var.a) && eu6Var2.e.equals(eu6Var.e) && Objects.equals(eu6Var2.c, eu6Var.c) && i.c.equals(ju6Var.c);
    }

    @Override // rg0
    public final bv6 c(z07 z07Var, vy6 vy6Var, long j) {
        kp b = b(z07Var);
        wr3 wr3Var = new wr3(this.d.c, 0, z07Var);
        m5c m5cVar = this.s;
        ki8 ki8Var = this.g;
        ki8Var.getClass();
        return new vh5(this.i, this.p, this.j, m5cVar, this.l, wr3Var, this.m, b, vy6Var, this.k, this.n, this.o ? 1 : 0, ki8Var);
    }

    @Override // rg0
    public final synchronized ju6 i() {
        return this.t;
    }

    @Override // rg0
    public final void k() {
        vb3 vb3Var = this.p;
        vy6 vy6Var = vb3Var.h;
        if (vy6Var != null) {
            vy6Var.g();
        }
        e08 e08Var = vb3Var.x;
        if (e08Var != null) {
            throw e08Var;
        }
        Uri uri = vb3Var.I;
        if (uri != null) {
            vb3Var.j(uri);
        }
    }

    @Override // rg0
    public final void m(m5c m5cVar) {
        this.s = m5cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ki8 ki8Var = this.g;
        ki8Var.getClass();
        zr3 zr3Var = this.l;
        zr3Var.w(myLooper, ki8Var);
        zr3Var.a();
        kp b = b(null);
        eu6 eu6Var = i().b;
        eu6Var.getClass();
        Uri uri = eu6Var.a;
        ua3 ua3Var = this.h;
        ua3Var.getClass();
        Handler q = xec.q(null);
        vb3 vb3Var = this.p;
        vb3Var.n = q;
        vb3Var.f = b;
        vb3Var.r = this;
        vb3Var.s = ua3Var;
        Map map = Collections.EMPTY_MAP;
        yye.l(uri, "The uri must be set.");
        g08 g08Var = new g08(((o73) vb3Var.a.b).createDataSource(), new w73(uri, 1, null, map, 0L, -1L, null, 1), 4, vb3Var.b.c());
        yye.p(vb3Var.h == null);
        vy6 vy6Var = new vy6("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        vb3Var.h = vy6Var;
        vy6Var.w0(g08Var, vb3Var, vb3Var.c.v3(g08Var.c));
    }

    @Override // rg0
    public final void q() {
        vb3 vb3Var = this.p;
        HashMap hashMap = vb3Var.d;
        vb3Var.I = null;
        vb3Var.J = null;
        vb3Var.w = null;
        th5 th5Var = vb3Var.y;
        if (th5Var != null) {
            th5Var.f();
        }
        vb3Var.E = null;
        vb3Var.F = null;
        vb3Var.G = null;
        vb3Var.H = null;
        vb3Var.x = null;
        vb3Var.M = -9223372036854775807L;
        vb3Var.h.g0(null);
        vb3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((ub3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((tb3) it2.next()).c.g0(null);
            }
        }
        vb3Var.n.removeCallbacksAndMessages(null);
        vb3Var.n = null;
        vb3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // rg0
    public final synchronized void t(ju6 ju6Var) {
        this.t = ju6Var;
    }

    public final void v(ei5 ei5Var) {
        long j;
        soa soaVar;
        long j2;
        long j3;
        long j4;
        boolean z = ei5Var.p;
        boolean z2 = ei5Var.g;
        op5 op5Var = ei5Var.r;
        long j5 = ei5Var.u;
        long j6 = ei5Var.e;
        byte b = ei5Var.d;
        long j7 = ei5Var.h;
        long i0 = z ? xec.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        vb3 vb3Var = this.p;
        vb3Var.w.getClass();
        w9f w9fVar = new w9f((byte) 20);
        if (vb3Var.L) {
            di5 di5Var = ei5Var.v;
            long j9 = di5Var.c;
            long j10 = di5Var.d;
            long j11 = j7 - vb3Var.M;
            boolean z3 = ei5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = ei5Var.p ? xec.T(xec.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = xec.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || ei5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * ei5Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = xec.j(j2, T, j14);
            du6 du6Var = i().c;
            boolean z4 = false;
            boolean z5 = du6Var.d == -3.4028235E38f && du6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            cu6 a = this.r.a();
            a.a = xec.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            du6 du6Var2 = new du6(a);
            this.r = du6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - xec.T(du6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                zh5 u = u(ei5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (op5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    bi5 bi5Var = (bi5) op5Var.get(xec.d(op5Var, Long.valueOf(j6), true));
                    zh5 u2 = u(bi5Var.y, j6);
                    j3 = u2 != null ? u2.e : bi5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && ei5Var.f) {
                z4 = true;
            }
            soaVar = new soa(j8, i0, j12, ei5Var.u, j11, j4, true, !z3, z4, w9fVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || op5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((bi5) op5Var.get(xec.d(op5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = ei5Var.u;
            soaVar = new soa(j8, i0, j16, j16, 0L, j, true, false, true, w9fVar, i(), null);
        }
        n(soaVar);
    }
}
