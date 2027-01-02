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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ib3 implements ub6 {
    public final Uri a;
    public final HashSet b;
    public final yy6 c;
    public final p63 d;
    public si5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ kb3 y;

    public ib3(kb3 kb3Var, Uri uri, String str) {
        this.y = kb3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new yy6("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((n63) kb3Var.a.b).createDataSource();
    }

    @Override // ub6
    public final void H(xb6 xb6Var, long j, long j2) {
        w18 w18Var = (w18) xb6Var;
        xi5 xi5Var = (xi5) w18Var.f;
        rb6 rb6Var = new rb6(w18Var.a, w18Var.b, j);
        wza wzaVar = w18Var.d;
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        sb6 sb6Var = new sb6(rb6Var);
        if (xi5Var instanceof si5) {
            d((si5) xi5Var, sb6Var);
            this.y.f.C(sb6Var, 4);
        } else {
            u18 b = u18.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.H(sb6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // ub6
    public final void S(xb6 xb6Var, long j, long j2, int i) {
        w18 w18Var = (w18) xb6Var;
        rb6 rb6Var = new rb6(w18Var.a, w18Var.b, j);
        if (i != 0) {
            wza wzaVar = w18Var.d;
            rb6Var.d = wzaVar.c;
            rb6Var.e = wzaVar.d;
            rb6Var.f = j2;
            rb6Var.g = wzaVar.b;
        }
        this.y.f.K(new sb6(rb6Var), w18Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        si5 si5Var = this.e;
        Uri uri = this.a;
        if (si5Var != null) {
            ri5 ri5Var = si5Var.v;
            if (ri5Var.a != -9223372036854775807L || ri5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                si5 si5Var2 = this.e;
                if (si5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(si5Var2.k + si5Var2.r.size()));
                    si5 si5Var3 = this.e;
                    if (si5Var3.n != -9223372036854775807L) {
                        xp5 xp5Var = si5Var3.s;
                        int size = xp5Var.size();
                        if (!xp5Var.isEmpty() && ((ni5) p1i.c(xp5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                ri5 ri5Var2 = this.e.v;
                if (ri5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", ri5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        kb3 kb3Var = this.y;
        v18 a = kb3Var.b.a(kb3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        d7i.l(uri, "The uri must be set.");
        m7g m7gVar = new m7g(this.d, new v63(uri, 1, null, map, 0L, -1L, null, 1), a, (byte) 14);
        hi5 hi5Var = kb3Var.y;
        String str = null;
        if (hi5Var != null && hi5Var.k) {
            jb3 jb3Var = (jb3) kb3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (jb3Var != null) {
                String str2 = jb3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) p1i.b(hashSet, null);
        }
        m7gVar.e = str;
        w18 w18Var = new w18(m7gVar);
        this.c.v0(w18Var, this, kb3Var.c.e(w18Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        yy6 yy6Var = this.c;
        if (yy6Var.V() || yy6Var.S()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new mu2((Object) this, (Object) uri, (byte) 27), j - elapsedRealtime);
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
    public final void d(si5 si5Var, sb6 sb6Var) {
        boolean z;
        boolean z2;
        long j;
        xp5 xp5Var;
        long j2;
        long j3;
        int i;
        si5 si5Var2;
        ?? r1;
        ik2 ik2Var;
        boolean z3;
        ri5 ri5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = si5Var.o;
        xp5 xp5Var2 = si5Var.r;
        long j4 = si5Var.k;
        si5 si5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        kb3 kb3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = kb3Var.e;
        if (si5Var3 != null) {
            long j5 = si5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = xp5Var2.size() - si5Var3.r.size()) == 0 ? !((size2 = si5Var.s.size()) > (size3 = si5Var3.s.size()) || (size2 == size3 && z4 && !si5Var3.o)) : size <= 0))) {
                z = false;
                xp5 xp5Var3 = si5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (si5Var.p) {
                        j = si5Var.h;
                        xp5Var = xp5Var2;
                    } else {
                        si5 si5Var4 = kb3Var.M;
                        j = si5Var4 != null ? si5Var4.h : 0L;
                        xp5Var = xp5Var2;
                        if (si5Var3 != null) {
                            long j7 = si5Var3.h;
                            long j8 = si5Var3.k;
                            xp5 xp5Var4 = si5Var3.r;
                            int size4 = xp5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            pi5 pi5Var = i2 < xp5Var4.size() ? (pi5) xp5Var4.get(i2) : null;
                            if (pi5Var != null) {
                                j3 = pi5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = si5Var3.u;
                                }
                                long j9 = j;
                                if (si5Var.i) {
                                    i = si5Var.j;
                                } else {
                                    si5 si5Var5 = kb3Var.M;
                                    i = si5Var5 != null ? si5Var5.j : 0;
                                    if (si5Var3 != null) {
                                        int i3 = (int) (j2 - si5Var3.k);
                                        xp5 xp5Var5 = si5Var3.r;
                                        pi5 pi5Var2 = i3 < xp5Var5.size() ? (pi5) xp5Var5.get(i3) : null;
                                        if (pi5Var2 != null) {
                                            i = (si5Var3.j + pi5Var2.d) - ((pi5) xp5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                si5Var2 = new si5(si5Var.d, si5Var.a, si5Var.b, si5Var.e, si5Var.g, j9, true, i, si5Var.k, si5Var.l, si5Var.m, si5Var.n, si5Var.c, si5Var.o, si5Var.p, si5Var.q, xp5Var3, si5Var.s, si5Var.v, si5Var.t, si5Var.w, si5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (si5Var.i) {
                            }
                            r1 = 0;
                            si5Var2 = new si5(si5Var.d, si5Var.a, si5Var.b, si5Var.e, si5Var.g, j92, true, i, si5Var.k, si5Var.l, si5Var.m, si5Var.n, si5Var.c, si5Var.o, si5Var.p, si5Var.q, xp5Var3, si5Var.s, si5Var.v, si5Var.t, si5Var.w, si5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (si5Var.i) {
                    }
                    r1 = 0;
                    si5Var2 = new si5(si5Var.d, si5Var.a, si5Var.b, si5Var.e, si5Var.g, j922, true, i, si5Var.k, si5Var.l, si5Var.m, si5Var.n, si5Var.c, si5Var.o, si5Var.p, si5Var.q, xp5Var3, si5Var.s, si5Var.v, si5Var.t, si5Var.w, si5Var.x);
                } else if (!z4) {
                    z2 = true;
                    xp5Var = xp5Var2;
                    j2 = j4;
                    si5Var2 = si5Var3;
                    r1 = 0;
                } else if (si5Var3.o) {
                    xp5Var = xp5Var2;
                    j2 = j4;
                    si5Var2 = si5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    xp5Var = xp5Var2;
                    si5Var2 = new si5(si5Var3.d, si5Var3.a, si5Var3.b, si5Var3.e, si5Var3.g, si5Var3.h, si5Var3.i, si5Var3.j, si5Var3.k, si5Var3.l, si5Var3.m, si5Var3.n, si5Var3.c, true, si5Var3.p, si5Var3.q, si5Var3.r, si5Var3.s, si5Var3.v, si5Var3.t, si5Var3.w, si5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = si5Var2;
                Uri uri = this.a;
                if (si5Var2 == si5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(kb3Var.N)) {
                        kb3Var.L = uri;
                        kb3Var.N = r1;
                    }
                    if (uri.equals(kb3Var.L)) {
                        if (kb3Var.M == null) {
                            kb3Var.O = !si5Var2.o;
                            kb3Var.P = si5Var2.h;
                        }
                        kb3Var.M = si5Var2;
                        kb3Var.r.v(si5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((bj5) it.next()).a();
                    }
                } else if (!si5Var2.o) {
                    long size5 = j2 + xp5Var.size();
                    si5 si5Var6 = this.e;
                    if (size5 < si5Var6.k) {
                        ik2Var = new ik2();
                        z3 = z2;
                    } else {
                        ik2Var = ((double) (elapsedRealtime - this.h)) > ((double) ojf.n0(si5Var6.m)) * 3.5d ? new ik2() : r1;
                        z3 = false;
                    }
                    if (ik2Var != null) {
                        this.w = ik2Var;
                        pe peVar = new pe((Object) ik2Var, z2 ? 1 : 0, (byte) 10);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((bj5) it2.next()).c(uri, peVar, z3);
                        }
                    }
                }
                si5 si5Var7 = this.e;
                ri5Var = si5Var7.v;
                long j10 = si5Var7.m;
                if (!ri5Var.e) {
                    if (si5Var7 == si5Var3) {
                        long j11 = si5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (ojf.n0(j6) + elapsedRealtime) - sb6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(kb3Var.L) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (si5Var7 == si5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (ojf.n0(j6) + elapsedRealtime) - sb6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        xp5 xp5Var32 = si5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = si5Var2;
        Uri uri2 = this.a;
        if (si5Var2 == si5Var3) {
        }
        si5 si5Var72 = this.e;
        ri5Var = si5Var72.v;
        long j102 = si5Var72.m;
        if (!ri5Var.e) {
        }
        j62 = j102;
        this.n = (ojf.n0(j62) + elapsedRealtime) - sb6Var.f;
        if (this.e.o) {
        }
    }

    @Override // ub6
    public final vb6 h2(xb6 xb6Var, long j, long j2, IOException iOException, int i) {
        w18 w18Var = (w18) xb6Var;
        vb6 vb6Var = yy6.y;
        long j3 = w18Var.a;
        byte b = w18Var.c;
        rb6 rb6Var = new rb6(j3, w18Var.b, j);
        wza wzaVar = w18Var.d;
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        sb6 sb6Var = new sb6(rb6Var);
        boolean z = wzaVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof yi5;
        Uri uri = this.a;
        kb3 kb3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof ak5 ? ((ak5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                yq yqVar = kb3Var.f;
                String str = ojf.a;
                yqVar.H(sb6Var, b, iOException, true);
                return vb6Var;
            }
        }
        pe peVar = new pe((Object) iOException, i, (byte) 10);
        Iterator it = kb3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((bj5) it.next()).c(uri, peVar, false);
        }
        kfi kfiVar = kb3Var.c;
        if (z3) {
            kfiVar.getClass();
            long f = kfi.f(peVar);
            vb6Var = f != -9223372036854775807L ? new vb6(0, f) : yy6.H;
        }
        boolean a = vb6Var.a();
        kb3Var.f.H(sb6Var, b, iOException, !a);
        if (!a) {
            kfiVar.getClass();
        }
        return vb6Var;
    }

    @Override // ub6
    public final void v(xb6 xb6Var, long j, long j2, boolean z) {
        w18 w18Var = (w18) xb6Var;
        rb6 rb6Var = new rb6(w18Var.a, w18Var.b, j);
        wza wzaVar = w18Var.d;
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        sb6 sb6Var = new sb6(rb6Var);
        kb3 kb3Var = this.y;
        kb3Var.c.getClass();
        kb3Var.f.y(sb6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
