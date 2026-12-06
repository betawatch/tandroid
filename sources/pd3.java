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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pd3 implements bf6 {
    public final Uri a;
    public final HashSet b;
    public final f27 c;
    public final l93 d;
    public ol5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ rd3 y;

    public pd3(rd3 rd3Var, Uri uri, String str) {
        this.y = rd3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new f27("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((j93) rd3Var.a.b).createDataSource();
    }

    @Override // bf6
    public final void K0(ef6 ef6Var, long j, long j2, int i) {
        w48 w48Var = (w48) ef6Var;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        if (i != 0) {
            q9b q9bVar = w48Var.d;
            ye6Var.d = q9bVar.c;
            ye6Var.e = q9bVar.d;
            ye6Var.f = j2;
            ye6Var.g = q9bVar.b;
        }
        this.y.f.v(new ze6(ye6Var), w48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        ol5 ol5Var = this.e;
        Uri uri = this.a;
        if (ol5Var != null) {
            nl5 nl5Var = ol5Var.v;
            if (nl5Var.a != -9223372036854775807L || nl5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                ol5 ol5Var2 = this.e;
                if (ol5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ol5Var2.k + ol5Var2.r.size()));
                    ol5 ol5Var3 = this.e;
                    if (ol5Var3.n != -9223372036854775807L) {
                        ys5 ys5Var = ol5Var3.s;
                        int size = ys5Var.size();
                        if (!ys5Var.isEmpty() && ((jl5) sye.b(ys5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                nl5 nl5Var2 = this.e.v;
                if (nl5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", nl5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        rd3 rd3Var = this.y;
        v48 h = rd3Var.b.h(rd3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        u4f.l(uri, "The uri must be set.");
        z6d z6dVar = new z6d(this.d, new r93(uri, 1, null, map, 0L, -1L, null, 1), h);
        dl5 dl5Var = rd3Var.y;
        String str = null;
        if (dl5Var != null && dl5Var.k) {
            qd3 qd3Var = (qd3) rd3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (qd3Var != null) {
                String str2 = qd3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) sye.a(hashSet, null);
        }
        z6dVar.e = str;
        w48 w48Var = new w48(z6dVar);
        this.c.w0(w48Var, this, rd3Var.c.u3(w48Var.c));
    }

    @Override // bf6
    public final cf6 b2(ef6 ef6Var, long j, long j2, IOException iOException, int i) {
        w48 w48Var = (w48) ef6Var;
        cf6 cf6Var = f27.y;
        long j3 = w48Var.a;
        byte b = w48Var.c;
        ye6 ye6Var = new ye6(j3, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        boolean z = q9bVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof ul5;
        Uri uri = this.a;
        rd3 rd3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof wm5 ? ((wm5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                cq cqVar = rd3Var.f;
                String str = dkc.a;
                cqVar.t(ze6Var, b, iOException, true);
                return cf6Var;
            }
        }
        rd rdVar = new rd((Object) iOException, i, (byte) 8);
        Iterator it = rd3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((xl5) it.next()).b(uri, rdVar, false);
        }
        lff lffVar = rd3Var.c;
        if (z3) {
            lffVar.getClass();
            long v3 = lff.v3(rdVar);
            cf6Var = v3 != -9223372036854775807L ? new cf6(0, v3) : f27.E;
        }
        boolean a = cf6Var.a();
        rd3Var.f.t(ze6Var, b, iOException, !a);
        if (!a) {
            lffVar.getClass();
        }
        return cf6Var;
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        f27 f27Var = this.c;
        if (f27Var.Z() || f27Var.V()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new dx2((Object) this, (Object) uri, (byte) 26), j - elapsedRealtime);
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
    public final void d(ol5 ol5Var, ze6 ze6Var) {
        boolean z;
        boolean z2;
        long j;
        ys5 ys5Var;
        long j2;
        long j3;
        int i;
        ol5 ol5Var2;
        ?? r1;
        rm2 rm2Var;
        boolean z3;
        nl5 nl5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = ol5Var.o;
        ys5 ys5Var2 = ol5Var.r;
        long j4 = ol5Var.k;
        ol5 ol5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        rd3 rd3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = rd3Var.e;
        if (ol5Var3 != null) {
            long j5 = ol5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = ys5Var2.size() - ol5Var3.r.size()) == 0 ? !((size2 = ol5Var.s.size()) > (size3 = ol5Var3.s.size()) || (size2 == size3 && z4 && !ol5Var3.o)) : size <= 0))) {
                z = false;
                ys5 ys5Var3 = ol5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (ol5Var.p) {
                        j = ol5Var.h;
                        ys5Var = ys5Var2;
                    } else {
                        ol5 ol5Var4 = rd3Var.J;
                        j = ol5Var4 != null ? ol5Var4.h : 0L;
                        ys5Var = ys5Var2;
                        if (ol5Var3 != null) {
                            long j7 = ol5Var3.h;
                            long j8 = ol5Var3.k;
                            ys5 ys5Var4 = ol5Var3.r;
                            int size4 = ys5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            ll5 ll5Var = i2 < ys5Var4.size() ? (ll5) ys5Var4.get(i2) : null;
                            if (ll5Var != null) {
                                j3 = ll5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = ol5Var3.u;
                                }
                                long j9 = j;
                                if (ol5Var.i) {
                                    i = ol5Var.j;
                                } else {
                                    ol5 ol5Var5 = rd3Var.J;
                                    i = ol5Var5 != null ? ol5Var5.j : 0;
                                    if (ol5Var3 != null) {
                                        int i3 = (int) (j2 - ol5Var3.k);
                                        ys5 ys5Var5 = ol5Var3.r;
                                        ll5 ll5Var2 = i3 < ys5Var5.size() ? (ll5) ys5Var5.get(i3) : null;
                                        if (ll5Var2 != null) {
                                            i = (ol5Var3.j + ll5Var2.d) - ((ll5) ys5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                ol5Var2 = new ol5(ol5Var.d, ol5Var.a, ol5Var.b, ol5Var.e, ol5Var.g, j9, true, i, ol5Var.k, ol5Var.l, ol5Var.m, ol5Var.n, ol5Var.c, ol5Var.o, ol5Var.p, ol5Var.q, ys5Var3, ol5Var.s, ol5Var.v, ol5Var.t, ol5Var.w, ol5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (ol5Var.i) {
                            }
                            r1 = 0;
                            ol5Var2 = new ol5(ol5Var.d, ol5Var.a, ol5Var.b, ol5Var.e, ol5Var.g, j92, true, i, ol5Var.k, ol5Var.l, ol5Var.m, ol5Var.n, ol5Var.c, ol5Var.o, ol5Var.p, ol5Var.q, ys5Var3, ol5Var.s, ol5Var.v, ol5Var.t, ol5Var.w, ol5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (ol5Var.i) {
                    }
                    r1 = 0;
                    ol5Var2 = new ol5(ol5Var.d, ol5Var.a, ol5Var.b, ol5Var.e, ol5Var.g, j922, true, i, ol5Var.k, ol5Var.l, ol5Var.m, ol5Var.n, ol5Var.c, ol5Var.o, ol5Var.p, ol5Var.q, ys5Var3, ol5Var.s, ol5Var.v, ol5Var.t, ol5Var.w, ol5Var.x);
                } else if (!z4) {
                    z2 = true;
                    ys5Var = ys5Var2;
                    j2 = j4;
                    ol5Var2 = ol5Var3;
                    r1 = 0;
                } else if (ol5Var3.o) {
                    ys5Var = ys5Var2;
                    j2 = j4;
                    ol5Var2 = ol5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    ys5Var = ys5Var2;
                    ol5Var2 = new ol5(ol5Var3.d, ol5Var3.a, ol5Var3.b, ol5Var3.e, ol5Var3.g, ol5Var3.h, ol5Var3.i, ol5Var3.j, ol5Var3.k, ol5Var3.l, ol5Var3.m, ol5Var3.n, ol5Var3.c, true, ol5Var3.p, ol5Var3.q, ol5Var3.r, ol5Var3.s, ol5Var3.v, ol5Var3.t, ol5Var3.w, ol5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = ol5Var2;
                Uri uri = this.a;
                if (ol5Var2 == ol5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(rd3Var.K)) {
                        rd3Var.I = uri;
                        rd3Var.K = r1;
                    }
                    if (uri.equals(rd3Var.I)) {
                        if (rd3Var.J == null) {
                            rd3Var.L = !ol5Var2.o;
                            rd3Var.M = ol5Var2.h;
                        }
                        rd3Var.J = ol5Var2;
                        rd3Var.r.v(ol5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((xl5) it.next()).a();
                    }
                } else if (!ol5Var2.o) {
                    long size5 = j2 + ys5Var.size();
                    ol5 ol5Var6 = this.e;
                    if (size5 < ol5Var6.k) {
                        rm2Var = new rm2();
                        z3 = z2;
                    } else {
                        rm2Var = ((double) (elapsedRealtime - this.h)) > ((double) dkc.i0(ol5Var6.m)) * 3.5d ? new rm2() : r1;
                        z3 = false;
                    }
                    if (rm2Var != null) {
                        this.w = rm2Var;
                        rd rdVar = new rd((Object) rm2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((xl5) it2.next()).b(uri, rdVar, z3);
                        }
                    }
                }
                ol5 ol5Var7 = this.e;
                nl5Var = ol5Var7.v;
                long j10 = ol5Var7.m;
                if (!nl5Var.e) {
                    if (ol5Var7 == ol5Var3) {
                        long j11 = ol5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (dkc.i0(j6) + elapsedRealtime) - ze6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(rd3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (ol5Var7 == ol5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (dkc.i0(j6) + elapsedRealtime) - ze6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        ys5 ys5Var32 = ol5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = ol5Var2;
        Uri uri2 = this.a;
        if (ol5Var2 == ol5Var3) {
        }
        ol5 ol5Var72 = this.e;
        nl5Var = ol5Var72.v;
        long j102 = ol5Var72.m;
        if (!nl5Var.e) {
        }
        j62 = j102;
        this.n = (dkc.i0(j62) + elapsedRealtime) - ze6Var.f;
        if (this.e.o) {
        }
    }

    @Override // bf6
    public final void e0(ef6 ef6Var, long j, long j2) {
        w48 w48Var = (w48) ef6Var;
        tl5 tl5Var = (tl5) w48Var.f;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        if (tl5Var instanceof ol5) {
            d((ol5) tl5Var, ze6Var);
            this.y.f.p(ze6Var, 4);
        } else {
            u48 b = u48.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(ze6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // bf6
    public final void w(ef6 ef6Var, long j, long j2, boolean z) {
        w48 w48Var = (w48) ef6Var;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        rd3 rd3Var = this.y;
        rd3Var.c.getClass();
        rd3Var.f.o(ze6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
