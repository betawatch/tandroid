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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kb3 implements ub6 {
    public static final o93 Q = new o93((byte) 19);
    public xp5 H;
    public xp5 I;
    public xp5 J;
    public xp5 K;
    public Uri L;
    public si5 M;
    public Uri N;
    public boolean O;
    public final o53 a;
    public final aj5 b;
    public final kfi c;
    public yq f;
    public yy6 h;
    public Handler n;
    public ti5 r;
    public aa3 s;
    public wi5 w;
    public u18 x;
    public hi5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long P = -9223372036854775807L;

    public kb3(o53 o53Var, kfi kfiVar, aj5 aj5Var) {
        this.a = o53Var;
        this.b = aj5Var;
        this.c = kfiVar;
    }

    @Override // ub6
    public final void H(xb6 xb6Var, long j, long j2) {
        wi5 wi5Var;
        w18 w18Var = (w18) xb6Var;
        xi5 xi5Var = (xi5) w18Var.f;
        boolean z = xi5Var instanceof si5;
        if (z) {
            String str = xi5Var.a;
            wi5 wi5Var2 = wi5.o;
            Uri parse = Uri.parse(str);
            vo4 vo4Var = new vo4();
            vo4Var.a = "0";
            vo4Var.r = ch7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new vi5(parse, new wo4(vo4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            wi5Var = new wi5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            wi5Var = (wi5) xi5Var;
        }
        this.w = wi5Var;
        x98 x98Var = new x98(wi5Var);
        try {
            x98Var.d();
            this.H = (xp5) x98Var.f;
            this.I = x98Var.c(1);
            this.J = x98Var.c(2);
            this.K = x98Var.c(3);
            cu3 cu3Var = this.w.n;
            if (cu3Var != null) {
                o53 o53Var = this.a;
                pk6 pk6Var = new pk6(this, (byte) 29);
                aa3 aa3Var = this.s;
                aa3Var.getClass();
                hi5 hi5Var = new hi5(o53Var, this, pk6Var, aa3Var);
                this.y = hi5Var;
                Uri uri = (Uri) cu3Var.b;
                String str2 = (String) cu3Var.c;
                yq yqVar = this.f;
                if (str2 != null) {
                    d7i.q(hi5Var.h.contains(str2));
                    hi5Var.l = str2;
                }
                hi5Var.k = true;
                hi5Var.c(-9223372036854775807L);
                cd1 cd1Var = hi5Var.a;
                o53 o53Var2 = new o53((Object) hi5Var, (byte) 19);
                cd1Var.e = uri;
                cd1Var.f = o53Var2;
                cd1Var.g = yqVar;
                cd1Var.i = new reb(new Handler(ojf.B(), null));
                cd1Var.j = new yy6("SteeringManifestTracker");
                cd1Var.b = true;
                cd1Var.c();
            }
            this.L = ((dj5) this.H.get(0)).b();
            this.e.add(new hb3(this));
            a(this.H, true);
            a(this.I, false);
            a(this.J, false);
            a(this.K, false);
            rb6 rb6Var = new rb6(w18Var.a, w18Var.b, j);
            wza wzaVar = w18Var.d;
            rb6Var.d = wzaVar.c;
            rb6Var.e = wzaVar.d;
            rb6Var.f = j2;
            rb6Var.g = wzaVar.b;
            sb6 sb6Var = new sb6(rb6Var);
            jb3 jb3Var = (jb3) this.d.get(this.L);
            jb3Var.getClass();
            if (z) {
                Uri uri2 = w18Var.d.c;
                HashMap hashMap = jb3Var.b;
                d7i.q(hashMap.containsKey(uri2));
                ib3 ib3Var = (ib3) hashMap.get(uri2);
                ib3Var.getClass();
                ib3Var.d((si5) xi5Var, sb6Var);
            } else {
                jb3Var.e(this.L, false);
            }
            this.c.getClass();
            this.f.C(sb6Var, 4);
        } catch (u18 e) {
            this.x = e;
        }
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
        this.f.K(new sb6(rb6Var), w18Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            dj5 dj5Var = (dj5) list.get(i);
            jb3 jb3Var = new jb3(this, dj5Var, z);
            ugf it = jq5.q(dj5Var.b.values()).iterator();
            while (it.hasNext()) {
                this.d.put((Uri) it.next(), jb3Var);
            }
        }
    }

    public final si5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        jb3 jb3Var = (jb3) hashMap.get(uri);
        if (jb3Var == null) {
            return null;
        }
        si5 b = jb3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            jb3 jb3Var2 = (jb3) hashMap.get(uri);
            jb3Var2.getClass();
            HashMap hashMap2 = jb3Var2.b;
            d7i.q(hashMap2.containsKey(uri));
            ib3 ib3Var = (ib3) hashMap2.get(uri);
            ib3Var.getClass();
            if (!ib3Var.x) {
                d7i.q(hashMap2.containsKey(uri));
                ib3 ib3Var2 = (ib3) hashMap2.get(uri);
                ib3Var2.getClass();
                ib3Var2.x = true;
                si5 b2 = jb3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    jb3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final xp5 c(int i) {
        if (i == 0) {
            return this.H;
        }
        if (i == 1) {
            return this.I;
        }
        if (i == 2) {
            return this.J;
        }
        if (i != 3) {
            return null;
        }
        return this.K;
    }

    public final Uri d(Uri uri) {
        oi5 oi5Var;
        si5 si5Var = this.M;
        if (si5Var == null || !si5Var.v.e || (oi5Var = (oi5) si5Var.t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(oi5Var.b));
        int i = oi5Var.c;
        if (i != -1) {
            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
        }
        return buildUpon.build();
    }

    public final boolean e(long j, Uri uri) {
        jb3 jb3Var = (jb3) this.d.get(uri);
        if (jb3Var != null) {
            return jb3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(dj5 dj5Var, long j) {
        jb3 jb3Var = (jb3) this.d.get(dj5Var.b());
        if (jb3Var == null) {
            return false;
        }
        Iterator it = jb3Var.b.values().iterator();
        boolean z = true;
        while (it.hasNext()) {
            z &= j <= ((ib3) it.next()).r;
        }
        return z;
    }

    public final boolean g(Uri uri) {
        byte b;
        jb3 jb3Var = (jb3) this.d.get(uri);
        if (jb3Var == null) {
            return false;
        }
        HashMap hashMap = jb3Var.b;
        d7i.q(hashMap.containsKey(uri));
        ib3 ib3Var = (ib3) hashMap.get(uri);
        ib3Var.getClass();
        if (ib3Var.e == null) {
            return false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long max = Math.max(30000L, ojf.n0(ib3Var.e.u));
        si5 si5Var = ib3Var.e;
        return si5Var.o || (b = si5Var.d) == 2 || b == 1 || ib3Var.f + max > elapsedRealtime;
    }

    public final void h(Uri uri, boolean z) {
        if (uri.equals(this.L)) {
            return;
        }
        HashMap hashMap = this.d;
        jb3 jb3Var = (jb3) hashMap.get(uri);
        boolean z2 = false;
        if (jb3Var != null ? jb3Var.c : false) {
            si5 si5Var = this.M;
            if (si5Var == null || !si5Var.o) {
                jb3 jb3Var2 = (jb3) hashMap.get(uri);
                jb3Var2.getClass();
                si5 b = jb3Var2.b(uri);
                if (b != null && b.o) {
                    z2 = true;
                }
                if (!z2 && z) {
                    jb3Var2.d(uri, d(uri));
                    this.N = uri;
                    return;
                }
                this.L = uri;
                if (!z2) {
                    jb3Var2.d(uri, d(uri));
                } else {
                    this.M = b;
                    this.r.v(b);
                }
            }
        }
    }

    @Override // ub6
    public final vb6 h2(xb6 xb6Var, long j, long j2, IOException iOException, int i) {
        long min;
        w18 w18Var = (w18) xb6Var;
        rb6 rb6Var = new rb6(w18Var.a, w18Var.b, j);
        wza wzaVar = w18Var.d;
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        sb6 sb6Var = new sb6(rb6Var);
        byte b = w18Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            if (th == null) {
                min = Math.min((i - 1) * 1000, 5000);
                break;
            }
            if ((th instanceof u18) || (th instanceof FileNotFoundException) || (th instanceof xj5) || (th instanceof zb6) || ((th instanceof s63) && ((s63) th).a == 2008)) {
                break;
            }
            th = th.getCause();
        }
        min = -9223372036854775807L;
        boolean z = min == -9223372036854775807L;
        this.f.H(sb6Var, b, iOException, z);
        return z ? yy6.H : new vb6(0, min);
    }

    public final void i(Uri uri) {
        jb3 jb3Var = (jb3) this.d.get(uri);
        if (jb3Var != null) {
            HashMap hashMap = jb3Var.b;
            d7i.q(hashMap.containsKey(uri));
            ib3 ib3Var = (ib3) hashMap.get(uri);
            ib3Var.getClass();
            ib3Var.c.e();
            IOException iOException = ib3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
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
        this.c.getClass();
        this.f.y(sb6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
