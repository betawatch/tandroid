// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jl5 extends qh0 {
    public final hd3 i;
    public final p35 j;
    public final il7 k;
    public final st3 l;
    public final fff m;
    public final boolean n;
    public final boolean o;
    public final ld3 p;
    public final long q;
    public hx6 r;
    public hac s;
    public nx6 t;

    static {
        ox6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public jl5(nx6 nx6Var, p35 p35Var, hd3 hd3Var, il7 il7Var, st3 st3Var, fff fffVar, ld3 ld3Var, long j, boolean z, int i) {
        this.t = nx6Var;
        this.r = nx6Var.c;
        this.j = p35Var;
        this.i = hd3Var;
        this.k = il7Var;
        this.l = st3Var;
        this.m = fffVar;
        this.p = ld3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static dl5 u(rs5 rs5Var, long j) {
        dl5 dl5Var = null;
        for (int i = 0; i < rs5Var.size(); i++) {
            dl5 dl5Var2 = (dl5) rs5Var.get(i);
            if (dl5Var2.e > j) {
                break;
            }
            if (dl5Var2.x) {
                dl5Var = dl5Var2;
            }
        }
        return dl5Var;
    }

    @Override // qh0
    public final boolean a(nx6 nx6Var) {
        nx6 i = i();
        ix6 ix6Var = i.b;
        ix6Var.getClass();
        ix6 ix6Var2 = nx6Var.b;
        return ix6Var2 != null && ix6Var2.a.equals(ix6Var.a) && ix6Var2.e.equals(ix6Var.e) && Objects.equals(ix6Var2.c, ix6Var.c) && i.c.equals(nx6Var.c);
    }

    @Override // qh0
    public final gy6 c(d47 d47Var, z17 z17Var, long j) {
        xp b = b(d47Var);
        pt3 pt3Var = new pt3(this.d.c, 0, d47Var);
        hac hacVar = this.s;
        vm8 vm8Var = this.g;
        vm8Var.getClass();
        return new zk5(this.i, this.p, this.j, hacVar, this.l, pt3Var, this.m, b, z17Var, this.k, this.n, this.o ? 1 : 0, vm8Var);
    }

    @Override // qh0
    public final synchronized nx6 i() {
        return this.t;
    }

    @Override // qh0
    public final void k() {
        ld3 ld3Var = this.p;
        z17 z17Var = ld3Var.h;
        if (z17Var != null) {
            z17Var.g();
        }
        o48 o48Var = ld3Var.x;
        if (o48Var != null) {
            throw o48Var;
        }
        Uri uri = ld3Var.I;
        if (uri != null) {
            ld3Var.i(uri);
        }
    }

    @Override // qh0
    public final void m(hac hacVar) {
        this.s = hacVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        vm8 vm8Var = this.g;
        vm8Var.getClass();
        st3 st3Var = this.l;
        st3Var.s(myLooper, vm8Var);
        st3Var.a();
        xp b = b(null);
        ix6 ix6Var = i().b;
        ix6Var.getClass();
        Uri uri = ix6Var.a;
        kc3 kc3Var = this.h;
        kc3Var.getClass();
        Handler q = wjc.q(null);
        ld3 ld3Var = this.p;
        ld3Var.n = q;
        ld3Var.f = b;
        ld3Var.r = this;
        ld3Var.s = kc3Var;
        Map map = Collections.EMPTY_MAP;
        q4f.l(uri, "The uri must be set.");
        q48 q48Var = new q48(((e93) ld3Var.a.a).createDataSource(), new m93(uri, 1, null, map, 0L, -1L, null, 1), 4, ld3Var.b.q());
        q4f.p(ld3Var.h == null);
        z17 z17Var = new z17("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        ld3Var.h = z17Var;
        z17Var.y0(q48Var, ld3Var, ld3Var.c.v3(q48Var.c));
    }

    @Override // qh0
    public final void q() {
        ld3 ld3Var = this.p;
        HashMap hashMap = ld3Var.d;
        ld3Var.I = null;
        ld3Var.J = null;
        ld3Var.w = null;
        xk5 xk5Var = ld3Var.y;
        if (xk5Var != null) {
            xk5Var.f();
        }
        ld3Var.E = null;
        ld3Var.F = null;
        ld3Var.G = null;
        ld3Var.H = null;
        ld3Var.x = null;
        ld3Var.M = -9223372036854775807L;
        ld3Var.h.h0(null);
        ld3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((kd3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((jd3) it2.next()).c.h0(null);
            }
        }
        ld3Var.n.removeCallbacksAndMessages(null);
        ld3Var.n = null;
        ld3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // qh0
    public final synchronized void t(nx6 nx6Var) {
        this.t = nx6Var;
    }

    public final void v(il5 il5Var) {
        long j;
        ita itaVar;
        long j2;
        long j3;
        long j4;
        boolean z = il5Var.p;
        boolean z2 = il5Var.g;
        rs5 rs5Var = il5Var.r;
        long j5 = il5Var.u;
        long j6 = il5Var.e;
        byte b = il5Var.d;
        long j7 = il5Var.h;
        long i0 = z ? wjc.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        ld3 ld3Var = this.p;
        ld3Var.w.getClass();
        fff fffVar = new fff((byte) 20);
        if (ld3Var.L) {
            hl5 hl5Var = il5Var.v;
            long j9 = hl5Var.c;
            long j10 = hl5Var.d;
            long j11 = j7 - ld3Var.M;
            boolean z3 = il5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = il5Var.p ? wjc.T(wjc.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = wjc.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || il5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * il5Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = wjc.j(j2, T, j14);
            hx6 hx6Var = i().c;
            boolean z4 = false;
            boolean z5 = hx6Var.d == -3.4028235E38f && hx6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            gx6 a = this.r.a();
            a.a = wjc.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            hx6 hx6Var2 = new hx6(a);
            this.r = hx6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - wjc.T(hx6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                dl5 u = u(il5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (rs5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    fl5 fl5Var = (fl5) rs5Var.get(wjc.d(rs5Var, Long.valueOf(j6), true));
                    dl5 u2 = u(fl5Var.y, j6);
                    j3 = u2 != null ? u2.e : fl5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && il5Var.f) {
                z4 = true;
            }
            itaVar = new ita(j8, i0, j12, il5Var.u, j11, j4, true, !z3, z4, fffVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || rs5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((fl5) rs5Var.get(wjc.d(rs5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = il5Var.u;
            itaVar = new ita(j8, i0, j16, j16, 0L, j, true, false, true, fffVar, i(), null);
        }
        n(itaVar);
    }
}
