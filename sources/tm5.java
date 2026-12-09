// default package

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tm5 extends ai0 {
    public final sd3 i;
    public final xu9 j;
    public final um7 k;
    public final au3 l;
    public final egf m;
    public final boolean n;
    public final boolean o;
    public final wd3 p;
    public final long q;
    public sy6 r;
    public hbc s;
    public yy6 t;

    static {
        zy6.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tm5(yy6 yy6Var, xu9 xu9Var, sd3 sd3Var, um7 um7Var, au3 au3Var, egf egfVar, wd3 wd3Var, long j, boolean z, int i) {
        this.t = yy6Var;
        this.r = yy6Var.c;
        this.j = xu9Var;
        this.i = sd3Var;
        this.k = um7Var;
        this.l = au3Var;
        this.m = egfVar;
        this.p = wd3Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static nm5 u(cu5 cu5Var, long j) {
        nm5 nm5Var = null;
        for (int i = 0; i < cu5Var.size(); i++) {
            nm5 nm5Var2 = (nm5) cu5Var.get(i);
            if (nm5Var2.e > j) {
                break;
            }
            if (nm5Var2.x) {
                nm5Var = nm5Var2;
            }
        }
        return nm5Var;
    }

    @Override // ai0
    public final boolean a(yy6 yy6Var) {
        yy6 i = i();
        ty6 ty6Var = i.b;
        ty6Var.getClass();
        ty6 ty6Var2 = yy6Var.b;
        return ty6Var2 != null && ty6Var2.a.equals(ty6Var.a) && ty6Var2.e.equals(ty6Var.e) && Objects.equals(ty6Var2.c, ty6Var.c) && i.c.equals(yy6Var.c);
    }

    @Override // ai0
    public final qz6 c(n57 n57Var, j37 j37Var, long j) {
        jq b = b(n57Var);
        xt3 xt3Var = new xt3(this.d.c, 0, n57Var);
        hbc hbcVar = this.s;
        jo8 jo8Var = this.g;
        jo8Var.getClass();
        return new jm5(this.i, this.p, this.j, hbcVar, this.l, xt3Var, this.m, b, j37Var, this.k, this.n, this.o ? 1 : 0, jo8Var);
    }

    @Override // ai0
    public final synchronized yy6 i() {
        return this.t;
    }

    @Override // ai0
    public final void k() {
        wd3 wd3Var = this.p;
        j37 j37Var = wd3Var.h;
        if (j37Var != null) {
            j37Var.f();
        }
        c68 c68Var = wd3Var.x;
        if (c68Var != null) {
            throw c68Var;
        }
        Uri uri = wd3Var.I;
        if (uri != null) {
            wd3Var.j(uri);
        }
    }

    @Override // ai0
    public final void m(hbc hbcVar) {
        this.s = hbcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        jo8 jo8Var = this.g;
        jo8Var.getClass();
        au3 au3Var = this.l;
        au3Var.h(myLooper, jo8Var);
        au3Var.a();
        jq b = b(null);
        ty6 ty6Var = i().b;
        ty6Var.getClass();
        Uri uri = ty6Var.a;
        uc3 uc3Var = this.h;
        uc3Var.getClass();
        Handler q = wkc.q(null);
        wd3 wd3Var = this.p;
        wd3Var.n = q;
        wd3Var.f = b;
        wd3Var.r = this;
        wd3Var.s = uc3Var;
        Map map = Collections.EMPTY_MAP;
        p5f.l(uri, "The uri must be set.");
        e68 e68Var = new e68(((o93) wd3Var.a.b).createDataSource(), new w93(uri, 1, null, map, 0L, -1L, null, 1), 4, wd3Var.b.d());
        p5f.p(wd3Var.h == null);
        j37 j37Var = new j37("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        wd3Var.h = j37Var;
        j37Var.y0(e68Var, wd3Var, wd3Var.c.u3(e68Var.c));
    }

    @Override // ai0
    public final void q() {
        wd3 wd3Var = this.p;
        HashMap hashMap = wd3Var.d;
        wd3Var.I = null;
        wd3Var.J = null;
        wd3Var.w = null;
        hm5 hm5Var = wd3Var.y;
        if (hm5Var != null) {
            hm5Var.f();
        }
        wd3Var.E = null;
        wd3Var.F = null;
        wd3Var.G = null;
        wd3Var.H = null;
        wd3Var.x = null;
        wd3Var.M = -9223372036854775807L;
        wd3Var.h.h0(null);
        wd3Var.h = null;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((vd3) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((ud3) it2.next()).c.h0(null);
            }
        }
        wd3Var.n.removeCallbacksAndMessages(null);
        wd3Var.n = null;
        wd3Var.s = null;
        hashMap.clear();
        this.l.release();
    }

    @Override // ai0
    public final synchronized void t(yy6 yy6Var) {
        this.t = yy6Var;
    }

    public final void v(sm5 sm5Var) {
        long j;
        sua suaVar;
        long j2;
        long j3;
        long j4;
        boolean z = sm5Var.p;
        boolean z2 = sm5Var.g;
        cu5 cu5Var = sm5Var.r;
        long j5 = sm5Var.u;
        long j6 = sm5Var.e;
        byte b = sm5Var.d;
        long j7 = sm5Var.h;
        long i0 = z ? wkc.i0(j7) : -9223372036854775807L;
        long j8 = (b == 2 || b == 1) ? i0 : -9223372036854775807L;
        wd3 wd3Var = this.p;
        wd3Var.w.getClass();
        egf egfVar = new egf((byte) 20);
        if (wd3Var.L) {
            rm5 rm5Var = sm5Var.v;
            long j9 = rm5Var.c;
            long j10 = rm5Var.d;
            long j11 = j7 - wd3Var.M;
            boolean z3 = sm5Var.o;
            long j12 = z3 ? j11 + j5 : -9223372036854775807L;
            long T = sm5Var.p ? wkc.T(wkc.E(this.q)) - (j7 + j5) : 0L;
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                j2 = wkc.T(j13);
            } else {
                j2 = (j6 != -9223372036854775807L ? j5 - j6 : (j10 == -9223372036854775807L || sm5Var.n == -9223372036854775807L) ? j9 != -9223372036854775807L ? j9 : 3 * sm5Var.m : j10) + T;
            }
            long j14 = j5 + T;
            long j15 = wkc.j(j2, T, j14);
            sy6 sy6Var = i().c;
            boolean z4 = false;
            boolean z5 = sy6Var.d == -3.4028235E38f && sy6Var.e == -3.4028235E38f && j9 == -9223372036854775807L && j10 == -9223372036854775807L;
            ry6 a = this.r.a();
            a.a = wkc.i0(j15);
            a.d = z5 ? 1.0f : this.r.d;
            a.e = z5 ? 1.0f : this.r.e;
            sy6 sy6Var2 = new sy6(a);
            this.r = sy6Var2;
            if (j6 == -9223372036854775807L) {
                j6 = j14 - wkc.T(sy6Var2.a);
            }
            if (z2) {
                j4 = j6;
            } else {
                nm5 u = u(sm5Var.s, j6);
                if (u != null) {
                    j3 = u.e;
                } else if (cu5Var.isEmpty()) {
                    j4 = 0;
                } else {
                    pm5 pm5Var = (pm5) cu5Var.get(wkc.d(cu5Var, Long.valueOf(j6), true));
                    nm5 u2 = u(pm5Var.y, j6);
                    j3 = u2 != null ? u2.e : pm5Var.e;
                }
                j4 = j3;
            }
            if (b == 2 && sm5Var.f) {
                z4 = true;
            }
            suaVar = new sua(j8, i0, j12, sm5Var.u, j11, j4, true, !z3, z4, egfVar, i(), this.r);
        } else {
            if (j6 == -9223372036854775807L || cu5Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((pm5) cu5Var.get(wkc.d(cu5Var, Long.valueOf(j6), true))).e;
                }
                j = j6;
            }
            long j16 = sm5Var.u;
            suaVar = new sua(j8, i0, j16, j16, 0L, j, true, false, true, egfVar, i(), null);
        }
        n(suaVar);
    }
}
