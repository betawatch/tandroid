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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mc3 implements wd6 {
    public final Uri a;
    public final HashSet b;
    public final f17 c;
    public final t73 d;
    public qk5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ oc3 y;

    public mc3(oc3 oc3Var, Uri uri, String str) {
        this.y = oc3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new f17("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((r73) oc3Var.a.b).createDataSource();
    }

    @Override // wd6
    public final void A(zd6 zd6Var, long j, long j2) {
        m48 m48Var = (m48) zd6Var;
        vk5 vk5Var = (vk5) m48Var.f;
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        if (vk5Var instanceof qk5) {
            d((qk5) vk5Var, ud6Var);
            this.y.f.r(ud6Var, 4);
        } else {
            k48 b = k48.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.u(ud6Var, 4, b, true);
        }
        this.y.c.getClass();
    }

    @Override // wd6
    public final void Q(zd6 zd6Var, long j, long j2, int i) {
        m48 m48Var = (m48) zd6Var;
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        if (i != 0) {
            w4b w4bVar = m48Var.d;
            td6Var.d = w4bVar.c;
            td6Var.e = w4bVar.d;
            td6Var.f = j2;
            td6Var.g = w4bVar.b;
        }
        this.y.f.w(new ud6(td6Var), m48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final Uri a() {
        qk5 qk5Var = this.e;
        Uri uri = this.a;
        if (qk5Var != null) {
            pk5 pk5Var = qk5Var.v;
            if (pk5Var.a != -9223372036854775807L || pk5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                qk5 qk5Var2 = this.e;
                if (qk5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(qk5Var2.k + qk5Var2.r.size()));
                    qk5 qk5Var3 = this.e;
                    if (qk5Var3.n != -9223372036854775807L) {
                        vr5 vr5Var = qk5Var3.s;
                        int size = vr5Var.size();
                        if (!vr5Var.isEmpty() && ((lk5) m1i.c(vr5Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                pk5 pk5Var2 = this.e.v;
                if (pk5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", pk5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        oc3 oc3Var = this.y;
        l48 a = oc3Var.b.a(oc3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        a7i.l(uri, "The uri must be set.");
        sca scaVar = new sca(this.d, new z73(uri, 1, null, map, 0L, -1L, null, 1), a);
        fk5 fk5Var = oc3Var.y;
        String str = null;
        if (fk5Var != null && fk5Var.k) {
            nc3 nc3Var = (nc3) oc3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (nc3Var != null) {
                String str2 = nc3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) m1i.b(hashSet, null);
        }
        scaVar.b = str;
        m48 m48Var = new m48(scaVar);
        this.c.w0(m48Var, this, oc3Var.c.e(m48Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        f17 f17Var = this.c;
        if (f17Var.R() || f17Var.O()) {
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
    public final void d(qk5 qk5Var, ud6 ud6Var) {
        boolean z;
        boolean z2;
        long j;
        vr5 vr5Var;
        long j2;
        long j3;
        int i;
        qk5 qk5Var2;
        ?? r1;
        el2 el2Var;
        boolean z3;
        pk5 pk5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = qk5Var.o;
        vr5 vr5Var2 = qk5Var.r;
        long j4 = qk5Var.k;
        qk5 qk5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        oc3 oc3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = oc3Var.e;
        if (qk5Var3 != null) {
            long j5 = qk5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = vr5Var2.size() - qk5Var3.r.size()) == 0 ? !((size2 = qk5Var.s.size()) > (size3 = qk5Var3.s.size()) || (size2 == size3 && z4 && !qk5Var3.o)) : size <= 0))) {
                z = false;
                vr5 vr5Var3 = qk5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (qk5Var.p) {
                        j = qk5Var.h;
                        vr5Var = vr5Var2;
                    } else {
                        qk5 qk5Var4 = oc3Var.M;
                        j = qk5Var4 != null ? qk5Var4.h : 0L;
                        vr5Var = vr5Var2;
                        if (qk5Var3 != null) {
                            long j7 = qk5Var3.h;
                            long j8 = qk5Var3.k;
                            vr5 vr5Var4 = qk5Var3.r;
                            int size4 = vr5Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            nk5 nk5Var = i2 < vr5Var4.size() ? (nk5) vr5Var4.get(i2) : null;
                            if (nk5Var != null) {
                                j3 = nk5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = qk5Var3.u;
                                }
                                long j9 = j;
                                if (qk5Var.i) {
                                    i = qk5Var.j;
                                } else {
                                    qk5 qk5Var5 = oc3Var.M;
                                    i = qk5Var5 != null ? qk5Var5.j : 0;
                                    if (qk5Var3 != null) {
                                        int i3 = (int) (j2 - qk5Var3.k);
                                        vr5 vr5Var5 = qk5Var3.r;
                                        nk5 nk5Var2 = i3 < vr5Var5.size() ? (nk5) vr5Var5.get(i3) : null;
                                        if (nk5Var2 != null) {
                                            i = (qk5Var3.j + nk5Var2.d) - ((nk5) vr5Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                qk5Var2 = new qk5(qk5Var.d, qk5Var.a, qk5Var.b, qk5Var.e, qk5Var.g, j9, true, i, qk5Var.k, qk5Var.l, qk5Var.m, qk5Var.n, qk5Var.c, qk5Var.o, qk5Var.p, qk5Var.q, vr5Var3, qk5Var.s, qk5Var.v, qk5Var.t, qk5Var.w, qk5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (qk5Var.i) {
                            }
                            r1 = 0;
                            qk5Var2 = new qk5(qk5Var.d, qk5Var.a, qk5Var.b, qk5Var.e, qk5Var.g, j92, true, i, qk5Var.k, qk5Var.l, qk5Var.m, qk5Var.n, qk5Var.c, qk5Var.o, qk5Var.p, qk5Var.q, vr5Var3, qk5Var.s, qk5Var.v, qk5Var.t, qk5Var.w, qk5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (qk5Var.i) {
                    }
                    r1 = 0;
                    qk5Var2 = new qk5(qk5Var.d, qk5Var.a, qk5Var.b, qk5Var.e, qk5Var.g, j922, true, i, qk5Var.k, qk5Var.l, qk5Var.m, qk5Var.n, qk5Var.c, qk5Var.o, qk5Var.p, qk5Var.q, vr5Var3, qk5Var.s, qk5Var.v, qk5Var.t, qk5Var.w, qk5Var.x);
                } else if (!z4) {
                    z2 = true;
                    vr5Var = vr5Var2;
                    j2 = j4;
                    qk5Var2 = qk5Var3;
                    r1 = 0;
                } else if (qk5Var3.o) {
                    vr5Var = vr5Var2;
                    j2 = j4;
                    qk5Var2 = qk5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    vr5Var = vr5Var2;
                    qk5Var2 = new qk5(qk5Var3.d, qk5Var3.a, qk5Var3.b, qk5Var3.e, qk5Var3.g, qk5Var3.h, qk5Var3.i, qk5Var3.j, qk5Var3.k, qk5Var3.l, qk5Var3.m, qk5Var3.n, qk5Var3.c, true, qk5Var3.p, qk5Var3.q, qk5Var3.r, qk5Var3.s, qk5Var3.v, qk5Var3.t, qk5Var3.w, qk5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = qk5Var2;
                Uri uri = this.a;
                if (qk5Var2 == qk5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(oc3Var.N)) {
                        oc3Var.L = uri;
                        oc3Var.N = r1;
                    }
                    if (uri.equals(oc3Var.L)) {
                        if (oc3Var.M == null) {
                            oc3Var.O = !qk5Var2.o;
                            oc3Var.P = qk5Var2.h;
                        }
                        oc3Var.M = qk5Var2;
                        oc3Var.r.v(qk5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((zk5) it.next()).a();
                    }
                } else if (!qk5Var2.o) {
                    long size5 = j2 + vr5Var.size();
                    qk5 qk5Var6 = this.e;
                    if (size5 < qk5Var6.k) {
                        el2Var = new el2();
                        z3 = z2;
                    } else {
                        el2Var = ((double) (elapsedRealtime - this.h)) > ((double) pjf.n0(qk5Var6.m)) * 3.5d ? new el2() : r1;
                        z3 = false;
                    }
                    if (el2Var != null) {
                        this.w = el2Var;
                        pe peVar = new pe((Object) el2Var, z2 ? 1 : 0, (byte) 8);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((zk5) it2.next()).c(uri, peVar, z3);
                        }
                    }
                }
                qk5 qk5Var7 = this.e;
                pk5Var = qk5Var7.v;
                long j10 = qk5Var7.m;
                if (!pk5Var.e) {
                    if (qk5Var7 == qk5Var3) {
                        long j11 = qk5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (pjf.n0(j6) + elapsedRealtime) - ud6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(oc3Var.L) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (qk5Var7 == qk5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (pjf.n0(j6) + elapsedRealtime) - ud6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        vr5 vr5Var32 = qk5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = qk5Var2;
        Uri uri2 = this.a;
        if (qk5Var2 == qk5Var3) {
        }
        qk5 qk5Var72 = this.e;
        pk5Var = qk5Var72.v;
        long j102 = qk5Var72.m;
        if (!pk5Var.e) {
        }
        j62 = j102;
        this.n = (pjf.n0(j62) + elapsedRealtime) - ud6Var.f;
        if (this.e.o) {
        }
    }

    @Override // wd6
    public final xd6 g0(zd6 zd6Var, long j, long j2, IOException iOException, int i) {
        m48 m48Var = (m48) zd6Var;
        xd6 xd6Var = f17.y;
        long j3 = m48Var.a;
        byte b = m48Var.c;
        td6 td6Var = new td6(j3, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        boolean z = w4bVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof wk5;
        Uri uri = this.a;
        oc3 oc3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof yl5 ? ((yl5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                yq yqVar = oc3Var.f;
                String str = pjf.a;
                yqVar.u(ud6Var, b, iOException, true);
                return xd6Var;
            }
        }
        pe peVar = new pe((Object) iOException, i, (byte) 8);
        Iterator it = oc3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((zk5) it.next()).c(uri, peVar, false);
        }
        rfi rfiVar = oc3Var.c;
        if (z3) {
            rfiVar.getClass();
            long f = rfi.f(peVar);
            xd6Var = f != -9223372036854775807L ? new xd6(0, f) : f17.H;
        }
        boolean a = xd6Var.a();
        oc3Var.f.u(ud6Var, b, iOException, !a);
        if (!a) {
            rfiVar.getClass();
        }
        return xd6Var;
    }

    @Override // wd6
    public final void t(zd6 zd6Var, long j, long j2, boolean z) {
        m48 m48Var = (m48) zd6Var;
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        oc3 oc3Var = this.y;
        oc3Var.c.getClass();
        oc3Var.f.q(ud6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
