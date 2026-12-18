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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bg3 implements km6 {
    public final Uri a;
    public final HashSet b;
    public final p97 c;
    public final ib3 d;
    public js5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ dg3 y;

    public bg3(dg3 dg3Var, Uri uri, String str) {
        this.y = dg3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new p97("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((gb3) dg3Var.a.a).createDataSource();
    }

    @Override // km6
    public final void G(nm6 nm6Var, long j, long j2, int i) {
        od8 od8Var = (od8) nm6Var;
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        if (i != 0) {
            sjb sjbVar = od8Var.d;
            hm6Var.d = sjbVar.c;
            hm6Var.e = sjbVar.d;
            hm6Var.f = j2;
            hm6Var.g = sjbVar.b;
        }
        this.y.f.v(new im6(hm6Var), od8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // km6
    public final lm6 V(nm6 nm6Var, long j, long j2, IOException iOException, int i) {
        od8 od8Var = (od8) nm6Var;
        lm6 lm6Var = p97.y;
        long j3 = od8Var.a;
        byte b = od8Var.c;
        hm6 hm6Var = new hm6(j3, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        boolean z = sjbVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof ps5;
        Uri uri = this.a;
        dg3 dg3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof rt5 ? ((rt5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                lq lqVar = dg3Var.f;
                String str = ovc.a;
                lqVar.t(im6Var, b, iOException, true);
                return lm6Var;
            }
        }
        rd rdVar = new rd((Object) iOException, i, (byte) 6);
        Iterator it = dg3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((ss5) it.next()).b(uri, rdVar, false);
        }
        ewe eweVar = dg3Var.c;
        if (z3) {
            eweVar.getClass();
            long g = ewe.g(rdVar);
            lm6Var = g != -9223372036854775807L ? new lm6(0, g) : p97.H;
        }
        boolean a = lm6Var.a();
        dg3Var.f.t(im6Var, b, iOException, !a);
        if (!a) {
            eweVar.getClass();
        }
        return lm6Var;
    }

    public final Uri a() {
        js5 js5Var = this.e;
        Uri uri = this.a;
        if (js5Var != null) {
            is5 is5Var = js5Var.v;
            if (is5Var.a != -9223372036854775807L || is5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                js5 js5Var2 = this.e;
                if (js5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(js5Var2.k + js5Var2.r.size()));
                    js5 js5Var3 = this.e;
                    if (js5Var3.n != -9223372036854775807L) {
                        uz5 uz5Var = js5Var3.s;
                        int size = uz5Var.size();
                        if (!uz5Var.isEmpty() && ((es5) kcf.c(uz5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                is5 is5Var2 = this.e.v;
                if (is5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", is5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        dg3 dg3Var = this.y;
        nd8 g = dg3Var.b.g(dg3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        nif.l(uri, "The uri must be set.");
        zjd zjdVar = new zjd(this.d, new ob3(uri, 1, null, map, 0L, -1L, null, 1), g);
        yr5 yr5Var = dg3Var.y;
        String str = null;
        if (yr5Var != null && yr5Var.k) {
            cg3 cg3Var = (cg3) dg3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (cg3Var != null) {
                String str2 = cg3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) kcf.b(hashSet, null);
        }
        zjdVar.e = str;
        od8 od8Var = new od8(zjdVar);
        this.c.A0(od8Var, this, dg3Var.c.f(od8Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        p97 p97Var = this.c;
        if (p97Var.c0() || p97Var.Y()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new xy2((Object) this, (Object) uri, (byte) 26), j - elapsedRealtime);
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
    public final void d(js5 js5Var, im6 im6Var) {
        boolean z;
        boolean z2;
        long j;
        uz5 uz5Var;
        long j2;
        long j3;
        int i;
        js5 js5Var2;
        ?? r1;
        lo2 lo2Var;
        boolean z3;
        is5 is5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = js5Var.o;
        uz5 uz5Var2 = js5Var.r;
        long j4 = js5Var.k;
        js5 js5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        dg3 dg3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = dg3Var.e;
        if (js5Var3 != null) {
            long j5 = js5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = uz5Var2.size() - js5Var3.r.size()) == 0 ? !((size2 = js5Var.s.size()) > (size3 = js5Var3.s.size()) || (size2 == size3 && z4 && !js5Var3.o)) : size <= 0))) {
                z = false;
                uz5 uz5Var3 = js5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (js5Var.p) {
                        j = js5Var.h;
                        uz5Var = uz5Var2;
                    } else {
                        js5 js5Var4 = dg3Var.M;
                        j = js5Var4 != null ? js5Var4.h : 0L;
                        uz5Var = uz5Var2;
                        if (js5Var3 != null) {
                            long j7 = js5Var3.h;
                            long j8 = js5Var3.k;
                            uz5 uz5Var4 = js5Var3.r;
                            int size4 = uz5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            gs5 gs5Var = i2 < uz5Var4.size() ? (gs5) uz5Var4.get(i2) : null;
                            if (gs5Var != null) {
                                j3 = gs5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = js5Var3.u;
                                }
                                long j9 = j;
                                if (js5Var.i) {
                                    i = js5Var.j;
                                } else {
                                    js5 js5Var5 = dg3Var.M;
                                    i = js5Var5 != null ? js5Var5.j : 0;
                                    if (js5Var3 != null) {
                                        int i3 = (int) (j2 - js5Var3.k);
                                        uz5 uz5Var5 = js5Var3.r;
                                        gs5 gs5Var2 = i3 < uz5Var5.size() ? (gs5) uz5Var5.get(i3) : null;
                                        if (gs5Var2 != null) {
                                            i = (js5Var3.j + gs5Var2.d) - ((gs5) uz5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                js5Var2 = new js5(js5Var.d, js5Var.a, js5Var.b, js5Var.e, js5Var.g, j9, true, i, js5Var.k, js5Var.l, js5Var.m, js5Var.n, js5Var.c, js5Var.o, js5Var.p, js5Var.q, uz5Var3, js5Var.s, js5Var.v, js5Var.t, js5Var.w, js5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (js5Var.i) {
                            }
                            r1 = 0;
                            js5Var2 = new js5(js5Var.d, js5Var.a, js5Var.b, js5Var.e, js5Var.g, j92, true, i, js5Var.k, js5Var.l, js5Var.m, js5Var.n, js5Var.c, js5Var.o, js5Var.p, js5Var.q, uz5Var3, js5Var.s, js5Var.v, js5Var.t, js5Var.w, js5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (js5Var.i) {
                    }
                    r1 = 0;
                    js5Var2 = new js5(js5Var.d, js5Var.a, js5Var.b, js5Var.e, js5Var.g, j922, true, i, js5Var.k, js5Var.l, js5Var.m, js5Var.n, js5Var.c, js5Var.o, js5Var.p, js5Var.q, uz5Var3, js5Var.s, js5Var.v, js5Var.t, js5Var.w, js5Var.x);
                } else if (!z4) {
                    z2 = true;
                    uz5Var = uz5Var2;
                    j2 = j4;
                    js5Var2 = js5Var3;
                    r1 = 0;
                } else if (js5Var3.o) {
                    uz5Var = uz5Var2;
                    j2 = j4;
                    js5Var2 = js5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    uz5Var = uz5Var2;
                    js5Var2 = new js5(js5Var3.d, js5Var3.a, js5Var3.b, js5Var3.e, js5Var3.g, js5Var3.h, js5Var3.i, js5Var3.j, js5Var3.k, js5Var3.l, js5Var3.m, js5Var3.n, js5Var3.c, true, js5Var3.p, js5Var3.q, js5Var3.r, js5Var3.s, js5Var3.v, js5Var3.t, js5Var3.w, js5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = js5Var2;
                Uri uri = this.a;
                if (js5Var2 == js5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(dg3Var.N)) {
                        dg3Var.L = uri;
                        dg3Var.N = r1;
                    }
                    if (uri.equals(dg3Var.L)) {
                        if (dg3Var.M == null) {
                            dg3Var.O = !js5Var2.o;
                            dg3Var.P = js5Var2.h;
                        }
                        dg3Var.M = js5Var2;
                        dg3Var.r.v(js5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((ss5) it.next()).a();
                    }
                } else if (!js5Var2.o) {
                    long size5 = j2 + uz5Var.size();
                    js5 js5Var6 = this.e;
                    if (size5 < js5Var6.k) {
                        lo2Var = new lo2();
                        z3 = z2;
                    } else {
                        lo2Var = ((double) (elapsedRealtime - this.h)) > ((double) ovc.n0(js5Var6.m)) * 3.5d ? new lo2() : r1;
                        z3 = false;
                    }
                    if (lo2Var != null) {
                        this.w = lo2Var;
                        rd rdVar = new rd((Object) lo2Var, z2 ? 1 : 0, (byte) 6);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((ss5) it2.next()).b(uri, rdVar, z3);
                        }
                    }
                }
                js5 js5Var7 = this.e;
                is5Var = js5Var7.v;
                long j10 = js5Var7.m;
                if (!is5Var.e) {
                    if (js5Var7 == js5Var3) {
                        long j11 = js5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (ovc.n0(j6) + elapsedRealtime) - im6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(dg3Var.L) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (js5Var7 == js5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (ovc.n0(j6) + elapsedRealtime) - im6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        uz5 uz5Var32 = js5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = js5Var2;
        Uri uri2 = this.a;
        if (js5Var2 == js5Var3) {
        }
        js5 js5Var72 = this.e;
        is5Var = js5Var72.v;
        long j102 = js5Var72.m;
        if (!is5Var.e) {
        }
        j62 = j102;
        this.n = (ovc.n0(j62) + elapsedRealtime) - im6Var.f;
        if (this.e.o) {
        }
    }

    @Override // km6
    public final void o(nm6 nm6Var, long j, long j2, boolean z) {
        od8 od8Var = (od8) nm6Var;
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        dg3 dg3Var = this.y;
        dg3Var.c.getClass();
        dg3Var.f.p(im6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // km6
    public final void x(nm6 nm6Var, long j, long j2) {
        od8 od8Var = (od8) nm6Var;
        os5 os5Var = (os5) od8Var.f;
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        if (os5Var instanceof js5) {
            d((js5) os5Var, im6Var);
            this.y.f.q(im6Var, 4);
        } else {
            md8 b = md8.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(im6Var, 4, b, true);
        }
        this.y.c.getClass();
    }
}
