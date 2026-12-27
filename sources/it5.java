// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class it5 extends kj0 {
    public final vg3 i;
    public final xv6 j;
    public final zn2 k;
    public final fy3 l;
    public final yhg m;
    public final boolean n;
    public final boolean o;
    public final zg3 p;
    public final long q;
    public f67 r;
    public w6e s;
    public l67 t;

    static {
        m67.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public it5(l67 l67Var, xv6 xv6Var, vg3 vg3Var, zn2 zn2Var, fy3 fy3Var, yhg yhgVar, zg3 zg3Var, long j, boolean z, int i) {
        this.t = l67Var;
        this.r = l67Var.c;
        this.j = xv6Var;
        this.i = vg3Var;
        this.k = zn2Var;
        this.l = fy3Var;
        this.m = yhgVar;
        this.p = zg3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static ct5 u(t06 t06Var, long j) {
        ct5 ct5Var = null;
        for (int i = 0; i < t06Var.size(); i++) {
            ct5 ct5Var2 = (ct5) t06Var.get(i);
            if (ct5Var2.e > j) {
                break;
            }
            if (ct5Var2.x) {
                ct5Var = ct5Var2;
            }
        }
        return ct5Var;
    }

    @Override // kj0
    public final boolean a(l67 l67Var) {
        l67 i = i();
        g67 g67Var = i.b;
        g67Var.getClass();
        g67 g67Var2 = l67Var.b;
        return g67Var2 != null && g67Var2.a.equals(g67Var.a) && g67Var2.e.equals(g67Var.e) && Objects.equals(g67Var2.c, g67Var.c) && i.c.equals(l67Var.c);
    }

    @Override // kj0
    public final c77 c(xc7 xc7Var, t63 t63Var, long j) {
        jr b = b(xc7Var);
        cy3 cy3Var = new cy3(this.d.c, 0, xc7Var);
        w6e w6eVar = this.s;
        ex8 ex8Var = this.g;
        ex8Var.getClass();
        return new ys5(this.i, this.p, this.j, w6eVar, this.l, cy3Var, this.m, b, t63Var, this.k, this.n, this.o ? 1 : 0, ex8Var);
    }

    @Override // kj0
    public final synchronized l67 i() {
        return this.t;
    }

    @Override // kj0
    public final void k() {
        zg3 zg3Var = this.p;
        ta7 ta7Var = zg3Var.h;
        if (ta7Var != null) {
            ta7Var.b();
        }
        we8 we8Var = zg3Var.x;
        if (we8Var != null) {
            throw we8Var;
        }
        Uri uri = zg3Var.L;
        if (uri != null) {
            zg3Var.i(uri);
        }
    }

    @Override // kj0
    public final void m(w6e w6eVar) {
        this.s = w6eVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ex8 ex8Var = this.g;
        ex8Var.getClass();
        fy3 fy3Var = this.l;
        fy3Var.N(myLooper, ex8Var);
        fy3Var.d();
        jr b = b(null);
        g67 g67Var = i().b;
        g67Var.getClass();
        Uri uri = g67Var.a;
        qf3 qf3Var = this.h;
        qf3Var.getClass();
        Handler r = ghe.r(null);
        zg3 zg3Var = this.p;
        zg3Var.n = r;
        zg3Var.f = b;
        zg3Var.r = this;
        zg3Var.s = qf3Var;
        Map map = Collections.EMPTY_MAP;
        i4h.l(uri, "The uri must be set.");
        ye8 ye8Var = new ye8(((cc3) zg3Var.a.a).createDataSource(), new kc3(uri, 1, null, map, 0L, -1L, null, 1), 4, zg3Var.b.g());
        i4h.q(zg3Var.h == null);
        ta7 ta7Var = new ta7("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        zg3Var.h = ta7Var;
        ta7Var.B0(ye8Var, zg3Var, zg3Var.c.e(ye8Var.c));
    }

    @Override // kj0
    public final void q() {
        zg3 zg3Var = this.p;
        HashMap hashMap = zg3Var.d;
        zg3Var.L = null;
        zg3Var.M = null;
        zg3Var.w = null;
        ws5 ws5Var = zg3Var.y;
        if (ws5Var != null) {
            ws5Var.f();
        }
        zg3Var.H = null;
        zg3Var.I = null;
        zg3Var.J = null;
        zg3Var.K = null;
        zg3Var.x = null;
        zg3Var.P = -9223372036854775807L;
        zg3Var.h.i0(null);
        zg3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((yg3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((xg3) it2.next()).c.i0(null);
            }
        }
        zg3Var.n.removeCallbacksAndMessages(null);
        zg3Var.n = null;
        zg3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // kj0
    public final synchronized void t(l67 l67Var) {
        this.t = l67Var;
    }

    public final void v(ht5 ht5Var) {
        long j;
        l5b l5bVar;
        long j2;
        long j3;
        long j4;
        boolean z = ht5Var.p;
        boolean z2 = ht5Var.g;
        t06 t06Var = ht5Var.r;
        long j5 = ht5Var.u;
        long j6 = ht5Var.e;
        byte b = ht5Var.d;
        long j7 = ht5Var.h;
        long n0 = z ? ghe.n0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? n0 : -9223372036854775807L;
        zg3 zg3Var = this.p;
        zg3Var.w.getClass();
        bbh bbhVar = new bbh((byte) 21);
        if (zg3Var.O) {
            gt5 gt5Var = ht5Var.v;
            long j9 = gt5Var.c;
            long j10 = gt5Var.d;
            long j11 = j7 - zg3Var.P;
            boolean z3 = ht5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long X = ht5Var.p ? ghe.X(ghe.G(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = ghe.X(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || ht5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * ht5Var.m : j10) + X;
            }
            long j14 = j5 + X;
            long k = ghe.k(j2, X, j14);
            f67 f67Var = i().c;
            boolean z4 = false;
            boolean z5 = f67Var.d == -3.4028235E38f && f67Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            e67 a = this.r.a();
            a.a = ghe.n0(k);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            f67 f67Var2 = new f67(a);
            this.r = f67Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - ghe.X(f67Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                ct5 u = u(ht5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (t06Var.isEmpty()) {
                    j4 = 0;
                } else {
                    et5 et5Var = (et5) t06Var.get(ghe.d(t06Var, Long.valueOf(j6), true));
                    ct5 u2 = u(et5Var.y, j6);
                    j3 = u2 != null ? u2.e : et5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && ht5Var.f) {
                z4 = true;
            }
            l5bVar = new l5b(j8, n0, j12, ht5Var.u, j11, j4, true, !z3, z4, bbhVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || t06Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((et5) t06Var.get(ghe.d(t06Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j15 = ht5Var.u;
            l5bVar = new l5b(j8, n0, j15, j15, 0L, j, true, false, true, bbhVar, i(), null);
        }
        n(l5bVar);
    }
}
