// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oe3 implements i47 {
    public final vn2 a;
    public final e27 b;
    public grf c;

    public oe3(Context context, id3 id3Var) {
        e27 e27Var = new e27(context, (byte) 19);
        grf grfVar = new grf((byte) 17);
        this.b = e27Var;
        this.c = grfVar;
        vn2 vn2Var = new vn2(id3Var, grfVar);
        this.a = vn2Var;
        if (e27Var != ((e27) vn2Var.e)) {
            vn2Var.e = e27Var;
            ((HashMap) vn2Var.c).clear();
            ((HashMap) vn2Var.d).clear();
        }
    }

    public static i47 e(Class cls, e27 e27Var) {
        try {
            return (i47) cls.getConstructor(j93.class).newInstance(e27Var);
        } catch (Exception e) {
            dma.k(e);
            return null;
        }
    }

    @Override // i47
    public final i47 a() {
        vn2 vn2Var = this.a;
        synchronized (((id3) vn2Var.b)) {
        }
        Iterator it = ((HashMap) vn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((i47) it.next()).a();
        }
        return this;
    }

    @Override // i47
    public final i47 b() {
        synchronized (((id3) this.a.b)) {
        }
        return this;
    }

    @Override // i47
    public final i47 c(grf grfVar) {
        this.c = grfVar;
        vn2 vn2Var = this.a;
        vn2Var.f = grfVar;
        id3 id3Var = (id3) vn2Var.b;
        synchronized (id3Var) {
            id3Var.b = grfVar;
        }
        Iterator it = ((HashMap) vn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((i47) it.next()).c(grfVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i47
    public final uh0 d(tx6 tx6Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        fx6 fx6Var;
        String str2;
        kx6 kx6Var;
        tx6 tx6Var2 = tx6Var;
        tx6Var2.b.getClass();
        String scheme = tx6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(tx6Var2.b.b, "application/x-image-uri");
        ox6 ox6Var = tx6Var2.b;
        if (equals) {
            long j2 = ox6Var.h;
            String str3 = dkc.a;
            throw null;
        }
        int M = dkc.M(ox6Var.a, ox6Var.b);
        if (tx6Var2.b.h != -9223372036854775807L) {
            id3 id3Var = (id3) this.a.b;
            synchronized (id3Var) {
                id3Var.c = true;
            }
            this.a.F();
        }
        try {
            vn2 vn2Var = this.a;
            HashMap hashMap = (HashMap) vn2Var.d;
            i47 i47Var = (i47) hashMap.get(Integer.valueOf(M));
            if (i47Var == null) {
                i47Var = (i47) vn2Var.t(M).get();
                i47Var.c((grf) vn2Var.f);
                i47Var.a();
                i47Var.b();
                hashMap.put(Integer.valueOf(M), i47Var);
            }
            mx6 a = tx6Var2.c.a();
            nx6 nx6Var = tx6Var2.c;
            if (nx6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (nx6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (nx6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (nx6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (nx6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            nx6 nx6Var2 = new nx6(a);
            if (nx6Var2.equals(tx6Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                kx6 kx6Var2 = new kx6();
                List list = Collections.EMPTY_LIST;
                ws5 ws5Var = ys5.b;
                ys5 ys5Var = ig9.e;
                px6 px6Var = px6.d;
                hx6 a2 = tx6Var2.e.a();
                String str4 = tx6Var2.a;
                by6 by6Var = tx6Var2.d;
                tx6Var2.c.a();
                px6 px6Var2 = tx6Var2.f;
                ox6 ox6Var2 = tx6Var2.b;
                if (ox6Var2 != null) {
                    String str5 = ox6Var2.f;
                    String str6 = ox6Var2.b;
                    Uri uri3 = ox6Var2.a;
                    list = ox6Var2.e;
                    ys5Var = ox6Var2.g;
                    uri = null;
                    lx6 lx6Var = ox6Var2.c;
                    if (lx6Var != null) {
                        i = 0;
                        kx6 kx6Var3 = new kx6();
                        z = true;
                        kx6Var3.a = lx6Var.a;
                        kx6Var3.b = lx6Var.b;
                        kx6Var3.c = lx6Var.c;
                        kx6Var3.d = lx6Var.d;
                        kx6Var3.e = lx6Var.e;
                        kx6Var3.f = lx6Var.f;
                        kx6Var3.g = lx6Var.g;
                        kx6Var3.h = lx6Var.h;
                        kx6Var = kx6Var3;
                    } else {
                        z = true;
                        i = 0;
                        kx6Var = new kx6();
                    }
                    fx6 fx6Var2 = ox6Var2.d;
                    j = ox6Var2.h;
                    kx6Var2 = kx6Var;
                    fx6Var = fx6Var2;
                    str = str6;
                    uri2 = uri3;
                    str2 = str5;
                } else {
                    uri = null;
                    z = true;
                    i = 0;
                    j = -9223372036854775807L;
                    uri2 = null;
                    str = null;
                    fx6Var = null;
                    str2 = null;
                }
                List list2 = list;
                ys5 ys5Var2 = ys5Var;
                mx6 a3 = nx6Var2.a();
                u4f.p((kx6Var2.b == null || kx6Var2.a != null) ? z : i);
                ox6 ox6Var3 = uri2 != null ? new ox6(uri2, str, kx6Var2.a != null ? new lx6(kx6Var2) : uri, fx6Var, list2, str2, ys5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                jx6 jx6Var = new jx6(a2);
                nx6 nx6Var3 = new nx6(a3);
                if (by6Var == null) {
                    by6Var = by6.M;
                }
                tx6Var2 = new tx6(str7, jx6Var, ox6Var3, nx6Var3, by6Var, px6Var2);
            }
            uh0 d = i47Var.d(tx6Var2);
            ys5 ys5Var3 = tx6Var2.b.g;
            if (!ys5Var3.isEmpty()) {
                uh0[] uh0VarArr = new uh0[ys5Var3.size() + 1];
                uh0VarArr[i] = d;
                for (int i2 = i; i2 < ys5Var3.size(); i2++) {
                    nr4 nr4Var = new nr4();
                    nr4Var.s = al7.n(((sx6) ys5Var3.get(i2)).b);
                    nr4Var.d = ((sx6) ys5Var3.get(i2)).c;
                    nr4Var.e = ((sx6) ys5Var3.get(i2)).d;
                    nr4Var.f = ((sx6) ys5Var3.get(i2)).e;
                    nr4Var.b = ((sx6) ys5Var3.get(i2)).f;
                    nr4Var.a = ((sx6) ys5Var3.get(i2)).g;
                    or4 or4Var = new or4(nr4Var);
                    j92 j92Var = new j92((Object) this, (Object) or4Var, (byte) 22);
                    e27 e27Var = this.b;
                    z58 z58Var = new z58(j92Var, (byte) 21);
                    f27 f27Var = new f27();
                    lff lffVar = new lff((byte) 17);
                    if (this.c.j(or4Var)) {
                        nr4 a4 = or4Var.a();
                        a4.s = al7.n("application/x-media3-cues");
                        a4.k = or4Var.t;
                        a4.T = this.c.y(or4Var);
                        or4Var = new or4(a4);
                    }
                    or4 or4Var2 = or4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((sx6) ys5Var3.get(i2)).a.toString();
                    hx6 hx6Var = new hx6();
                    kx6 kx6Var4 = new kx6();
                    List list3 = Collections.EMPTY_LIST;
                    ws5 ws5Var2 = ys5.b;
                    ig9 ig9Var = ig9.e;
                    mx6 mx6Var = new mx6();
                    px6 px6Var3 = px6.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    u4f.p((kx6Var4.b == null || kx6Var4.a != null) ? z : i);
                    tx6 tx6Var3 = new tx6("", new jx6(hx6Var), parse != null ? new ox6(parse, null, kx6Var4.a != null ? new lx6(kx6Var4) : uri, null, list3, null, ig9Var, -9223372036854775807L) : uri, new nx6(mx6Var), by6.M, px6Var3);
                    tx6Var3.b.getClass();
                    uh0VarArr[i3] = new e39(tx6Var3, e27Var, z58Var, f27Var.H(tx6Var3), lffVar, TLObject.FLAG_20, or4Var2);
                }
                d = new x77(uh0VarArr);
            }
            jx6 jx6Var2 = tx6Var2.e;
            if (jx6Var2.b != 0 || jx6Var2.d != Long.MIN_VALUE || jx6Var2.f) {
                jy jyVar = new jy(d);
                jx6 jx6Var3 = tx6Var2.e;
                u4f.p(!jyVar.b);
                jyVar.d = jx6Var3.a();
                u4f.p(!jyVar.b);
                jyVar.b = z;
                d = new il2(jyVar);
            }
            tx6Var2.b.getClass();
            if (tx6Var2.b.d == null) {
                return d;
            }
            vnd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            dma.k(e);
            return null;
        }
    }
}
