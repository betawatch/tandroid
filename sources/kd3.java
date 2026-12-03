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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class kd3 implements me6 {
    public final Uri a;
    public final HashSet b;
    public final p17 c;
    public final h93 d;
    public bl5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ md3 y;

    public kd3(md3 md3Var, Uri uri, String str) {
        this.y = md3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new p17("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((f93) md3Var.a.a).createDataSource();
    }

    @Override // me6
    public final void R0(pe6 pe6Var, long j, long j2, int i) {
        i38 i38Var = (i38) pe6Var;
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        if (i != 0) {
            u7b u7bVar = i38Var.d;
            je6Var.d = u7bVar.c;
            je6Var.e = u7bVar.d;
            je6Var.f = j2;
            je6Var.g = u7bVar.b;
        }
        this.y.f.v(new ke6(je6Var), i38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        bl5 bl5Var = this.e;
        Uri uri = this.a;
        if (bl5Var != null) {
            al5 al5Var = bl5Var.v;
            if (al5Var.a != -9223372036854775807L || al5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                bl5 bl5Var2 = this.e;
                if (bl5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(bl5Var2.k + bl5Var2.r.size()));
                    bl5 bl5Var3 = this.e;
                    if (bl5Var3.n != -9223372036854775807L) {
                        ks5 ks5Var = bl5Var3.s;
                        int size = ks5Var.size();
                        if (!ks5Var.isEmpty() && ((wk5) xwe.b(ks5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                al5 al5Var2 = this.e.v;
                if (al5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", al5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        md3 md3Var = this.y;
        h38 e = md3Var.b.e(md3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        v2f.l(uri, "The uri must be set.");
        d5d d5dVar = new d5d(this.d, new n93(uri, 1, null, map, 0L, -1L, null, 1), e);
        qk5 qk5Var = md3Var.y;
        String str = null;
        if (qk5Var != null && qk5Var.k) {
            ld3 ld3Var = (ld3) md3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (ld3Var != null) {
                String str2 = ld3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) xwe.a(hashSet, null);
        }
        d5dVar.e = str;
        i38 i38Var = new i38(d5dVar);
        this.c.y0(i38Var, this, md3Var.c.v3(i38Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        p17 p17Var = this.c;
        if (p17Var.Z() || p17Var.V()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new zw2((Object) this, (Object) uri, (byte) 26), j - elapsedRealtime);
        }
    }

    @Override // me6
    public final ne6 c2(pe6 pe6Var, long j, long j2, IOException iOException, int i) {
        i38 i38Var = (i38) pe6Var;
        ne6 ne6Var = p17.y;
        long j3 = i38Var.a;
        byte b = i38Var.c;
        je6 je6Var = new je6(j3, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        boolean z = u7bVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof hl5;
        Uri uri = this.a;
        md3 md3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof jm5 ? ((jm5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                xp xpVar = md3Var.f;
                String str = hic.a;
                xpVar.s(ke6Var, b, iOException, true);
                return ne6Var;
            }
        }
        md mdVar = new md((Object) iOException, i, (byte) 8);
        Iterator it = md3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((kl5) it.next()).b(uri, mdVar, false);
        }
        qdf qdfVar = md3Var.c;
        if (z3) {
            qdfVar.getClass();
            long w3 = qdf.w3(mdVar);
            ne6Var = w3 != -9223372036854775807L ? new ne6(0, w3) : p17.E;
        }
        boolean a = ne6Var.a();
        md3Var.f.s(ke6Var, b, iOException, !a);
        if (!a) {
            qdfVar.getClass();
        }
        return ne6Var;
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
    public final void d(bl5 bl5Var, ke6 ke6Var) {
        boolean z;
        boolean z2;
        long j;
        ks5 ks5Var;
        long j2;
        long j3;
        int i;
        bl5 bl5Var2;
        ?? r1;
        om2 om2Var;
        boolean z3;
        al5 al5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = bl5Var.o;
        ks5 ks5Var2 = bl5Var.r;
        long j4 = bl5Var.k;
        bl5 bl5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        md3 md3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = md3Var.e;
        if (bl5Var3 != null) {
            long j5 = bl5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = ks5Var2.size() - bl5Var3.r.size()) == 0 ? !((size2 = bl5Var.s.size()) > (size3 = bl5Var3.s.size()) || (size2 == size3 && z4 && !bl5Var3.o)) : size <= 0))) {
                z = false;
                ks5 ks5Var3 = bl5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (bl5Var.p) {
                        j = bl5Var.h;
                        ks5Var = ks5Var2;
                    } else {
                        bl5 bl5Var4 = md3Var.J;
                        j = bl5Var4 != null ? bl5Var4.h : 0L;
                        ks5Var = ks5Var2;
                        if (bl5Var3 != null) {
                            long j7 = bl5Var3.h;
                            long j8 = bl5Var3.k;
                            ks5 ks5Var4 = bl5Var3.r;
                            int size4 = ks5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            yk5 yk5Var = i2 < ks5Var4.size() ? (yk5) ks5Var4.get(i2) : null;
                            if (yk5Var != null) {
                                j3 = yk5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = bl5Var3.u;
                                }
                                long j9 = j;
                                if (bl5Var.i) {
                                    i = bl5Var.j;
                                } else {
                                    bl5 bl5Var5 = md3Var.J;
                                    i = bl5Var5 != null ? bl5Var5.j : 0;
                                    if (bl5Var3 != null) {
                                        int i3 = (int) (j2 - bl5Var3.k);
                                        ks5 ks5Var5 = bl5Var3.r;
                                        yk5 yk5Var2 = i3 < ks5Var5.size() ? (yk5) ks5Var5.get(i3) : null;
                                        if (yk5Var2 != null) {
                                            i = (bl5Var3.j + yk5Var2.d) - ((yk5) ks5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                bl5Var2 = new bl5(bl5Var.d, bl5Var.a, bl5Var.b, bl5Var.e, bl5Var.g, j9, true, i, bl5Var.k, bl5Var.l, bl5Var.m, bl5Var.n, bl5Var.c, bl5Var.o, bl5Var.p, bl5Var.q, ks5Var3, bl5Var.s, bl5Var.v, bl5Var.t, bl5Var.w, bl5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (bl5Var.i) {
                            }
                            r1 = 0;
                            bl5Var2 = new bl5(bl5Var.d, bl5Var.a, bl5Var.b, bl5Var.e, bl5Var.g, j92, true, i, bl5Var.k, bl5Var.l, bl5Var.m, bl5Var.n, bl5Var.c, bl5Var.o, bl5Var.p, bl5Var.q, ks5Var3, bl5Var.s, bl5Var.v, bl5Var.t, bl5Var.w, bl5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (bl5Var.i) {
                    }
                    r1 = 0;
                    bl5Var2 = new bl5(bl5Var.d, bl5Var.a, bl5Var.b, bl5Var.e, bl5Var.g, j922, true, i, bl5Var.k, bl5Var.l, bl5Var.m, bl5Var.n, bl5Var.c, bl5Var.o, bl5Var.p, bl5Var.q, ks5Var3, bl5Var.s, bl5Var.v, bl5Var.t, bl5Var.w, bl5Var.x);
                } else if (!z4) {
                    z2 = true;
                    ks5Var = ks5Var2;
                    j2 = j4;
                    bl5Var2 = bl5Var3;
                    r1 = 0;
                } else if (bl5Var3.o) {
                    ks5Var = ks5Var2;
                    j2 = j4;
                    bl5Var2 = bl5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    ks5Var = ks5Var2;
                    bl5Var2 = new bl5(bl5Var3.d, bl5Var3.a, bl5Var3.b, bl5Var3.e, bl5Var3.g, bl5Var3.h, bl5Var3.i, bl5Var3.j, bl5Var3.k, bl5Var3.l, bl5Var3.m, bl5Var3.n, bl5Var3.c, true, bl5Var3.p, bl5Var3.q, bl5Var3.r, bl5Var3.s, bl5Var3.v, bl5Var3.t, bl5Var3.w, bl5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = bl5Var2;
                Uri uri = this.a;
                if (bl5Var2 == bl5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(md3Var.K)) {
                        md3Var.I = uri;
                        md3Var.K = r1;
                    }
                    if (uri.equals(md3Var.I)) {
                        if (md3Var.J == null) {
                            md3Var.L = !bl5Var2.o;
                            md3Var.M = bl5Var2.h;
                        }
                        md3Var.J = bl5Var2;
                        md3Var.r.v(bl5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((kl5) it.next()).a();
                    }
                } else if (!bl5Var2.o) {
                    long size5 = j2 + ks5Var.size();
                    bl5 bl5Var6 = this.e;
                    if (size5 < bl5Var6.k) {
                        om2Var = new om2();
                        z3 = z2;
                    } else {
                        om2Var = ((double) (elapsedRealtime - this.h)) > ((double) hic.i0(bl5Var6.m)) * 3.5d ? new om2() : r1;
                        z3 = false;
                    }
                    if (om2Var != null) {
                        this.w = om2Var;
                        md mdVar = new md((Object) om2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((kl5) it2.next()).b(uri, mdVar, z3);
                        }
                    }
                }
                bl5 bl5Var7 = this.e;
                al5Var = bl5Var7.v;
                long j10 = bl5Var7.m;
                if (!al5Var.e) {
                    if (bl5Var7 == bl5Var3) {
                        long j11 = bl5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (hic.i0(j6) + elapsedRealtime) - ke6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(md3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (bl5Var7 == bl5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (hic.i0(j6) + elapsedRealtime) - ke6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        ks5 ks5Var32 = bl5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = bl5Var2;
        Uri uri2 = this.a;
        if (bl5Var2 == bl5Var3) {
        }
        bl5 bl5Var72 = this.e;
        al5Var = bl5Var72.v;
        long j102 = bl5Var72.m;
        if (!al5Var.e) {
        }
        j62 = j102;
        this.n = (hic.i0(j62) + elapsedRealtime) - ke6Var.f;
        if (this.e.o) {
        }
    }

    @Override // me6
    public final void f0(pe6 pe6Var, long j, long j2) {
        i38 i38Var = (i38) pe6Var;
        gl5 gl5Var = (gl5) i38Var.f;
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        if (gl5Var instanceof bl5) {
            d((bl5) gl5Var, ke6Var);
            this.y.f.p(ke6Var, 4);
        } else {
            g38 b = g38.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(ke6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // me6
    public final void w(pe6 pe6Var, long j, long j2, boolean z) {
        i38 i38Var = (i38) pe6Var;
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        md3 md3Var = this.y;
        md3Var.c.getClass();
        md3Var.f.o(ke6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
