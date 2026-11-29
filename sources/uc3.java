// default package

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class uc3 implements kc6 {
    public static final lb3 N = new lb3((byte) 14);
    public kq5 E;
    public kq5 F;
    public kq5 G;
    public kq5 H;
    public Uri I;
    public zi5 J;
    public Uri K;
    public boolean L;
    public final jcd a;
    public final hj5 b;
    public final iaf c;
    public kq f;
    public oz6 h;
    public Handler n;
    public aj5 r;
    public tb3 s;
    public dj5 w;
    public q08 x;
    public oi5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public uc3(jcd jcdVar, iaf iafVar, hj5 hj5Var) {
        this.a = jcdVar;
        this.b = hj5Var;
        this.c = iafVar;
    }

    @Override // kc6
    public final void R0(nc6 nc6Var, long j, long j2, int i) {
        s08 s08Var = (s08) nc6Var;
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        if (i != 0) {
            v4b v4bVar = s08Var.d;
            hc6Var.d = v4bVar.c;
            hc6Var.e = v4bVar.d;
            hc6Var.f = j2;
            hc6Var.g = v4bVar.b;
        }
        this.f.v(new ic6(hc6Var), s08Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            kj5 kj5Var = (kj5) list.get(i);
            tc3 tc3Var = new tc3(this, kj5Var, z);
            xcc it = wq5.q(kj5Var.b.values()).iterator();
            while (it.hasNext()) {
                this.d.put((Uri) it.next(), tc3Var);
            }
        }
    }

    public final zi5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        tc3 tc3Var = (tc3) hashMap.get(uri);
        if (tc3Var == null) {
            return null;
        }
        zi5 b = tc3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            tc3 tc3Var2 = (tc3) hashMap.get(uri);
            tc3Var2.getClass();
            HashMap hashMap2 = tc3Var2.b;
            kze.p(hashMap2.containsKey(uri));
            sc3 sc3Var = (sc3) hashMap2.get(uri);
            sc3Var.getClass();
            if (!sc3Var.x) {
                kze.p(hashMap2.containsKey(uri));
                sc3 sc3Var2 = (sc3) hashMap2.get(uri);
                sc3Var2.getClass();
                sc3Var2.x = true;
                zi5 b2 = tc3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    tc3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final kq5 c(int i) {
        if (i == 0) {
            return this.E;
        }
        if (i == 1) {
            return this.F;
        }
        if (i == 2) {
            return this.G;
        }
        if (i != 3) {
            return null;
        }
        return this.H;
    }

    @Override // kc6
    public final lc6 c2(nc6 nc6Var, long j, long j2, IOException iOException, int i) {
        long min;
        s08 s08Var = (s08) nc6Var;
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        v4b v4bVar = s08Var.d;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        byte b = s08Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            if (th == null) {
                min = Math.min((i - 1) * 1000, 5000);
                break;
            }
            if ((th instanceof q08) || (th instanceof FileNotFoundException) || (th instanceof ek5) || (th instanceof pc6) || ((th instanceof s83) && ((s83) th).a == 2008)) {
                break;
            }
            th = th.getCause();
        }
        min = -9223372036854775807L;
        boolean z = min == -9223372036854775807L;
        this.f.s(ic6Var, b, iOException, z);
        return z ? oz6.E : new lc6(0, min);
    }

    public final Uri d(Uri uri) {
        vi5 vi5Var;
        zi5 zi5Var = this.J;
        if (zi5Var == null || !zi5Var.v.e || (vi5Var = (vi5) zi5Var.t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(vi5Var.b));
        int i = vi5Var.c;
        if (i != -1) {
            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
        }
        return buildUpon.build();
    }

    public final boolean e(long j, Uri uri) {
        tc3 tc3Var = (tc3) this.d.get(uri);
        if (tc3Var != null) {
            return tc3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(kj5 kj5Var, long j) {
        tc3 tc3Var = (tc3) this.d.get(kj5Var.b());
        if (tc3Var == null) {
            return false;
        }
        Iterator it = tc3Var.b.values().iterator();
        boolean z = true;
        while (it.hasNext()) {
            z &= j <= ((sc3) it.next()).r;
        }
        return z;
    }

    @Override // kc6
    public final void f0(nc6 nc6Var, long j, long j2) {
        dj5 dj5Var;
        s08 s08Var = (s08) nc6Var;
        ej5 ej5Var = (ej5) s08Var.f;
        boolean z = ej5Var instanceof zi5;
        if (z) {
            String str = ej5Var.a;
            dj5 dj5Var2 = dj5.o;
            Uri parse = Uri.parse(str);
            mp4 mp4Var = new mp4();
            mp4Var.a = "0";
            mp4Var.r = hi7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new cj5(parse, new np4(mp4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            dj5Var = new dj5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            dj5Var = (dj5) ej5Var;
        }
        this.w = dj5Var;
        o98 o98Var = new o98(dj5Var);
        try {
            o98Var.d();
            this.E = (kq5) o98Var.f;
            this.F = o98Var.c(1);
            this.G = o98Var.c(2);
            this.H = o98Var.c(3);
            pk4 pk4Var = this.w.n;
            if (pk4Var != null) {
                jcd jcdVar = this.a;
                tp9 tp9Var = new tp9((Object) this, (byte) 26);
                tb3 tb3Var = this.s;
                tb3Var.getClass();
                oi5 oi5Var = new oi5(jcdVar, this, tp9Var, tb3Var);
                this.y = oi5Var;
                Uri uri = (Uri) pk4Var.b;
                String str2 = (String) pk4Var.c;
                kq kqVar = this.f;
                if (str2 != null) {
                    kze.p(oi5Var.h.contains(str2));
                    oi5Var.l = str2;
                }
                oi5Var.k = true;
                oi5Var.c(-9223372036854775807L);
                g5b g5bVar = oi5Var.a;
                ci4 ci4Var = new ci4((Object) oi5Var, (byte) 8);
                g5bVar.d = uri;
                g5bVar.e = ci4Var;
                g5bVar.f = kqVar;
                g5bVar.h = new xjb(new Handler(ifc.z(), null));
                g5bVar.i = new oz6("SteeringManifestTracker");
                g5bVar.j = true;
                g5bVar.b();
            }
            this.I = ((kj5) this.E.get(0)).b();
            this.e.add(new rc3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
            v4b v4bVar = s08Var.d;
            hc6Var.d = v4bVar.c;
            hc6Var.e = v4bVar.d;
            hc6Var.f = j2;
            hc6Var.g = v4bVar.b;
            ic6 ic6Var = new ic6(hc6Var);
            tc3 tc3Var = (tc3) this.d.get(this.I);
            tc3Var.getClass();
            if (z) {
                Uri uri2 = s08Var.d.c;
                HashMap hashMap = tc3Var.b;
                kze.p(hashMap.containsKey(uri2));
                sc3 sc3Var = (sc3) hashMap.get(uri2);
                sc3Var.getClass();
                sc3Var.d((zi5) ej5Var, ic6Var);
            } else {
                tc3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.p(ic6Var, 4);
        } catch (q08 e) {
            this.x = e;
        }
    }

    public final boolean g(Uri uri) {
        byte b;
        tc3 tc3Var = (tc3) this.d.get(uri);
        if (tc3Var == null) {
            return false;
        }
        HashMap hashMap = tc3Var.b;
        kze.p(hashMap.containsKey(uri));
        sc3 sc3Var = (sc3) hashMap.get(uri);
        sc3Var.getClass();
        if (sc3Var.e == null) {
            return false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long max = Math.max(30000L, ifc.i0(sc3Var.e.u));
        zi5 zi5Var = sc3Var.e;
        return zi5Var.o || (b = zi5Var.d) == 2 || b == 1 || sc3Var.f + max > elapsedRealtime;
    }

    public final void h(Uri uri, boolean z) {
        if (uri.equals(this.I)) {
            return;
        }
        HashMap hashMap = this.d;
        tc3 tc3Var = (tc3) hashMap.get(uri);
        boolean z2 = false;
        if (tc3Var != null ? tc3Var.c : false) {
            zi5 zi5Var = this.J;
            if (zi5Var == null || !zi5Var.o) {
                tc3 tc3Var2 = (tc3) hashMap.get(uri);
                tc3Var2.getClass();
                zi5 b = tc3Var2.b(uri);
                if (b != null && b.o) {
                    z2 = true;
                }
                if (!z2 && z) {
                    tc3Var2.d(uri, d(uri));
                    this.K = uri;
                    return;
                }
                this.I = uri;
                if (!z2) {
                    tc3Var2.d(uri, d(uri));
                } else {
                    this.J = b;
                    this.r.v(b);
                }
            }
        }
    }

    public final void i(Uri uri) {
        tc3 tc3Var = (tc3) this.d.get(uri);
        if (tc3Var != null) {
            HashMap hashMap = tc3Var.b;
            kze.p(hashMap.containsKey(uri));
            sc3 sc3Var = (sc3) hashMap.get(uri);
            sc3Var.getClass();
            sc3Var.c.g();
            IOException iOException = sc3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override // kc6
    public final void w(nc6 nc6Var, long j, long j2, boolean z) {
        s08 s08Var = (s08) nc6Var;
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        v4b v4bVar = s08Var.d;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        this.c.getClass();
        this.f.o(ic6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
