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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tb3 implements pb6 {
    public final Uri a;
    public final HashSet b;
    public final vy6 c;
    public final q73 d;
    public ei5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ vb3 y;

    public tb3(vb3 vb3Var, Uri uri, String str) {
        this.y = vb3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new vy6("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((o73) vb3Var.a.b).createDataSource();
    }

    @Override // pb6
    public final void R0(sb6 sb6Var, long j, long j2, int i) {
        g08 g08Var = (g08) sb6Var;
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        if (i != 0) {
            p4b p4bVar = g08Var.d;
            mb6Var.d = p4bVar.c;
            mb6Var.e = p4bVar.d;
            mb6Var.f = j2;
            mb6Var.g = p4bVar.b;
        }
        this.y.f.v(new nb6(mb6Var), g08Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        ei5 ei5Var = this.e;
        Uri uri = this.a;
        if (ei5Var != null) {
            di5 di5Var = ei5Var.v;
            if (di5Var.a != -9223372036854775807L || di5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                ei5 ei5Var2 = this.e;
                if (ei5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ei5Var2.k + ei5Var2.r.size()));
                    ei5 ei5Var3 = this.e;
                    if (ei5Var3.n != -9223372036854775807L) {
                        op5 op5Var = ei5Var3.s;
                        int size = op5Var.size();
                        if (!op5Var.isEmpty() && ((zh5) ate.b(op5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                di5 di5Var2 = this.e.v;
                if (di5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", di5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        vb3 vb3Var = this.y;
        f08 a = vb3Var.b.a(vb3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        yye.l(uri, "The uri must be set.");
        i1d i1dVar = new i1d(this.d, new w73(uri, 1, null, map, 0L, -1L, null, 1), a);
        th5 th5Var = vb3Var.y;
        String str = null;
        if (th5Var != null && th5Var.k) {
            ub3 ub3Var = (ub3) vb3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (ub3Var != null) {
                String str2 = ub3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) ate.a(hashSet, null);
        }
        i1dVar.e = str;
        g08 g08Var = new g08(i1dVar);
        this.c.w0(g08Var, this, vb3Var.c.v3(g08Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        vy6 vy6Var = this.c;
        if (vy6Var.Z() || vy6Var.U()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new kv2((Object) this, (Object) uri, (byte) 27), j - elapsedRealtime);
        }
    }

    @Override // pb6
    public final qb6 c2(sb6 sb6Var, long j, long j2, IOException iOException, int i) {
        g08 g08Var = (g08) sb6Var;
        qb6 qb6Var = vy6.y;
        long j3 = g08Var.a;
        byte b = g08Var.c;
        mb6 mb6Var = new mb6(j3, g08Var.b, j);
        p4b p4bVar = g08Var.d;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        boolean z = p4bVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof ki5;
        Uri uri = this.a;
        vb3 vb3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof mj5 ? ((mj5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                kp kpVar = vb3Var.f;
                String str = xec.a;
                kpVar.s(nb6Var, b, iOException, true);
                return qb6Var;
            }
        }
        dd ddVar = new dd((Object) iOException, i, (byte) 8);
        Iterator it = vb3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((ni5) it.next()).b(uri, ddVar, false);
        }
        w9f w9fVar = vb3Var.c;
        if (z3) {
            w9fVar.getClass();
            long w3 = w9f.w3(ddVar);
            qb6Var = w3 != -9223372036854775807L ? new qb6(0, w3) : vy6.E;
        }
        boolean a = qb6Var.a();
        vb3Var.f.s(nb6Var, b, iOException, !a);
        if (!a) {
            w9fVar.getClass();
        }
        return qb6Var;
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
    public final void d(ei5 ei5Var, nb6 nb6Var) {
        boolean z;
        boolean z2;
        long j;
        op5 op5Var;
        long j2;
        long j3;
        int i;
        ei5 ei5Var2;
        ?? r1;
        fl2 fl2Var;
        boolean z3;
        di5 di5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = ei5Var.o;
        op5 op5Var2 = ei5Var.r;
        long j4 = ei5Var.k;
        ei5 ei5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        vb3 vb3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = vb3Var.e;
        if (ei5Var3 != null) {
            long j5 = ei5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = op5Var2.size() - ei5Var3.r.size()) == 0 ? !((size2 = ei5Var.s.size()) > (size3 = ei5Var3.s.size()) || (size2 == size3 && z4 && !ei5Var3.o)) : size <= 0))) {
                z = false;
                op5 op5Var3 = ei5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (ei5Var.p) {
                        j = ei5Var.h;
                        op5Var = op5Var2;
                    } else {
                        ei5 ei5Var4 = vb3Var.J;
                        j = ei5Var4 != null ? ei5Var4.h : 0L;
                        op5Var = op5Var2;
                        if (ei5Var3 != null) {
                            long j7 = ei5Var3.h;
                            long j8 = ei5Var3.k;
                            op5 op5Var4 = ei5Var3.r;
                            int size4 = op5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            bi5 bi5Var = i2 < op5Var4.size() ? (bi5) op5Var4.get(i2) : null;
                            if (bi5Var != null) {
                                j3 = bi5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = ei5Var3.u;
                                }
                                long j9 = j;
                                if (ei5Var.i) {
                                    i = ei5Var.j;
                                } else {
                                    ei5 ei5Var5 = vb3Var.J;
                                    i = ei5Var5 != null ? ei5Var5.j : 0;
                                    if (ei5Var3 != null) {
                                        int i3 = (int) (j2 - ei5Var3.k);
                                        op5 op5Var5 = ei5Var3.r;
                                        bi5 bi5Var2 = i3 < op5Var5.size() ? (bi5) op5Var5.get(i3) : null;
                                        if (bi5Var2 != null) {
                                            i = (ei5Var3.j + bi5Var2.d) - ((bi5) op5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                ei5Var2 = new ei5(ei5Var.d, ei5Var.a, ei5Var.b, ei5Var.e, ei5Var.g, j9, true, i, ei5Var.k, ei5Var.l, ei5Var.m, ei5Var.n, ei5Var.c, ei5Var.o, ei5Var.p, ei5Var.q, op5Var3, ei5Var.s, ei5Var.v, ei5Var.t, ei5Var.w, ei5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (ei5Var.i) {
                            }
                            r1 = 0;
                            ei5Var2 = new ei5(ei5Var.d, ei5Var.a, ei5Var.b, ei5Var.e, ei5Var.g, j92, true, i, ei5Var.k, ei5Var.l, ei5Var.m, ei5Var.n, ei5Var.c, ei5Var.o, ei5Var.p, ei5Var.q, op5Var3, ei5Var.s, ei5Var.v, ei5Var.t, ei5Var.w, ei5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (ei5Var.i) {
                    }
                    r1 = 0;
                    ei5Var2 = new ei5(ei5Var.d, ei5Var.a, ei5Var.b, ei5Var.e, ei5Var.g, j922, true, i, ei5Var.k, ei5Var.l, ei5Var.m, ei5Var.n, ei5Var.c, ei5Var.o, ei5Var.p, ei5Var.q, op5Var3, ei5Var.s, ei5Var.v, ei5Var.t, ei5Var.w, ei5Var.x);
                } else if (!z4) {
                    z2 = true;
                    op5Var = op5Var2;
                    j2 = j4;
                    ei5Var2 = ei5Var3;
                    r1 = 0;
                } else if (ei5Var3.o) {
                    op5Var = op5Var2;
                    j2 = j4;
                    ei5Var2 = ei5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    op5Var = op5Var2;
                    ei5Var2 = new ei5(ei5Var3.d, ei5Var3.a, ei5Var3.b, ei5Var3.e, ei5Var3.g, ei5Var3.h, ei5Var3.i, ei5Var3.j, ei5Var3.k, ei5Var3.l, ei5Var3.m, ei5Var3.n, ei5Var3.c, true, ei5Var3.p, ei5Var3.q, ei5Var3.r, ei5Var3.s, ei5Var3.v, ei5Var3.t, ei5Var3.w, ei5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = ei5Var2;
                Uri uri = this.a;
                if (ei5Var2 == ei5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(vb3Var.K)) {
                        vb3Var.I = uri;
                        vb3Var.K = r1;
                    }
                    if (uri.equals(vb3Var.I)) {
                        if (vb3Var.J == null) {
                            vb3Var.L = !ei5Var2.o;
                            vb3Var.M = ei5Var2.h;
                        }
                        vb3Var.J = ei5Var2;
                        vb3Var.r.v(ei5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((ni5) it.next()).a();
                    }
                } else if (!ei5Var2.o) {
                    long size5 = j2 + op5Var.size();
                    ei5 ei5Var6 = this.e;
                    if (size5 < ei5Var6.k) {
                        fl2Var = new fl2();
                        z3 = z2;
                    } else {
                        fl2Var = ((double) (elapsedRealtime - this.h)) > ((double) xec.i0(ei5Var6.m)) * 3.5d ? new fl2() : r1;
                        z3 = false;
                    }
                    if (fl2Var != null) {
                        this.w = fl2Var;
                        dd ddVar = new dd((Object) fl2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((ni5) it2.next()).b(uri, ddVar, z3);
                        }
                    }
                }
                ei5 ei5Var7 = this.e;
                di5Var = ei5Var7.v;
                long j10 = ei5Var7.m;
                if (!di5Var.e) {
                    if (ei5Var7 == ei5Var3) {
                        long j11 = ei5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (xec.i0(j6) + elapsedRealtime) - nb6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(vb3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (ei5Var7 == ei5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (xec.i0(j6) + elapsedRealtime) - nb6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        op5 op5Var32 = ei5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = ei5Var2;
        Uri uri2 = this.a;
        if (ei5Var2 == ei5Var3) {
        }
        ei5 ei5Var72 = this.e;
        di5Var = ei5Var72.v;
        long j102 = ei5Var72.m;
        if (!di5Var.e) {
        }
        j62 = j102;
        this.n = (xec.i0(j62) + elapsedRealtime) - nb6Var.f;
        if (this.e.o) {
        }
    }

    @Override // pb6
    public final void f(sb6 sb6Var, long j, long j2, boolean z) {
        g08 g08Var = (g08) sb6Var;
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        p4b p4bVar = g08Var.d;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        vb3 vb3Var = this.y;
        vb3Var.c.getClass();
        vb3Var.f.o(nb6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // pb6
    public final void f0(sb6 sb6Var, long j, long j2) {
        g08 g08Var = (g08) sb6Var;
        ji5 ji5Var = (ji5) g08Var.f;
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        p4b p4bVar = g08Var.d;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        if (ji5Var instanceof ei5) {
            d((ei5) ji5Var, nb6Var);
            this.y.f.p(nb6Var, 4);
        } else {
            e08 b = e08.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.s(nb6Var, 4, b, true);
        }
        this.y.c.getClass();
    }
}
