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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jd3 implements ke6 {
    public final Uri a;
    public final HashSet b;
    public final n17 c;
    public final g93 d;
    public zk5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ ld3 y;

    public jd3(ld3 ld3Var, Uri uri, String str) {
        this.y = ld3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new n17("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((e93) ld3Var.a.a).createDataSource();
    }

    @Override // ke6
    public final void R0(ne6 ne6Var, long j, long j2, int i) {
        h38 h38Var = (h38) ne6Var;
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        if (i != 0) {
            t7b t7bVar = h38Var.d;
            he6Var.d = t7bVar.c;
            he6Var.e = t7bVar.d;
            he6Var.f = j2;
            he6Var.g = t7bVar.b;
        }
        this.y.f.v(new ie6(he6Var), h38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        zk5 zk5Var = this.e;
        Uri uri = this.a;
        if (zk5Var != null) {
            yk5 yk5Var = zk5Var.v;
            if (yk5Var.a != -9223372036854775807L || yk5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                zk5 zk5Var2 = this.e;
                if (zk5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(zk5Var2.k + zk5Var2.r.size()));
                    zk5 zk5Var3 = this.e;
                    if (zk5Var3.n != -9223372036854775807L) {
                        is5 is5Var = zk5Var3.s;
                        int size = is5Var.size();
                        if (!is5Var.isEmpty() && ((uk5) xwe.b(is5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                yk5 yk5Var2 = this.e.v;
                if (yk5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", yk5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        ld3 ld3Var = this.y;
        g38 e = ld3Var.b.e(ld3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        v2f.l(uri, "The uri must be set.");
        c5d c5dVar = new c5d(this.d, new m93(uri, 1, null, map, 0L, -1L, null, 1), e);
        ok5 ok5Var = ld3Var.y;
        String str = null;
        if (ok5Var != null && ok5Var.k) {
            kd3 kd3Var = (kd3) ld3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (kd3Var != null) {
                String str2 = kd3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) xwe.a(hashSet, null);
        }
        c5dVar.e = str;
        h38 h38Var = new h38(c5dVar);
        this.c.y0(h38Var, this, ld3Var.c.v3(h38Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        n17 n17Var = this.c;
        if (n17Var.Z() || n17Var.V()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new yw2((Object) this, (Object) uri, (byte) 26), j - elapsedRealtime);
        }
    }

    @Override // ke6
    public final le6 c2(ne6 ne6Var, long j, long j2, IOException iOException, int i) {
        h38 h38Var = (h38) ne6Var;
        le6 le6Var = n17.y;
        long j3 = h38Var.a;
        byte b = h38Var.c;
        he6 he6Var = new he6(j3, h38Var.b, j);
        t7b t7bVar = h38Var.d;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        boolean z = t7bVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof fl5;
        Uri uri = this.a;
        ld3 ld3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof hm5 ? ((hm5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                wp wpVar = ld3Var.f;
                String str = gic.a;
                wpVar.s(ie6Var, b, iOException, true);
                return le6Var;
            }
        }
        ld ldVar = new ld((Object) iOException, i, (byte) 8);
        Iterator it = ld3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((il5) it.next()).b(uri, ldVar, false);
        }
        qdf qdfVar = ld3Var.c;
        if (z3) {
            qdfVar.getClass();
            long w3 = qdf.w3(ldVar);
            le6Var = w3 != -9223372036854775807L ? new le6(0, w3) : n17.E;
        }
        boolean a = le6Var.a();
        ld3Var.f.s(ie6Var, b, iOException, !a);
        if (!a) {
            qdfVar.getClass();
        }
        return le6Var;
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
    public final void d(zk5 zk5Var, ie6 ie6Var) {
        boolean z;
        boolean z2;
        long j;
        is5 is5Var;
        long j2;
        long j3;
        int i;
        zk5 zk5Var2;
        ?? r1;
        nm2 nm2Var;
        boolean z3;
        yk5 yk5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = zk5Var.o;
        is5 is5Var2 = zk5Var.r;
        long j4 = zk5Var.k;
        zk5 zk5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        ld3 ld3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = ld3Var.e;
        if (zk5Var3 != null) {
            long j5 = zk5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = is5Var2.size() - zk5Var3.r.size()) == 0 ? !((size2 = zk5Var.s.size()) > (size3 = zk5Var3.s.size()) || (size2 == size3 && z4 && !zk5Var3.o)) : size <= 0))) {
                z = false;
                is5 is5Var3 = zk5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (zk5Var.p) {
                        j = zk5Var.h;
                        is5Var = is5Var2;
                    } else {
                        zk5 zk5Var4 = ld3Var.J;
                        j = zk5Var4 != null ? zk5Var4.h : 0L;
                        is5Var = is5Var2;
                        if (zk5Var3 != null) {
                            long j7 = zk5Var3.h;
                            long j8 = zk5Var3.k;
                            is5 is5Var4 = zk5Var3.r;
                            int size4 = is5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            wk5 wk5Var = i2 < is5Var4.size() ? (wk5) is5Var4.get(i2) : null;
                            if (wk5Var != null) {
                                j3 = wk5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = zk5Var3.u;
                                }
                                long j9 = j;
                                if (zk5Var.i) {
                                    i = zk5Var.j;
                                } else {
                                    zk5 zk5Var5 = ld3Var.J;
                                    i = zk5Var5 != null ? zk5Var5.j : 0;
                                    if (zk5Var3 != null) {
                                        int i3 = (int) (j2 - zk5Var3.k);
                                        is5 is5Var5 = zk5Var3.r;
                                        wk5 wk5Var2 = i3 < is5Var5.size() ? (wk5) is5Var5.get(i3) : null;
                                        if (wk5Var2 != null) {
                                            i = (zk5Var3.j + wk5Var2.d) - ((wk5) is5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                zk5Var2 = new zk5(zk5Var.d, zk5Var.a, zk5Var.b, zk5Var.e, zk5Var.g, j9, true, i, zk5Var.k, zk5Var.l, zk5Var.m, zk5Var.n, zk5Var.c, zk5Var.o, zk5Var.p, zk5Var.q, is5Var3, zk5Var.s, zk5Var.v, zk5Var.t, zk5Var.w, zk5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (zk5Var.i) {
                            }
                            r1 = 0;
                            zk5Var2 = new zk5(zk5Var.d, zk5Var.a, zk5Var.b, zk5Var.e, zk5Var.g, j92, true, i, zk5Var.k, zk5Var.l, zk5Var.m, zk5Var.n, zk5Var.c, zk5Var.o, zk5Var.p, zk5Var.q, is5Var3, zk5Var.s, zk5Var.v, zk5Var.t, zk5Var.w, zk5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (zk5Var.i) {
                    }
                    r1 = 0;
                    zk5Var2 = new zk5(zk5Var.d, zk5Var.a, zk5Var.b, zk5Var.e, zk5Var.g, j922, true, i, zk5Var.k, zk5Var.l, zk5Var.m, zk5Var.n, zk5Var.c, zk5Var.o, zk5Var.p, zk5Var.q, is5Var3, zk5Var.s, zk5Var.v, zk5Var.t, zk5Var.w, zk5Var.x);
                } else if (!z4) {
                    z2 = true;
                    is5Var = is5Var2;
                    j2 = j4;
                    zk5Var2 = zk5Var3;
                    r1 = 0;
                } else if (zk5Var3.o) {
                    is5Var = is5Var2;
                    j2 = j4;
                    zk5Var2 = zk5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    is5Var = is5Var2;
                    zk5Var2 = new zk5(zk5Var3.d, zk5Var3.a, zk5Var3.b, zk5Var3.e, zk5Var3.g, zk5Var3.h, zk5Var3.i, zk5Var3.j, zk5Var3.k, zk5Var3.l, zk5Var3.m, zk5Var3.n, zk5Var3.c, true, zk5Var3.p, zk5Var3.q, zk5Var3.r, zk5Var3.s, zk5Var3.v, zk5Var3.t, zk5Var3.w, zk5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = zk5Var2;
                Uri uri = this.a;
                if (zk5Var2 == zk5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(ld3Var.K)) {
                        ld3Var.I = uri;
                        ld3Var.K = r1;
                    }
                    if (uri.equals(ld3Var.I)) {
                        if (ld3Var.J == null) {
                            ld3Var.L = !zk5Var2.o;
                            ld3Var.M = zk5Var2.h;
                        }
                        ld3Var.J = zk5Var2;
                        ld3Var.r.v(zk5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((il5) it.next()).a();
                    }
                } else if (!zk5Var2.o) {
                    long size5 = j2 + is5Var.size();
                    zk5 zk5Var6 = this.e;
                    if (size5 < zk5Var6.k) {
                        nm2Var = new nm2();
                        z3 = z2;
                    } else {
                        nm2Var = ((double) (elapsedRealtime - this.h)) > ((double) gic.i0(zk5Var6.m)) * 3.5d ? new nm2() : r1;
                        z3 = false;
                    }
                    if (nm2Var != null) {
                        this.w = nm2Var;
                        ld ldVar = new ld((Object) nm2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((il5) it2.next()).b(uri, ldVar, z3);
                        }
                    }
                }
                zk5 zk5Var7 = this.e;
                yk5Var = zk5Var7.v;
                long j10 = zk5Var7.m;
                if (!yk5Var.e) {
                    if (zk5Var7 == zk5Var3) {
                        long j11 = zk5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (gic.i0(j6) + elapsedRealtime) - ie6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(ld3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (zk5Var7 == zk5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (gic.i0(j6) + elapsedRealtime) - ie6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        is5 is5Var32 = zk5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = zk5Var2;
        Uri uri2 = this.a;
        if (zk5Var2 == zk5Var3) {
        }
        zk5 zk5Var72 = this.e;
        yk5Var = zk5Var72.v;
        long j102 = zk5Var72.m;
        if (!yk5Var.e) {
        }
        j62 = j102;
        this.n = (gic.i0(j62) + elapsedRealtime) - ie6Var.f;
        if (this.e.o) {
        }
    }

    @Override // ke6
    public final void f0(ne6 ne6Var, long j, long j2) {
        h38 h38Var = (h38) ne6Var;
        el5 el5Var = (el5) h38Var.f;
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        t7b t7bVar = h38Var.d;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        if (el5Var instanceof zk5) {
            d((zk5) el5Var, ie6Var);
            this.y.f.p(ie6Var, 4);
        } else {
            f38 b = f38.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(ie6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // ke6
    public final void w(ne6 ne6Var, long j, long j2, boolean z) {
        h38 h38Var = (h38) ne6Var;
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        t7b t7bVar = h38Var.d;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        ld3 ld3Var = this.y;
        ld3Var.c.getClass();
        ld3Var.f.o(ie6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
