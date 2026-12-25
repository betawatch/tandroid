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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dh3 implements qn6 {
    public final Uri a;
    public final HashSet b;
    public final ma7 c;
    public final kc3 d;
    public mt5 e;
    public long f;
    public long h;
    public long n;
    public long r;
    public boolean s;
    public IOException w;
    public boolean x;
    public final /* synthetic */ fh3 y;

    public dh3(fh3 fh3Var, Uri uri, String str) {
        this.y = fh3Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new ma7("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((ic3) fh3Var.a.a).createDataSource();
    }

    @Override // qn6
    public final void F(tn6 tn6Var, long j, long j2, int i) {
        de8 de8Var = (de8) tn6Var;
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        if (i != 0) {
            rkb rkbVar = de8Var.d;
            nn6Var.d = rkbVar.c;
            nn6Var.e = rkbVar.d;
            nn6Var.f = j2;
            nn6Var.g = rkbVar.b;
        }
        this.y.f.v(new on6(nn6Var), de8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // qn6
    public final rn6 V(tn6 tn6Var, long j, long j2, IOException iOException, int i) {
        de8 de8Var = (de8) tn6Var;
        rn6 rn6Var = ma7.y;
        long j3 = de8Var.a;
        byte b = de8Var.c;
        nn6 nn6Var = new nn6(j3, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        boolean z = rkbVar.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof st5;
        Uri uri = this.a;
        fh3 fh3Var = this.y;
        if (z || z2) {
            int i2 = iOException instanceof uu5 ? ((uu5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.n = SystemClock.elapsedRealtime();
                c(uri);
                lr lrVar = fh3Var.f;
                String str = swc.a;
                lrVar.t(on6Var, b, iOException, true);
                return rn6Var;
            }
        }
        re reVar = new re((Object) iOException, i, (byte) 6);
        Iterator it = fh3Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((vt5) it.next()).c(uri, reVar, false);
        }
        jxe jxeVar = fh3Var.c;
        if (z3) {
            jxeVar.getClass();
            long i3 = jxe.i(reVar);
            rn6Var = i3 != -9223372036854775807L ? new rn6(0, i3) : ma7.H;
        }
        boolean a = rn6Var.a();
        fh3Var.f.t(on6Var, b, iOException, !a);
        if (!a) {
            jxeVar.getClass();
        }
        return rn6Var;
    }

    public final Uri a() {
        mt5 mt5Var = this.e;
        Uri uri = this.a;
        if (mt5Var != null) {
            lt5 lt5Var = mt5Var.v;
            if (lt5Var.a != -9223372036854775807L || lt5Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                mt5 mt5Var2 = this.e;
                if (mt5Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(mt5Var2.k + mt5Var2.r.size()));
                    mt5 mt5Var3 = this.e;
                    if (mt5Var3.n != -9223372036854775807L) {
                        x06 x06Var = mt5Var3.s;
                        int size = x06Var.size();
                        if (!x06Var.isEmpty() && ((ht5) sdf.c(x06Var)).y) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                lt5 lt5Var2 = this.e.v;
                if (lt5Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", lt5Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        fh3 fh3Var = this.y;
        ce8 d = fh3Var.b.d(fh3Var.w, this.e);
        Map map = Collections.EMPTY_MAP;
        tjf.l(uri, "The uri must be set.");
        fld fldVar = new fld(this.d, new qc3(uri, 1, null, map, 0L, -1L, null, 1), d);
        bt5 bt5Var = fh3Var.y;
        String str = null;
        if (bt5Var != null && bt5Var.k) {
            eh3 eh3Var = (eh3) fh3Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (eh3Var != null) {
                String str2 = eh3Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) sdf.b(hashSet, null);
        }
        fldVar.e = str;
        de8 de8Var = new de8(fldVar);
        this.c.C0(de8Var, this, fh3Var.c.g(de8Var.c));
    }

    public final void c(Uri uri) {
        this.r = 0L;
        if (this.s) {
            return;
        }
        ma7 ma7Var = this.c;
        if (ma7Var.d0() || ma7Var.Z()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.s = true;
            this.y.n.postDelayed(new yz2((Object) this, (Object) uri, (byte) 27), j - elapsedRealtime);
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
    public final void d(mt5 mt5Var, on6 on6Var) {
        boolean z;
        boolean z2;
        long j;
        x06 x06Var;
        long j2;
        long j3;
        int i;
        mt5 mt5Var2;
        ?? r1;
        lp2 lp2Var;
        boolean z3;
        lt5 lt5Var;
        int size;
        int size2;
        int size3;
        boolean z4 = mt5Var.o;
        x06 x06Var2 = mt5Var.r;
        long j4 = mt5Var.k;
        mt5 mt5Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        fh3 fh3Var = this.y;
        CopyOnWriteArrayList copyOnWriteArrayList = fh3Var.e;
        if (mt5Var3 != null) {
            long j5 = mt5Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = x06Var2.size() - mt5Var3.r.size()) == 0 ? !((size2 = mt5Var.s.size()) > (size3 = mt5Var3.s.size()) || (size2 == size3 && z4 && !mt5Var3.o)) : size <= 0))) {
                z = false;
                x06 x06Var3 = mt5Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (mt5Var.p) {
                        j = mt5Var.h;
                        x06Var = x06Var2;
                    } else {
                        mt5 mt5Var4 = fh3Var.M;
                        j = mt5Var4 != null ? mt5Var4.h : 0L;
                        x06Var = x06Var2;
                        if (mt5Var3 != null) {
                            long j7 = mt5Var3.h;
                            long j8 = mt5Var3.k;
                            x06 x06Var4 = mt5Var3.r;
                            int size4 = x06Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            jt5 jt5Var = i2 < x06Var4.size() ? (jt5) x06Var4.get(i2) : null;
                            if (jt5Var != null) {
                                j3 = jt5Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = mt5Var3.u;
                                }
                                long j9 = j;
                                if (mt5Var.i) {
                                    i = mt5Var.j;
                                } else {
                                    mt5 mt5Var5 = fh3Var.M;
                                    i = mt5Var5 != null ? mt5Var5.j : 0;
                                    if (mt5Var3 != null) {
                                        int i3 = (int) (j2 - mt5Var3.k);
                                        x06 x06Var5 = mt5Var3.r;
                                        jt5 jt5Var2 = i3 < x06Var5.size() ? (jt5) x06Var5.get(i3) : null;
                                        if (jt5Var2 != null) {
                                            i = (mt5Var3.j + jt5Var2.d) - ((jt5) x06Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = 0;
                                mt5Var2 = new mt5(mt5Var.d, mt5Var.a, mt5Var.b, mt5Var.e, mt5Var.g, j9, true, i, mt5Var.k, mt5Var.l, mt5Var.m, mt5Var.n, mt5Var.c, mt5Var.o, mt5Var.p, mt5Var.q, x06Var3, mt5Var.s, mt5Var.v, mt5Var.t, mt5Var.w, mt5Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (mt5Var.i) {
                            }
                            r1 = 0;
                            mt5Var2 = new mt5(mt5Var.d, mt5Var.a, mt5Var.b, mt5Var.e, mt5Var.g, j92, true, i, mt5Var.k, mt5Var.l, mt5Var.m, mt5Var.n, mt5Var.c, mt5Var.o, mt5Var.p, mt5Var.q, x06Var3, mt5Var.s, mt5Var.v, mt5Var.t, mt5Var.w, mt5Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (mt5Var.i) {
                    }
                    r1 = 0;
                    mt5Var2 = new mt5(mt5Var.d, mt5Var.a, mt5Var.b, mt5Var.e, mt5Var.g, j922, true, i, mt5Var.k, mt5Var.l, mt5Var.m, mt5Var.n, mt5Var.c, mt5Var.o, mt5Var.p, mt5Var.q, x06Var3, mt5Var.s, mt5Var.v, mt5Var.t, mt5Var.w, mt5Var.x);
                } else if (!z4) {
                    z2 = true;
                    x06Var = x06Var2;
                    j2 = j4;
                    mt5Var2 = mt5Var3;
                    r1 = 0;
                } else if (mt5Var3.o) {
                    x06Var = x06Var2;
                    j2 = j4;
                    mt5Var2 = mt5Var3;
                    r1 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    x06Var = x06Var2;
                    mt5Var2 = new mt5(mt5Var3.d, mt5Var3.a, mt5Var3.b, mt5Var3.e, mt5Var3.g, mt5Var3.h, mt5Var3.i, mt5Var3.j, mt5Var3.k, mt5Var3.l, mt5Var3.m, mt5Var3.n, mt5Var3.c, true, mt5Var3.p, mt5Var3.q, mt5Var3.r, mt5Var3.s, mt5Var3.v, mt5Var3.t, mt5Var3.w, mt5Var3.x);
                    r1 = 0;
                    j2 = j4;
                }
                this.e = mt5Var2;
                Uri uri = this.a;
                if (mt5Var2 == mt5Var3) {
                    this.w = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(fh3Var.N)) {
                        fh3Var.L = uri;
                        fh3Var.N = r1;
                    }
                    if (uri.equals(fh3Var.L)) {
                        if (fh3Var.M == null) {
                            fh3Var.O = !mt5Var2.o;
                            fh3Var.P = mt5Var2.h;
                        }
                        fh3Var.M = mt5Var2;
                        fh3Var.r.v(mt5Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((vt5) it.next()).a();
                    }
                } else if (!mt5Var2.o) {
                    long size5 = j2 + x06Var.size();
                    mt5 mt5Var6 = this.e;
                    if (size5 < mt5Var6.k) {
                        lp2Var = new lp2();
                        z3 = z2;
                    } else {
                        lp2Var = ((double) (elapsedRealtime - this.h)) > ((double) swc.n0(mt5Var6.m)) * 3.5d ? new lp2() : r1;
                        z3 = false;
                    }
                    if (lp2Var != null) {
                        this.w = lp2Var;
                        re reVar = new re((Object) lp2Var, z2 ? 1 : 0, (byte) 6);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((vt5) it2.next()).c(uri, reVar, z3);
                        }
                    }
                }
                mt5 mt5Var7 = this.e;
                lt5Var = mt5Var7.v;
                long j10 = mt5Var7.m;
                if (!lt5Var.e) {
                    if (mt5Var7 == mt5Var3) {
                        long j11 = mt5Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.n = (swc.n0(j6) + elapsedRealtime) - on6Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(fh3Var.L) || this.x) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (mt5Var7 == mt5Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.n = (swc.n0(j6) + elapsedRealtime) - on6Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        x06 x06Var32 = mt5Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = mt5Var2;
        Uri uri2 = this.a;
        if (mt5Var2 == mt5Var3) {
        }
        mt5 mt5Var72 = this.e;
        lt5Var = mt5Var72.v;
        long j102 = mt5Var72.m;
        if (!lt5Var.e) {
        }
        j62 = j102;
        this.n = (swc.n0(j62) + elapsedRealtime) - on6Var.f;
        if (this.e.o) {
        }
    }

    @Override // qn6
    public final void l(tn6 tn6Var, long j, long j2, boolean z) {
        de8 de8Var = (de8) tn6Var;
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        fh3 fh3Var = this.y;
        fh3Var.c.getClass();
        fh3Var.f.p(on6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // qn6
    public final void u(tn6 tn6Var, long j, long j2) {
        de8 de8Var = (de8) tn6Var;
        rt5 rt5Var = (rt5) de8Var.f;
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        if (rt5Var instanceof mt5) {
            d((mt5) rt5Var, on6Var);
            this.y.f.q(on6Var, 4);
        } else {
            be8 b = be8.b("Loaded playlist has unexpected type.", null);
            this.w = b;
            this.y.f.t(on6Var, 4, b, true);
        }
        this.y.c.getClass();
    }
}
