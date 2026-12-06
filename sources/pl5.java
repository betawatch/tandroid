// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pl5 extends uh0 {
    public final nd3 i;
    public final bu9 j;
    public final ol7 k;
    public final wt3 l;
    public final lff m;
    public final boolean n;
    public final boolean o;
    public final rd3 p;
    public final long q;
    public nx6 r;
    public nac s;
    public tx6 t;

    static {
        ux6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public pl5(tx6 tx6Var, bu9 bu9Var, nd3 nd3Var, ol7 ol7Var, wt3 wt3Var, lff lffVar, rd3 rd3Var, long j, boolean z, int i) {
        this.t = tx6Var;
        this.r = tx6Var.c;
        this.j = bu9Var;
        this.i = nd3Var;
        this.k = ol7Var;
        this.l = wt3Var;
        this.m = lffVar;
        this.p = rd3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static jl5 u(ys5 ys5Var, long j) {
        jl5 jl5Var = null;
        for (int i = 0; i < ys5Var.size(); i++) {
            jl5 jl5Var2 = (jl5) ys5Var.get(i);
            if (jl5Var2.e > j) {
                break;
            }
            if (jl5Var2.x) {
                jl5Var = jl5Var2;
            }
        }
        return jl5Var;
    }

    @Override // uh0
    public final boolean a(tx6 tx6Var) {
        tx6 i = i();
        ox6 ox6Var = i.b;
        ox6Var.getClass();
        ox6 ox6Var2 = tx6Var.b;
        return ox6Var2 != null && ox6Var2.a.equals(ox6Var.a) && ox6Var2.e.equals(ox6Var.e) && Objects.equals(ox6Var2.c, ox6Var.c) && i.c.equals(tx6Var.c);
    }

    @Override // uh0
    public final ly6 c(j47 j47Var, f27 f27Var, long j) {
        cq b = b(j47Var);
        tt3 tt3Var = new tt3(this.d.c, 0, j47Var);
        nac nacVar = this.s;
        cn8 cn8Var = this.g;
        cn8Var.getClass();
        return new fl5(this.i, this.p, this.j, nacVar, this.l, tt3Var, this.m, b, f27Var, this.k, this.n, this.o ? 1 : 0, cn8Var);
    }

    @Override // uh0
    public final synchronized tx6 i() {
        return this.t;
    }

    @Override // uh0
    public final void k() {
        rd3 rd3Var = this.p;
        f27 f27Var = rd3Var.h;
        if (f27Var != null) {
            f27Var.f();
        }
        u48 u48Var = rd3Var.x;
        if (u48Var != null) {
            throw u48Var;
        }
        Uri uri = rd3Var.I;
        if (uri != null) {
            rd3Var.i(uri);
        }
    }

    @Override // uh0
    public final void m(nac nacVar) {
        this.s = nacVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        cn8 cn8Var = this.g;
        cn8Var.getClass();
        wt3 wt3Var = this.l;
        wt3Var.r(myLooper, cn8Var);
        wt3Var.a();
        cq b = b(null);
        ox6 ox6Var = i().b;
        ox6Var.getClass();
        Uri uri = ox6Var.a;
        pc3 pc3Var = this.h;
        pc3Var.getClass();
        Handler q = dkc.q(null);
        rd3 rd3Var = this.p;
        rd3Var.n = q;
        rd3Var.f = b;
        rd3Var.r = this;
        rd3Var.s = pc3Var;
        Map map = Collections.EMPTY_MAP;
        u4f.l(uri, "The uri must be set.");
        w48 w48Var = new w48(((j93) rd3Var.a.b).createDataSource(), new r93(uri, 1, null, map, 0L, -1L, null, 1), 4, rd3Var.b.n());
        u4f.p(rd3Var.h == null);
        f27 f27Var = new f27("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        rd3Var.h = f27Var;
        f27Var.w0(w48Var, rd3Var, rd3Var.c.u3(w48Var.c));
    }

    @Override // uh0
    public final void q() {
        rd3 rd3Var = this.p;
        HashMap hashMap = rd3Var.d;
        rd3Var.I = null;
        rd3Var.J = null;
        rd3Var.w = null;
        dl5 dl5Var = rd3Var.y;
        if (dl5Var != null) {
            dl5Var.f();
        }
        rd3Var.E = null;
        rd3Var.F = null;
        rd3Var.G = null;
        rd3Var.H = null;
        rd3Var.x = null;
        rd3Var.M = -9223372036854775807L;
        rd3Var.h.f0(null);
        rd3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((qd3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((pd3) it2.next()).c.f0(null);
            }
        }
        rd3Var.n.removeCallbacksAndMessages(null);
        rd3Var.n = null;
        rd3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // uh0
    public final synchronized void t(tx6 tx6Var) {
        this.t = tx6Var;
    }

    public final void v(ol5 ol5Var) {
        long j;
        vta vtaVar;
        long j2;
        long j3;
        long j4;
        boolean z = ol5Var.p;
        boolean z2 = ol5Var.g;
        ys5 ys5Var = ol5Var.r;
        long j5 = ol5Var.u;
        long j6 = ol5Var.e;
        byte b = ol5Var.d;
        long j7 = ol5Var.h;
        long i0 = z ? dkc.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        rd3 rd3Var = this.p;
        rd3Var.w.getClass();
        lff lffVar = new lff((byte) 20);
        if (rd3Var.L) {
            nl5 nl5Var = ol5Var.v;
            long j9 = nl5Var.c;
            long j10 = nl5Var.d;
            long j11 = j7 - rd3Var.M;
            boolean z3 = ol5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = ol5Var.p ? dkc.T(dkc.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = dkc.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || ol5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * ol5Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = dkc.j(j2, T, j14);
            nx6 nx6Var = i().c;
            boolean z4 = false;
            boolean z5 = nx6Var.d == -3.4028235E38f && nx6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            mx6 a = this.r.a();
            a.a = dkc.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            nx6 nx6Var2 = new nx6(a);
            this.r = nx6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - dkc.T(nx6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                jl5 u = u(ol5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (ys5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    ll5 ll5Var = (ll5) ys5Var.get(dkc.d(ys5Var, Long.valueOf(j6), true));
                    jl5 u2 = u(ll5Var.y, j6);
                    j3 = u2 != null ? u2.e : ll5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && ol5Var.f) {
                z4 = true;
            }
            vtaVar = new vta(j8, i0, j12, ol5Var.u, j11, j4, true, !z3, z4, lffVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || ys5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((ll5) ys5Var.get(dkc.d(ys5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = ol5Var.u;
            vtaVar = new vta(j8, i0, j16, j16, 0L, j, true, false, true, lffVar, i(), null);
        }
        n(vtaVar);
    }
}
