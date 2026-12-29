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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class de3 implements kh6 {
    public final Uri a;
    public final HashSet b;
    public final d57 c;
    public final i93 d;
    public un5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ fe3 y;

    public de3(fe3 fe3Var, Uri uri, String str) {
        this.y = fe3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new d57("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((g93) fe3Var.a.b).createDataSource();
    }

    @Override // kh6
    public final void E(nh6 nh6Var, long j, long j2) {
        w88 w88Var = (w88) nh6Var;
        zn5 zn5Var = (zn5) w88Var.f;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        if (zn5Var instanceof un5) {
            d((un5) zn5Var, ih6Var);
            this.y.f.q(ih6Var, 4);
        } else {
            u88 b = u88.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(ih6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // kh6
    public final void R(nh6 nh6Var, long j, long j2, int i) {
        w88 w88Var = (w88) nh6Var;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        if (i != 0) {
            vbb vbbVar = w88Var.d;
            hh6Var.d = vbbVar.c;
            hh6Var.e = vbbVar.d;
            hh6Var.f = j2;
            hh6Var.g = vbbVar.b;
        }
        this.y.f.v(new ih6(hh6Var), w88Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        un5 un5Var = this.e;
        Uri uri = this.a;
        if (un5Var != null) {
            tn5 tn5Var = un5Var.v;
            if (tn5Var.a != -9223372036854775807L || tn5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                un5 un5Var2 = this.e;
                if (un5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(un5Var2.k + un5Var2.r.size()));
                    un5 un5Var3 = this.e;
                    if (un5Var3.n != -9223372036854775807L) {
                        fv5 fv5Var = un5Var3.s;
                        int size = fv5Var.size();
                        if (!fv5Var.isEmpty() && ((pn5) gth.c(fv5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                tn5 tn5Var2 = this.e.v;
                if (tn5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", tn5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        fe3 fe3Var = this.y;
        v88 a = fe3Var.b.a(fe3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        wyh.l(uri, "The uri must be set.");
        zzf zzfVar = new zzf(this.d, new o93(uri, 1, null, map, 0L, -1L, null, 1), a);
        jn5 jn5Var = fe3Var.y;
        String str = null;
        if (jn5Var != null && jn5Var.k) {
            ee3 ee3Var = (ee3) fe3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (ee3Var != null) {
                String str2 = ee3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) gth.b(hashSet, null);
        }
        zzfVar.e = str;
        w88 w88Var = new w88(zzfVar);
        this.c.q0(w88Var, this, fe3Var.c.f(w88Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        d57 d57Var = this.c;
        if (d57Var.T() || d57Var.Q()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new zw2((Object) this, (Object) uri, (byte) 27), j - elapsedRealtime);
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
    public final void d(un5 un5Var, ih6 ih6Var) {
        boolean z;
        boolean z2;
        long j;
        fv5 fv5Var;
        long j2;
        long j3;
        int i;
        un5 un5Var2;
        ?? r1;
        rm2 rm2Var;
        boolean z3;
        tn5 tn5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = un5Var.o;
        fv5 fv5Var2 = un5Var.r;
        long j4 = un5Var.k;
        un5 un5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        fe3 fe3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = fe3Var.e;
        if (un5Var3 != null) {
            long j5 = un5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = fv5Var2.size() - un5Var3.r.size()) == 0 ? !((size2 = un5Var.s.size()) > (size3 = un5Var3.s.size()) || (size2 == size3 && z4 && !un5Var3.o)) : size <= 0))) {
                z = false;
                fv5 fv5Var3 = un5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (un5Var.p) {
                        j = un5Var.h;
                        fv5Var = fv5Var2;
                    } else {
                        un5 un5Var4 = fe3Var.M;
                        j = un5Var4 != null ? un5Var4.h : 0L;
                        fv5Var = fv5Var2;
                        if (un5Var3 != null) {
                            long j7 = un5Var3.h;
                            long j8 = un5Var3.k;
                            fv5 fv5Var4 = un5Var3.r;
                            int size4 = fv5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            rn5 rn5Var = i2 < fv5Var4.size() ? (rn5) fv5Var4.get(i2) : null;
                            if (rn5Var != null) {
                                j3 = rn5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = un5Var3.u;
                                }
                                long j9 = j;
                                if (un5Var.i) {
                                    i = un5Var.j;
                                } else {
                                    un5 un5Var5 = fe3Var.M;
                                    i = un5Var5 != null ? un5Var5.j : 0;
                                    if (un5Var3 != null) {
                                        int i3 = (int) (j2 - un5Var3.k);
                                        fv5 fv5Var5 = un5Var3.r;
                                        rn5 rn5Var2 = i3 < fv5Var5.size() ? (rn5) fv5Var5.get(i3) : null;
                                        if (rn5Var2 != null) {
                                            i = (un5Var3.j + rn5Var2.d) - ((rn5) fv5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                un5Var2 = new un5(un5Var.d, un5Var.a, un5Var.b, un5Var.e, un5Var.g, j9, true, i, un5Var.k, un5Var.l, un5Var.m, un5Var.n, un5Var.c, un5Var.o, un5Var.p, un5Var.q, fv5Var3, un5Var.s, un5Var.v, un5Var.t, un5Var.w, un5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (un5Var.i) {
                            }
                            r1 = 0;
                            un5Var2 = new un5(un5Var.d, un5Var.a, un5Var.b, un5Var.e, un5Var.g, j92, true, i, un5Var.k, un5Var.l, un5Var.m, un5Var.n, un5Var.c, un5Var.o, un5Var.p, un5Var.q, fv5Var3, un5Var.s, un5Var.v, un5Var.t, un5Var.w, un5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (un5Var.i) {
                    }
                    r1 = 0;
                    un5Var2 = new un5(un5Var.d, un5Var.a, un5Var.b, un5Var.e, un5Var.g, j922, true, i, un5Var.k, un5Var.l, un5Var.m, un5Var.n, un5Var.c, un5Var.o, un5Var.p, un5Var.q, fv5Var3, un5Var.s, un5Var.v, un5Var.t, un5Var.w, un5Var.x);
                } else if (!z4) {
                    z2 = true;
                    fv5Var = fv5Var2;
                    j2 = j4;
                    un5Var2 = un5Var3;
                    r1 = 0;
                } else if (un5Var3.o) {
                    fv5Var = fv5Var2;
                    j2 = j4;
                    un5Var2 = un5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    fv5Var = fv5Var2;
                    un5Var2 = new un5(un5Var3.d, un5Var3.a, un5Var3.b, un5Var3.e, un5Var3.g, un5Var3.h, un5Var3.i, un5Var3.j, un5Var3.k, un5Var3.l, un5Var3.m, un5Var3.n, un5Var3.c, true, un5Var3.p, un5Var3.q, un5Var3.r, un5Var3.s, un5Var3.v, un5Var3.t, un5Var3.w, un5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = un5Var2;
                Uri uri = this.a;
                if (un5Var2 == un5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(fe3Var.N)) {
                        fe3Var.L = uri;
                        fe3Var.N = r1;
                    }
                    if (uri.equals(fe3Var.L)) {
                        if (fe3Var.M == null) {
                            fe3Var.O = !un5Var2.o;
                            fe3Var.P = un5Var2.h;
                        }
                        fe3Var.M = un5Var2;
                        fe3Var.r.v(un5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((do5) it.next()).a();
                    }
                } else if (!un5Var2.o) {
                    long size5 = j2 + fv5Var.size();
                    un5 un5Var6 = this.e;
                    if (size5 < un5Var6.k) {
                        rm2Var = new rm2();
                        z3 = z2;
                    } else {
                        rm2Var = ((double) (elapsedRealtime - this.h)) > ((double) lbf.n0(un5Var6.m)) * 3.5d ? new rm2() : r1;
                        z3 = false;
                    }
                    if (rm2Var != null) {
                        this.w = rm2Var;
                        ne neVar = new ne((Object) rm2Var, z2 ? 1 : 0, (byte) 7);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((do5) it2.next()).c(uri, neVar, z3);
                        }
                    }
                }
                un5 un5Var7 = this.e;
                tn5Var = un5Var7.v;
                long j10 = un5Var7.m;
                if (!tn5Var.e) {
                    if (un5Var7 == un5Var3) {
                        long j11 = un5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (lbf.n0(j6) + elapsedRealtime) - ih6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(fe3Var.L) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (un5Var7 == un5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (lbf.n0(j6) + elapsedRealtime) - ih6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        fv5 fv5Var32 = un5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = un5Var2;
        Uri uri2 = this.a;
        if (un5Var2 == un5Var3) {
        }
        un5 un5Var72 = this.e;
        tn5Var = un5Var72.v;
        long j102 = un5Var72.m;
        if (!tn5Var.e) {
        }
        j62 = j102;
        this.n = (lbf.n0(j62) + elapsedRealtime) - ih6Var.f;
        if (this.e.o) {
        }
    }

    @Override // kh6
    public final void i(nh6 nh6Var, long j, long j2, boolean z) {
        w88 w88Var = (w88) nh6Var;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        fe3 fe3Var = this.y;
        fe3Var.c.getClass();
        fe3Var.f.o(ih6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // kh6
    public final lh6 o0(nh6 nh6Var, long j, long j2, IOException iOException, int i) {
        w88 w88Var = (w88) nh6Var;
        lh6 lh6Var = d57.y;
        long j3 = w88Var.a;
        byte b = w88Var.c;
        hh6 hh6Var = new hh6(j3, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        boolean z = vbbVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof ao5;
        Uri uri = this.a;
        fe3 fe3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof cp5 ? ((cp5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                wq wqVar = fe3Var.f;
                String str = lbf.a;
                wqVar.t(ih6Var, b, iOException, true);
                return lh6Var;
            }
        }
        ne neVar = new ne((Object) iOException, i, (byte) 7);
        Iterator it = fe3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((do5) it.next()).c(uri, neVar, false);
        }
        d8i d8iVar = fe3Var.c;
        if (z3) {
            d8iVar.getClass();
            long g = d8i.g(neVar);
            lh6Var = g != -9223372036854775807L ? new lh6(0, g) : d57.H;
        }
        boolean a = lh6Var.a();
        fe3Var.f.t(ih6Var, b, iOException, !a);
        if (!a) {
            d8iVar.getClass();
        }
        return lh6Var;
    }
}
