// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rd3 implements r17 {
    public final hn2 a;
    public final nz6 b;
    public dmf c;

    public rd3(Context context, lc3 lc3Var) {
        nz6 nz6Var = new nz6(context, (byte) 20);
        dmf dmfVar = new dmf((byte) 17);
        this.b = nz6Var;
        this.c = dmfVar;
        hn2 hn2Var = new hn2(lc3Var, dmfVar);
        this.a = hn2Var;
        if (nz6Var != ((nz6) hn2Var.e)) {
            hn2Var.e = nz6Var;
            ((HashMap) hn2Var.c).clear();
            ((HashMap) hn2Var.d).clear();
        }
    }

    public static r17 e(Class cls, nz6 nz6Var) {
        try {
            return (r17) cls.getConstructor(n83.class).newInstance(nz6Var);
        } catch (Exception e) {
            ou9.i(e);
            return null;
        }
    }

    @Override // r17
    public final r17 a() {
        hn2 hn2Var = this.a;
        synchronized (((lc3) hn2Var.b)) {
        }
        Iterator it = ((HashMap) hn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((r17) it.next()).a();
        }
        return this;
    }

    @Override // r17
    public final r17 b() {
        synchronized (((lc3) this.a.b)) {
        }
        return this;
    }

    @Override // r17
    public final r17 c(dmf dmfVar) {
        this.c = dmfVar;
        hn2 hn2Var = this.a;
        hn2Var.f = dmfVar;
        lc3 lc3Var = (lc3) hn2Var.b;
        synchronized (lc3Var) {
            lc3Var.b = dmfVar;
        }
        Iterator it = ((HashMap) hn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((r17) it.next()).c(dmfVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r17
    public final sh0 d(dv6 dv6Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        pu6 pu6Var;
        String str2;
        uu6 uu6Var;
        dv6 dv6Var2 = dv6Var;
        dv6Var2.b.getClass();
        String scheme = dv6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(dv6Var2.b.b, "application/x-image-uri");
        yu6 yu6Var = dv6Var2.b;
        if (equals) {
            long j2 = yu6Var.h;
            String str3 = ifc.a;
            throw null;
        }
        int M = ifc.M(yu6Var.a, yu6Var.b);
        if (dv6Var2.b.h != -9223372036854775807L) {
            lc3 lc3Var = (lc3) this.a.b;
            synchronized (lc3Var) {
                lc3Var.c = true;
            }
            this.a.F();
        }
        try {
            hn2 hn2Var = this.a;
            HashMap hashMap = (HashMap) hn2Var.d;
            r17 r17Var = (r17) hashMap.get(Integer.valueOf(M));
            if (r17Var == null) {
                r17Var = (r17) hn2Var.s(M).get();
                r17Var.c((dmf) hn2Var.f);
                r17Var.a();
                r17Var.b();
                hashMap.put(Integer.valueOf(M), r17Var);
            }
            wu6 a = dv6Var2.c.a();
            xu6 xu6Var = dv6Var2.c;
            if (xu6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (xu6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (xu6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (xu6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (xu6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            xu6 xu6Var2 = new xu6(a);
            if (xu6Var2.equals(dv6Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                uu6 uu6Var2 = new uu6();
                List list = Collections.EMPTY_LIST;
                iq5 iq5Var = kq5.b;
                kq5 kq5Var = bc9.e;
                zu6 zu6Var = zu6.d;
                ru6 a2 = dv6Var2.e.a();
                String str4 = dv6Var2.a;
                lv6 lv6Var = dv6Var2.d;
                dv6Var2.c.a();
                zu6 zu6Var2 = dv6Var2.f;
                yu6 yu6Var2 = dv6Var2.b;
                if (yu6Var2 != null) {
                    String str5 = yu6Var2.f;
                    String str6 = yu6Var2.b;
                    Uri uri3 = yu6Var2.a;
                    list = yu6Var2.e;
                    kq5Var = yu6Var2.g;
                    uri = null;
                    vu6 vu6Var = yu6Var2.c;
                    if (vu6Var != null) {
                        i = 0;
                        uu6 uu6Var3 = new uu6();
                        z = true;
                        uu6Var3.a = vu6Var.a;
                        uu6Var3.b = vu6Var.b;
                        uu6Var3.c = vu6Var.c;
                        uu6Var3.d = vu6Var.d;
                        uu6Var3.e = vu6Var.e;
                        uu6Var3.f = vu6Var.f;
                        uu6Var3.g = vu6Var.g;
                        uu6Var3.h = vu6Var.h;
                        uu6Var = uu6Var3;
                    } else {
                        z = true;
                        i = 0;
                        uu6Var = new uu6();
                    }
                    pu6 pu6Var2 = yu6Var2.d;
                    j = yu6Var2.h;
                    uu6Var2 = uu6Var;
                    pu6Var = pu6Var2;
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
                    pu6Var = null;
                    str2 = null;
                }
                List list2 = list;
                kq5 kq5Var2 = kq5Var;
                wu6 a3 = xu6Var2.a();
                kze.p((uu6Var2.b == null || uu6Var2.a != null) ? z : i);
                yu6 yu6Var3 = uri2 != null ? new yu6(uri2, str, uu6Var2.a != null ? new vu6(uu6Var2) : uri, pu6Var, list2, str2, kq5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                tu6 tu6Var = new tu6(a2);
                xu6 xu6Var3 = new xu6(a3);
                if (lv6Var == null) {
                    lv6Var = lv6.M;
                }
                dv6Var2 = new dv6(str7, tu6Var, yu6Var3, xu6Var3, lv6Var, zu6Var2);
            }
            sh0 d = r17Var.d(dv6Var2);
            kq5 kq5Var3 = dv6Var2.b.g;
            if (!kq5Var3.isEmpty()) {
                sh0[] sh0VarArr = new sh0[kq5Var3.size() + 1];
                sh0VarArr[i] = d;
                for (int i2 = i; i2 < kq5Var3.size(); i2++) {
                    mp4 mp4Var = new mp4();
                    mp4Var.s = hi7.n(((cv6) kq5Var3.get(i2)).b);
                    mp4Var.d = ((cv6) kq5Var3.get(i2)).c;
                    mp4Var.e = ((cv6) kq5Var3.get(i2)).d;
                    mp4Var.f = ((cv6) kq5Var3.get(i2)).e;
                    mp4Var.b = ((cv6) kq5Var3.get(i2)).f;
                    mp4Var.a = ((cv6) kq5Var3.get(i2)).g;
                    np4 np4Var = new np4(mp4Var);
                    t82 t82Var = new t82((Object) this, (Object) np4Var, (byte) 22);
                    nz6 nz6Var = this.b;
                    ez7 ez7Var = new ez7(t82Var, (byte) 24);
                    oz6 oz6Var = new oz6();
                    iaf iafVar = new iaf((byte) 17);
                    if (this.c.j(np4Var)) {
                        mp4 a4 = np4Var.a();
                        a4.s = hi7.n("application/x-media3-cues");
                        a4.k = np4Var.t;
                        a4.T = this.c.y(np4Var);
                        np4Var = new np4(a4);
                    }
                    np4 np4Var2 = np4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((cv6) kq5Var3.get(i2)).a.toString();
                    ru6 ru6Var = new ru6();
                    uu6 uu6Var4 = new uu6();
                    List list3 = Collections.EMPTY_LIST;
                    iq5 iq5Var2 = kq5.b;
                    bc9 bc9Var = bc9.e;
                    wu6 wu6Var = new wu6();
                    zu6 zu6Var3 = zu6.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    kze.p((uu6Var4.b == null || uu6Var4.a != null) ? z : i);
                    dv6 dv6Var3 = new dv6("", new tu6(ru6Var), parse != null ? new yu6(parse, null, uu6Var4.a != null ? new vu6(uu6Var4) : uri, null, list3, null, bc9Var, -9223372036854775807L) : uri, new xu6(wu6Var), lv6.M, zu6Var3);
                    dv6Var3.b.getClass();
                    sh0VarArr[i3] = new ty8(dv6Var3, nz6Var, ez7Var, oz6Var.F(dv6Var3), iafVar, TLObject.FLAG_20, np4Var2);
                }
                d = new g57(sh0VarArr);
            }
            tu6 tu6Var2 = dv6Var2.e;
            if (tu6Var2.b != 0 || tu6Var2.d != Long.MIN_VALUE || tu6Var2.f) {
                ry ryVar = new ry(d);
                tu6 tu6Var3 = dv6Var2.e;
                kze.p(!ryVar.b);
                ryVar.d = tu6Var3.a();
                kze.p(!ryVar.b);
                ryVar.b = z;
                d = new vk2(ryVar);
            }
            dv6Var2.b.getClass();
            if (dv6Var2.b.d == null) {
                return d;
            }
            rid.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            ou9.i(e);
            return null;
        }
    }
}
