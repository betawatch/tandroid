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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class be3 implements sh6 {
    public final Uri a;
    public final HashSet b;
    public final b57 c;
    public final x93 d;
    public co5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ de3 y;

    public be3(de3 de3Var, Uri uri, String str) {
        this.y = de3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new b57("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((v93) de3Var.a.b).createDataSource();
    }

    @Override // sh6
    public final th6 K(vh6 vh6Var, long j, long j2, IOException iOException, int i) {
        r88 r88Var = (r88) vh6Var;
        th6 th6Var = b57.y;
        long j3 = r88Var.a;
        byte b = r88Var.c;
        ph6 ph6Var = new ph6(j3, r88Var.b, j);
        udb udbVar = r88Var.d;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        boolean z = udbVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof io5;
        Uri uri = this.a;
        de3 de3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof kp5 ? ((kp5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                kq kqVar = de3Var.f;
                String str = spc.a;
                kqVar.t(qh6Var, b, iOException, true);
                return th6Var;
            }
        }
        qd qdVar = new qd((Object) iOException, i, (byte) 7);
        Iterator it = de3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((lo5) it.next()).b(uri, qdVar, false);
        }
        llf llfVar = de3Var.c;
        if (z3) {
            llfVar.getClass();
            long w3 = llf.w3(qdVar);
            th6Var = w3 != -9223372036854775807L ? new th6(0, w3) : b57.E;
        }
        boolean a = th6Var.a();
        de3Var.f.t(qh6Var, b, iOException, !a);
        if (!a) {
            llfVar.getClass();
        }
        return th6Var;
    }

    public final Uri a() {
        co5 co5Var = this.e;
        Uri uri = this.a;
        if (co5Var != null) {
            bo5 bo5Var = co5Var.v;
            if (bo5Var.a != -9223372036854775807L || bo5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                co5 co5Var2 = this.e;
                if (co5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(co5Var2.k + co5Var2.r.size()));
                    co5 co5Var3 = this.e;
                    if (co5Var3.n != -9223372036854775807L) {
                        lv5 lv5Var = co5Var3.s;
                        int size = lv5Var.size();
                        if (!lv5Var.isEmpty() && ((xn5) t4f.b(lv5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                bo5 bo5Var2 = this.e.v;
                if (bo5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", bo5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        de3 de3Var = this.y;
        q88 e = de3Var.b.e(de3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        vaf.l(uri, "The uri must be set.");
        yja yjaVar = new yja(this.d, new da3(uri, 1, null, map, 0L, -1L, null, 1), e);
        rn5 rn5Var = de3Var.y;
        String str = null;
        if (rn5Var != null && rn5Var.k) {
            ce3 ce3Var = (ce3) de3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (ce3Var != null) {
                String str2 = ce3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) t4f.a(hashSet, null);
        }
        yjaVar.b = str;
        r88 r88Var = new r88(yjaVar);
        this.c.x0(r88Var, this, de3Var.c.v3(r88Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        b57 b57Var = this.c;
        if (b57Var.a0() || b57Var.W()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new qy2((Object) this, (Object) uri, (byte) 25), j - elapsedRealtime);
        }
    }

    @Override // sh6
    public final void d(vh6 vh6Var, long j, long j2, boolean z) {
        r88 r88Var = (r88) vh6Var;
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        udb udbVar = r88Var.d;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        de3 de3Var = this.y;
        de3Var.c.getClass();
        de3Var.f.p(qh6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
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
    public final void e(co5 co5Var, qh6 qh6Var) {
        boolean z;
        boolean z2;
        long j;
        lv5 lv5Var;
        long j2;
        long j3;
        int i;
        co5 co5Var2;
        ?? r1;
        gn2 gn2Var;
        boolean z3;
        bo5 bo5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = co5Var.o;
        lv5 lv5Var2 = co5Var.r;
        long j4 = co5Var.k;
        co5 co5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        de3 de3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = de3Var.e;
        if (co5Var3 != null) {
            long j5 = co5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = lv5Var2.size() - co5Var3.r.size()) == 0 ? !((size2 = co5Var.s.size()) > (size3 = co5Var3.s.size()) || (size2 == size3 && z4 && !co5Var3.o)) : size <= 0))) {
                z = false;
                lv5 lv5Var3 = co5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (co5Var.p) {
                        j = co5Var.h;
                        lv5Var = lv5Var2;
                    } else {
                        co5 co5Var4 = de3Var.J;
                        j = co5Var4 != null ? co5Var4.h : 0L;
                        lv5Var = lv5Var2;
                        if (co5Var3 != null) {
                            long j7 = co5Var3.h;
                            long j8 = co5Var3.k;
                            lv5 lv5Var4 = co5Var3.r;
                            int size4 = lv5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            zn5 zn5Var = i2 < lv5Var4.size() ? (zn5) lv5Var4.get(i2) : null;
                            if (zn5Var != null) {
                                j3 = zn5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = co5Var3.u;
                                }
                                long j9 = j;
                                if (co5Var.i) {
                                    i = co5Var.j;
                                } else {
                                    co5 co5Var5 = de3Var.J;
                                    i = co5Var5 != null ? co5Var5.j : 0;
                                    if (co5Var3 != null) {
                                        int i3 = (int) (j2 - co5Var3.k);
                                        lv5 lv5Var5 = co5Var3.r;
                                        zn5 zn5Var2 = i3 < lv5Var5.size() ? (zn5) lv5Var5.get(i3) : null;
                                        if (zn5Var2 != null) {
                                            i = (co5Var3.j + zn5Var2.d) - ((zn5) lv5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                co5Var2 = new co5(co5Var.d, co5Var.a, co5Var.b, co5Var.e, co5Var.g, j9, true, i, co5Var.k, co5Var.l, co5Var.m, co5Var.n, co5Var.c, co5Var.o, co5Var.p, co5Var.q, lv5Var3, co5Var.s, co5Var.v, co5Var.t, co5Var.w, co5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (co5Var.i) {
                            }
                            r1 = 0;
                            co5Var2 = new co5(co5Var.d, co5Var.a, co5Var.b, co5Var.e, co5Var.g, j92, true, i, co5Var.k, co5Var.l, co5Var.m, co5Var.n, co5Var.c, co5Var.o, co5Var.p, co5Var.q, lv5Var3, co5Var.s, co5Var.v, co5Var.t, co5Var.w, co5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (co5Var.i) {
                    }
                    r1 = 0;
                    co5Var2 = new co5(co5Var.d, co5Var.a, co5Var.b, co5Var.e, co5Var.g, j922, true, i, co5Var.k, co5Var.l, co5Var.m, co5Var.n, co5Var.c, co5Var.o, co5Var.p, co5Var.q, lv5Var3, co5Var.s, co5Var.v, co5Var.t, co5Var.w, co5Var.x);
                } else if (!z4) {
                    z2 = true;
                    lv5Var = lv5Var2;
                    j2 = j4;
                    co5Var2 = co5Var3;
                    r1 = 0;
                } else if (co5Var3.o) {
                    lv5Var = lv5Var2;
                    j2 = j4;
                    co5Var2 = co5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    lv5Var = lv5Var2;
                    co5Var2 = new co5(co5Var3.d, co5Var3.a, co5Var3.b, co5Var3.e, co5Var3.g, co5Var3.h, co5Var3.i, co5Var3.j, co5Var3.k, co5Var3.l, co5Var3.m, co5Var3.n, co5Var3.c, true, co5Var3.p, co5Var3.q, co5Var3.r, co5Var3.s, co5Var3.v, co5Var3.t, co5Var3.w, co5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = co5Var2;
                Uri uri = this.a;
                if (co5Var2 == co5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(de3Var.K)) {
                        de3Var.I = uri;
                        de3Var.K = r1;
                    }
                    if (uri.equals(de3Var.I)) {
                        if (de3Var.J == null) {
                            de3Var.L = !co5Var2.o;
                            de3Var.M = co5Var2.h;
                        }
                        de3Var.J = co5Var2;
                        de3Var.r.v(co5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((lo5) it.next()).a();
                    }
                } else if (!co5Var2.o) {
                    long size5 = j2 + lv5Var.size();
                    co5 co5Var6 = this.e;
                    if (size5 < co5Var6.k) {
                        gn2Var = new gn2();
                        z3 = z2;
                    } else {
                        gn2Var = ((double) (elapsedRealtime - this.h)) > ((double) spc.i0(co5Var6.m)) * 3.5d ? new gn2() : r1;
                        z3 = false;
                    }
                    if (gn2Var != null) {
                        this.w = gn2Var;
                        qd qdVar = new qd((Object) gn2Var, z2 ? 1 : 0, (byte) 7);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((lo5) it2.next()).b(uri, qdVar, z3);
                        }
                    }
                }
                co5 co5Var7 = this.e;
                bo5Var = co5Var7.v;
                long j10 = co5Var7.m;
                if (!bo5Var.e) {
                    if (co5Var7 == co5Var3) {
                        long j11 = co5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (spc.i0(j6) + elapsedRealtime) - qh6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(de3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (co5Var7 == co5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (spc.i0(j6) + elapsedRealtime) - qh6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        lv5 lv5Var32 = co5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = co5Var2;
        Uri uri2 = this.a;
        if (co5Var2 == co5Var3) {
        }
        co5 co5Var72 = this.e;
        bo5Var = co5Var72.v;
        long j102 = co5Var72.m;
        if (!bo5Var.e) {
        }
        j62 = j102;
        this.n = (spc.i0(j62) + elapsedRealtime) - qh6Var.f;
        if (this.e.o) {
        }
    }

    @Override // sh6
    public final void m(vh6 vh6Var, long j, long j2) {
        r88 r88Var = (r88) vh6Var;
        ho5 ho5Var = (ho5) r88Var.f;
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        udb udbVar = r88Var.d;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        if (ho5Var instanceof co5) {
            e((co5) ho5Var, qh6Var);
            this.y.f.q(qh6Var, 4);
        } else {
            p88 b = p88.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(qh6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // sh6
    public final void u(vh6 vh6Var, long j, long j2, int i) {
        r88 r88Var = (r88) vh6Var;
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        if (i != 0) {
            udb udbVar = r88Var.d;
            ph6Var.d = udbVar.c;
            ph6Var.e = udbVar.d;
            ph6Var.f = j2;
            ph6Var.g = udbVar.b;
        }
        this.y.f.v(new qh6(ph6Var), r88Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }
}
