// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class do5 extends bi0 {
    public final yd3 i;
    public final mnd j;
    public final mo7 k;
    public final qu3 l;
    public final llf m;
    public final boolean n;
    public final boolean o;
    public final de3 p;
    public final long q;
    public j07 r;
    public ufc s;
    public p07 t;

    static {
        q07.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public do5(p07 p07Var, mnd mndVar, yd3 yd3Var, mo7 mo7Var, qu3 qu3Var, llf llfVar, de3 de3Var, long j, boolean z, int i) {
        this.t = p07Var;
        this.r = p07Var.c;
        this.j = mndVar;
        this.i = yd3Var;
        this.k = mo7Var;
        this.l = qu3Var;
        this.m = llfVar;
        this.p = de3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static xn5 u(lv5 lv5Var, long j) {
        xn5 xn5Var = null;
        for (int i = 0; i < lv5Var.size(); i++) {
            xn5 xn5Var2 = (xn5) lv5Var.get(i);
            if (xn5Var2.e > j) {
                break;
            }
            if (xn5Var2.x) {
                xn5Var = xn5Var2;
            }
        }
        return xn5Var;
    }

    @Override // bi0
    public final boolean a(p07 p07Var) {
        p07 i = i();
        k07 k07Var = i.b;
        k07Var.getClass();
        k07 k07Var2 = p07Var.b;
        return k07Var2 != null && k07Var2.a.equals(k07Var.a) && k07Var2.e.equals(k07Var.e) && Objects.equals(k07Var2.c, k07Var.c) && i.c.equals(p07Var.c);
    }

    @Override // bi0
    public final h17 c(f77 f77Var, ue3 ue3Var, long j) {
        kq b = b(f77Var);
        nu3 nu3Var = new nu3(this.d.c, 0, f77Var);
        ufc ufcVar = this.s;
        vq8 vq8Var = this.g;
        vq8Var.getClass();
        return new tn5(this.i, this.p, this.j, ufcVar, this.l, nu3Var, this.m, b, ue3Var, this.k, this.n, this.o ? 1 : 0, vq8Var);
    }

    @Override // bi0
    public final synchronized p07 i() {
        return this.t;
    }

    @Override // bi0
    public final void k() {
        de3 de3Var = this.p;
        b57 b57Var = de3Var.h;
        if (b57Var != null) {
            b57Var.f();
        }
        p88 p88Var = de3Var.x;
        if (p88Var != null) {
            throw p88Var;
        }
        Uri uri = de3Var.I;
        if (uri != null) {
            de3Var.j(uri);
        }
    }

    @Override // bi0
    public final void m(ufc ufcVar) {
        this.s = ufcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        vq8 vq8Var = this.g;
        vq8Var.getClass();
        qu3 qu3Var = this.l;
        qu3Var.q(myLooper, vq8Var);
        qu3Var.a();
        kq b = b(null);
        k07 k07Var = i().b;
        k07Var.getClass();
        Uri uri = k07Var.a;
        bd3 bd3Var = this.h;
        bd3Var.getClass();
        Handler q = spc.q(null);
        de3 de3Var = this.p;
        de3Var.n = q;
        de3Var.f = b;
        de3Var.r = this;
        de3Var.s = bd3Var;
        Map map = Collections.EMPTY_MAP;
        vaf.l(uri, "The uri must be set.");
        r88 r88Var = new r88(((v93) de3Var.a.b).createDataSource(), new da3(uri, 1, null, map, 0L, -1L, null, 1), 4, de3Var.b.q());
        vaf.p(de3Var.h == null);
        b57 b57Var = new b57("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        de3Var.h = b57Var;
        b57Var.x0(r88Var, de3Var, de3Var.c.v3(r88Var.c));
    }

    @Override // bi0
    public final void q() {
        de3 de3Var = this.p;
        HashMap hashMap = de3Var.d;
        de3Var.I = null;
        de3Var.J = null;
        de3Var.w = null;
        rn5 rn5Var = de3Var.y;
        if (rn5Var != null) {
            rn5Var.f();
        }
        de3Var.E = null;
        de3Var.F = null;
        de3Var.G = null;
        de3Var.H = null;
        de3Var.x = null;
        de3Var.M = -9223372036854775807L;
        de3Var.h.g0(null);
        de3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((ce3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((be3) it2.next()).c.g0(null);
            }
        }
        de3Var.n.removeCallbacksAndMessages(null);
        de3Var.n = null;
        de3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // bi0
    public final synchronized void t(p07 p07Var) {
        this.t = p07Var;
    }

    public final void v(co5 co5Var) {
        long j;
        zxa zxaVar;
        long j2;
        long j3;
        long j4;
        boolean z = co5Var.p;
        boolean z2 = co5Var.g;
        lv5 lv5Var = co5Var.r;
        long j5 = co5Var.u;
        long j6 = co5Var.e;
        byte b = co5Var.d;
        long j7 = co5Var.h;
        long i0 = z ? spc.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        de3 de3Var = this.p;
        de3Var.w.getClass();
        llf llfVar = new llf((byte) 20);
        if (de3Var.L) {
            bo5 bo5Var = co5Var.v;
            long j9 = bo5Var.c;
            long j10 = bo5Var.d;
            long j11 = j7 - de3Var.M;
            boolean z3 = co5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = co5Var.p ? spc.T(spc.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = spc.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || co5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * co5Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = spc.j(j2, T, j14);
            j07 j07Var = i().c;
            boolean z4 = false;
            boolean z5 = j07Var.d == -3.4028235E38f && j07Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            i07 a = this.r.a();
            a.a = spc.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            j07 j07Var2 = new j07(a);
            this.r = j07Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - spc.T(j07Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                xn5 u = u(co5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (lv5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    zn5 zn5Var = (zn5) lv5Var.get(spc.d(lv5Var, Long.valueOf(j6), true));
                    xn5 u2 = u(zn5Var.y, j6);
                    j3 = u2 != null ? u2.e : zn5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && co5Var.f) {
                z4 = true;
            }
            zxaVar = new zxa(j8, i0, j12, co5Var.u, j11, j4, true, !z3, z4, llfVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || lv5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((zn5) lv5Var.get(spc.d(lv5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = co5Var.u;
            zxaVar = new zxa(j8, i0, j16, j16, 0L, j, true, false, true, llfVar, i(), null);
        }
        n(zxaVar);
    }
}
