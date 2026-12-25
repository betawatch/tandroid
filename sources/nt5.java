// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nt5 extends nj0 {
    public final bh3 i;
    public final ob5 j;
    public final fo2 k;
    public final jy3 l;
    public final jxe m;
    public final boolean n;
    public final boolean o;
    public final fh3 p;
    public final long q;
    public x57 r;
    public kmc s;
    public d67 t;

    static {
        e67.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public nt5(d67 d67Var, ob5 ob5Var, bh3 bh3Var, fo2 fo2Var, jy3 jy3Var, jxe jxeVar, fh3 fh3Var, long j, boolean z, int i) {
        this.t = d67Var;
        this.r = d67Var.c;
        this.j = ob5Var;
        this.i = bh3Var;
        this.k = fo2Var;
        this.l = jy3Var;
        this.m = jxeVar;
        this.p = fh3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static ht5 u(x06 x06Var, long j) {
        ht5 ht5Var = null;
        for (int i = 0; i < x06Var.size(); i++) {
            ht5 ht5Var2 = (ht5) x06Var.get(i);
            if (ht5Var2.e > j) {
                break;
            }
            if (ht5Var2.x) {
                ht5Var = ht5Var2;
            }
        }
        return ht5Var;
    }

    @Override // nj0
    public final boolean a(d67 d67Var) {
        d67 i = i();
        y57 y57Var = i.b;
        y57Var.getClass();
        y57 y57Var2 = d67Var.b;
        return y57Var2 != null && y57Var2.a.equals(y57Var.a) && y57Var2.e.equals(y57Var.e) && Objects.equals(y57Var2.c, y57Var.c) && i.c.equals(d67Var.c);
    }

    @Override // nj0
    public final u67 c(qc7 qc7Var, z63 z63Var, long j) {
        lr b = b(qc7Var);
        gy3 gy3Var = new gy3(this.d.c, 0, qc7Var);
        kmc kmcVar = this.s;
        jw8 jw8Var = this.g;
        jw8Var.getClass();
        return new dt5(this.i, this.p, this.j, kmcVar, this.l, gy3Var, this.m, b, z63Var, this.k, this.n, this.o ? 1 : 0, jw8Var);
    }

    @Override // nj0
    public final synchronized d67 i() {
        return this.t;
    }

    @Override // nj0
    public final void k() {
        fh3 fh3Var = this.p;
        ma7 ma7Var = fh3Var.h;
        if (ma7Var != null) {
            ma7Var.g();
        }
        be8 be8Var = fh3Var.x;
        if (be8Var != null) {
            throw be8Var;
        }
        Uri uri = fh3Var.L;
        if (uri != null) {
            fh3Var.i(uri);
        }
    }

    @Override // nj0
    public final void m(kmc kmcVar) {
        this.s = kmcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        jw8 jw8Var = this.g;
        jw8Var.getClass();
        jy3 jy3Var = this.l;
        jy3Var.g0(myLooper, jw8Var);
        jy3Var.d();
        lr b = b(null);
        y57 y57Var = i().b;
        y57Var.getClass();
        Uri uri = y57Var.a;
        wf3 wf3Var = this.h;
        wf3Var.getClass();
        Handler r = swc.r(null);
        fh3 fh3Var = this.p;
        fh3Var.n = r;
        fh3Var.f = b;
        fh3Var.r = this;
        fh3Var.s = wf3Var;
        Map map = Collections.EMPTY_MAP;
        tjf.l(uri, "The uri must be set.");
        de8 de8Var = new de8(((ic3) fh3Var.a.a).createDataSource(), new qc3(uri, 1, null, map, 0L, -1L, null, 1), 4, fh3Var.b.g());
        tjf.q(fh3Var.h == null);
        ma7 ma7Var = new ma7("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        fh3Var.h = ma7Var;
        ma7Var.C0(de8Var, fh3Var, fh3Var.c.g(de8Var.c));
    }

    @Override // nj0
    public final void q() {
        fh3 fh3Var = this.p;
        HashMap hashMap = fh3Var.d;
        fh3Var.L = null;
        fh3Var.M = null;
        fh3Var.w = null;
        bt5 bt5Var = fh3Var.y;
        if (bt5Var != null) {
            bt5Var.f();
        }
        fh3Var.H = null;
        fh3Var.I = null;
        fh3Var.J = null;
        fh3Var.K = null;
        fh3Var.x = null;
        fh3Var.P = -9223372036854775807L;
        fh3Var.h.l0(null);
        fh3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((eh3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((dh3) it2.next()).c.l0(null);
            }
        }
        fh3Var.n.removeCallbacksAndMessages(null);
        fh3Var.n = null;
        fh3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // nj0
    public final synchronized void t(d67 d67Var) {
        this.t = d67Var;
    }

    public final void v(mt5 mt5Var) {
        long j;
        t4b t4bVar;
        long j2;
        long j3;
        long j4;
        boolean z = mt5Var.p;
        boolean z2 = mt5Var.g;
        x06 x06Var = mt5Var.r;
        long j5 = mt5Var.u;
        long j6 = mt5Var.e;
        byte b = mt5Var.d;
        long j7 = mt5Var.h;
        long n0 = z ? swc.n0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? n0 : -9223372036854775807L;
        fh3 fh3Var = this.p;
        fh3Var.w.getClass();
        mqf mqfVar = new mqf((byte) 21);
        if (fh3Var.O) {
            lt5 lt5Var = mt5Var.v;
            long j9 = lt5Var.c;
            long j10 = lt5Var.d;
            long j11 = j7 - fh3Var.P;
            boolean z3 = mt5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long X = mt5Var.p ? swc.X(swc.G(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = swc.X(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || mt5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * mt5Var.m : j10) + X;
            }
            long j14 = j5 + X;
            long k = swc.k(j2, X, j14);
            x57 x57Var = i().c;
            boolean z4 = false;
            boolean z5 = x57Var.d == -3.4028235E38f && x57Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            w57 a = this.r.a();
            a.a = swc.n0(k);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            x57 x57Var2 = new x57(a);
            this.r = x57Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - swc.X(x57Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                ht5 u = u(mt5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (x06Var.isEmpty()) {
                    j4 = 0;
                } else {
                    jt5 jt5Var = (jt5) x06Var.get(swc.d(x06Var, Long.valueOf(j6), true));
                    ht5 u2 = u(jt5Var.y, j6);
                    j3 = u2 != null ? u2.e : jt5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && mt5Var.f) {
                z4 = true;
            }
            t4bVar = new t4b(j8, n0, j12, mt5Var.u, j11, j4, true, !z3, z4, mqfVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || x06Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((jt5) x06Var.get(swc.d(x06Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j15 = mt5Var.u;
            t4bVar = new t4b(j8, n0, j15, j15, 0L, j, true, false, true, mqfVar, i(), null);
        }
        n(t4bVar);
    }
}
