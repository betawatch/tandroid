// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rt5 extends nj0 {
    public final dh3 i;
    public final qb5 j;
    public final ho2 k;
    public final ly3 l;
    public final sye m;
    public final boolean n;
    public final boolean o;
    public final hh3 p;
    public final long q;
    public m67 r;
    public snc s;
    public s67 t;

    static {
        t67.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rt5(s67 s67Var, qb5 qb5Var, dh3 dh3Var, ho2 ho2Var, ly3 ly3Var, sye syeVar, hh3 hh3Var, long j, boolean z, int i) {
        this.t = s67Var;
        this.r = s67Var.c;
        this.j = qb5Var;
        this.i = dh3Var;
        this.k = ho2Var;
        this.l = ly3Var;
        this.m = syeVar;
        this.p = hh3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static lt5 u(b16 b16Var, long j) {
        lt5 lt5Var = null;
        for (int i = 0; i < b16Var.size(); i++) {
            lt5 lt5Var2 = (lt5) b16Var.get(i);
            if (lt5Var2.e > j) {
                break;
            }
            if (lt5Var2.x) {
                lt5Var = lt5Var2;
            }
        }
        return lt5Var;
    }

    @Override // nj0
    public final boolean a(s67 s67Var) {
        s67 i = i();
        n67 n67Var = i.b;
        n67Var.getClass();
        n67 n67Var2 = s67Var.b;
        return n67Var2 != null && n67Var2.a.equals(n67Var.a) && n67Var2.e.equals(n67Var.e) && Objects.equals(n67Var2.c, n67Var.c) && i.c.equals(s67Var.c);
    }

    @Override // nj0
    public final j77 c(fd7 fd7Var, b73 b73Var, long j) {
        lr b = b(fd7Var);
        iy3 iy3Var = new iy3(this.d.c, 0, fd7Var);
        snc sncVar = this.s;
        jx8 jx8Var = this.g;
        jx8Var.getClass();
        return new ht5(this.i, this.p, this.j, sncVar, this.l, iy3Var, this.m, b, b73Var, this.k, this.n, this.o ? 1 : 0, jx8Var);
    }

    @Override // nj0
    public final synchronized s67 i() {
        return this.t;
    }

    @Override // nj0
    public final void k() {
        hh3 hh3Var = this.p;
        bb7 bb7Var = hh3Var.h;
        if (bb7Var != null) {
            bb7Var.g();
        }
        bf8 bf8Var = hh3Var.x;
        if (bf8Var != null) {
            throw bf8Var;
        }
        Uri uri = hh3Var.L;
        if (uri != null) {
            hh3Var.i(uri);
        }
    }

    @Override // nj0
    public final void m(snc sncVar) {
        this.s = sncVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        jx8 jx8Var = this.g;
        jx8Var.getClass();
        ly3 ly3Var = this.l;
        ly3Var.h0(myLooper, jx8Var);
        ly3Var.d();
        lr b = b(null);
        n67 n67Var = i().b;
        n67Var.getClass();
        Uri uri = n67Var.a;
        yf3 yf3Var = this.h;
        yf3Var.getClass();
        Handler r = ayc.r(null);
        hh3 hh3Var = this.p;
        hh3Var.n = r;
        hh3Var.f = b;
        hh3Var.r = this;
        hh3Var.s = yf3Var;
        Map map = Collections.EMPTY_MAP;
        alf.l(uri, "The uri must be set.");
        df8 df8Var = new df8(((kc3) hh3Var.a.a).createDataSource(), new sc3(uri, 1, null, map, 0L, -1L, null, 1), 4, hh3Var.b.g());
        alf.q(hh3Var.h == null);
        bb7 bb7Var = new bb7("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        hh3Var.h = bb7Var;
        bb7Var.C0(df8Var, hh3Var, hh3Var.c.e(df8Var.c));
    }

    @Override // nj0
    public final void q() {
        hh3 hh3Var = this.p;
        HashMap hashMap = hh3Var.d;
        hh3Var.L = null;
        hh3Var.M = null;
        hh3Var.w = null;
        ft5 ft5Var = hh3Var.y;
        if (ft5Var != null) {
            ft5Var.f();
        }
        hh3Var.H = null;
        hh3Var.I = null;
        hh3Var.J = null;
        hh3Var.K = null;
        hh3Var.x = null;
        hh3Var.P = -9223372036854775807L;
        hh3Var.h.l0(null);
        hh3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((gh3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((fh3) it2.next()).c.l0(null);
            }
        }
        hh3Var.n.removeCallbacksAndMessages(null);
        hh3Var.n = null;
        hh3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // nj0
    public final synchronized void t(s67 s67Var) {
        this.t = s67Var;
    }

    public final void v(qt5 qt5Var) {
        long j;
        s5b s5bVar;
        long j2;
        long j3;
        long j4;
        boolean z = qt5Var.p;
        boolean z2 = qt5Var.g;
        b16 b16Var = qt5Var.r;
        long j5 = qt5Var.u;
        long j6 = qt5Var.e;
        byte b = qt5Var.d;
        long j7 = qt5Var.h;
        long n0 = z ? ayc.n0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? n0 : -9223372036854775807L;
        hh3 hh3Var = this.p;
        hh3Var.w.getClass();
        vrf vrfVar = new vrf((byte) 21);
        if (hh3Var.O) {
            pt5 pt5Var = qt5Var.v;
            long j9 = pt5Var.c;
            long j10 = pt5Var.d;
            long j11 = j7 - hh3Var.P;
            boolean z3 = qt5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long X = qt5Var.p ? ayc.X(ayc.G(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = ayc.X(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || qt5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * qt5Var.m : j10) + X;
            }
            long j14 = j5 + X;
            long k = ayc.k(j2, X, j14);
            m67 m67Var = i().c;
            boolean z4 = false;
            boolean z5 = m67Var.d == -3.4028235E38f && m67Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            l67 a = this.r.a();
            a.a = ayc.n0(k);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            m67 m67Var2 = new m67(a);
            this.r = m67Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - ayc.X(m67Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                lt5 u = u(qt5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (b16Var.isEmpty()) {
                    j4 = 0;
                } else {
                    nt5 nt5Var = (nt5) b16Var.get(ayc.d(b16Var, Long.valueOf(j6), true));
                    lt5 u2 = u(nt5Var.y, j6);
                    j3 = u2 != null ? u2.e : nt5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && qt5Var.f) {
                z4 = true;
            }
            s5bVar = new s5b(j8, n0, j12, qt5Var.u, j11, j4, true, !z3, z4, vrfVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || b16Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((nt5) b16Var.get(ayc.d(b16Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j15 = qt5Var.u;
            s5bVar = new s5b(j8, n0, j15, j15, 0L, j, true, false, true, vrfVar, i(), null);
        }
        n(s5bVar);
    }
}
