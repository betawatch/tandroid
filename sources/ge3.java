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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ge3 implements dh6 {
    public final Uri a;
    public final HashSet b;
    public final v37 c;
    public final ca3 d;
    public on5 e;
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
        this.c = new v37("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((aa3) ie3Var.a.a).createDataSource();
    }

    public final Uri a() {
        on5 on5Var = this.e;
        Uri uri = this.a;
        if (on5Var != null) {
            nn5 nn5Var = on5Var.v;
            if (nn5Var.a != -9223372036854775807L || nn5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                on5 on5Var2 = this.e;
                if (on5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(on5Var2.k + on5Var2.r.size()));
                    on5 on5Var3 = this.e;
                    if (on5Var3.n != -9223372036854775807L) {
                        yu5 yu5Var = on5Var3.s;
                        int size = yu5Var.size();
                        if (!yu5Var.isEmpty() && ((jn5) l1f.b(yu5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                nn5 nn5Var2 = this.e.v;
                if (nn5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", nn5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        ie3 ie3Var = this.y;
        w68 a = ie3Var.b.a(ie3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        k7f.l(uri, "The uri must be set.");
        zha zhaVar = new zha(this.d, new ia3(uri, 1, null, map, 0L, -1L, null, 1), a);
        dn5 dn5Var = ie3Var.y;
        String str = null;
        if (dn5Var != null && dn5Var.k) {
            he3 he3Var = (he3) ie3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (he3Var != null) {
                String str2 = he3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) l1f.a(hashSet, null);
        }
        zhaVar.b = str;
        x68 x68Var = new x68(zhaVar);
        this.c.s0(x68Var, this, ie3Var.c.v3(x68Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        v37 v37Var = this.c;
        if (v37Var.Y() || v37Var.T()) {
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
    public final void d(on5 on5Var, bh6 bh6Var) {
        boolean z;
        boolean z2;
        long j;
        yu5 yu5Var;
        long j2;
        long j3;
        int i;
        on5 on5Var2;
        ?? r1;
        in2 in2Var;
        boolean z3;
        nn5 nn5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = on5Var.o;
        yu5 yu5Var2 = on5Var.r;
        long j4 = on5Var.k;
        on5 on5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        ie3 ie3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = ie3Var.e;
        if (on5Var3 != null) {
            long j5 = on5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = yu5Var2.size() - on5Var3.r.size()) == 0 ? !((size2 = on5Var.s.size()) > (size3 = on5Var3.s.size()) || (size2 == size3 && z4 && !on5Var3.o)) : size <= 0))) {
                z = false;
                yu5 yu5Var3 = on5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (on5Var.p) {
                        j = on5Var.h;
                        yu5Var = yu5Var2;
                    } else {
                        on5 on5Var4 = ie3Var.J;
                        j = on5Var4 != null ? on5Var4.h : 0L;
                        yu5Var = yu5Var2;
                        if (on5Var3 != null) {
                            long j7 = on5Var3.h;
                            long j8 = on5Var3.k;
                            yu5 yu5Var4 = on5Var3.r;
                            int size4 = yu5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            ln5 ln5Var = i2 < yu5Var4.size() ? (ln5) yu5Var4.get(i2) : null;
                            if (ln5Var != null) {
                                j3 = ln5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = on5Var3.u;
                                }
                                long j9 = j;
                                if (on5Var.i) {
                                    i = on5Var.j;
                                } else {
                                    on5 on5Var5 = ie3Var.J;
                                    i = on5Var5 != null ? on5Var5.j : 0;
                                    if (on5Var3 != null) {
                                        int i3 = (int) (j2 - on5Var3.k);
                                        yu5 yu5Var5 = on5Var3.r;
                                        ln5 ln5Var2 = i3 < yu5Var5.size() ? (ln5) yu5Var5.get(i3) : null;
                                        if (ln5Var2 != null) {
                                            i = (on5Var3.j + ln5Var2.d) - ((ln5) yu5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                on5Var2 = new on5(on5Var.d, on5Var.a, on5Var.b, on5Var.e, on5Var.g, j9, true, i, on5Var.k, on5Var.l, on5Var.m, on5Var.n, on5Var.c, on5Var.o, on5Var.p, on5Var.q, yu5Var3, on5Var.s, on5Var.v, on5Var.t, on5Var.w, on5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (on5Var.i) {
                            }
                            r1 = 0;
                            on5Var2 = new on5(on5Var.d, on5Var.a, on5Var.b, on5Var.e, on5Var.g, j92, true, i, on5Var.k, on5Var.l, on5Var.m, on5Var.n, on5Var.c, on5Var.o, on5Var.p, on5Var.q, yu5Var3, on5Var.s, on5Var.v, on5Var.t, on5Var.w, on5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (on5Var.i) {
                    }
                    r1 = 0;
                    on5Var2 = new on5(on5Var.d, on5Var.a, on5Var.b, on5Var.e, on5Var.g, j922, true, i, on5Var.k, on5Var.l, on5Var.m, on5Var.n, on5Var.c, on5Var.o, on5Var.p, on5Var.q, yu5Var3, on5Var.s, on5Var.v, on5Var.t, on5Var.w, on5Var.x);
                } else if (!z4) {
                    z2 = true;
                    yu5Var = yu5Var2;
                    j2 = j4;
                    on5Var2 = on5Var3;
                    r1 = 0;
                } else if (on5Var3.o) {
                    yu5Var = yu5Var2;
                    j2 = j4;
                    on5Var2 = on5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    yu5Var = yu5Var2;
                    on5Var2 = new on5(on5Var3.d, on5Var3.a, on5Var3.b, on5Var3.e, on5Var3.g, on5Var3.h, on5Var3.i, on5Var3.j, on5Var3.k, on5Var3.l, on5Var3.m, on5Var3.n, on5Var3.c, true, on5Var3.p, on5Var3.q, on5Var3.r, on5Var3.s, on5Var3.v, on5Var3.t, on5Var3.w, on5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = on5Var2;
                Uri uri = this.a;
                if (on5Var2 == on5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(ie3Var.K)) {
                        ie3Var.I = uri;
                        ie3Var.K = r1;
                    }
                    if (uri.equals(ie3Var.I)) {
                        if (ie3Var.J == null) {
                            ie3Var.L = !on5Var2.o;
                            ie3Var.M = on5Var2.h;
                        }
                        ie3Var.J = on5Var2;
                        ie3Var.r.v(on5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((xn5) it.next()).a();
                    }
                } else if (!on5Var2.o) {
                    long size5 = j2 + yu5Var.size();
                    on5 on5Var6 = this.e;
                    if (size5 < on5Var6.k) {
                        in2Var = new in2();
                        z3 = z2;
                    } else {
                        in2Var = ((double) (elapsedRealtime - this.h)) > ((double) nmc.i0(on5Var6.m)) * 3.5d ? new in2() : r1;
                        z3 = false;
                    }
                    if (in2Var != null) {
                        this.w = in2Var;
                        qd qdVar = new qd((Object) in2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((xn5) it2.next()).b(uri, qdVar, z3);
                        }
                    }
                }
                on5 on5Var7 = this.e;
                nn5Var = on5Var7.v;
                long j10 = on5Var7.m;
                if (!nn5Var.e) {
                    if (on5Var7 == on5Var3) {
                        long j11 = on5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (nmc.i0(j6) + elapsedRealtime) - bh6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(ie3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (on5Var7 == on5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (nmc.i0(j6) + elapsedRealtime) - bh6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        yu5 yu5Var32 = on5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = on5Var2;
        Uri uri2 = this.a;
        if (on5Var2 == on5Var3) {
        }
        on5 on5Var72 = this.e;
        nn5Var = on5Var72.v;
        long j102 = on5Var72.m;
        if (!nn5Var.e) {
        }
        j62 = j102;
        this.n = (nmc.i0(j62) + elapsedRealtime) - bh6Var.f;
        if (this.e.o) {
        }
    }

    @Override // dh6
    public final void i(gh6 gh6Var, long j, long j2, boolean z) {
        x68 x68Var = (x68) gh6Var;
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        xbb xbbVar = x68Var.d;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        ie3 ie3Var = this.y;
        ie3Var.c.getClass();
        ie3Var.f.o(bh6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // dh6
    public final void l(gh6 gh6Var, long j, long j2) {
        x68 x68Var = (x68) gh6Var;
        tn5 tn5Var = (tn5) x68Var.f;
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        xbb xbbVar = x68Var.d;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        if (tn5Var instanceof on5) {
            d((on5) tn5Var, bh6Var);
            this.y.f.p(bh6Var, 4);
        } else {
            v68 b = v68.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(bh6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // dh6
    public final void r(gh6 gh6Var, long j, long j2, int i) {
        x68 x68Var = (x68) gh6Var;
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        if (i != 0) {
            xbb xbbVar = x68Var.d;
            ah6Var.d = xbbVar.c;
            ah6Var.e = xbbVar.d;
            ah6Var.f = j2;
            ah6Var.g = xbbVar.b;
        }
        this.y.f.u(new bh6(ah6Var), x68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // dh6
    public final eh6 z(gh6 gh6Var, long j, long j2, IOException iOException, int i) {
        x68 x68Var = (x68) gh6Var;
        eh6 eh6Var = v37.y;
        long j3 = x68Var.a;
        byte b = x68Var.c;
        ah6 ah6Var = new ah6(j3, x68Var.b, j);
        xbb xbbVar = x68Var.d;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        boolean z = xbbVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof un5;
        Uri uri = this.a;
        ie3 ie3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof wo5 ? ((wo5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                kq kqVar = ie3Var.f;
                String str = nmc.a;
                kqVar.s(bh6Var, b, iOException, true);
                return eh6Var;
            }
        }
        qd qdVar = new qd((Object) iOException, i, (byte) 8);
        Iterator it = ie3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((xn5) it.next()).b(uri, qdVar, false);
        }
        yhf yhfVar = ie3Var.c;
        if (z3) {
            yhfVar.getClass();
            long w3 = yhf.w3(qdVar);
            eh6Var = w3 != -9223372036854775807L ? new eh6(0, w3) : v37.E;
        }
        boolean a = eh6Var.a();
        ie3Var.f.s(bh6Var, b, iOException, !a);
        if (!a) {
            yhfVar.getClass();
        }
        return eh6Var;
    }
}
