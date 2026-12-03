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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jd3 implements le6 {
    public final Uri a;
    public final HashSet b;
    public final o17 c;
    public final g93 d;
    public al5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ ld3 y;

    public jd3(ld3 ld3Var, Uri uri, String str) {
        this.y = ld3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new o17("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((e93) ld3Var.a.a).createDataSource();
    }

    @Override // le6
    public final void R0(oe6 oe6Var, long j, long j2, int i) {
        i38 i38Var = (i38) oe6Var;
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        if (i != 0) {
            u7b u7bVar = i38Var.d;
            ie6Var.d = u7bVar.c;
            ie6Var.e = u7bVar.d;
            ie6Var.f = j2;
            ie6Var.g = u7bVar.b;
        }
        this.y.f.v(new je6(ie6Var), i38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        al5 al5Var = this.e;
        Uri uri = this.a;
        if (al5Var != null) {
            zk5 zk5Var = al5Var.v;
            if (zk5Var.a != -9223372036854775807L || zk5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                al5 al5Var2 = this.e;
                if (al5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(al5Var2.k + al5Var2.r.size()));
                    al5 al5Var3 = this.e;
                    if (al5Var3.n != -9223372036854775807L) {
                        js5 js5Var = al5Var3.s;
                        int size = js5Var.size();
                        if (!js5Var.isEmpty() && ((vk5) ywe.b(js5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                zk5 zk5Var2 = this.e.v;
                if (zk5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", zk5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        ld3 ld3Var = this.y;
        h38 e = ld3Var.b.e(ld3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        w2f.l(uri, "The uri must be set.");
        d5d d5dVar = new d5d(this.d, new m93(uri, 1, null, map, 0L, -1L, null, 1), e);
        pk5 pk5Var = ld3Var.y;
        String str = null;
        if (pk5Var != null && pk5Var.k) {
            kd3 kd3Var = (kd3) ld3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (kd3Var != null) {
                String str2 = kd3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) ywe.a(hashSet, null);
        }
        d5dVar.e = str;
        i38 i38Var = new i38(d5dVar);
        this.c.y0(i38Var, this, ld3Var.c.v3(i38Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        o17 o17Var = this.c;
        if (o17Var.Z() || o17Var.V()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new yw2((Object) this, (Object) uri, (byte) 26), j - elapsedRealtime);
        }
    }

    @Override // le6
    public final me6 c2(oe6 oe6Var, long j, long j2, IOException iOException, int i) {
        i38 i38Var = (i38) oe6Var;
        me6 me6Var = o17.y;
        long j3 = i38Var.a;
        byte b = i38Var.c;
        ie6 ie6Var = new ie6(j3, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        boolean z = u7bVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof gl5;
        Uri uri = this.a;
        ld3 ld3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof im5 ? ((im5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                wp wpVar = ld3Var.f;
                String str = hic.a;
                wpVar.s(je6Var, b, iOException, true);
                return me6Var;
            }
        }
        ld ldVar = new ld((Object) iOException, i, (byte) 8);
        Iterator it = ld3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((jl5) it.next()).b(uri, ldVar, false);
        }
        rdf rdfVar = ld3Var.c;
        if (z3) {
            rdfVar.getClass();
            long w3 = rdf.w3(ldVar);
            me6Var = w3 != -9223372036854775807L ? new me6(0, w3) : o17.E;
        }
        boolean a = me6Var.a();
        ld3Var.f.s(je6Var, b, iOException, !a);
        if (!a) {
            rdfVar.getClass();
        }
        return me6Var;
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
    public final void d(al5 al5Var, je6 je6Var) {
        boolean z;
        boolean z2;
        long j;
        js5 js5Var;
        long j2;
        long j3;
        int i;
        al5 al5Var2;
        ?? r1;
        nm2 nm2Var;
        boolean z3;
        zk5 zk5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = al5Var.o;
        js5 js5Var2 = al5Var.r;
        long j4 = al5Var.k;
        al5 al5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        ld3 ld3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = ld3Var.e;
        if (al5Var3 != null) {
            long j5 = al5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = js5Var2.size() - al5Var3.r.size()) == 0 ? !((size2 = al5Var.s.size()) > (size3 = al5Var3.s.size()) || (size2 == size3 && z4 && !al5Var3.o)) : size <= 0))) {
                z = false;
                js5 js5Var3 = al5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (al5Var.p) {
                        j = al5Var.h;
                        js5Var = js5Var2;
                    } else {
                        al5 al5Var4 = ld3Var.J;
                        j = al5Var4 != null ? al5Var4.h : 0L;
                        js5Var = js5Var2;
                        if (al5Var3 != null) {
                            long j7 = al5Var3.h;
                            long j8 = al5Var3.k;
                            js5 js5Var4 = al5Var3.r;
                            int size4 = js5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            xk5 xk5Var = i2 < js5Var4.size() ? (xk5) js5Var4.get(i2) : null;
                            if (xk5Var != null) {
                                j3 = xk5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = al5Var3.u;
                                }
                                long j9 = j;
                                if (al5Var.i) {
                                    i = al5Var.j;
                                } else {
                                    al5 al5Var5 = ld3Var.J;
                                    i = al5Var5 != null ? al5Var5.j : 0;
                                    if (al5Var3 != null) {
                                        int i3 = (int) (j2 - al5Var3.k);
                                        js5 js5Var5 = al5Var3.r;
                                        xk5 xk5Var2 = i3 < js5Var5.size() ? (xk5) js5Var5.get(i3) : null;
                                        if (xk5Var2 != null) {
                                            i = (al5Var3.j + xk5Var2.d) - ((xk5) js5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                al5Var2 = new al5(al5Var.d, al5Var.a, al5Var.b, al5Var.e, al5Var.g, j9, true, i, al5Var.k, al5Var.l, al5Var.m, al5Var.n, al5Var.c, al5Var.o, al5Var.p, al5Var.q, js5Var3, al5Var.s, al5Var.v, al5Var.t, al5Var.w, al5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (al5Var.i) {
                            }
                            r1 = 0;
                            al5Var2 = new al5(al5Var.d, al5Var.a, al5Var.b, al5Var.e, al5Var.g, j92, true, i, al5Var.k, al5Var.l, al5Var.m, al5Var.n, al5Var.c, al5Var.o, al5Var.p, al5Var.q, js5Var3, al5Var.s, al5Var.v, al5Var.t, al5Var.w, al5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (al5Var.i) {
                    }
                    r1 = 0;
                    al5Var2 = new al5(al5Var.d, al5Var.a, al5Var.b, al5Var.e, al5Var.g, j922, true, i, al5Var.k, al5Var.l, al5Var.m, al5Var.n, al5Var.c, al5Var.o, al5Var.p, al5Var.q, js5Var3, al5Var.s, al5Var.v, al5Var.t, al5Var.w, al5Var.x);
                } else if (!z4) {
                    z2 = true;
                    js5Var = js5Var2;
                    j2 = j4;
                    al5Var2 = al5Var3;
                    r1 = 0;
                } else if (al5Var3.o) {
                    js5Var = js5Var2;
                    j2 = j4;
                    al5Var2 = al5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    js5Var = js5Var2;
                    al5Var2 = new al5(al5Var3.d, al5Var3.a, al5Var3.b, al5Var3.e, al5Var3.g, al5Var3.h, al5Var3.i, al5Var3.j, al5Var3.k, al5Var3.l, al5Var3.m, al5Var3.n, al5Var3.c, true, al5Var3.p, al5Var3.q, al5Var3.r, al5Var3.s, al5Var3.v, al5Var3.t, al5Var3.w, al5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = al5Var2;
                Uri uri = this.a;
                if (al5Var2 == al5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(ld3Var.K)) {
                        ld3Var.I = uri;
                        ld3Var.K = r1;
                    }
                    if (uri.equals(ld3Var.I)) {
                        if (ld3Var.J == null) {
                            ld3Var.L = !al5Var2.o;
                            ld3Var.M = al5Var2.h;
                        }
                        ld3Var.J = al5Var2;
                        ld3Var.r.v(al5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((jl5) it.next()).a();
                    }
                } else if (!al5Var2.o) {
                    long size5 = j2 + js5Var.size();
                    al5 al5Var6 = this.e;
                    if (size5 < al5Var6.k) {
                        nm2Var = new nm2();
                        z3 = z2;
                    } else {
                        nm2Var = ((double) (elapsedRealtime - this.h)) > ((double) hic.i0(al5Var6.m)) * 3.5d ? new nm2() : r1;
                        z3 = false;
                    }
                    if (nm2Var != null) {
                        this.w = nm2Var;
                        ld ldVar = new ld((Object) nm2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((jl5) it2.next()).b(uri, ldVar, z3);
                        }
                    }
                }
                al5 al5Var7 = this.e;
                zk5Var = al5Var7.v;
                long j10 = al5Var7.m;
                if (!zk5Var.e) {
                    if (al5Var7 == al5Var3) {
                        long j11 = al5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (hic.i0(j6) + elapsedRealtime) - je6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(ld3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (al5Var7 == al5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (hic.i0(j6) + elapsedRealtime) - je6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        js5 js5Var32 = al5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = al5Var2;
        Uri uri2 = this.a;
        if (al5Var2 == al5Var3) {
        }
        al5 al5Var72 = this.e;
        zk5Var = al5Var72.v;
        long j102 = al5Var72.m;
        if (!zk5Var.e) {
        }
        j62 = j102;
        this.n = (hic.i0(j62) + elapsedRealtime) - je6Var.f;
        if (this.e.o) {
        }
    }

    @Override // le6
    public final void f0(oe6 oe6Var, long j, long j2) {
        i38 i38Var = (i38) oe6Var;
        fl5 fl5Var = (fl5) i38Var.f;
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        if (fl5Var instanceof al5) {
            d((al5) fl5Var, je6Var);
            this.y.f.p(je6Var, 4);
        } else {
            g38 b = g38.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(je6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // le6
    public final void w(oe6 oe6Var, long j, long j2, boolean z) {
        i38 i38Var = (i38) oe6Var;
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        ld3 ld3Var = this.y;
        ld3Var.c.getClass();
        ld3Var.f.o(je6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
