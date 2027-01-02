// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ti5 extends ki0 {
    public final gb3 i;
    public final o53 j;
    public final qh7 k;
    public final fs3 l;
    public final kfi m;
    public final boolean n;
    public final boolean o;
    public final kb3 p;
    public final long q;
    public ju6 r;
    public m9f s;
    public pu6 t;

    static {
        qu6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ti5(pu6 pu6Var, o53 o53Var, gb3 gb3Var, qh7 qh7Var, fs3 fs3Var, kfi kfiVar, kb3 kb3Var, long j, boolean z, int i) {
        this.t = pu6Var;
        this.r = pu6Var.c;
        this.j = o53Var;
        this.i = gb3Var;
        this.k = qh7Var;
        this.l = fs3Var;
        this.m = kfiVar;
        this.p = kb3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static ni5 u(xp5 xp5Var, long j) {
        ni5 ni5Var = null;
        for (int i = 0; i < xp5Var.size(); i++) {
            ni5 ni5Var2 = (ni5) xp5Var.get(i);
            if (ni5Var2.e > j) {
                break;
            }
            if (ni5Var2.x) {
                ni5Var = ni5Var2;
            }
        }
        return ni5Var;
    }

    @Override // ki0
    public final boolean a(pu6 pu6Var) {
        pu6 i = i();
        ku6 ku6Var = i.b;
        ku6Var.getClass();
        ku6 ku6Var2 = pu6Var.b;
        return ku6Var2 != null && ku6Var2.a.equals(ku6Var.a) && ku6Var2.e.equals(ku6Var.e) && Objects.equals(ku6Var2.c, ku6Var.c) && i.c.equals(pu6Var.c);
    }

    @Override // ki0
    public final hv6 c(c17 c17Var, qg2 qg2Var, long j) {
        yq b = b(c17Var);
        cs3 cs3Var = new cs3(this.d.c, 0, c17Var);
        m9f m9fVar = this.s;
        yi8 yi8Var = this.g;
        yi8Var.getClass();
        return new ji5(this.i, this.p, this.j, m9fVar, this.l, cs3Var, this.m, b, qg2Var, this.k, this.n, this.o ? 1 : 0, yi8Var);
    }

    @Override // ki0
    public final synchronized pu6 i() {
        return this.t;
    }

    @Override // ki0
    public final void k() {
        kb3 kb3Var = this.p;
        yy6 yy6Var = kb3Var.h;
        if (yy6Var != null) {
            yy6Var.e();
        }
        u18 u18Var = kb3Var.x;
        if (u18Var != null) {
            throw u18Var;
        }
        Uri uri = kb3Var.L;
        if (uri != null) {
            kb3Var.i(uri);
        }
    }

    @Override // ki0
    public final void m(m9f m9fVar) {
        this.s = m9fVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        yi8 yi8Var = this.g;
        yi8Var.getClass();
        fs3 fs3Var = this.l;
        fs3Var.h(myLooper, yi8Var);
        fs3Var.a();
        yq b = b(null);
        ku6 ku6Var = i().b;
        ku6Var.getClass();
        Uri uri = ku6Var.a;
        aa3 aa3Var = this.h;
        aa3Var.getClass();
        Handler r = ojf.r(null);
        kb3 kb3Var = this.p;
        kb3Var.n = r;
        kb3Var.f = b;
        kb3Var.r = this;
        kb3Var.s = aa3Var;
        Map map = Collections.EMPTY_MAP;
        d7i.l(uri, "The uri must be set.");
        w18 w18Var = new w18(((n63) kb3Var.a.b).createDataSource(), new v63(uri, 1, null, map, 0L, -1L, null, 1), 4, kb3Var.b.f());
        d7i.q(kb3Var.h == null);
        yy6 yy6Var = new yy6("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        kb3Var.h = yy6Var;
        yy6Var.v0(w18Var, kb3Var, kb3Var.c.e(w18Var.c));
    }

    @Override // ki0
    public final void q() {
        kb3 kb3Var = this.p;
        HashMap hashMap = kb3Var.d;
        kb3Var.L = null;
        kb3Var.M = null;
        kb3Var.w = null;
        hi5 hi5Var = kb3Var.y;
        if (hi5Var != null) {
            hi5Var.f();
        }
        kb3Var.H = null;
        kb3Var.I = null;
        kb3Var.J = null;
        kb3Var.K = null;
        kb3Var.x = null;
        kb3Var.P = -9223372036854775807L;
        kb3Var.h.h0(null);
        kb3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((jb3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((ib3) it2.next()).c.h0(null);
            }
        }
        kb3Var.n.removeCallbacksAndMessages(null);
        kb3Var.n = null;
        kb3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // ki0
    public final synchronized void t(pu6 pu6Var) {
        this.t = pu6Var;
    }

    public final void v(si5 si5Var) {
        long j;
        qka qkaVar;
        long j2;
        long j3;
        long j4;
        boolean z = si5Var.p;
        boolean z2 = si5Var.g;
        xp5 xp5Var = si5Var.r;
        long j5 = si5Var.u;
        long j6 = si5Var.e;
        byte b = si5Var.d;
        long j7 = si5Var.h;
        long n0 = z ? ojf.n0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? n0 : -9223372036854775807L;
        kb3 kb3Var = this.p;
        kb3Var.w.getClass();
        asi asiVar = new asi((byte) 21);
        if (kb3Var.O) {
            ri5 ri5Var = si5Var.v;
            long j9 = ri5Var.c;
            long j10 = ri5Var.d;
            long j11 = j7 - kb3Var.P;
            boolean z3 = si5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long X = si5Var.p ? ojf.X(ojf.G(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = ojf.X(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || si5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * si5Var.m : j10) + X;
            }
            long j14 = j5 + X;
            long k = ojf.k(j2, X, j14);
            ju6 ju6Var = i().c;
            boolean z4 = false;
            boolean z5 = ju6Var.d == -3.4028235E38f && ju6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            iu6 a = this.r.a();
            a.a = ojf.n0(k);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            ju6 ju6Var2 = new ju6(a);
            this.r = ju6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - ojf.X(ju6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                ni5 u = u(si5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (xp5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    pi5 pi5Var = (pi5) xp5Var.get(ojf.d(xp5Var, Long.valueOf(j6), true));
                    ni5 u2 = u(pi5Var.y, j6);
                    j3 = u2 != null ? u2.e : pi5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && si5Var.f) {
                z4 = true;
            }
            qkaVar = new qka(j8, n0, j12, si5Var.u, j11, j4, true, !z3, z4, asiVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || xp5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((pi5) xp5Var.get(ojf.d(xp5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j15 = si5Var.u;
            qkaVar = new qka(j8, n0, j15, j15, 0L, j, true, false, true, asiVar, i(), null);
        }
        n(qkaVar);
    }
}
