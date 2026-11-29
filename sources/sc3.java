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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sc3 implements kc6 {
    public final Uri a;
    public final HashSet b;
    public final oz6 c;
    public final p83 d;
    public zi5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ uc3 y;

    public sc3(uc3 uc3Var, Uri uri, String str) {
        this.y = uc3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new oz6("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((n83) uc3Var.a.b).createDataSource();
    }

    @Override // kc6
    public final void R0(nc6 nc6Var, long j, long j2, int i) {
        s08 s08Var = (s08) nc6Var;
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        if (i != 0) {
            v4b v4bVar = s08Var.d;
            hc6Var.d = v4bVar.c;
            hc6Var.e = v4bVar.d;
            hc6Var.f = j2;
            hc6Var.g = v4bVar.b;
        }
        this.y.f.v(new ic6(hc6Var), s08Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        zi5 zi5Var = this.e;
        Uri uri = this.a;
        if (zi5Var != null) {
            yi5 yi5Var = zi5Var.v;
            if (yi5Var.a != -9223372036854775807L || yi5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                zi5 zi5Var2 = this.e;
                if (zi5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(zi5Var2.k + zi5Var2.r.size()));
                    zi5 zi5Var3 = this.e;
                    if (zi5Var3.n != -9223372036854775807L) {
                        kq5 kq5Var = zi5Var3.s;
                        int size = kq5Var.size();
                        if (!kq5Var.isEmpty() && ((ui5) nte.b(kq5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                yi5 yi5Var2 = this.e.v;
                if (yi5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", yi5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        uc3 uc3Var = this.y;
        r08 c = uc3Var.b.c(uc3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        kze.l(uri, "The uri must be set.");
        t1d t1dVar = new t1d(this.d, new v83(uri, 1, null, map, 0L, -1L, null, 1), c);
        oi5 oi5Var = uc3Var.y;
        String str = null;
        if (oi5Var != null && oi5Var.k) {
            tc3 tc3Var = (tc3) uc3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (tc3Var != null) {
                String str2 = tc3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) nte.a(hashSet, null);
        }
        t1dVar.e = str;
        s08 s08Var = new s08(t1dVar);
        this.c.t0(s08Var, this, uc3Var.c.v3(s08Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        oz6 oz6Var = this.c;
        if (oz6Var.X() || oz6Var.T()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new hw2((Object) this, (Object) uri, (byte) 28), j - elapsedRealtime);
        }
    }

    @Override // kc6
    public final lc6 c2(nc6 nc6Var, long j, long j2, IOException iOException, int i) {
        s08 s08Var = (s08) nc6Var;
        lc6 lc6Var = oz6.y;
        long j3 = s08Var.a;
        byte b = s08Var.c;
        hc6 hc6Var = new hc6(j3, s08Var.b, j);
        v4b v4bVar = s08Var.d;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        boolean z = v4bVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof fj5;
        Uri uri = this.a;
        uc3 uc3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof hk5 ? ((hk5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                kq kqVar = uc3Var.f;
                String str = ifc.a;
                kqVar.s(ic6Var, b, iOException, true);
                return lc6Var;
            }
        }
        ee eeVar = new ee((Object) iOException, i, (byte) 8);
        Iterator it = uc3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((ij5) it.next()).b(uri, eeVar, false);
        }
        iaf iafVar = uc3Var.c;
        if (z3) {
            iafVar.getClass();
            long w3 = iaf.w3(eeVar);
            lc6Var = w3 != -9223372036854775807L ? new lc6(0, w3) : oz6.E;
        }
        boolean a = lc6Var.a();
        uc3Var.f.s(ic6Var, b, iOException, !a);
        if (!a) {
            iafVar.getClass();
        }
        return lc6Var;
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
    public final void d(zi5 zi5Var, ic6 ic6Var) {
        boolean z;
        boolean z2;
        long j;
        kq5 kq5Var;
        long j2;
        long j3;
        int i;
        zi5 zi5Var2;
        ?? r1;
        dm2 dm2Var;
        boolean z3;
        yi5 yi5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = zi5Var.o;
        kq5 kq5Var2 = zi5Var.r;
        long j4 = zi5Var.k;
        zi5 zi5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        uc3 uc3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = uc3Var.e;
        if (zi5Var3 != null) {
            long j5 = zi5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = kq5Var2.size() - zi5Var3.r.size()) == 0 ? !((size2 = zi5Var.s.size()) > (size3 = zi5Var3.s.size()) || (size2 == size3 && z4 && !zi5Var3.o)) : size <= 0))) {
                z = false;
                kq5 kq5Var3 = zi5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (zi5Var.p) {
                        j = zi5Var.h;
                        kq5Var = kq5Var2;
                    } else {
                        zi5 zi5Var4 = uc3Var.J;
                        j = zi5Var4 != null ? zi5Var4.h : 0L;
                        kq5Var = kq5Var2;
                        if (zi5Var3 != null) {
                            long j7 = zi5Var3.h;
                            long j8 = zi5Var3.k;
                            kq5 kq5Var4 = zi5Var3.r;
                            int size4 = kq5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            wi5 wi5Var = i2 < kq5Var4.size() ? (wi5) kq5Var4.get(i2) : null;
                            if (wi5Var != null) {
                                j3 = wi5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = zi5Var3.u;
                                }
                                long j9 = j;
                                if (zi5Var.i) {
                                    i = zi5Var.j;
                                } else {
                                    zi5 zi5Var5 = uc3Var.J;
                                    i = zi5Var5 != null ? zi5Var5.j : 0;
                                    if (zi5Var3 != null) {
                                        int i3 = (int) (j2 - zi5Var3.k);
                                        kq5 kq5Var5 = zi5Var3.r;
                                        wi5 wi5Var2 = i3 < kq5Var5.size() ? (wi5) kq5Var5.get(i3) : null;
                                        if (wi5Var2 != null) {
                                            i = (zi5Var3.j + wi5Var2.d) - ((wi5) kq5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                zi5Var2 = new zi5(zi5Var.d, zi5Var.a, zi5Var.b, zi5Var.e, zi5Var.g, j9, true, i, zi5Var.k, zi5Var.l, zi5Var.m, zi5Var.n, zi5Var.c, zi5Var.o, zi5Var.p, zi5Var.q, kq5Var3, zi5Var.s, zi5Var.v, zi5Var.t, zi5Var.w, zi5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (zi5Var.i) {
                            }
                            r1 = 0;
                            zi5Var2 = new zi5(zi5Var.d, zi5Var.a, zi5Var.b, zi5Var.e, zi5Var.g, j92, true, i, zi5Var.k, zi5Var.l, zi5Var.m, zi5Var.n, zi5Var.c, zi5Var.o, zi5Var.p, zi5Var.q, kq5Var3, zi5Var.s, zi5Var.v, zi5Var.t, zi5Var.w, zi5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (zi5Var.i) {
                    }
                    r1 = 0;
                    zi5Var2 = new zi5(zi5Var.d, zi5Var.a, zi5Var.b, zi5Var.e, zi5Var.g, j922, true, i, zi5Var.k, zi5Var.l, zi5Var.m, zi5Var.n, zi5Var.c, zi5Var.o, zi5Var.p, zi5Var.q, kq5Var3, zi5Var.s, zi5Var.v, zi5Var.t, zi5Var.w, zi5Var.x);
                } else if (!z4) {
                    z2 = true;
                    kq5Var = kq5Var2;
                    j2 = j4;
                    zi5Var2 = zi5Var3;
                    r1 = 0;
                } else if (zi5Var3.o) {
                    kq5Var = kq5Var2;
                    j2 = j4;
                    zi5Var2 = zi5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    kq5Var = kq5Var2;
                    zi5Var2 = new zi5(zi5Var3.d, zi5Var3.a, zi5Var3.b, zi5Var3.e, zi5Var3.g, zi5Var3.h, zi5Var3.i, zi5Var3.j, zi5Var3.k, zi5Var3.l, zi5Var3.m, zi5Var3.n, zi5Var3.c, true, zi5Var3.p, zi5Var3.q, zi5Var3.r, zi5Var3.s, zi5Var3.v, zi5Var3.t, zi5Var3.w, zi5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = zi5Var2;
                Uri uri = this.a;
                if (zi5Var2 == zi5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(uc3Var.K)) {
                        uc3Var.I = uri;
                        uc3Var.K = r1;
                    }
                    if (uri.equals(uc3Var.I)) {
                        if (uc3Var.J == null) {
                            uc3Var.L = !zi5Var2.o;
                            uc3Var.M = zi5Var2.h;
                        }
                        uc3Var.J = zi5Var2;
                        uc3Var.r.v(zi5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((ij5) it.next()).a();
                    }
                } else if (!zi5Var2.o) {
                    long size5 = j2 + kq5Var.size();
                    zi5 zi5Var6 = this.e;
                    if (size5 < zi5Var6.k) {
                        dm2Var = new dm2();
                        z3 = z2;
                    } else {
                        dm2Var = ((double) (elapsedRealtime - this.h)) > ((double) ifc.i0(zi5Var6.m)) * 3.5d ? new dm2() : r1;
                        z3 = false;
                    }
                    if (dm2Var != null) {
                        this.w = dm2Var;
                        ee eeVar = new ee((Object) dm2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((ij5) it2.next()).b(uri, eeVar, z3);
                        }
                    }
                }
                zi5 zi5Var7 = this.e;
                yi5Var = zi5Var7.v;
                long j10 = zi5Var7.m;
                if (!yi5Var.e) {
                    if (zi5Var7 == zi5Var3) {
                        long j11 = zi5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (ifc.i0(j6) + elapsedRealtime) - ic6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(uc3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (zi5Var7 == zi5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (ifc.i0(j6) + elapsedRealtime) - ic6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        kq5 kq5Var32 = zi5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = zi5Var2;
        Uri uri2 = this.a;
        if (zi5Var2 == zi5Var3) {
        }
        zi5 zi5Var72 = this.e;
        yi5Var = zi5Var72.v;
        long j102 = zi5Var72.m;
        if (!yi5Var.e) {
        }
        j62 = j102;
        this.n = (ifc.i0(j62) + elapsedRealtime) - ic6Var.f;
        if (this.e.o) {
        }
    }

    @Override // kc6
    public final void f0(nc6 nc6Var, long j, long j2) {
        s08 s08Var = (s08) nc6Var;
        ej5 ej5Var = (ej5) s08Var.f;
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        v4b v4bVar = s08Var.d;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        if (ej5Var instanceof zi5) {
            d((zi5) ej5Var, ic6Var);
            this.y.f.p(ic6Var, 4);
        } else {
            q08 b = q08.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(ic6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // kc6
    public final void w(nc6 nc6Var, long j, long j2, boolean z) {
        s08 s08Var = (s08) nc6Var;
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        v4b v4bVar = s08Var.d;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        uc3 uc3Var = this.y;
        uc3Var.c.getClass();
        uc3Var.f.o(ic6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
