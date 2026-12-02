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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class qc3 implements qd6 {
    public final Uri a;
    public final HashSet b;
    public final u07 c;
    public final n83 d;
    public fk5 e;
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
        this.c = new u07("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((l83) sc3Var.a.a).createDataSource();
    }

    @Override // qd6
    public final void W0(td6 td6Var, long j, long j2, int i) {
        s28 s28Var = (s28) td6Var;
        nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
        if (i != 0) {
            b7b b7bVar = s28Var.d;
            nd6Var.d = b7bVar.c;
            nd6Var.e = b7bVar.d;
            nd6Var.f = j2;
            nd6Var.g = b7bVar.b;
        }
        this.y.f.u(new od6(nd6Var), s28Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        fk5 fk5Var = this.e;
        Uri uri = this.a;
        if (fk5Var != null) {
            ek5 ek5Var = fk5Var.v;
            if (ek5Var.a != -9223372036854775807L || ek5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                fk5 fk5Var2 = this.e;
                if (fk5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(fk5Var2.k + fk5Var2.r.size()));
                    fk5 fk5Var3 = this.e;
                    if (fk5Var3.n != -9223372036854775807L) {
                        or5 or5Var = fk5Var3.s;
                        int size = or5Var.size();
                        if (!or5Var.isEmpty() && ((ak5) awe.b(or5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                ek5 ek5Var2 = this.e.v;
                if (ek5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", ek5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        sc3 sc3Var = this.y;
        r28 a = sc3Var.b.a(sc3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        y1f.l(uri, "The uri must be set.");
        e4d e4dVar = new e4d(this.d, new t83(uri, 1, null, map, 0L, -1L, null, 1), a);
        uj5 uj5Var = sc3Var.y;
        String str = null;
        if (uj5Var != null && uj5Var.k) {
            rc3 rc3Var = (rc3) sc3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (rc3Var != null) {
                String str2 = rc3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) awe.a(hashSet, null);
        }
        e4dVar.e = str;
        s28 s28Var = new s28(e4dVar);
        this.c.x0(s28Var, this, sc3Var.c.v3(s28Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        u07 u07Var = this.c;
        if (u07Var.Z() || u07Var.V()) {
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
    public final void d(fk5 fk5Var, od6 od6Var) {
        boolean z;
        boolean z2;
        long j;
        or5 or5Var;
        long j2;
        long j3;
        int i;
        fk5 fk5Var2;
        ?? r1;
        zl2 zl2Var;
        boolean z3;
        ek5 ek5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = fk5Var.o;
        or5 or5Var2 = fk5Var.r;
        long j4 = fk5Var.k;
        fk5 fk5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        sc3 sc3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = sc3Var.e;
        if (fk5Var3 != null) {
            long j5 = fk5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = or5Var2.size() - fk5Var3.r.size()) == 0 ? !((size2 = fk5Var.s.size()) > (size3 = fk5Var3.s.size()) || (size2 == size3 && z4 && !fk5Var3.o)) : size <= 0))) {
                z = false;
                or5 or5Var3 = fk5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (fk5Var.p) {
                        j = fk5Var.h;
                        or5Var = or5Var2;
                    } else {
                        fk5 fk5Var4 = sc3Var.J;
                        j = fk5Var4 != null ? fk5Var4.h : 0L;
                        or5Var = or5Var2;
                        if (fk5Var3 != null) {
                            long j7 = fk5Var3.h;
                            long j8 = fk5Var3.k;
                            or5 or5Var4 = fk5Var3.r;
                            int size4 = or5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            ck5 ck5Var = i2 < or5Var4.size() ? (ck5) or5Var4.get(i2) : null;
                            if (ck5Var != null) {
                                j3 = ck5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = fk5Var3.u;
                                }
                                long j9 = j;
                                if (fk5Var.i) {
                                    i = fk5Var.j;
                                } else {
                                    fk5 fk5Var5 = sc3Var.J;
                                    i = fk5Var5 != null ? fk5Var5.j : 0;
                                    if (fk5Var3 != null) {
                                        int i3 = (int) (j2 - fk5Var3.k);
                                        or5 or5Var5 = fk5Var3.r;
                                        ck5 ck5Var2 = i3 < or5Var5.size() ? (ck5) or5Var5.get(i3) : null;
                                        if (ck5Var2 != null) {
                                            i = (fk5Var3.j + ck5Var2.d) - ((ck5) or5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                fk5Var2 = new fk5(fk5Var.d, fk5Var.a, fk5Var.b, fk5Var.e, fk5Var.g, j9, true, i, fk5Var.k, fk5Var.l, fk5Var.m, fk5Var.n, fk5Var.c, fk5Var.o, fk5Var.p, fk5Var.q, or5Var3, fk5Var.s, fk5Var.v, fk5Var.t, fk5Var.w, fk5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (fk5Var.i) {
                            }
                            r1 = 0;
                            fk5Var2 = new fk5(fk5Var.d, fk5Var.a, fk5Var.b, fk5Var.e, fk5Var.g, j92, true, i, fk5Var.k, fk5Var.l, fk5Var.m, fk5Var.n, fk5Var.c, fk5Var.o, fk5Var.p, fk5Var.q, or5Var3, fk5Var.s, fk5Var.v, fk5Var.t, fk5Var.w, fk5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (fk5Var.i) {
                    }
                    r1 = 0;
                    fk5Var2 = new fk5(fk5Var.d, fk5Var.a, fk5Var.b, fk5Var.e, fk5Var.g, j922, true, i, fk5Var.k, fk5Var.l, fk5Var.m, fk5Var.n, fk5Var.c, fk5Var.o, fk5Var.p, fk5Var.q, or5Var3, fk5Var.s, fk5Var.v, fk5Var.t, fk5Var.w, fk5Var.x);
                } else if (!z4) {
                    z2 = true;
                    or5Var = or5Var2;
                    j2 = j4;
                    fk5Var2 = fk5Var3;
                    r1 = 0;
                } else if (fk5Var3.o) {
                    or5Var = or5Var2;
                    j2 = j4;
                    fk5Var2 = fk5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    or5Var = or5Var2;
                    fk5Var2 = new fk5(fk5Var3.d, fk5Var3.a, fk5Var3.b, fk5Var3.e, fk5Var3.g, fk5Var3.h, fk5Var3.i, fk5Var3.j, fk5Var3.k, fk5Var3.l, fk5Var3.m, fk5Var3.n, fk5Var3.c, true, fk5Var3.p, fk5Var3.q, fk5Var3.r, fk5Var3.s, fk5Var3.v, fk5Var3.t, fk5Var3.w, fk5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = fk5Var2;
                Uri uri = this.a;
                if (fk5Var2 == fk5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(sc3Var.K)) {
                        sc3Var.I = uri;
                        sc3Var.K = r1;
                    }
                    if (uri.equals(sc3Var.I)) {
                        if (sc3Var.J == null) {
                            sc3Var.L = !fk5Var2.o;
                            sc3Var.M = fk5Var2.h;
                        }
                        sc3Var.J = fk5Var2;
                        sc3Var.r.v(fk5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((ok5) it.next()).a();
                    }
                } else if (!fk5Var2.o) {
                    long size5 = j2 + or5Var.size();
                    fk5 fk5Var6 = this.e;
                    if (size5 < fk5Var6.k) {
                        zl2Var = new zl2();
                        z3 = z2;
                    } else {
                        zl2Var = ((double) (elapsedRealtime - this.h)) > ((double) mhc.i0(fk5Var6.m)) * 3.5d ? new zl2() : r1;
                        z3 = false;
                    }
                    if (zl2Var != null) {
                        this.w = zl2Var;
                        dd ddVar = new dd((Object) zl2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((ok5) it2.next()).b(uri, ddVar, z3);
                        }
                    }
                }
                fk5 fk5Var7 = this.e;
                ek5Var = fk5Var7.v;
                long j10 = fk5Var7.m;
                if (!ek5Var.e) {
                    if (fk5Var7 == fk5Var3) {
                        long j11 = fk5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (mhc.i0(j6) + elapsedRealtime) - od6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(sc3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (fk5Var7 == fk5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (mhc.i0(j6) + elapsedRealtime) - od6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        or5 or5Var32 = fk5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = fk5Var2;
        Uri uri2 = this.a;
        if (fk5Var2 == fk5Var3) {
        }
        fk5 fk5Var72 = this.e;
        ek5Var = fk5Var72.v;
        long j102 = fk5Var72.m;
        if (!ek5Var.e) {
        }
        j62 = j102;
        this.n = (mhc.i0(j62) + elapsedRealtime) - od6Var.f;
        if (this.e.o) {
        }
    }

    @Override // qd6
    public final rd6 f2(td6 td6Var, long j, long j2, IOException iOException, int i) {
        s28 s28Var = (s28) td6Var;
        rd6 rd6Var = u07.y;
        long j3 = s28Var.a;
        byte b = s28Var.c;
        nd6 nd6Var = new nd6(j3, s28Var.b, j);
        b7b b7bVar = s28Var.d;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        boolean z = b7bVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof lk5;
        Uri uri = this.a;
        sc3 sc3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof nl5 ? ((nl5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                jp jpVar = sc3Var.f;
                String str = mhc.a;
                jpVar.s(od6Var, b, iOException, true);
                return rd6Var;
            }
        }
        dd ddVar = new dd((Object) iOException, i, (byte) 8);
        Iterator it = sc3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((ok5) it.next()).b(uri, ddVar, false);
        }
        rcf rcfVar = sc3Var.c;
        if (z3) {
            rcfVar.getClass();
            long w3 = rcf.w3(ddVar);
            rd6Var = w3 != -9223372036854775807L ? new rd6(0, w3) : u07.E;
        }
        boolean a = rd6Var.a();
        sc3Var.f.s(od6Var, b, iOException, !a);
        if (!a) {
            rcfVar.getClass();
        }
        return rd6Var;
    }

    @Override // qd6
    public final void g0(td6 td6Var, long j, long j2) {
        s28 s28Var = (s28) td6Var;
        kk5 kk5Var = (kk5) s28Var.f;
        nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
        b7b b7bVar = s28Var.d;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        if (kk5Var instanceof fk5) {
            d((fk5) kk5Var, od6Var);
            this.y.f.p(od6Var, 4);
        } else {
            q28 b = q28.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(od6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // qd6
    public final void w(td6 td6Var, long j, long j2, boolean z) {
        s28 s28Var = (s28) td6Var;
        nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
        b7b b7bVar = s28Var.d;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        sc3 sc3Var = this.y;
        sc3Var.c.getClass();
        sc3Var.f.o(od6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
