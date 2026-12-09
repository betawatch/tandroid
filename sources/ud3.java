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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ud3 implements gg6 {
    public final Uri a;
    public final HashSet b;
    public final j37 c;
    public final q93 d;
    public sm5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ wd3 y;

    public ud3(wd3 wd3Var, Uri uri, String str) {
        this.y = wd3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new j37("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((o93) wd3Var.a.b).createDataSource();
    }

    @Override // gg6
    public final void Q0(jg6 jg6Var, long j, long j2, int i) {
        e68 e68Var = (e68) jg6Var;
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        if (i != 0) {
            mab mabVar = e68Var.d;
            dg6Var.d = mabVar.c;
            dg6Var.e = mabVar.d;
            dg6Var.f = j2;
            dg6Var.g = mabVar.b;
        }
        this.y.f.v(new eg6(dg6Var), e68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        sm5 sm5Var = this.e;
        Uri uri = this.a;
        if (sm5Var != null) {
            rm5 rm5Var = sm5Var.v;
            if (rm5Var.a != -9223372036854775807L || rm5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                sm5 sm5Var2 = this.e;
                if (sm5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(sm5Var2.k + sm5Var2.r.size()));
                    sm5 sm5Var3 = this.e;
                    if (sm5Var3.n != -9223372036854775807L) {
                        cu5 cu5Var = sm5Var3.s;
                        int size = cu5Var.size();
                        if (!cu5Var.isEmpty() && ((nm5) nze.b(cu5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                rm5 rm5Var2 = this.e.v;
                if (rm5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", rm5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        wd3 wd3Var = this.y;
        d68 a = wd3Var.b.a(wd3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        p5f.l(uri, "The uri must be set.");
        uga ugaVar = new uga(this.d, new w93(uri, 1, null, map, 0L, -1L, null, 1), a);
        hm5 hm5Var = wd3Var.y;
        String str = null;
        if (hm5Var != null && hm5Var.k) {
            vd3 vd3Var = (vd3) wd3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (vd3Var != null) {
                String str2 = vd3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) nze.a(hashSet, null);
        }
        ugaVar.b = str;
        e68 e68Var = new e68(ugaVar);
        this.c.y0(e68Var, this, wd3Var.c.u3(e68Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        j37 j37Var = this.c;
        if (j37Var.c0() || j37Var.X()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new ix2((Object) this, (Object) uri, (byte) 27), j - elapsedRealtime);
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
    public final void d(sm5 sm5Var, eg6 eg6Var) {
        boolean z;
        boolean z2;
        long j;
        cu5 cu5Var;
        long j2;
        long j3;
        int i;
        sm5 sm5Var2;
        ?? r1;
        wm2 wm2Var;
        boolean z3;
        rm5 rm5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = sm5Var.o;
        cu5 cu5Var2 = sm5Var.r;
        long j4 = sm5Var.k;
        sm5 sm5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        wd3 wd3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = wd3Var.e;
        if (sm5Var3 != null) {
            long j5 = sm5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = cu5Var2.size() - sm5Var3.r.size()) == 0 ? !((size2 = sm5Var.s.size()) > (size3 = sm5Var3.s.size()) || (size2 == size3 && z4 && !sm5Var3.o)) : size <= 0))) {
                z = false;
                cu5 cu5Var3 = sm5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (sm5Var.p) {
                        j = sm5Var.h;
                        cu5Var = cu5Var2;
                    } else {
                        sm5 sm5Var4 = wd3Var.J;
                        j = sm5Var4 != null ? sm5Var4.h : 0L;
                        cu5Var = cu5Var2;
                        if (sm5Var3 != null) {
                            long j7 = sm5Var3.h;
                            long j8 = sm5Var3.k;
                            cu5 cu5Var4 = sm5Var3.r;
                            int size4 = cu5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            pm5 pm5Var = i2 < cu5Var4.size() ? (pm5) cu5Var4.get(i2) : null;
                            if (pm5Var != null) {
                                j3 = pm5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = sm5Var3.u;
                                }
                                long j9 = j;
                                if (sm5Var.i) {
                                    i = sm5Var.j;
                                } else {
                                    sm5 sm5Var5 = wd3Var.J;
                                    i = sm5Var5 != null ? sm5Var5.j : 0;
                                    if (sm5Var3 != null) {
                                        int i3 = (int) (j2 - sm5Var3.k);
                                        cu5 cu5Var5 = sm5Var3.r;
                                        pm5 pm5Var2 = i3 < cu5Var5.size() ? (pm5) cu5Var5.get(i3) : null;
                                        if (pm5Var2 != null) {
                                            i = (sm5Var3.j + pm5Var2.d) - ((pm5) cu5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                sm5Var2 = new sm5(sm5Var.d, sm5Var.a, sm5Var.b, sm5Var.e, sm5Var.g, j9, true, i, sm5Var.k, sm5Var.l, sm5Var.m, sm5Var.n, sm5Var.c, sm5Var.o, sm5Var.p, sm5Var.q, cu5Var3, sm5Var.s, sm5Var.v, sm5Var.t, sm5Var.w, sm5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (sm5Var.i) {
                            }
                            r1 = 0;
                            sm5Var2 = new sm5(sm5Var.d, sm5Var.a, sm5Var.b, sm5Var.e, sm5Var.g, j92, true, i, sm5Var.k, sm5Var.l, sm5Var.m, sm5Var.n, sm5Var.c, sm5Var.o, sm5Var.p, sm5Var.q, cu5Var3, sm5Var.s, sm5Var.v, sm5Var.t, sm5Var.w, sm5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (sm5Var.i) {
                    }
                    r1 = 0;
                    sm5Var2 = new sm5(sm5Var.d, sm5Var.a, sm5Var.b, sm5Var.e, sm5Var.g, j922, true, i, sm5Var.k, sm5Var.l, sm5Var.m, sm5Var.n, sm5Var.c, sm5Var.o, sm5Var.p, sm5Var.q, cu5Var3, sm5Var.s, sm5Var.v, sm5Var.t, sm5Var.w, sm5Var.x);
                } else if (!z4) {
                    z2 = true;
                    cu5Var = cu5Var2;
                    j2 = j4;
                    sm5Var2 = sm5Var3;
                    r1 = 0;
                } else if (sm5Var3.o) {
                    cu5Var = cu5Var2;
                    j2 = j4;
                    sm5Var2 = sm5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    cu5Var = cu5Var2;
                    sm5Var2 = new sm5(sm5Var3.d, sm5Var3.a, sm5Var3.b, sm5Var3.e, sm5Var3.g, sm5Var3.h, sm5Var3.i, sm5Var3.j, sm5Var3.k, sm5Var3.l, sm5Var3.m, sm5Var3.n, sm5Var3.c, true, sm5Var3.p, sm5Var3.q, sm5Var3.r, sm5Var3.s, sm5Var3.v, sm5Var3.t, sm5Var3.w, sm5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = sm5Var2;
                Uri uri = this.a;
                if (sm5Var2 == sm5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(wd3Var.K)) {
                        wd3Var.I = uri;
                        wd3Var.K = r1;
                    }
                    if (uri.equals(wd3Var.I)) {
                        if (wd3Var.J == null) {
                            wd3Var.L = !sm5Var2.o;
                            wd3Var.M = sm5Var2.h;
                        }
                        wd3Var.J = sm5Var2;
                        wd3Var.r.v(sm5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((bn5) it.next()).a();
                    }
                } else if (!sm5Var2.o) {
                    long size5 = j2 + cu5Var.size();
                    sm5 sm5Var6 = this.e;
                    if (size5 < sm5Var6.k) {
                        wm2Var = new wm2();
                        z3 = z2;
                    } else {
                        wm2Var = ((double) (elapsedRealtime - this.h)) > ((double) wkc.i0(sm5Var6.m)) * 3.5d ? new wm2() : r1;
                        z3 = false;
                    }
                    if (wm2Var != null) {
                        this.w = wm2Var;
                        qd qdVar = new qd((Object) wm2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((bn5) it2.next()).b(uri, qdVar, z3);
                        }
                    }
                }
                sm5 sm5Var7 = this.e;
                rm5Var = sm5Var7.v;
                long j10 = sm5Var7.m;
                if (!rm5Var.e) {
                    if (sm5Var7 == sm5Var3) {
                        long j11 = sm5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (wkc.i0(j6) + elapsedRealtime) - eg6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(wd3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (sm5Var7 == sm5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (wkc.i0(j6) + elapsedRealtime) - eg6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        cu5 cu5Var32 = sm5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = sm5Var2;
        Uri uri2 = this.a;
        if (sm5Var2 == sm5Var3) {
        }
        sm5 sm5Var72 = this.e;
        rm5Var = sm5Var72.v;
        long j102 = sm5Var72.m;
        if (!rm5Var.e) {
        }
        j62 = j102;
        this.n = (wkc.i0(j62) + elapsedRealtime) - eg6Var.f;
        if (this.e.o) {
        }
    }

    @Override // gg6
    public final hg6 d2(jg6 jg6Var, long j, long j2, IOException iOException, int i) {
        e68 e68Var = (e68) jg6Var;
        hg6 hg6Var = j37.y;
        long j3 = e68Var.a;
        byte b = e68Var.c;
        dg6 dg6Var = new dg6(j3, e68Var.b, j);
        mab mabVar = e68Var.d;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        boolean z = mabVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof ym5;
        Uri uri = this.a;
        wd3 wd3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof ao5 ? ((ao5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                jq jqVar = wd3Var.f;
                String str = wkc.a;
                jqVar.t(eg6Var, b, iOException, true);
                return hg6Var;
            }
        }
        qd qdVar = new qd((Object) iOException, i, (byte) 8);
        Iterator it = wd3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((bn5) it.next()).b(uri, qdVar, false);
        }
        egf egfVar = wd3Var.c;
        if (z3) {
            egfVar.getClass();
            long v3 = egf.v3(qdVar);
            hg6Var = v3 != -9223372036854775807L ? new hg6(0, v3) : j37.E;
        }
        boolean a = hg6Var.a();
        wd3Var.f.t(eg6Var, b, iOException, !a);
        if (!a) {
            egfVar.getClass();
        }
        return hg6Var;
    }

    @Override // gg6
    public final void f0(jg6 jg6Var, long j, long j2) {
        e68 e68Var = (e68) jg6Var;
        xm5 xm5Var = (xm5) e68Var.f;
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        mab mabVar = e68Var.d;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        if (xm5Var instanceof sm5) {
            d((sm5) xm5Var, eg6Var);
            this.y.f.p(eg6Var, 4);
        } else {
            c68 b = c68.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(eg6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // gg6
    public final void h(jg6 jg6Var, long j, long j2, boolean z) {
        e68 e68Var = (e68) jg6Var;
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        mab mabVar = e68Var.d;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        wd3 wd3Var = this.y;
        wd3Var.c.getClass();
        wd3Var.f.o(eg6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
