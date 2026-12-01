// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class gk5 extends ch0 {
    public final oc3 i;
    public final l25 j;
    public final dk7 k;
    public final ws3 l;
    public final rcf m;
    public final boolean n;
    public final boolean o;
    public final sc3 p;
    public final long q;
    public cw6 r;
    public a8c s;
    public iw6 t;

    static {
        jw6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public gk5(iw6 iw6Var, l25 l25Var, oc3 oc3Var, dk7 dk7Var, ws3 ws3Var, rcf rcfVar, sc3 sc3Var, long j, boolean z, int i) {
        this.t = iw6Var;
        this.r = iw6Var.c;
        this.j = l25Var;
        this.i = oc3Var;
        this.k = dk7Var;
        this.l = ws3Var;
        this.m = rcfVar;
        this.p = sc3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static ak5 u(or5 or5Var, long j) {
        ak5 ak5Var = null;
        for (int i = 0; i < or5Var.size(); i++) {
            ak5 ak5Var2 = (ak5) or5Var.get(i);
            if (ak5Var2.e > j) {
                break;
            }
            if (ak5Var2.x) {
                ak5Var = ak5Var2;
            }
        }
        return ak5Var;
    }

    @Override // ch0
    public final boolean a(iw6 iw6Var) {
        iw6 i = i();
        dw6 dw6Var = i.b;
        dw6Var.getClass();
        dw6 dw6Var2 = iw6Var.b;
        return dw6Var2 != null && dw6Var2.a.equals(dw6Var.a) && dw6Var2.e.equals(dw6Var.e) && Objects.equals(dw6Var2.c, dw6Var.c) && i.c.equals(iw6Var.c);
    }

    @Override // ch0
    public final bx6 c(y27 y27Var, u07 u07Var, long j) {
        jp b = b(y27Var);
        ts3 ts3Var = new ts3(this.d.c, 0, y27Var);
        a8c a8cVar = this.s;
        yk8 yk8Var = this.g;
        yk8Var.getClass();
        return new wj5(this.i, this.p, this.j, a8cVar, this.l, ts3Var, this.m, b, u07Var, this.k, this.n, this.o ? 1 : 0, yk8Var);
    }

    @Override // ch0
    public final synchronized iw6 i() {
        return this.t;
    }

    @Override // ch0
    public final void k() {
        sc3 sc3Var = this.p;
        u07 u07Var = sc3Var.h;
        if (u07Var != null) {
            u07Var.g();
        }
        q28 q28Var = sc3Var.x;
        if (q28Var != null) {
            throw q28Var;
        }
        Uri uri = sc3Var.I;
        if (uri != null) {
            sc3Var.i(uri);
        }
    }

    @Override // ch0
    public final void m(a8c a8cVar) {
        this.s = a8cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        yk8 yk8Var = this.g;
        yk8Var.getClass();
        ws3 ws3Var = this.l;
        ws3Var.w(myLooper, yk8Var);
        ws3Var.a();
        jp b = b(null);
        dw6 dw6Var = i().b;
        dw6Var.getClass();
        Uri uri = dw6Var.a;
        rb3 rb3Var = this.h;
        rb3Var.getClass();
        Handler q = mhc.q(null);
        sc3 sc3Var = this.p;
        sc3Var.n = q;
        sc3Var.f = b;
        sc3Var.r = this;
        sc3Var.s = rb3Var;
        Map map = Collections.EMPTY_MAP;
        y1f.l(uri, "The uri must be set.");
        s28 s28Var = new s28(((l83) sc3Var.a.a).createDataSource(), new t83(uri, 1, null, map, 0L, -1L, null, 1), 4, sc3Var.b.f());
        y1f.p(sc3Var.h == null);
        u07 u07Var = new u07("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        sc3Var.h = u07Var;
        u07Var.x0(s28Var, sc3Var, sc3Var.c.v3(s28Var.c));
    }

    @Override // ch0
    public final void q() {
        sc3 sc3Var = this.p;
        HashMap hashMap = sc3Var.d;
        sc3Var.I = null;
        sc3Var.J = null;
        sc3Var.w = null;
        uj5 uj5Var = sc3Var.y;
        if (uj5Var != null) {
            uj5Var.f();
        }
        sc3Var.E = null;
        sc3Var.F = null;
        sc3Var.G = null;
        sc3Var.H = null;
        sc3Var.x = null;
        sc3Var.M = -9223372036854775807L;
        sc3Var.h.g0(null);
        sc3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((rc3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((qc3) it2.next()).c.g0(null);
            }
        }
        sc3Var.n.removeCallbacksAndMessages(null);
        sc3Var.n = null;
        sc3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // ch0
    public final synchronized void t(iw6 iw6Var) {
        this.t = iw6Var;
    }

    public final void v(fk5 fk5Var) {
        long j;
        gra graVar;
        long j2;
        long j3;
        long j4;
        boolean z = fk5Var.p;
        boolean z2 = fk5Var.g;
        or5 or5Var = fk5Var.r;
        long j5 = fk5Var.u;
        long j6 = fk5Var.e;
        byte b = fk5Var.d;
        long j7 = fk5Var.h;
        long i0 = z ? mhc.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        sc3 sc3Var = this.p;
        sc3Var.w.getClass();
        rcf rcfVar = new rcf((byte) 20);
        if (sc3Var.L) {
            ek5 ek5Var = fk5Var.v;
            long j9 = ek5Var.c;
            long j10 = ek5Var.d;
            long j11 = j7 - sc3Var.M;
            boolean z3 = fk5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = fk5Var.p ? mhc.T(mhc.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = mhc.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || fk5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * fk5Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = mhc.j(j2, T, j14);
            cw6 cw6Var = i().c;
            boolean z4 = false;
            boolean z5 = cw6Var.d == -3.4028235E38f && cw6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            bw6 a = this.r.a();
            a.a = mhc.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            cw6 cw6Var2 = new cw6(a);
            this.r = cw6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - mhc.T(cw6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                ak5 u = u(fk5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (or5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    ck5 ck5Var = (ck5) or5Var.get(mhc.d(or5Var, Long.valueOf(j6), true));
                    ak5 u2 = u(ck5Var.y, j6);
                    j3 = u2 != null ? u2.e : ck5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && fk5Var.f) {
                z4 = true;
            }
            graVar = new gra(j8, i0, j12, fk5Var.u, j11, j4, true, !z3, z4, rcfVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || or5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((ck5) or5Var.get(mhc.d(or5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = fk5Var.u;
            graVar = new gra(j8, i0, j16, j16, 0L, j, true, false, true, rcfVar, i(), null);
        }
        n(graVar);
    }
}
