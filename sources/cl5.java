// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class cl5 extends qh0 {
    public final id3 i;
    public final vu2 j;
    public final xk7 k;
    public final rt3 l;
    public final qdf m;
    public final boolean n;
    public final boolean o;
    public final md3 p;
    public final long q;
    public xw6 r;
    public t8c s;
    public dx6 t;

    static {
        ex6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cl5(dx6 dx6Var, vu2 vu2Var, id3 id3Var, xk7 xk7Var, rt3 rt3Var, qdf qdfVar, md3 md3Var, long j, boolean z, int i) {
        this.t = dx6Var;
        this.r = dx6Var.c;
        this.j = vu2Var;
        this.i = id3Var;
        this.k = xk7Var;
        this.l = rt3Var;
        this.m = qdfVar;
        this.p = md3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static wk5 u(ks5 ks5Var, long j) {
        wk5 wk5Var = null;
        for (int i = 0; i < ks5Var.size(); i++) {
            wk5 wk5Var2 = (wk5) ks5Var.get(i);
            if (wk5Var2.e > j) {
                break;
            }
            if (wk5Var2.x) {
                wk5Var = wk5Var2;
            }
        }
        return wk5Var;
    }

    @Override // qh0
    public final boolean a(dx6 dx6Var) {
        dx6 i = i();
        yw6 yw6Var = i.b;
        yw6Var.getClass();
        yw6 yw6Var2 = dx6Var.b;
        return yw6Var2 != null && yw6Var2.a.equals(yw6Var.a) && yw6Var2.e.equals(yw6Var.e) && Objects.equals(yw6Var2.c, yw6Var.c) && i.c.equals(dx6Var.c);
    }

    @Override // qh0
    public final vx6 c(t37 t37Var, p17 p17Var, long j) {
        xp b = b(t37Var);
        ot3 ot3Var = new ot3(this.d.c, 0, t37Var);
        t8c t8cVar = this.s;
        ol8 ol8Var = this.g;
        ol8Var.getClass();
        return new sk5(this.i, this.p, this.j, t8cVar, this.l, ot3Var, this.m, b, p17Var, this.k, this.n, this.o ? 1 : 0, ol8Var);
    }

    @Override // qh0
    public final synchronized dx6 i() {
        return this.t;
    }

    @Override // qh0
    public final void k() {
        md3 md3Var = this.p;
        p17 p17Var = md3Var.h;
        if (p17Var != null) {
            p17Var.g();
        }
        g38 g38Var = md3Var.x;
        if (g38Var != null) {
            throw g38Var;
        }
        Uri uri = md3Var.I;
        if (uri != null) {
            md3Var.i(uri);
        }
    }

    @Override // qh0
    public final void m(t8c t8cVar) {
        this.s = t8cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ol8 ol8Var = this.g;
        ol8Var.getClass();
        rt3 rt3Var = this.l;
        rt3Var.s(myLooper, ol8Var);
        rt3Var.a();
        xp b = b(null);
        yw6 yw6Var = i().b;
        yw6Var.getClass();
        Uri uri = yw6Var.a;
        lc3 lc3Var = this.h;
        lc3Var.getClass();
        Handler q = hic.q(null);
        md3 md3Var = this.p;
        md3Var.n = q;
        md3Var.f = b;
        md3Var.r = this;
        md3Var.s = lc3Var;
        Map map = Collections.EMPTY_MAP;
        v2f.l(uri, "The uri must be set.");
        i38 i38Var = new i38(((f93) md3Var.a.a).createDataSource(), new n93(uri, 1, null, map, 0L, -1L, null, 1), 4, md3Var.b.q());
        v2f.p(md3Var.h == null);
        p17 p17Var = new p17("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        md3Var.h = p17Var;
        p17Var.y0(i38Var, md3Var, md3Var.c.v3(i38Var.c));
    }

    @Override // qh0
    public final void q() {
        md3 md3Var = this.p;
        HashMap hashMap = md3Var.d;
        md3Var.I = null;
        md3Var.J = null;
        md3Var.w = null;
        qk5 qk5Var = md3Var.y;
        if (qk5Var != null) {
            qk5Var.f();
        }
        md3Var.E = null;
        md3Var.F = null;
        md3Var.G = null;
        md3Var.H = null;
        md3Var.x = null;
        md3Var.M = -9223372036854775807L;
        md3Var.h.h0(null);
        md3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((ld3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((kd3) it2.next()).c.h0(null);
            }
        }
        md3Var.n.removeCallbacksAndMessages(null);
        md3Var.n = null;
        md3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // qh0
    public final synchronized void t(dx6 dx6Var) {
        this.t = dx6Var;
    }

    public final void v(bl5 bl5Var) {
        long j;
        wra wraVar;
        long j2;
        long j3;
        long j4;
        boolean z = bl5Var.p;
        boolean z2 = bl5Var.g;
        ks5 ks5Var = bl5Var.r;
        long j5 = bl5Var.u;
        long j6 = bl5Var.e;
        byte b = bl5Var.d;
        long j7 = bl5Var.h;
        long i0 = z ? hic.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        md3 md3Var = this.p;
        md3Var.w.getClass();
        qdf qdfVar = new qdf((byte) 20);
        if (md3Var.L) {
            al5 al5Var = bl5Var.v;
            long j9 = al5Var.c;
            long j10 = al5Var.d;
            long j11 = j7 - md3Var.M;
            boolean z3 = bl5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = bl5Var.p ? hic.T(hic.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = hic.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || bl5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * bl5Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = hic.j(j2, T, j14);
            xw6 xw6Var = i().c;
            boolean z4 = false;
            boolean z5 = xw6Var.d == -3.4028235E38f && xw6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            ww6 a = this.r.a();
            a.a = hic.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            xw6 xw6Var2 = new xw6(a);
            this.r = xw6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - hic.T(xw6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                wk5 u = u(bl5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (ks5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    yk5 yk5Var = (yk5) ks5Var.get(hic.d(ks5Var, Long.valueOf(j6), true));
                    wk5 u2 = u(yk5Var.y, j6);
                    j3 = u2 != null ? u2.e : yk5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && bl5Var.f) {
                z4 = true;
            }
            wraVar = new wra(j8, i0, j12, bl5Var.u, j11, j4, true, !z3, z4, qdfVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || ks5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((yk5) ks5Var.get(hic.d(ks5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = bl5Var.u;
            wraVar = new wra(j8, i0, j16, j16, 0L, j, true, false, true, qdfVar, i(), null);
        }
        n(wraVar);
    }
}
