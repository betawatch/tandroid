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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qc3 implements rd6 {
    public final Uri a;
    public final HashSet b;
    public final v07 c;
    public final n83 d;
    public gk5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ sc3 y;

    public qc3(sc3 sc3Var, Uri uri, String str) {
        this.y = sc3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new v07("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((l83) sc3Var.a.a).createDataSource();
    }

    @Override // rd6
    public final void W0(ud6 ud6Var, long j, long j2, int i) {
        r28 r28Var = (r28) ud6Var;
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        if (i != 0) {
            a7b a7bVar = r28Var.d;
            od6Var.d = a7bVar.c;
            od6Var.e = a7bVar.d;
            od6Var.f = j2;
            od6Var.g = a7bVar.b;
        }
        this.y.f.u(new pd6(od6Var), r28Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        gk5 gk5Var = this.e;
        Uri uri = this.a;
        if (gk5Var != null) {
            fk5 fk5Var = gk5Var.v;
            if (fk5Var.a != -9223372036854775807L || fk5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                gk5 gk5Var2 = this.e;
                if (gk5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(gk5Var2.k + gk5Var2.r.size()));
                    gk5 gk5Var3 = this.e;
                    if (gk5Var3.n != -9223372036854775807L) {
                        pr5 pr5Var = gk5Var3.s;
                        int size = pr5Var.size();
                        if (!pr5Var.isEmpty() && ((bk5) zve.b(pr5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                fk5 fk5Var2 = this.e.v;
                if (fk5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", fk5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        sc3 sc3Var = this.y;
        q28 a = sc3Var.b.a(sc3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        x1f.l(uri, "The uri must be set.");
        d4d d4dVar = new d4d(this.d, new t83(uri, 1, null, map, 0L, -1L, null, 1), a);
        vj5 vj5Var = sc3Var.y;
        String str = null;
        if (vj5Var != null && vj5Var.k) {
            rc3 rc3Var = (rc3) sc3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (rc3Var != null) {
                String str2 = rc3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) zve.a(hashSet, null);
        }
        d4dVar.e = str;
        r28 r28Var = new r28(d4dVar);
        this.c.x0(r28Var, this, sc3Var.c.v3(r28Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        v07 v07Var = this.c;
        if (v07Var.Z() || v07Var.V()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new fw2((Object) this, (Object) uri, (byte) 26), j - elapsedRealtime);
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
    public final void d(gk5 gk5Var, pd6 pd6Var) {
        boolean z;
        boolean z2;
        long j;
        pr5 pr5Var;
        long j2;
        long j3;
        int i;
        gk5 gk5Var2;
        ?? r1;
        zl2 zl2Var;
        boolean z3;
        fk5 fk5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = gk5Var.o;
        pr5 pr5Var2 = gk5Var.r;
        long j4 = gk5Var.k;
        gk5 gk5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        sc3 sc3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = sc3Var.e;
        if (gk5Var3 != null) {
            long j5 = gk5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = pr5Var2.size() - gk5Var3.r.size()) == 0 ? !((size2 = gk5Var.s.size()) > (size3 = gk5Var3.s.size()) || (size2 == size3 && z4 && !gk5Var3.o)) : size <= 0))) {
                z = false;
                pr5 pr5Var3 = gk5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (gk5Var.p) {
                        j = gk5Var.h;
                        pr5Var = pr5Var2;
                    } else {
                        gk5 gk5Var4 = sc3Var.J;
                        j = gk5Var4 != null ? gk5Var4.h : 0L;
                        pr5Var = pr5Var2;
                        if (gk5Var3 != null) {
                            long j7 = gk5Var3.h;
                            long j8 = gk5Var3.k;
                            pr5 pr5Var4 = gk5Var3.r;
                            int size4 = pr5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            dk5 dk5Var = i2 < pr5Var4.size() ? (dk5) pr5Var4.get(i2) : null;
                            if (dk5Var != null) {
                                j3 = dk5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = gk5Var3.u;
                                }
                                long j9 = j;
                                if (gk5Var.i) {
                                    i = gk5Var.j;
                                } else {
                                    gk5 gk5Var5 = sc3Var.J;
                                    i = gk5Var5 != null ? gk5Var5.j : 0;
                                    if (gk5Var3 != null) {
                                        int i3 = (int) (j2 - gk5Var3.k);
                                        pr5 pr5Var5 = gk5Var3.r;
                                        dk5 dk5Var2 = i3 < pr5Var5.size() ? (dk5) pr5Var5.get(i3) : null;
                                        if (dk5Var2 != null) {
                                            i = (gk5Var3.j + dk5Var2.d) - ((dk5) pr5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                gk5Var2 = new gk5(gk5Var.d, gk5Var.a, gk5Var.b, gk5Var.e, gk5Var.g, j9, true, i, gk5Var.k, gk5Var.l, gk5Var.m, gk5Var.n, gk5Var.c, gk5Var.o, gk5Var.p, gk5Var.q, pr5Var3, gk5Var.s, gk5Var.v, gk5Var.t, gk5Var.w, gk5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (gk5Var.i) {
                            }
                            r1 = 0;
                            gk5Var2 = new gk5(gk5Var.d, gk5Var.a, gk5Var.b, gk5Var.e, gk5Var.g, j92, true, i, gk5Var.k, gk5Var.l, gk5Var.m, gk5Var.n, gk5Var.c, gk5Var.o, gk5Var.p, gk5Var.q, pr5Var3, gk5Var.s, gk5Var.v, gk5Var.t, gk5Var.w, gk5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (gk5Var.i) {
                    }
                    r1 = 0;
                    gk5Var2 = new gk5(gk5Var.d, gk5Var.a, gk5Var.b, gk5Var.e, gk5Var.g, j922, true, i, gk5Var.k, gk5Var.l, gk5Var.m, gk5Var.n, gk5Var.c, gk5Var.o, gk5Var.p, gk5Var.q, pr5Var3, gk5Var.s, gk5Var.v, gk5Var.t, gk5Var.w, gk5Var.x);
                } else if (!z4) {
                    z2 = true;
                    pr5Var = pr5Var2;
                    j2 = j4;
                    gk5Var2 = gk5Var3;
                    r1 = 0;
                } else if (gk5Var3.o) {
                    pr5Var = pr5Var2;
                    j2 = j4;
                    gk5Var2 = gk5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    pr5Var = pr5Var2;
                    gk5Var2 = new gk5(gk5Var3.d, gk5Var3.a, gk5Var3.b, gk5Var3.e, gk5Var3.g, gk5Var3.h, gk5Var3.i, gk5Var3.j, gk5Var3.k, gk5Var3.l, gk5Var3.m, gk5Var3.n, gk5Var3.c, true, gk5Var3.p, gk5Var3.q, gk5Var3.r, gk5Var3.s, gk5Var3.v, gk5Var3.t, gk5Var3.w, gk5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = gk5Var2;
                Uri uri = this.a;
                if (gk5Var2 == gk5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(sc3Var.K)) {
                        sc3Var.I = uri;
                        sc3Var.K = r1;
                    }
                    if (uri.equals(sc3Var.I)) {
                        if (sc3Var.J == null) {
                            sc3Var.L = !gk5Var2.o;
                            sc3Var.M = gk5Var2.h;
                        }
                        sc3Var.J = gk5Var2;
                        sc3Var.r.v(gk5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((pk5) it.next()).a();
                    }
                } else if (!gk5Var2.o) {
                    long size5 = j2 + pr5Var.size();
                    gk5 gk5Var6 = this.e;
                    if (size5 < gk5Var6.k) {
                        zl2Var = new zl2();
                        z3 = z2;
                    } else {
                        zl2Var = ((double) (elapsedRealtime - this.h)) > ((double) jhc.i0(gk5Var6.m)) * 3.5d ? new zl2() : r1;
                        z3 = false;
                    }
                    if (zl2Var != null) {
                        this.w = zl2Var;
                        dd ddVar = new dd((Object) zl2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((pk5) it2.next()).b(uri, ddVar, z3);
                        }
                    }
                }
                gk5 gk5Var7 = this.e;
                fk5Var = gk5Var7.v;
                long j10 = gk5Var7.m;
                if (!fk5Var.e) {
                    if (gk5Var7 == gk5Var3) {
                        long j11 = gk5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (jhc.i0(j6) + elapsedRealtime) - pd6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(sc3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (gk5Var7 == gk5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (jhc.i0(j6) + elapsedRealtime) - pd6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        pr5 pr5Var32 = gk5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = gk5Var2;
        Uri uri2 = this.a;
        if (gk5Var2 == gk5Var3) {
        }
        gk5 gk5Var72 = this.e;
        fk5Var = gk5Var72.v;
        long j102 = gk5Var72.m;
        if (!fk5Var.e) {
        }
        j62 = j102;
        this.n = (jhc.i0(j62) + elapsedRealtime) - pd6Var.f;
        if (this.e.o) {
        }
    }

    @Override // rd6
    public final sd6 f2(ud6 ud6Var, long j, long j2, IOException iOException, int i) {
        r28 r28Var = (r28) ud6Var;
        sd6 sd6Var = v07.y;
        long j3 = r28Var.a;
        byte b = r28Var.c;
        od6 od6Var = new od6(j3, r28Var.b, j);
        a7b a7bVar = r28Var.d;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        boolean z = a7bVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof mk5;
        Uri uri = this.a;
        sc3 sc3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof ol5 ? ((ol5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                jp jpVar = sc3Var.f;
                String str = jhc.a;
                jpVar.s(pd6Var, b, iOException, true);
                return sd6Var;
            }
        }
        dd ddVar = new dd((Object) iOException, i, (byte) 8);
        Iterator it = sc3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((pk5) it.next()).b(uri, ddVar, false);
        }
        qcf qcfVar = sc3Var.c;
        if (z3) {
            qcfVar.getClass();
            long w3 = qcf.w3(ddVar);
            sd6Var = w3 != -9223372036854775807L ? new sd6(0, w3) : v07.E;
        }
        boolean a = sd6Var.a();
        sc3Var.f.s(pd6Var, b, iOException, !a);
        if (!a) {
            qcfVar.getClass();
        }
        return sd6Var;
    }

    @Override // rd6
    public final void g0(ud6 ud6Var, long j, long j2) {
        r28 r28Var = (r28) ud6Var;
        lk5 lk5Var = (lk5) r28Var.f;
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        a7b a7bVar = r28Var.d;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        if (lk5Var instanceof gk5) {
            d((gk5) lk5Var, pd6Var);
            this.y.f.p(pd6Var, 4);
        } else {
            p28 b = p28.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(pd6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // rd6
    public final void w(ud6 ud6Var, long j, long j2, boolean z) {
        r28 r28Var = (r28) ud6Var;
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        a7b a7bVar = r28Var.d;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        sc3 sc3Var = this.y;
        sc3Var.c.getClass();
        sc3Var.f.o(pd6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
