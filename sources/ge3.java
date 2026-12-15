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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ge3 implements eh6 {
    public final Uri a;
    public final HashSet b;
    public final w37 c;
    public final ca3 d;
    public pn5 e;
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
        this.c = new w37("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((aa3) ie3Var.a.a).createDataSource();
    }

    public final Uri a() {
        pn5 pn5Var = this.e;
        Uri uri = this.a;
        if (pn5Var != null) {
            on5 on5Var = pn5Var.v;
            if (on5Var.a != -9223372036854775807L || on5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                pn5 pn5Var2 = this.e;
                if (pn5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(pn5Var2.k + pn5Var2.r.size()));
                    pn5 pn5Var3 = this.e;
                    if (pn5Var3.n != -9223372036854775807L) {
                        zu5 zu5Var = pn5Var3.s;
                        int size = zu5Var.size();
                        if (!zu5Var.isEmpty() && ((kn5) n1f.b(zu5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                on5 on5Var2 = this.e.v;
                if (on5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", on5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        ie3 ie3Var = this.y;
        x68 a = ie3Var.b.a(ie3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        m7f.l(uri, "The uri must be set.");
        aia aiaVar = new aia(this.d, new ia3(uri, 1, null, map, 0L, -1L, null, 1), a);
        en5 en5Var = ie3Var.y;
        String str = null;
        if (en5Var != null && en5Var.k) {
            he3 he3Var = (he3) ie3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (he3Var != null) {
                String str2 = he3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) n1f.a(hashSet, null);
        }
        aiaVar.b = str;
        y68 y68Var = new y68(aiaVar);
        this.c.s0(y68Var, this, ie3Var.c.v3(y68Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        w37 w37Var = this.c;
        if (w37Var.Y() || w37Var.T()) {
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
    public final void d(pn5 pn5Var, ch6 ch6Var) {
        boolean z;
        boolean z2;
        long j;
        zu5 zu5Var;
        long j2;
        long j3;
        int i;
        pn5 pn5Var2;
        ?? r1;
        in2 in2Var;
        boolean z3;
        on5 on5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = pn5Var.o;
        zu5 zu5Var2 = pn5Var.r;
        long j4 = pn5Var.k;
        pn5 pn5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        ie3 ie3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = ie3Var.e;
        if (pn5Var3 != null) {
            long j5 = pn5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = zu5Var2.size() - pn5Var3.r.size()) == 0 ? !((size2 = pn5Var.s.size()) > (size3 = pn5Var3.s.size()) || (size2 == size3 && z4 && !pn5Var3.o)) : size <= 0))) {
                z = false;
                zu5 zu5Var3 = pn5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (pn5Var.p) {
                        j = pn5Var.h;
                        zu5Var = zu5Var2;
                    } else {
                        pn5 pn5Var4 = ie3Var.J;
                        j = pn5Var4 != null ? pn5Var4.h : 0L;
                        zu5Var = zu5Var2;
                        if (pn5Var3 != null) {
                            long j7 = pn5Var3.h;
                            long j8 = pn5Var3.k;
                            zu5 zu5Var4 = pn5Var3.r;
                            int size4 = zu5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            mn5 mn5Var = i2 < zu5Var4.size() ? (mn5) zu5Var4.get(i2) : null;
                            if (mn5Var != null) {
                                j3 = mn5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = pn5Var3.u;
                                }
                                long j9 = j;
                                if (pn5Var.i) {
                                    i = pn5Var.j;
                                } else {
                                    pn5 pn5Var5 = ie3Var.J;
                                    i = pn5Var5 != null ? pn5Var5.j : 0;
                                    if (pn5Var3 != null) {
                                        int i3 = (int) (j2 - pn5Var3.k);
                                        zu5 zu5Var5 = pn5Var3.r;
                                        mn5 mn5Var2 = i3 < zu5Var5.size() ? (mn5) zu5Var5.get(i3) : null;
                                        if (mn5Var2 != null) {
                                            i = (pn5Var3.j + mn5Var2.d) - ((mn5) zu5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                pn5Var2 = new pn5(pn5Var.d, pn5Var.a, pn5Var.b, pn5Var.e, pn5Var.g, j9, true, i, pn5Var.k, pn5Var.l, pn5Var.m, pn5Var.n, pn5Var.c, pn5Var.o, pn5Var.p, pn5Var.q, zu5Var3, pn5Var.s, pn5Var.v, pn5Var.t, pn5Var.w, pn5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (pn5Var.i) {
                            }
                            r1 = 0;
                            pn5Var2 = new pn5(pn5Var.d, pn5Var.a, pn5Var.b, pn5Var.e, pn5Var.g, j92, true, i, pn5Var.k, pn5Var.l, pn5Var.m, pn5Var.n, pn5Var.c, pn5Var.o, pn5Var.p, pn5Var.q, zu5Var3, pn5Var.s, pn5Var.v, pn5Var.t, pn5Var.w, pn5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (pn5Var.i) {
                    }
                    r1 = 0;
                    pn5Var2 = new pn5(pn5Var.d, pn5Var.a, pn5Var.b, pn5Var.e, pn5Var.g, j922, true, i, pn5Var.k, pn5Var.l, pn5Var.m, pn5Var.n, pn5Var.c, pn5Var.o, pn5Var.p, pn5Var.q, zu5Var3, pn5Var.s, pn5Var.v, pn5Var.t, pn5Var.w, pn5Var.x);
                } else if (!z4) {
                    z2 = true;
                    zu5Var = zu5Var2;
                    j2 = j4;
                    pn5Var2 = pn5Var3;
                    r1 = 0;
                } else if (pn5Var3.o) {
                    zu5Var = zu5Var2;
                    j2 = j4;
                    pn5Var2 = pn5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    zu5Var = zu5Var2;
                    pn5Var2 = new pn5(pn5Var3.d, pn5Var3.a, pn5Var3.b, pn5Var3.e, pn5Var3.g, pn5Var3.h, pn5Var3.i, pn5Var3.j, pn5Var3.k, pn5Var3.l, pn5Var3.m, pn5Var3.n, pn5Var3.c, true, pn5Var3.p, pn5Var3.q, pn5Var3.r, pn5Var3.s, pn5Var3.v, pn5Var3.t, pn5Var3.w, pn5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = pn5Var2;
                Uri uri = this.a;
                if (pn5Var2 == pn5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(ie3Var.K)) {
                        ie3Var.I = uri;
                        ie3Var.K = r1;
                    }
                    if (uri.equals(ie3Var.I)) {
                        if (ie3Var.J == null) {
                            ie3Var.L = !pn5Var2.o;
                            ie3Var.M = pn5Var2.h;
                        }
                        ie3Var.J = pn5Var2;
                        ie3Var.r.v(pn5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((yn5) it.next()).a();
                    }
                } else if (!pn5Var2.o) {
                    long size5 = j2 + zu5Var.size();
                    pn5 pn5Var6 = this.e;
                    if (size5 < pn5Var6.k) {
                        in2Var = new in2();
                        z3 = z2;
                    } else {
                        in2Var = ((double) (elapsedRealtime - this.h)) > ((double) pmc.i0(pn5Var6.m)) * 3.5d ? new in2() : r1;
                        z3 = false;
                    }
                    if (in2Var != null) {
                        this.w = in2Var;
                        qd qdVar = new qd((Object) in2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((yn5) it2.next()).b(uri, qdVar, z3);
                        }
                    }
                }
                pn5 pn5Var7 = this.e;
                on5Var = pn5Var7.v;
                long j10 = pn5Var7.m;
                if (!on5Var.e) {
                    if (pn5Var7 == pn5Var3) {
                        long j11 = pn5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (pmc.i0(j6) + elapsedRealtime) - ch6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(ie3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (pn5Var7 == pn5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (pmc.i0(j6) + elapsedRealtime) - ch6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        zu5 zu5Var32 = pn5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = pn5Var2;
        Uri uri2 = this.a;
        if (pn5Var2 == pn5Var3) {
        }
        pn5 pn5Var72 = this.e;
        on5Var = pn5Var72.v;
        long j102 = pn5Var72.m;
        if (!on5Var.e) {
        }
        j62 = j102;
        this.n = (pmc.i0(j62) + elapsedRealtime) - ch6Var.f;
        if (this.e.o) {
        }
    }

    @Override // eh6
    public final void i(hh6 hh6Var, long j, long j2, boolean z) {
        y68 y68Var = (y68) hh6Var;
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        ybb ybbVar = y68Var.d;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        ie3 ie3Var = this.y;
        ie3Var.c.getClass();
        ie3Var.f.o(ch6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // eh6
    public final void l(hh6 hh6Var, long j, long j2) {
        y68 y68Var = (y68) hh6Var;
        un5 un5Var = (un5) y68Var.f;
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        ybb ybbVar = y68Var.d;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        if (un5Var instanceof pn5) {
            d((pn5) un5Var, ch6Var);
            this.y.f.p(ch6Var, 4);
        } else {
            w68 b = w68.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(ch6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // eh6
    public final void r(hh6 hh6Var, long j, long j2, int i) {
        y68 y68Var = (y68) hh6Var;
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        if (i != 0) {
            ybb ybbVar = y68Var.d;
            bh6Var.d = ybbVar.c;
            bh6Var.e = ybbVar.d;
            bh6Var.f = j2;
            bh6Var.g = ybbVar.b;
        }
        this.y.f.u(new ch6(bh6Var), y68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // eh6
    public final fh6 z(hh6 hh6Var, long j, long j2, IOException iOException, int i) {
        y68 y68Var = (y68) hh6Var;
        fh6 fh6Var = w37.y;
        long j3 = y68Var.a;
        byte b = y68Var.c;
        bh6 bh6Var = new bh6(j3, y68Var.b, j);
        ybb ybbVar = y68Var.d;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        boolean z = ybbVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof vn5;
        Uri uri = this.a;
        ie3 ie3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof xo5 ? ((xo5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                kq kqVar = ie3Var.f;
                String str = pmc.a;
                kqVar.s(ch6Var, b, iOException, true);
                return fh6Var;
            }
        }
        qd qdVar = new qd((Object) iOException, i, (byte) 8);
        Iterator it = ie3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((yn5) it.next()).b(uri, qdVar, false);
        }
        aif aifVar = ie3Var.c;
        if (z3) {
            aifVar.getClass();
            long w3 = aif.w3(qdVar);
            fh6Var = w3 != -9223372036854775807L ? new fh6(0, w3) : w37.E;
        }
        boolean a = fh6Var.a();
        ie3Var.f.s(ch6Var, b, iOException, !a);
        if (!a) {
            aifVar.getClass();
        }
        return fh6Var;
    }
}
