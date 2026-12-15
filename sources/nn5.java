// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nn5 extends bi0 {
    public final ee3 i;
    public final ui9 j;
    public final en7 k;
    public final mu3 l;
    public final ohf m;
    public final boolean n;
    public final boolean o;
    public final ie3 p;
    public final long q;
    public bz6 r;
    public ucc s;
    public hz6 t;

    static {
        iz6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public nn5(hz6 hz6Var, ui9 ui9Var, ee3 ee3Var, en7 en7Var, mu3 mu3Var, ohf ohfVar, ie3 ie3Var, long j, boolean z, int i) {
        this.t = hz6Var;
        this.r = hz6Var.c;
        this.j = ui9Var;
        this.i = ee3Var;
        this.k = en7Var;
        this.l = mu3Var;
        this.m = ohfVar;
        this.p = ie3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static hn5 u(wu5 wu5Var, long j) {
        hn5 hn5Var = null;
        for (int i = 0; i < wu5Var.size(); i++) {
            hn5 hn5Var2 = (hn5) wu5Var.get(i);
            if (hn5Var2.e > j) {
                break;
            }
            if (hn5Var2.x) {
                hn5Var = hn5Var2;
            }
        }
        return hn5Var;
    }

    @Override // bi0
    public final boolean a(hz6 hz6Var) {
        hz6 i = i();
        cz6 cz6Var = i.b;
        cz6Var.getClass();
        cz6 cz6Var2 = hz6Var.b;
        return cz6Var2 != null && cz6Var2.a.equals(cz6Var.a) && cz6Var2.e.equals(cz6Var.e) && Objects.equals(cz6Var2.c, cz6Var.c) && i.c.equals(hz6Var.c);
    }

    @Override // bi0
    public final zz6 c(w57 w57Var, s37 s37Var, long j) {
        kq b = b(w57Var);
        ju3 ju3Var = new ju3(this.d.c, 0, w57Var);
        ucc uccVar = this.s;
        zo8 zo8Var = this.g;
        zo8Var.getClass();
        return new dn5(this.i, this.p, this.j, uccVar, this.l, ju3Var, this.m, b, s37Var, this.k, this.n, this.o ? 1 : 0, zo8Var);
    }

    @Override // bi0
    public final synchronized hz6 i() {
        return this.t;
    }

    @Override // bi0
    public final void k() {
        ie3 ie3Var = this.p;
        s37 s37Var = ie3Var.h;
        if (s37Var != null) {
            s37Var.b();
        }
        s68 s68Var = ie3Var.x;
        if (s68Var != null) {
            throw s68Var;
        }
        Uri uri = ie3Var.I;
        if (uri != null) {
            ie3Var.j(uri);
        }
    }

    @Override // bi0
    public final void m(ucc uccVar) {
        this.s = uccVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        zo8 zo8Var = this.g;
        zo8Var.getClass();
        mu3 mu3Var = this.l;
        mu3Var.n(myLooper, zo8Var);
        mu3Var.a();
        kq b = b(null);
        cz6 cz6Var = i().b;
        cz6Var.getClass();
        Uri uri = cz6Var.a;
        gd3 gd3Var = this.h;
        gd3Var.getClass();
        Handler q = gmc.q(null);
        ie3 ie3Var = this.p;
        ie3Var.n = q;
        ie3Var.f = b;
        ie3Var.r = this;
        ie3Var.s = gd3Var;
        Map map = Collections.EMPTY_MAP;
        a7f.l(uri, "The uri must be set.");
        u68 u68Var = new u68(((aa3) ie3Var.a.a).createDataSource(), new ia3(uri, 1, null, map, 0L, -1L, null, 1), 4, ie3Var.b.c());
        a7f.p(ie3Var.h == null);
        s37 s37Var = new s37("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        ie3Var.h = s37Var;
        s37Var.s0(u68Var, ie3Var, ie3Var.c.v3(u68Var.c));
    }

    @Override // bi0
    public final void q() {
        ie3 ie3Var = this.p;
        HashMap hashMap = ie3Var.d;
        ie3Var.I = null;
        ie3Var.J = null;
        ie3Var.w = null;
        bn5 bn5Var = ie3Var.y;
        if (bn5Var != null) {
            bn5Var.f();
        }
        ie3Var.E = null;
        ie3Var.F = null;
        ie3Var.G = null;
        ie3Var.H = null;
        ie3Var.x = null;
        ie3Var.M = -9223372036854775807L;
        ie3Var.h.d0(null);
        ie3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((he3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((ge3) it2.next()).c.d0(null);
            }
        }
        ie3Var.n.removeCallbacksAndMessages(null);
        ie3Var.n = null;
        ie3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // bi0
    public final synchronized void t(hz6 hz6Var) {
        this.t = hz6Var;
    }

    public final void v(mn5 mn5Var) {
        long j;
        uva uvaVar;
        long j2;
        long j3;
        long j4;
        boolean z = mn5Var.p;
        boolean z2 = mn5Var.g;
        wu5 wu5Var = mn5Var.r;
        long j5 = mn5Var.u;
        long j6 = mn5Var.e;
        byte b = mn5Var.d;
        long j7 = mn5Var.h;
        long i0 = z ? gmc.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        ie3 ie3Var = this.p;
        ie3Var.w.getClass();
        ohf ohfVar = new ohf((byte) 20);
        if (ie3Var.L) {
            ln5 ln5Var = mn5Var.v;
            long j9 = ln5Var.c;
            long j10 = ln5Var.d;
            long j11 = j7 - ie3Var.M;
            boolean z3 = mn5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = mn5Var.p ? gmc.T(gmc.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = gmc.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || mn5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * mn5Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = gmc.j(j2, T, j14);
            bz6 bz6Var = i().c;
            boolean z4 = false;
            boolean z5 = bz6Var.d == -3.4028235E38f && bz6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            az6 a = this.r.a();
            a.a = gmc.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            bz6 bz6Var2 = new bz6(a);
            this.r = bz6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - gmc.T(bz6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                hn5 u = u(mn5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (wu5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    jn5 jn5Var = (jn5) wu5Var.get(gmc.d(wu5Var, Long.valueOf(j6), true));
                    hn5 u2 = u(jn5Var.y, j6);
                    j3 = u2 != null ? u2.e : jn5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && mn5Var.f) {
                z4 = true;
            }
            uvaVar = new uva(j8, i0, j12, mn5Var.u, j11, j4, true, !z3, z4, ohfVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || wu5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((jn5) wu5Var.get(gmc.d(wu5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = mn5Var.u;
            uvaVar = new uva(j8, i0, j16, j16, 0L, j, true, false, true, ohfVar, i(), null);
        }
        n(uvaVar);
    }
}
