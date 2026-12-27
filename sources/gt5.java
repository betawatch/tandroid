// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gt5 extends kj0 {
    public final ug3 i;
    public final vv6 j;
    public final yn2 k;
    public final ey3 l;
    public final jgg m;
    public final boolean n;
    public final boolean o;
    public final yg3 p;
    public final long q;
    public r57 r;
    public k5e s;
    public x57 t;

    static {
        y57.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public gt5(x57 x57Var, vv6 vv6Var, ug3 ug3Var, yn2 yn2Var, ey3 ey3Var, jgg jggVar, yg3 yg3Var, long j, boolean z, int i) {
        this.t = x57Var;
        this.r = x57Var.c;
        this.j = vv6Var;
        this.i = ug3Var;
        this.k = yn2Var;
        this.l = ey3Var;
        this.m = jggVar;
        this.p = yg3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static at5 u(r06 r06Var, long j) {
        at5 at5Var = null;
        for (int i = 0; i < r06Var.size(); i++) {
            at5 at5Var2 = (at5) r06Var.get(i);
            if (at5Var2.e > j) {
                break;
            }
            if (at5Var2.x) {
                at5Var = at5Var2;
            }
        }
        return at5Var;
    }

    @Override // kj0
    public final boolean a(x57 x57Var) {
        x57 i = i();
        s57 s57Var = i.b;
        s57Var.getClass();
        s57 s57Var2 = x57Var.b;
        return s57Var2 != null && s57Var2.a.equals(s57Var.a) && s57Var2.e.equals(s57Var.e) && Objects.equals(s57Var2.c, s57Var.c) && i.c.equals(x57Var.c);
    }

    @Override // kj0
    public final o67 c(jc7 jc7Var, s63 s63Var, long j) {
        jr b = b(jc7Var);
        by3 by3Var = new by3(this.d.c, 0, jc7Var);
        k5e k5eVar = this.s;
        ew8 ew8Var = this.g;
        ew8Var.getClass();
        return new ws5(this.i, this.p, this.j, k5eVar, this.l, by3Var, this.m, b, s63Var, this.k, this.n, this.o ? 1 : 0, ew8Var);
    }

    @Override // kj0
    public final synchronized x57 i() {
        return this.t;
    }

    @Override // kj0
    public final void k() {
        yg3 yg3Var = this.p;
        fa7 fa7Var = yg3Var.h;
        if (fa7Var != null) {
            fa7Var.b();
        }
        wd8 wd8Var = yg3Var.x;
        if (wd8Var != null) {
            throw wd8Var;
        }
        Uri uri = yg3Var.L;
        if (uri != null) {
            yg3Var.i(uri);
        }
    }

    @Override // kj0
    public final void m(k5e k5eVar) {
        this.s = k5eVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ew8 ew8Var = this.g;
        ew8Var.getClass();
        ey3 ey3Var = this.l;
        ey3Var.N(myLooper, ew8Var);
        ey3Var.d();
        jr b = b(null);
        s57 s57Var = i().b;
        s57Var.getClass();
        Uri uri = s57Var.a;
        pf3 pf3Var = this.h;
        pf3Var.getClass();
        Handler r = ufe.r(null);
        yg3 yg3Var = this.p;
        yg3Var.n = r;
        yg3Var.f = b;
        yg3Var.r = this;
        yg3Var.s = pf3Var;
        Map map = Collections.EMPTY_MAP;
        v2h.l(uri, "The uri must be set.");
        yd8 yd8Var = new yd8(((bc3) yg3Var.a.a).createDataSource(), new jc3(uri, 1, null, map, 0L, -1L, null, 1), 4, yg3Var.b.g());
        v2h.q(yg3Var.h == null);
        fa7 fa7Var = new fa7("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        yg3Var.h = fa7Var;
        fa7Var.B0(yd8Var, yg3Var, yg3Var.c.f(yd8Var.c));
    }

    @Override // kj0
    public final void q() {
        yg3 yg3Var = this.p;
        HashMap hashMap = yg3Var.d;
        yg3Var.L = null;
        yg3Var.M = null;
        yg3Var.w = null;
        us5 us5Var = yg3Var.y;
        if (us5Var != null) {
            us5Var.f();
        }
        yg3Var.H = null;
        yg3Var.I = null;
        yg3Var.J = null;
        yg3Var.K = null;
        yg3Var.x = null;
        yg3Var.P = -9223372036854775807L;
        yg3Var.h.i0(null);
        yg3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((xg3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((wg3) it2.next()).c.i0(null);
            }
        }
        yg3Var.n.removeCallbacksAndMessages(null);
        yg3Var.n = null;
        yg3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // kj0
    public final synchronized void t(x57 x57Var) {
        this.t = x57Var;
    }

    public final void v(ft5 ft5Var) {
        long j;
        m4b m4bVar;
        long j2;
        long j3;
        long j4;
        boolean z = ft5Var.p;
        boolean z2 = ft5Var.g;
        r06 r06Var = ft5Var.r;
        long j5 = ft5Var.u;
        long j6 = ft5Var.e;
        byte b = ft5Var.d;
        long j7 = ft5Var.h;
        long n0 = z ? ufe.n0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? n0 : -9223372036854775807L;
        yg3 yg3Var = this.p;
        yg3Var.w.getClass();
        m9h m9hVar = new m9h((byte) 21);
        if (yg3Var.O) {
            et5 et5Var = ft5Var.v;
            long j9 = et5Var.c;
            long j10 = et5Var.d;
            long j11 = j7 - yg3Var.P;
            boolean z3 = ft5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long X = ft5Var.p ? ufe.X(ufe.G(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = ufe.X(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || ft5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * ft5Var.m : j10) + X;
            }
            long j14 = j5 + X;
            long k = ufe.k(j2, X, j14);
            r57 r57Var = i().c;
            boolean z4 = false;
            boolean z5 = r57Var.d == -3.4028235E38f && r57Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            q57 a = this.r.a();
            a.a = ufe.n0(k);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            r57 r57Var2 = new r57(a);
            this.r = r57Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - ufe.X(r57Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                at5 u = u(ft5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (r06Var.isEmpty()) {
                    j4 = 0;
                } else {
                    ct5 ct5Var = (ct5) r06Var.get(ufe.d(r06Var, Long.valueOf(j6), true));
                    at5 u2 = u(ct5Var.y, j6);
                    j3 = u2 != null ? u2.e : ct5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && ft5Var.f) {
                z4 = true;
            }
            m4bVar = new m4b(j8, n0, j12, ft5Var.u, j11, j4, true, !z3, z4, m9hVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || r06Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((ct5) r06Var.get(ufe.d(r06Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j15 = ft5Var.u;
            m4bVar = new m4b(j8, n0, j15, j15, 0L, j, true, false, true, m9hVar, i(), null);
        }
        n(m4bVar);
    }
}
