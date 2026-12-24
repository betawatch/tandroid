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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fh3 implements tn6 {
    public final Uri a;
    public final HashSet b;
    public final bb7 c;
    public final mc3 d;
    public qt5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ hh3 y;

    public fh3(hh3 hh3Var, Uri uri, String str) {
        this.y = hh3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new bb7("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((kc3) hh3Var.a.a).createDataSource();
    }

    @Override // tn6
    public final void F(wn6 wn6Var, long j, long j2, int i) {
        df8 df8Var = (df8) wn6Var;
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        if (i != 0) {
            qlb qlbVar = df8Var.d;
            qn6Var.d = qlbVar.c;
            qn6Var.e = qlbVar.d;
            qn6Var.f = j2;
            qn6Var.g = qlbVar.b;
        }
        this.y.f.v(new rn6(qn6Var), df8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // tn6
    public final un6 V(wn6 wn6Var, long j, long j2, IOException iOException, int i) {
        df8 df8Var = (df8) wn6Var;
        un6 un6Var = bb7.y;
        long j3 = df8Var.a;
        byte b = df8Var.c;
        qn6 qn6Var = new qn6(j3, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        boolean z = qlbVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof wt5;
        Uri uri = this.a;
        hh3 hh3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof yu5 ? ((yu5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                lr lrVar = hh3Var.f;
                String str = ayc.a;
                lrVar.t(rn6Var, b, iOException, true);
                return un6Var;
            }
        }
        re reVar = new re((Object) iOException, i, (byte) 6);
        Iterator it = hh3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((zt5) it.next()).c(uri, reVar, false);
        }
        sye syeVar = hh3Var.c;
        if (z3) {
            syeVar.getClass();
            long i3 = sye.i(reVar);
            un6Var = i3 != -9223372036854775807L ? new un6(0, i3) : bb7.H;
        }
        boolean a = un6Var.a();
        hh3Var.f.t(rn6Var, b, iOException, !a);
        if (!a) {
            syeVar.getClass();
        }
        return un6Var;
    }

    public final Uri a() {
        qt5 qt5Var = this.e;
        Uri uri = this.a;
        if (qt5Var != null) {
            pt5 pt5Var = qt5Var.v;
            if (pt5Var.a != -9223372036854775807L || pt5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                qt5 qt5Var2 = this.e;
                if (qt5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(qt5Var2.k + qt5Var2.r.size()));
                    qt5 qt5Var3 = this.e;
                    if (qt5Var3.n != -9223372036854775807L) {
                        b16 b16Var = qt5Var3.s;
                        int size = b16Var.size();
                        if (!b16Var.isEmpty() && ((lt5) xef.c(b16Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                pt5 pt5Var2 = this.e.v;
                if (pt5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", pt5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        hh3 hh3Var = this.y;
        cf8 d = hh3Var.b.d(hh3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        alf.l(uri, "The uri must be set.");
        omd omdVar = new omd(this.d, new sc3(uri, 1, null, map, 0L, -1L, null, 1), d);
        ft5 ft5Var = hh3Var.y;
        String str = null;
        if (ft5Var != null && ft5Var.k) {
            gh3 gh3Var = (gh3) hh3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (gh3Var != null) {
                String str2 = gh3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) xef.b(hashSet, null);
        }
        omdVar.e = str;
        df8 df8Var = new df8(omdVar);
        this.c.C0(df8Var, this, hh3Var.c.e(df8Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        bb7 bb7Var = this.c;
        if (bb7Var.d0() || bb7Var.Y()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new a03((Object) this, (Object) uri, (byte) 27), j - elapsedRealtime);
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
    public final void d(qt5 qt5Var, rn6 rn6Var) {
        boolean z;
        boolean z2;
        long j;
        b16 b16Var;
        long j2;
        long j3;
        int i;
        qt5 qt5Var2;
        ?? r1;
        np2 np2Var;
        boolean z3;
        pt5 pt5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = qt5Var.o;
        b16 b16Var2 = qt5Var.r;
        long j4 = qt5Var.k;
        qt5 qt5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        hh3 hh3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = hh3Var.e;
        if (qt5Var3 != null) {
            long j5 = qt5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = b16Var2.size() - qt5Var3.r.size()) == 0 ? !((size2 = qt5Var.s.size()) > (size3 = qt5Var3.s.size()) || (size2 == size3 && z4 && !qt5Var3.o)) : size <= 0))) {
                z = false;
                b16 b16Var3 = qt5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (qt5Var.p) {
                        j = qt5Var.h;
                        b16Var = b16Var2;
                    } else {
                        qt5 qt5Var4 = hh3Var.M;
                        j = qt5Var4 != null ? qt5Var4.h : 0L;
                        b16Var = b16Var2;
                        if (qt5Var3 != null) {
                            long j7 = qt5Var3.h;
                            long j8 = qt5Var3.k;
                            b16 b16Var4 = qt5Var3.r;
                            int size4 = b16Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            nt5 nt5Var = i2 < b16Var4.size() ? (nt5) b16Var4.get(i2) : null;
                            if (nt5Var != null) {
                                j3 = nt5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = qt5Var3.u;
                                }
                                long j9 = j;
                                if (qt5Var.i) {
                                    i = qt5Var.j;
                                } else {
                                    qt5 qt5Var5 = hh3Var.M;
                                    i = qt5Var5 != null ? qt5Var5.j : 0;
                                    if (qt5Var3 != null) {
                                        int i3 = (int) (j2 - qt5Var3.k);
                                        b16 b16Var5 = qt5Var3.r;
                                        nt5 nt5Var2 = i3 < b16Var5.size() ? (nt5) b16Var5.get(i3) : null;
                                        if (nt5Var2 != null) {
                                            i = (qt5Var3.j + nt5Var2.d) - ((nt5) b16Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                qt5Var2 = new qt5(qt5Var.d, qt5Var.a, qt5Var.b, qt5Var.e, qt5Var.g, j9, true, i, qt5Var.k, qt5Var.l, qt5Var.m, qt5Var.n, qt5Var.c, qt5Var.o, qt5Var.p, qt5Var.q, b16Var3, qt5Var.s, qt5Var.v, qt5Var.t, qt5Var.w, qt5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (qt5Var.i) {
                            }
                            r1 = 0;
                            qt5Var2 = new qt5(qt5Var.d, qt5Var.a, qt5Var.b, qt5Var.e, qt5Var.g, j92, true, i, qt5Var.k, qt5Var.l, qt5Var.m, qt5Var.n, qt5Var.c, qt5Var.o, qt5Var.p, qt5Var.q, b16Var3, qt5Var.s, qt5Var.v, qt5Var.t, qt5Var.w, qt5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (qt5Var.i) {
                    }
                    r1 = 0;
                    qt5Var2 = new qt5(qt5Var.d, qt5Var.a, qt5Var.b, qt5Var.e, qt5Var.g, j922, true, i, qt5Var.k, qt5Var.l, qt5Var.m, qt5Var.n, qt5Var.c, qt5Var.o, qt5Var.p, qt5Var.q, b16Var3, qt5Var.s, qt5Var.v, qt5Var.t, qt5Var.w, qt5Var.x);
                } else if (!z4) {
                    z2 = true;
                    b16Var = b16Var2;
                    j2 = j4;
                    qt5Var2 = qt5Var3;
                    r1 = 0;
                } else if (qt5Var3.o) {
                    b16Var = b16Var2;
                    j2 = j4;
                    qt5Var2 = qt5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    b16Var = b16Var2;
                    qt5Var2 = new qt5(qt5Var3.d, qt5Var3.a, qt5Var3.b, qt5Var3.e, qt5Var3.g, qt5Var3.h, qt5Var3.i, qt5Var3.j, qt5Var3.k, qt5Var3.l, qt5Var3.m, qt5Var3.n, qt5Var3.c, true, qt5Var3.p, qt5Var3.q, qt5Var3.r, qt5Var3.s, qt5Var3.v, qt5Var3.t, qt5Var3.w, qt5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = qt5Var2;
                Uri uri = this.a;
                if (qt5Var2 == qt5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(hh3Var.N)) {
                        hh3Var.L = uri;
                        hh3Var.N = r1;
                    }
                    if (uri.equals(hh3Var.L)) {
                        if (hh3Var.M == null) {
                            hh3Var.O = !qt5Var2.o;
                            hh3Var.P = qt5Var2.h;
                        }
                        hh3Var.M = qt5Var2;
                        hh3Var.r.v(qt5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((zt5) it.next()).a();
                    }
                } else if (!qt5Var2.o) {
                    long size5 = j2 + b16Var.size();
                    qt5 qt5Var6 = this.e;
                    if (size5 < qt5Var6.k) {
                        np2Var = new np2();
                        z3 = z2;
                    } else {
                        np2Var = ((double) (elapsedRealtime - this.h)) > ((double) ayc.n0(qt5Var6.m)) * 3.5d ? new np2() : r1;
                        z3 = false;
                    }
                    if (np2Var != null) {
                        this.w = np2Var;
                        re reVar = new re((Object) np2Var, z2 ? 1 : 0, (byte) 6);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((zt5) it2.next()).c(uri, reVar, z3);
                        }
                    }
                }
                qt5 qt5Var7 = this.e;
                pt5Var = qt5Var7.v;
                long j10 = qt5Var7.m;
                if (!pt5Var.e) {
                    if (qt5Var7 == qt5Var3) {
                        long j11 = qt5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (ayc.n0(j6) + elapsedRealtime) - rn6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(hh3Var.L) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (qt5Var7 == qt5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (ayc.n0(j6) + elapsedRealtime) - rn6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        b16 b16Var32 = qt5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = qt5Var2;
        Uri uri2 = this.a;
        if (qt5Var2 == qt5Var3) {
        }
        qt5 qt5Var72 = this.e;
        pt5Var = qt5Var72.v;
        long j102 = qt5Var72.m;
        if (!pt5Var.e) {
        }
        j62 = j102;
        this.n = (ayc.n0(j62) + elapsedRealtime) - rn6Var.f;
        if (this.e.o) {
        }
    }

    @Override // tn6
    public final void l(wn6 wn6Var, long j, long j2, boolean z) {
        df8 df8Var = (df8) wn6Var;
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        hh3 hh3Var = this.y;
        hh3Var.c.getClass();
        hh3Var.f.p(rn6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // tn6
    public final void u(wn6 wn6Var, long j, long j2) {
        df8 df8Var = (df8) wn6Var;
        vt5 vt5Var = (vt5) df8Var.f;
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        if (vt5Var instanceof qt5) {
            d((qt5) vt5Var, rn6Var);
            this.y.f.q(rn6Var, 4);
        } else {
            bf8 b = bf8.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(rn6Var, 4, b, true);
        }
        this.y.c.getClass();
    }
}
