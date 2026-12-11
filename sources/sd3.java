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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sd3 implements fg6 {
    public final Uri a;
    public final HashSet b;
    public final x27 c;
    public final o93 d;
    public rm5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ ud3 y;

    public sd3(ud3 ud3Var, Uri uri, String str) {
        this.y = ud3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new x27("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((m93) ud3Var.a.a).createDataSource();
    }

    @Override // fg6
    public final void J0(ig6 ig6Var, long j, long j2, int i) {
        t58 t58Var = (t58) ig6Var;
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        if (i != 0) {
            hab habVar = t58Var.d;
            cg6Var.d = habVar.c;
            cg6Var.e = habVar.d;
            cg6Var.f = j2;
            cg6Var.g = habVar.b;
        }
        this.y.f.u(new dg6(cg6Var), t58Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        rm5 rm5Var = this.e;
        Uri uri = this.a;
        if (rm5Var != null) {
            qm5 qm5Var = rm5Var.v;
            if (qm5Var.a != -9223372036854775807L || qm5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                rm5 rm5Var2 = this.e;
                if (rm5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(rm5Var2.k + rm5Var2.r.size()));
                    rm5 rm5Var3 = this.e;
                    if (rm5Var3.n != -9223372036854775807L) {
                        bu5 bu5Var = rm5Var3.s;
                        int size = bu5Var.size();
                        if (!bu5Var.isEmpty() && ((mm5) eze.b(bu5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                qm5 qm5Var2 = this.e.v;
                if (qm5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", qm5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        ud3 ud3Var = this.y;
        s58 h = ud3Var.b.h(ud3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        g5f.l(uri, "The uri must be set.");
        mga mgaVar = new mga(this.d, new u93(uri, 1, null, map, 0L, -1L, null, 1), h);
        gm5 gm5Var = ud3Var.y;
        String str = null;
        if (gm5Var != null && gm5Var.k) {
            td3 td3Var = (td3) ud3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (td3Var != null) {
                String str2 = td3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) eze.a(hashSet, null);
        }
        mgaVar.b = str;
        t58 t58Var = new t58(mgaVar);
        this.c.v0(t58Var, this, ud3Var.c.v3(t58Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        x27 x27Var = this.c;
        if (x27Var.Y() || x27Var.U()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new gx2((Object) this, (Object) uri, (byte) 27), j - elapsedRealtime);
        }
    }

    @Override // fg6
    public final gg6 c2(ig6 ig6Var, long j, long j2, IOException iOException, int i) {
        t58 t58Var = (t58) ig6Var;
        gg6 gg6Var = x27.y;
        long j3 = t58Var.a;
        byte b = t58Var.c;
        cg6 cg6Var = new cg6(j3, t58Var.b, j);
        hab habVar = t58Var.d;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        boolean z = habVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof xm5;
        Uri uri = this.a;
        ud3 ud3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof zn5 ? ((zn5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                jq jqVar = ud3Var.f;
                String str = nkc.a;
                jqVar.s(dg6Var, b, iOException, true);
                return gg6Var;
            }
        }
        pd pdVar = new pd((Object) iOException, i, (byte) 8);
        Iterator it = ud3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((an5) it.next()).b(uri, pdVar, false);
        }
        wff wffVar = ud3Var.c;
        if (z3) {
            wffVar.getClass();
            long w3 = wff.w3(pdVar);
            gg6Var = w3 != -9223372036854775807L ? new gg6(0, w3) : x27.E;
        }
        boolean a = gg6Var.a();
        ud3Var.f.s(dg6Var, b, iOException, !a);
        if (!a) {
            wffVar.getClass();
        }
        return gg6Var;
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
    public final void d(rm5 rm5Var, dg6 dg6Var) {
        boolean z;
        boolean z2;
        long j;
        bu5 bu5Var;
        long j2;
        long j3;
        int i;
        rm5 rm5Var2;
        ?? r1;
        wm2 wm2Var;
        boolean z3;
        qm5 qm5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = rm5Var.o;
        bu5 bu5Var2 = rm5Var.r;
        long j4 = rm5Var.k;
        rm5 rm5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        ud3 ud3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = ud3Var.e;
        if (rm5Var3 != null) {
            long j5 = rm5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = bu5Var2.size() - rm5Var3.r.size()) == 0 ? !((size2 = rm5Var.s.size()) > (size3 = rm5Var3.s.size()) || (size2 == size3 && z4 && !rm5Var3.o)) : size <= 0))) {
                z = false;
                bu5 bu5Var3 = rm5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (rm5Var.p) {
                        j = rm5Var.h;
                        bu5Var = bu5Var2;
                    } else {
                        rm5 rm5Var4 = ud3Var.J;
                        j = rm5Var4 != null ? rm5Var4.h : 0L;
                        bu5Var = bu5Var2;
                        if (rm5Var3 != null) {
                            long j7 = rm5Var3.h;
                            long j8 = rm5Var3.k;
                            bu5 bu5Var4 = rm5Var3.r;
                            int size4 = bu5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            om5 om5Var = i2 < bu5Var4.size() ? (om5) bu5Var4.get(i2) : null;
                            if (om5Var != null) {
                                j3 = om5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = rm5Var3.u;
                                }
                                long j9 = j;
                                if (rm5Var.i) {
                                    i = rm5Var.j;
                                } else {
                                    rm5 rm5Var5 = ud3Var.J;
                                    i = rm5Var5 != null ? rm5Var5.j : 0;
                                    if (rm5Var3 != null) {
                                        int i3 = (int) (j2 - rm5Var3.k);
                                        bu5 bu5Var5 = rm5Var3.r;
                                        om5 om5Var2 = i3 < bu5Var5.size() ? (om5) bu5Var5.get(i3) : null;
                                        if (om5Var2 != null) {
                                            i = (rm5Var3.j + om5Var2.d) - ((om5) bu5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                rm5Var2 = new rm5(rm5Var.d, rm5Var.a, rm5Var.b, rm5Var.e, rm5Var.g, j9, true, i, rm5Var.k, rm5Var.l, rm5Var.m, rm5Var.n, rm5Var.c, rm5Var.o, rm5Var.p, rm5Var.q, bu5Var3, rm5Var.s, rm5Var.v, rm5Var.t, rm5Var.w, rm5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (rm5Var.i) {
                            }
                            r1 = 0;
                            rm5Var2 = new rm5(rm5Var.d, rm5Var.a, rm5Var.b, rm5Var.e, rm5Var.g, j92, true, i, rm5Var.k, rm5Var.l, rm5Var.m, rm5Var.n, rm5Var.c, rm5Var.o, rm5Var.p, rm5Var.q, bu5Var3, rm5Var.s, rm5Var.v, rm5Var.t, rm5Var.w, rm5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (rm5Var.i) {
                    }
                    r1 = 0;
                    rm5Var2 = new rm5(rm5Var.d, rm5Var.a, rm5Var.b, rm5Var.e, rm5Var.g, j922, true, i, rm5Var.k, rm5Var.l, rm5Var.m, rm5Var.n, rm5Var.c, rm5Var.o, rm5Var.p, rm5Var.q, bu5Var3, rm5Var.s, rm5Var.v, rm5Var.t, rm5Var.w, rm5Var.x);
                } else if (!z4) {
                    z2 = true;
                    bu5Var = bu5Var2;
                    j2 = j4;
                    rm5Var2 = rm5Var3;
                    r1 = 0;
                } else if (rm5Var3.o) {
                    bu5Var = bu5Var2;
                    j2 = j4;
                    rm5Var2 = rm5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    bu5Var = bu5Var2;
                    rm5Var2 = new rm5(rm5Var3.d, rm5Var3.a, rm5Var3.b, rm5Var3.e, rm5Var3.g, rm5Var3.h, rm5Var3.i, rm5Var3.j, rm5Var3.k, rm5Var3.l, rm5Var3.m, rm5Var3.n, rm5Var3.c, true, rm5Var3.p, rm5Var3.q, rm5Var3.r, rm5Var3.s, rm5Var3.v, rm5Var3.t, rm5Var3.w, rm5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = rm5Var2;
                Uri uri = this.a;
                if (rm5Var2 == rm5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(ud3Var.K)) {
                        ud3Var.I = uri;
                        ud3Var.K = r1;
                    }
                    if (uri.equals(ud3Var.I)) {
                        if (ud3Var.J == null) {
                            ud3Var.L = !rm5Var2.o;
                            ud3Var.M = rm5Var2.h;
                        }
                        ud3Var.J = rm5Var2;
                        ud3Var.r.v(rm5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((an5) it.next()).a();
                    }
                } else if (!rm5Var2.o) {
                    long size5 = j2 + bu5Var.size();
                    rm5 rm5Var6 = this.e;
                    if (size5 < rm5Var6.k) {
                        wm2Var = new wm2();
                        z3 = z2;
                    } else {
                        wm2Var = ((double) (elapsedRealtime - this.h)) > ((double) nkc.i0(rm5Var6.m)) * 3.5d ? new wm2() : r1;
                        z3 = false;
                    }
                    if (wm2Var != null) {
                        this.w = wm2Var;
                        pd pdVar = new pd((Object) wm2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((an5) it2.next()).b(uri, pdVar, z3);
                        }
                    }
                }
                rm5 rm5Var7 = this.e;
                qm5Var = rm5Var7.v;
                long j10 = rm5Var7.m;
                if (!qm5Var.e) {
                    if (rm5Var7 == rm5Var3) {
                        long j11 = rm5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (nkc.i0(j6) + elapsedRealtime) - dg6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(ud3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (rm5Var7 == rm5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (nkc.i0(j6) + elapsedRealtime) - dg6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        bu5 bu5Var32 = rm5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = rm5Var2;
        Uri uri2 = this.a;
        if (rm5Var2 == rm5Var3) {
        }
        rm5 rm5Var72 = this.e;
        qm5Var = rm5Var72.v;
        long j102 = rm5Var72.m;
        if (!qm5Var.e) {
        }
        j62 = j102;
        this.n = (nkc.i0(j62) + elapsedRealtime) - dg6Var.f;
        if (this.e.o) {
        }
    }

    @Override // fg6
    public final void e0(ig6 ig6Var, long j, long j2) {
        t58 t58Var = (t58) ig6Var;
        wm5 wm5Var = (wm5) t58Var.f;
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        hab habVar = t58Var.d;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        if (wm5Var instanceof rm5) {
            d((rm5) wm5Var, dg6Var);
            this.y.f.p(dg6Var, 4);
        } else {
            r58 b = r58.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(dg6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // fg6
    public final void h(ig6 ig6Var, long j, long j2, boolean z) {
        t58 t58Var = (t58) ig6Var;
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        hab habVar = t58Var.d;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        ud3 ud3Var = this.y;
        ud3Var.c.getClass();
        ud3Var.f.o(dg6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
