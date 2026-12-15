// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ff3 implements z57 {
    public final mo2 a;
    public final v37 b;
    public wtf c;

    public ff3(Context context, zd3 zd3Var) {
        v37 v37Var = new v37(context, (byte) 19);
        wtf wtfVar = new wtf((byte) 17);
        this.b = v37Var;
        this.c = wtfVar;
        mo2 mo2Var = new mo2(zd3Var, wtfVar);
        this.a = mo2Var;
        if (v37Var != ((v37) mo2Var.e)) {
            mo2Var.e = v37Var;
            ((HashMap) mo2Var.c).clear();
            ((HashMap) mo2Var.d).clear();
        }
    }

    public static z57 e(Class cls, v37 v37Var) {
        try {
            return (z57) cls.getConstructor(aa3.class).newInstance(v37Var);
        } catch (Exception e) {
            kja.l(e);
            return null;
        }
    }

    @Override // z57
    public final z57 a() {
        mo2 mo2Var = this.a;
        synchronized (((zd3) mo2Var.b)) {
        }
        Iterator it = ((HashMap) mo2Var.d).values().iterator();
        while (it.hasNext()) {
            ((z57) it.next()).a();
        }
        return this;
    }

    @Override // z57
    public final z57 b() {
        synchronized (((zd3) this.a.b)) {
        }
        return this;
    }

    @Override // z57
    public final z57 c(wtf wtfVar) {
        this.c = wtfVar;
        mo2 mo2Var = this.a;
        mo2Var.f = wtfVar;
        zd3 zd3Var = (zd3) mo2Var.b;
        synchronized (zd3Var) {
            zd3Var.b = wtfVar;
        }
        Iterator it = ((HashMap) mo2Var.d).values().iterator();
        while (it.hasNext()) {
            ((z57) it.next()).c(wtfVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // z57
    public final bi0 d(lz6 lz6Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        xy6 xy6Var;
        String str2;
        cz6 cz6Var;
        lz6 lz6Var2 = lz6Var;
        lz6Var2.b.getClass();
        String scheme = lz6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(lz6Var2.b.b, "application/x-image-uri");
        gz6 gz6Var = lz6Var2.b;
        if (equals) {
            long j2 = gz6Var.h;
            String str3 = pmc.a;
            throw null;
        }
        int M = pmc.M(gz6Var.a, gz6Var.b);
        if (lz6Var2.b.h != -9223372036854775807L) {
            zd3 zd3Var = (zd3) this.a.b;
            synchronized (zd3Var) {
                zd3Var.c = true;
            }
            this.a.G();
        }
        try {
            mo2 mo2Var = this.a;
            HashMap hashMap = (HashMap) mo2Var.d;
            z57 z57Var = (z57) hashMap.get(Integer.valueOf(M));
            if (z57Var == null) {
                z57Var = (z57) mo2Var.s(M).get();
                z57Var.c((wtf) mo2Var.f);
                z57Var.a();
                z57Var.b();
                hashMap.put(Integer.valueOf(M), z57Var);
            }
            ez6 a = lz6Var2.c.a();
            fz6 fz6Var = lz6Var2.c;
            if (fz6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (fz6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (fz6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (fz6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (fz6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            fz6 fz6Var2 = new fz6(a);
            if (fz6Var2.equals(lz6Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                cz6 cz6Var2 = new cz6();
                List list = Collections.EMPTY_LIST;
                xu5 xu5Var = zu5.b;
                zu5 zu5Var = ji9.e;
                hz6 hz6Var = hz6.d;
                zy6 a2 = lz6Var2.e.a();
                String str4 = lz6Var2.a;
                tz6 tz6Var = lz6Var2.d;
                lz6Var2.c.a();
                hz6 hz6Var2 = lz6Var2.f;
                gz6 gz6Var2 = lz6Var2.b;
                if (gz6Var2 != null) {
                    String str5 = gz6Var2.f;
                    String str6 = gz6Var2.b;
                    Uri uri3 = gz6Var2.a;
                    list = gz6Var2.e;
                    zu5Var = gz6Var2.g;
                    uri = null;
                    dz6 dz6Var = gz6Var2.c;
                    if (dz6Var != null) {
                        i = 0;
                        cz6 cz6Var3 = new cz6();
                        z = true;
                        cz6Var3.a = dz6Var.a;
                        cz6Var3.b = dz6Var.b;
                        cz6Var3.c = dz6Var.c;
                        cz6Var3.d = dz6Var.d;
                        cz6Var3.e = dz6Var.e;
                        cz6Var3.f = dz6Var.f;
                        cz6Var3.g = dz6Var.g;
                        cz6Var3.h = dz6Var.h;
                        cz6Var = cz6Var3;
                    } else {
                        z = true;
                        i = 0;
                        cz6Var = new cz6();
                    }
                    xy6 xy6Var2 = gz6Var2.d;
                    j = gz6Var2.h;
                    cz6Var2 = cz6Var;
                    xy6Var = xy6Var2;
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
                    xy6Var = null;
                    str2 = null;
                }
                List list2 = list;
                zu5 zu5Var2 = zu5Var;
                ez6 a3 = fz6Var2.a();
                m7f.p((cz6Var2.b == null || cz6Var2.a != null) ? z : i);
                gz6 gz6Var3 = uri2 != null ? new gz6(uri2, str, cz6Var2.a != null ? new dz6(cz6Var2) : uri, xy6Var, list2, str2, zu5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                bz6 bz6Var = new bz6(a2);
                fz6 fz6Var3 = new fz6(a3);
                if (tz6Var == null) {
                    tz6Var = tz6.M;
                }
                lz6Var2 = new lz6(str7, bz6Var, gz6Var3, fz6Var3, tz6Var, hz6Var2);
            }
            bi0 d = z57Var.d(lz6Var2);
            zu5 zu5Var3 = lz6Var2.b.g;
            if (!zu5Var3.isEmpty()) {
                bi0[] bi0VarArr = new bi0[zu5Var3.size() + 1];
                bi0VarArr[i] = d;
                for (int i2 = i; i2 < zu5Var3.size(); i2++) {
                    hs4 hs4Var = new hs4();
                    hs4Var.s = um7.n(((kz6) zu5Var3.get(i2)).b);
                    hs4Var.d = ((kz6) zu5Var3.get(i2)).c;
                    hs4Var.e = ((kz6) zu5Var3.get(i2)).d;
                    hs4Var.f = ((kz6) zu5Var3.get(i2)).e;
                    hs4Var.b = ((kz6) zu5Var3.get(i2)).f;
                    hs4Var.a = ((kz6) zu5Var3.get(i2)).g;
                    is4 is4Var = new is4(hs4Var);
                    l92 l92Var = new l92((Object) this, (Object) is4Var, (byte) 22);
                    v37 v37Var = this.b;
                    y78 y78Var = new y78(l92Var, (byte) 21);
                    w37 w37Var = new w37();
                    aif aifVar = new aif((byte) 17);
                    if (this.c.g(is4Var)) {
                        hs4 a4 = is4Var.a();
                        a4.s = um7.n("application/x-media3-cues");
                        a4.k = is4Var.t;
                        a4.T = this.c.y(is4Var);
                        is4Var = new is4(a4);
                    }
                    is4 is4Var2 = is4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((kz6) zu5Var3.get(i2)).a.toString();
                    zy6 zy6Var = new zy6();
                    cz6 cz6Var4 = new cz6();
                    List list3 = Collections.EMPTY_LIST;
                    xu5 xu5Var2 = zu5.b;
                    ji9 ji9Var = ji9.e;
                    ez6 ez6Var = new ez6();
                    hz6 hz6Var3 = hz6.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    m7f.p((cz6Var4.b == null || cz6Var4.a != null) ? z : i);
                    lz6 lz6Var3 = new lz6("", new bz6(zy6Var), parse != null ? new gz6(parse, null, cz6Var4.a != null ? new dz6(cz6Var4) : uri, null, list3, null, ji9Var, -9223372036854775807L) : uri, new fz6(ez6Var), tz6.M, hz6Var3);
                    lz6Var3.b.getClass();
                    bi0VarArr[i3] = new k59(lz6Var3, v37Var, y78Var, w37Var.G(lz6Var3), aifVar, TLObject.FLAG_20, is4Var2);
                }
                d = new o97(bi0VarArr);
            }
            bz6 bz6Var2 = lz6Var2.e;
            if (bz6Var2.b != 0 || bz6Var2.d != Long.MIN_VALUE || bz6Var2.f) {
                oy oyVar = new oy(d);
                bz6 bz6Var3 = lz6Var2.e;
                m7f.p(!oyVar.b);
                oyVar.d = bz6Var3.a();
                m7f.p(!oyVar.b);
                oyVar.b = z;
                d = new yl2(oyVar);
            }
            lz6Var2.b.getClass();
            if (lz6Var2.b.d == null) {
                return d;
            }
            lqd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            kja.l(e);
            return null;
        }
    }
}
