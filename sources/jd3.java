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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jd3 implements we6 {
    public final Uri a;
    public final HashSet b;
    public final z17 c;
    public final g93 d;
    public il5 e;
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
        this.c = new z17("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((e93) ld3Var.a.a).createDataSource();
    }

    @Override // we6
    public final void S0(ze6 ze6Var, long j, long j2, int i) {
        q48 q48Var = (q48) ze6Var;
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        if (i != 0) {
            h9b h9bVar = q48Var.d;
            te6Var.d = h9bVar.c;
            te6Var.e = h9bVar.d;
            te6Var.f = j2;
            te6Var.g = h9bVar.b;
        }
        this.y.f.v(new ue6(te6Var), q48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        il5 il5Var = this.e;
        Uri uri = this.a;
        if (il5Var != null) {
            hl5 hl5Var = il5Var.v;
            if (hl5Var.a != -9223372036854775807L || hl5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                il5 il5Var2 = this.e;
                if (il5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(il5Var2.k + il5Var2.r.size()));
                    il5 il5Var3 = this.e;
                    if (il5Var3.n != -9223372036854775807L) {
                        rs5 rs5Var = il5Var3.s;
                        int size = rs5Var.size();
                        if (!rs5Var.isEmpty() && ((dl5) oye.b(rs5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                hl5 hl5Var2 = this.e.v;
                if (hl5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", hl5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        ld3 ld3Var = this.y;
        p48 i = ld3Var.b.i(ld3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        q4f.l(uri, "The uri must be set.");
        s6d s6dVar = new s6d(this.d, new m93(uri, 1, null, map, 0L, -1L, null, 1), i);
        xk5 xk5Var = ld3Var.y;
        String str = null;
        if (xk5Var != null && xk5Var.k) {
            kd3 kd3Var = (kd3) ld3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (kd3Var != null) {
                String str2 = kd3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) oye.a(hashSet, null);
        }
        s6dVar.e = str;
        q48 q48Var = new q48(s6dVar);
        this.c.y0(q48Var, this, ld3Var.c.v3(q48Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        z17 z17Var = this.c;
        if (z17Var.Z() || z17Var.V()) {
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
    public final void d(il5 il5Var, ue6 ue6Var) {
        boolean z;
        boolean z2;
        long j;
        rs5 rs5Var;
        long j2;
        long j3;
        int i;
        il5 il5Var2;
        ?? r1;
        nm2 nm2Var;
        boolean z3;
        hl5 hl5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = il5Var.o;
        rs5 rs5Var2 = il5Var.r;
        long j4 = il5Var.k;
        il5 il5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        ld3 ld3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = ld3Var.e;
        if (il5Var3 != null) {
            long j5 = il5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = rs5Var2.size() - il5Var3.r.size()) == 0 ? !((size2 = il5Var.s.size()) > (size3 = il5Var3.s.size()) || (size2 == size3 && z4 && !il5Var3.o)) : size <= 0))) {
                z = false;
                rs5 rs5Var3 = il5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (il5Var.p) {
                        j = il5Var.h;
                        rs5Var = rs5Var2;
                    } else {
                        il5 il5Var4 = ld3Var.J;
                        j = il5Var4 != null ? il5Var4.h : 0L;
                        rs5Var = rs5Var2;
                        if (il5Var3 != null) {
                            long j7 = il5Var3.h;
                            long j8 = il5Var3.k;
                            rs5 rs5Var4 = il5Var3.r;
                            int size4 = rs5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            fl5 fl5Var = i2 < rs5Var4.size() ? (fl5) rs5Var4.get(i2) : null;
                            if (fl5Var != null) {
                                j3 = fl5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = il5Var3.u;
                                }
                                long j9 = j;
                                if (il5Var.i) {
                                    i = il5Var.j;
                                } else {
                                    il5 il5Var5 = ld3Var.J;
                                    i = il5Var5 != null ? il5Var5.j : 0;
                                    if (il5Var3 != null) {
                                        int i3 = (int) (j2 - il5Var3.k);
                                        rs5 rs5Var5 = il5Var3.r;
                                        fl5 fl5Var2 = i3 < rs5Var5.size() ? (fl5) rs5Var5.get(i3) : null;
                                        if (fl5Var2 != null) {
                                            i = (il5Var3.j + fl5Var2.d) - ((fl5) rs5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                il5Var2 = new il5(il5Var.d, il5Var.a, il5Var.b, il5Var.e, il5Var.g, j9, true, i, il5Var.k, il5Var.l, il5Var.m, il5Var.n, il5Var.c, il5Var.o, il5Var.p, il5Var.q, rs5Var3, il5Var.s, il5Var.v, il5Var.t, il5Var.w, il5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (il5Var.i) {
                            }
                            r1 = 0;
                            il5Var2 = new il5(il5Var.d, il5Var.a, il5Var.b, il5Var.e, il5Var.g, j92, true, i, il5Var.k, il5Var.l, il5Var.m, il5Var.n, il5Var.c, il5Var.o, il5Var.p, il5Var.q, rs5Var3, il5Var.s, il5Var.v, il5Var.t, il5Var.w, il5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (il5Var.i) {
                    }
                    r1 = 0;
                    il5Var2 = new il5(il5Var.d, il5Var.a, il5Var.b, il5Var.e, il5Var.g, j922, true, i, il5Var.k, il5Var.l, il5Var.m, il5Var.n, il5Var.c, il5Var.o, il5Var.p, il5Var.q, rs5Var3, il5Var.s, il5Var.v, il5Var.t, il5Var.w, il5Var.x);
                } else if (!z4) {
                    z2 = true;
                    rs5Var = rs5Var2;
                    j2 = j4;
                    il5Var2 = il5Var3;
                    r1 = 0;
                } else if (il5Var3.o) {
                    rs5Var = rs5Var2;
                    j2 = j4;
                    il5Var2 = il5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    rs5Var = rs5Var2;
                    il5Var2 = new il5(il5Var3.d, il5Var3.a, il5Var3.b, il5Var3.e, il5Var3.g, il5Var3.h, il5Var3.i, il5Var3.j, il5Var3.k, il5Var3.l, il5Var3.m, il5Var3.n, il5Var3.c, true, il5Var3.p, il5Var3.q, il5Var3.r, il5Var3.s, il5Var3.v, il5Var3.t, il5Var3.w, il5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = il5Var2;
                Uri uri = this.a;
                if (il5Var2 == il5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(ld3Var.K)) {
                        ld3Var.I = uri;
                        ld3Var.K = r1;
                    }
                    if (uri.equals(ld3Var.I)) {
                        if (ld3Var.J == null) {
                            ld3Var.L = !il5Var2.o;
                            ld3Var.M = il5Var2.h;
                        }
                        ld3Var.J = il5Var2;
                        ld3Var.r.v(il5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((rl5) it.next()).a();
                    }
                } else if (!il5Var2.o) {
                    long size5 = j2 + rs5Var.size();
                    il5 il5Var6 = this.e;
                    if (size5 < il5Var6.k) {
                        nm2Var = new nm2();
                        z3 = z2;
                    } else {
                        nm2Var = ((double) (elapsedRealtime - this.h)) > ((double) wjc.i0(il5Var6.m)) * 3.5d ? new nm2() : r1;
                        z3 = false;
                    }
                    if (nm2Var != null) {
                        this.w = nm2Var;
                        md mdVar = new md((Object) nm2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((rl5) it2.next()).b(uri, mdVar, z3);
                        }
                    }
                }
                il5 il5Var7 = this.e;
                hl5Var = il5Var7.v;
                long j10 = il5Var7.m;
                if (!hl5Var.e) {
                    if (il5Var7 == il5Var3) {
                        long j11 = il5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (wjc.i0(j6) + elapsedRealtime) - ue6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(ld3Var.I) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (il5Var7 == il5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (wjc.i0(j6) + elapsedRealtime) - ue6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        rs5 rs5Var32 = il5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = il5Var2;
        Uri uri2 = this.a;
        if (il5Var2 == il5Var3) {
        }
        il5 il5Var72 = this.e;
        hl5Var = il5Var72.v;
        long j102 = il5Var72.m;
        if (!hl5Var.e) {
        }
        j62 = j102;
        this.n = (wjc.i0(j62) + elapsedRealtime) - ue6Var.f;
        if (this.e.o) {
        }
    }

    @Override // we6
    public final xe6 d2(ze6 ze6Var, long j, long j2, IOException iOException, int i) {
        q48 q48Var = (q48) ze6Var;
        xe6 xe6Var = z17.y;
        long j3 = q48Var.a;
        byte b = q48Var.c;
        te6 te6Var = new te6(j3, q48Var.b, j);
        h9b h9bVar = q48Var.d;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        boolean z = h9bVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof ol5;
        Uri uri = this.a;
        ld3 ld3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof qm5 ? ((qm5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                xp xpVar = ld3Var.f;
                String str = wjc.a;
                xpVar.t(ue6Var, b, iOException, true);
                return xe6Var;
            }
        }
        md mdVar = new md((Object) iOException, i, (byte) 8);
        Iterator it = ld3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((rl5) it.next()).b(uri, mdVar, false);
        }
        fff fffVar = ld3Var.c;
        if (z3) {
            fffVar.getClass();
            long w3 = fff.w3(mdVar);
            xe6Var = w3 != -9223372036854775807L ? new xe6(0, w3) : z17.E;
        }
        boolean a = xe6Var.a();
        ld3Var.f.t(ue6Var, b, iOException, !a);
        if (!a) {
            fffVar.getClass();
        }
        return xe6Var;
    }

    @Override // we6
    public final void f0(ze6 ze6Var, long j, long j2) {
        q48 q48Var = (q48) ze6Var;
        nl5 nl5Var = (nl5) q48Var.f;
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        h9b h9bVar = q48Var.d;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        if (nl5Var instanceof il5) {
            d((il5) nl5Var, ue6Var);
            this.y.f.q(ue6Var, 4);
        } else {
            o48 b = o48.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(ue6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // we6
    public final void v(ze6 ze6Var, long j, long j2, boolean z) {
        q48 q48Var = (q48) ze6Var;
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        h9b h9bVar = q48Var.d;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        ld3 ld3Var = this.y;
        ld3Var.c.getClass();
        ld3Var.f.p(ue6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
