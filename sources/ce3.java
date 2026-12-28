// default package

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ce3 implements gh6 {
    public final Uri a;
    public final HashSet b;
    public final w37 c;
    public final h93 d;
    public sn5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ ee3 y;

    public ce3(ee3 ee3Var, Uri uri, String str) {
        this.y = ee3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new w37("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((f93) ee3Var.a.b).createDataSource();
    }

    @Override // gh6
    public final void E(jh6 jh6Var, long j, long j2) {
        e78 e78Var = (e78) jh6Var;
        xn5 xn5Var = (xn5) e78Var.f;
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        if (xn5Var instanceof sn5) {
            d((sn5) xn5Var, eh6Var);
            this.y.f.q(eh6Var, 4);
        } else {
            c78 b = c78.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(eh6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // gh6
    public final void R(jh6 jh6Var, long j, long j2, int i) {
        e78 e78Var = (e78) jh6Var;
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        if (i != 0) {
            cab cabVar = e78Var.d;
            dh6Var.d = cabVar.c;
            dh6Var.e = cabVar.d;
            dh6Var.f = j2;
            dh6Var.g = cabVar.b;
        }
        this.y.f.v(new eh6(dh6Var), e78Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        sn5 sn5Var = this.e;
        Uri uri = this.a;
        if (sn5Var != null) {
            rn5 rn5Var = sn5Var.v;
            if (rn5Var.a != -9223372036854775807L || rn5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                sn5 sn5Var2 = this.e;
                if (sn5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(sn5Var2.k + sn5Var2.r.size()));
                    sn5 sn5Var3 = this.e;
                    if (sn5Var3.n != -9223372036854775807L) {
                        dv5 dv5Var = sn5Var3.s;
                        int size = dv5Var.size();
                        if (!dv5Var.isEmpty() && ((nn5) pph.c(dv5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                rn5 rn5Var2 = this.e.v;
                if (rn5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", rn5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        ee3 ee3Var = this.y;
        d78 a = ee3Var.b.a(ee3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        evh.l(uri, "The uri must be set.");
        ewf ewfVar = new ewf(this.d, new n93(uri, 1, null, map, 0L, -1L, null, 1), a);
        hn5 hn5Var = ee3Var.y;
        String str = null;
        if (hn5Var != null && hn5Var.k) {
            de3 de3Var = (de3) ee3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (de3Var != null) {
                String str2 = de3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) pph.b(hashSet, null);
        }
        ewfVar.e = str;
        e78 e78Var = new e78(ewfVar);
        this.c.q0(e78Var, this, ee3Var.c.f(e78Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        w37 w37Var = this.c;
        if (w37Var.T() || w37Var.Q()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new yw2((Object) this, (Object) uri, (byte) 27), j - elapsedRealtime);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0123  */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.net.Uri, java.io.IOException] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(sn5 sn5Var, eh6 eh6Var) {
        boolean z;
        boolean z2;
        long j;
        dv5 dv5Var;
        long j2;
        long j3;
        int i;
        sn5 sn5Var2;
        ?? r1;
        qm2 qm2Var;
        boolean z3;
        rn5 rn5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = sn5Var.o;
        dv5 dv5Var2 = sn5Var.r;
        long j4 = sn5Var.k;
        sn5 sn5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        ee3 ee3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = ee3Var.e;
        if (sn5Var3 != null) {
            long j5 = sn5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = dv5Var2.size() - sn5Var3.r.size()) == 0 ? !((size2 = sn5Var.s.size()) > (size3 = sn5Var3.s.size()) || (size2 == size3 && z4 && !sn5Var3.o)) : size <= 0))) {
                z = false;
                dv5 dv5Var3 = sn5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (sn5Var.p) {
                        j = sn5Var.h;
                        dv5Var = dv5Var2;
                    } else {
                        sn5 sn5Var4 = ee3Var.M;
                        j = sn5Var4 != null ? sn5Var4.h : 0L;
                        dv5Var = dv5Var2;
                        if (sn5Var3 != null) {
                            long j7 = sn5Var3.h;
                            long j8 = sn5Var3.k;
                            dv5 dv5Var4 = sn5Var3.r;
                            int size4 = dv5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            pn5 pn5Var = i2 < dv5Var4.size() ? (pn5) dv5Var4.get(i2) : null;
                            if (pn5Var != null) {
                                j3 = pn5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = sn5Var3.u;
                                }
                                long j9 = j;
                                if (sn5Var.i) {
                                    i = sn5Var.j;
                                } else {
                                    sn5 sn5Var5 = ee3Var.M;
                                    i = sn5Var5 != null ? sn5Var5.j : 0;
                                    if (sn5Var3 != null) {
                                        int i3 = (int) (j2 - sn5Var3.k);
                                        dv5 dv5Var5 = sn5Var3.r;
                                        pn5 pn5Var2 = i3 < dv5Var5.size() ? (pn5) dv5Var5.get(i3) : null;
                                        if (pn5Var2 != null) {
                                            i = (sn5Var3.j + pn5Var2.d) - ((pn5) dv5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                sn5Var2 = new sn5(sn5Var.d, sn5Var.a, sn5Var.b, sn5Var.e, sn5Var.g, j9, true, i, sn5Var.k, sn5Var.l, sn5Var.m, sn5Var.n, sn5Var.c, sn5Var.o, sn5Var.p, sn5Var.q, dv5Var3, sn5Var.s, sn5Var.v, sn5Var.t, sn5Var.w, sn5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (sn5Var.i) {
                            }
                            r1 = 0;
                            sn5Var2 = new sn5(sn5Var.d, sn5Var.a, sn5Var.b, sn5Var.e, sn5Var.g, j92, true, i, sn5Var.k, sn5Var.l, sn5Var.m, sn5Var.n, sn5Var.c, sn5Var.o, sn5Var.p, sn5Var.q, dv5Var3, sn5Var.s, sn5Var.v, sn5Var.t, sn5Var.w, sn5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (sn5Var.i) {
                    }
                    r1 = 0;
                    sn5Var2 = new sn5(sn5Var.d, sn5Var.a, sn5Var.b, sn5Var.e, sn5Var.g, j922, true, i, sn5Var.k, sn5Var.l, sn5Var.m, sn5Var.n, sn5Var.c, sn5Var.o, sn5Var.p, sn5Var.q, dv5Var3, sn5Var.s, sn5Var.v, sn5Var.t, sn5Var.w, sn5Var.x);
                } else if (!z4) {
                    z2 = true;
                    dv5Var = dv5Var2;
                    j2 = j4;
                    sn5Var2 = sn5Var3;
                    r1 = 0;
                } else if (sn5Var3.o) {
                    dv5Var = dv5Var2;
                    j2 = j4;
                    sn5Var2 = sn5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    dv5Var = dv5Var2;
                    sn5Var2 = new sn5(sn5Var3.d, sn5Var3.a, sn5Var3.b, sn5Var3.e, sn5Var3.g, sn5Var3.h, sn5Var3.i, sn5Var3.j, sn5Var3.k, sn5Var3.l, sn5Var3.m, sn5Var3.n, sn5Var3.c, true, sn5Var3.p, sn5Var3.q, sn5Var3.r, sn5Var3.s, sn5Var3.v, sn5Var3.t, sn5Var3.w, sn5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = sn5Var2;
                Uri uri = this.a;
                if (sn5Var2 == sn5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(ee3Var.N)) {
                        ee3Var.L = uri;
                        ee3Var.N = r1;
                    }
                    if (uri.equals(ee3Var.L)) {
                        if (ee3Var.M == null) {
                            ee3Var.O = !sn5Var2.o;
                            ee3Var.P = sn5Var2.h;
                        }
                        ee3Var.M = sn5Var2;
                        ee3Var.r.v(sn5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((bo5) it.next()).a();
                    }
                } else if (!sn5Var2.o) {
                    long size5 = j2 + dv5Var.size();
                    sn5 sn5Var6 = this.e;
                    if (size5 < sn5Var6.k) {
                        qm2Var = new qm2();
                        z3 = z2;
                    } else {
                        qm2Var = ((double) (elapsedRealtime - this.h)) > ((double) t7f.n0(sn5Var6.m)) * 3.5d ? new qm2() : r1;
                        z3 = false;
                    }
                    if (qm2Var != null) {
                        this.w = qm2Var;
                        ne neVar = new ne((Object) qm2Var, z2 ? 1 : 0, (byte) 7);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((bo5) it2.next()).c(uri, neVar, z3);
                        }
                    }
                }
                sn5 sn5Var7 = this.e;
                rn5Var = sn5Var7.v;
                long j10 = sn5Var7.m;
                if (!rn5Var.e) {
                    if (sn5Var7 == sn5Var3) {
                        long j11 = sn5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (t7f.n0(j6) + elapsedRealtime) - eh6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(ee3Var.L) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (sn5Var7 == sn5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (t7f.n0(j6) + elapsedRealtime) - eh6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        dv5 dv5Var32 = sn5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = sn5Var2;
        Uri uri2 = this.a;
        if (sn5Var2 == sn5Var3) {
        }
        sn5 sn5Var72 = this.e;
        rn5Var = sn5Var72.v;
        long j102 = sn5Var72.m;
        if (!rn5Var.e) {
        }
        j62 = j102;
        this.n = (t7f.n0(j62) + elapsedRealtime) - eh6Var.f;
        if (this.e.o) {
        }
    }

    @Override // gh6
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        e78 e78Var = (e78) jh6Var;
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        ee3 ee3Var = this.y;
        ee3Var.c.getClass();
        ee3Var.f.o(eh6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // gh6
    public final hh6 p0(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        e78 e78Var = (e78) jh6Var;
        hh6 hh6Var = w37.y;
        long j3 = e78Var.a;
        byte b = e78Var.c;
        dh6 dh6Var = new dh6(j3, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        boolean z = cabVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof yn5;
        Uri uri = this.a;
        ee3 ee3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof ap5 ? ((ap5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                wq wqVar = ee3Var.f;
                String str = t7f.a;
                wqVar.t(eh6Var, b, iOException, true);
                return hh6Var;
            }
        }
        ne neVar = new ne((Object) iOException, i, (byte) 7);
        Iterator it = ee3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((bo5) it.next()).c(uri, neVar, false);
        }
        k4i k4iVar = ee3Var.c;
        if (z3) {
            k4iVar.getClass();
            long g = k4i.g(neVar);
            hh6Var = g != -9223372036854775807L ? new hh6(0, g) : w37.H;
        }
        boolean a = hh6Var.a();
        ee3Var.f.t(eh6Var, b, iOException, !a);
        if (!a) {
            k4iVar.getClass();
        }
        return hh6Var;
    }
}
