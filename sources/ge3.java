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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ge3 implements gh6 {
    public final Uri a;
    public final HashSet b;
    public final y37 c;
    public final ca3 d;
    public rn5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ ie3 y;

    public ge3(ie3 ie3Var, Uri uri, String str) {
        this.y = ie3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new y37("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((aa3) ie3Var.a.a).createDataSource();
    }

    public final Uri a() {
        rn5 rn5Var = this.e;
        Uri uri = this.a;
        if (rn5Var != null) {
            qn5 qn5Var = rn5Var.v;
            if (qn5Var.a != -9223372036854775807L || qn5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                rn5 rn5Var2 = this.e;
                if (rn5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(rn5Var2.k + rn5Var2.r.size()));
                    rn5 rn5Var3 = this.e;
                    if (rn5Var3.n != -9223372036854775807L) {
                        bv5 bv5Var = rn5Var3.s;
                        int size = bv5Var.size();
                        if (!bv5Var.isEmpty() && ((mn5) p1f.b(bv5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                qn5 qn5Var2 = this.e.v;
                if (qn5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", qn5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        ie3 ie3Var = this.y;
        z68 a = ie3Var.b.a(ie3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        o7f.l(uri, "The uri must be set.");
        cia ciaVar = new cia(this.d, new ia3(uri, 1, null, map, 0L, -1L, null, 1), a);
        gn5 gn5Var = ie3Var.y;
        String str = null;
        if (gn5Var != null && gn5Var.k) {
            he3 he3Var = (he3) ie3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (he3Var != null) {
                String str2 = he3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) p1f.a(hashSet, null);
        }
        ciaVar.b = str;
        a78 a78Var = new a78(ciaVar);
        this.c.s0(a78Var, this, ie3Var.c.v3(a78Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        y37 y37Var = this.c;
        if (y37Var.Y() || y37Var.T()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new ty2((Object) this, (Object) uri, (byte) 25), j - elapsedRealtime);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0256  */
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
    public final void d(rn5 rn5Var, eh6 eh6Var) {
        boolean z;
        boolean z2;
        long j;
        bv5 bv5Var;
        long j2;
        long j3;
        int i;
        rn5 rn5Var2;
        ?? r1;
        in2 in2Var;
        boolean z3;
        qn5 qn5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = rn5Var.o;
        bv5 bv5Var2 = rn5Var.r;
        long j4 = rn5Var.k;
        rn5 rn5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        ie3 ie3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = ie3Var.e;
        if (rn5Var3 != null) {
            long j5 = rn5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = bv5Var2.size() - rn5Var3.r.size()) == 0 ? !((size2 = rn5Var.s.size()) > (size3 = rn5Var3.s.size()) || (size2 == size3 && z4 && !rn5Var3.o)) : size <= 0))) {
                z = false;
                bv5 bv5Var3 = rn5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (rn5Var.p) {
                        j = rn5Var.h;
                        bv5Var = bv5Var2;
                    } else {
                        rn5 rn5Var4 = ie3Var.J;
                        j = rn5Var4 != null ? rn5Var4.h : 0L;
                        bv5Var = bv5Var2;
                        if (rn5Var3 != null) {
                            long j7 = rn5Var3.h;
                            long j8 = rn5Var3.k;
                            bv5 bv5Var4 = rn5Var3.r;
                            int size4 = bv5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            on5 on5Var = i2 < bv5Var4.size() ? (on5) bv5Var4.get(i2) : null;
                            if (on5Var != null) {
                                j3 = on5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = rn5Var3.u;
                                }
                                long j9 = j;
                                if (rn5Var.i) {
                                    i = rn5Var.j;
                                } else {
                                    rn5 rn5Var5 = ie3Var.J;
                                    i = rn5Var5 != null ? rn5Var5.j : 0;
                                    if (rn5Var3 != null) {
                                        int i3 = (int) (j2 - rn5Var3.k);
                                        bv5 bv5Var5 = rn5Var3.r;
                                        on5 on5Var2 = i3 < bv5Var5.size() ? (on5) bv5Var5.get(i3) : null;
                                        if (on5Var2 != null) {
                                            i = (rn5Var3.j + on5Var2.d) - ((on5) bv5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                rn5Var2 = new rn5(rn5Var.d, rn5Var.a, rn5Var.b, rn5Var.e, rn5Var.g, j9, true, i, rn5Var.k, rn5Var.l, rn5Var.m, rn5Var.n, rn5Var.c, rn5Var.o, rn5Var.p, rn5Var.q, bv5Var3, rn5Var.s, rn5Var.v, rn5Var.t, rn5Var.w, rn5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (rn5Var.i) {
                            }
                            r1 = 0;
                            rn5Var2 = new rn5(rn5Var.d, rn5Var.a, rn5Var.b, rn5Var.e, rn5Var.g, j92, true, i, rn5Var.k, rn5Var.l, rn5Var.m, rn5Var.n, rn5Var.c, rn5Var.o, rn5Var.p, rn5Var.q, bv5Var3, rn5Var.s, rn5Var.v, rn5Var.t, rn5Var.w, rn5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (rn5Var.i) {
                    }
                    r1 = 0;
                    rn5Var2 = new rn5(rn5Var.d, rn5Var.a, rn5Var.b, rn5Var.e, rn5Var.g, j922, true, i, rn5Var.k, rn5Var.l, rn5Var.m, rn5Var.n, rn5Var.c, rn5Var.o, rn5Var.p, rn5Var.q, bv5Var3, rn5Var.s, rn5Var.v, rn5Var.t, rn5Var.w, rn5Var.x);
                } else if (!z4) {
                    z2 = true;
                    bv5Var = bv5Var2;
                    j2 = j4;
                    rn5Var2 = rn5Var3;
                    r1 = 0;
                } else if (rn5Var3.o) {
                    bv5Var = bv5Var2;
                    j2 = j4;
                    rn5Var2 = rn5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    bv5Var = bv5Var2;
                    rn5Var2 = new rn5(rn5Var3.d, rn5Var3.a, rn5Var3.b, rn5Var3.e, rn5Var3.g, rn5Var3.h, rn5Var3.i, rn5Var3.j, rn5Var3.k, rn5Var3.l, rn5Var3.m, rn5Var3.n, rn5Var3.c, true, rn5Var3.p, rn5Var3.q, rn5Var3.r, rn5Var3.s, rn5Var3.v, rn5Var3.t, rn5Var3.w, rn5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = rn5Var2;
                Uri uri = this.a;
                if (rn5Var2 == rn5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(ie3Var.K)) {
                        ie3Var.I = uri;
                        ie3Var.K = r1;
                    }
                    if (uri.equals(ie3Var.I)) {
                        if (ie3Var.J == null) {
                            ie3Var.L = !rn5Var2.o;
                            ie3Var.M = rn5Var2.h;
                        }
                        ie3Var.J = rn5Var2;
                        ie3Var.r.v(rn5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((ao5) it.next()).a();
                    }
                } else if (!rn5Var2.o) {
                    long size5 = j2 + bv5Var.size();
                    rn5 rn5Var6 = this.e;
                    if (size5 < rn5Var6.k) {
                        in2Var = new in2();
                        z3 = z2;
                    } else {
                        in2Var = ((double) (elapsedRealtime - this.h)) > ((double) smc.i0(rn5Var6.m)) * 3.5d ? new in2() : r1;
                        z3 = false;
                    }
                    if (in2Var != null) {
                        this.w = in2Var;
                        qd qdVar = new qd((Object) in2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((ao5) it2.next()).b(uri, qdVar, z3);
                        }
                    }
                }
                rn5 rn5Var7 = this.e;
                qn5Var = rn5Var7.v;
                long j10 = rn5Var7.m;
                if (!qn5Var.e) {
                    if (rn5Var7 == rn5Var3) {
                        long j11 = rn5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (smc.i0(j6) + elapsedRealtime) - eh6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(ie3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (rn5Var7 == rn5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (smc.i0(j6) + elapsedRealtime) - eh6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        bv5 bv5Var32 = rn5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = rn5Var2;
        Uri uri2 = this.a;
        if (rn5Var2 == rn5Var3) {
        }
        rn5 rn5Var72 = this.e;
        qn5Var = rn5Var72.v;
        long j102 = rn5Var72.m;
        if (!qn5Var.e) {
        }
        j62 = j102;
        this.n = (smc.i0(j62) + elapsedRealtime) - eh6Var.f;
        if (this.e.o) {
        }
    }

    @Override // gh6
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        a78 a78Var = (a78) jh6Var;
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        acb acbVar = a78Var.d;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        ie3 ie3Var = this.y;
        ie3Var.c.getClass();
        ie3Var.f.o(eh6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // gh6
    public final void l(jh6 jh6Var, long j, long j2) {
        a78 a78Var = (a78) jh6Var;
        wn5 wn5Var = (wn5) a78Var.f;
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        acb acbVar = a78Var.d;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        if (wn5Var instanceof rn5) {
            d((rn5) wn5Var, eh6Var);
            this.y.f.p(eh6Var, 4);
        } else {
            y68 b = y68.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(eh6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // gh6
    public final void r(jh6 jh6Var, long j, long j2, int i) {
        a78 a78Var = (a78) jh6Var;
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        if (i != 0) {
            acb acbVar = a78Var.d;
            dh6Var.d = acbVar.c;
            dh6Var.e = acbVar.d;
            dh6Var.f = j2;
            dh6Var.g = acbVar.b;
        }
        this.y.f.u(new eh6(dh6Var), a78Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // gh6
    public final hh6 z(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        a78 a78Var = (a78) jh6Var;
        hh6 hh6Var = y37.y;
        long j3 = a78Var.a;
        byte b = a78Var.c;
        dh6 dh6Var = new dh6(j3, a78Var.b, j);
        acb acbVar = a78Var.d;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        boolean z = acbVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof xn5;
        Uri uri = this.a;
        ie3 ie3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof zo5 ? ((zo5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                kq kqVar = ie3Var.f;
                String str = smc.a;
                kqVar.s(eh6Var, b, iOException, true);
                return hh6Var;
            }
        }
        qd qdVar = new qd((Object) iOException, i, (byte) 8);
        Iterator it = ie3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((ao5) it.next()).b(uri, qdVar, false);
        }
        cif cifVar = ie3Var.c;
        if (z3) {
            cifVar.getClass();
            long w3 = cif.w3(qdVar);
            hh6Var = w3 != -9223372036854775807L ? new hh6(0, w3) : y37.E;
        }
        boolean a = hh6Var.a();
        ie3Var.f.s(eh6Var, b, iOException, !a);
        if (!a) {
            cifVar.getClass();
        }
        return hh6Var;
    }
}
