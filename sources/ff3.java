// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ff3 implements y57 {
    public final mo2 a;
    public final u37 b;
    public utf c;

    public ff3(Context context, zd3 zd3Var) {
        u37 u37Var = new u37(context, (byte) 19);
        utf utfVar = new utf((byte) 17);
        this.b = u37Var;
        this.c = utfVar;
        mo2 mo2Var = new mo2(zd3Var, utfVar);
        this.a = mo2Var;
        if (u37Var != ((u37) mo2Var.e)) {
            mo2Var.e = u37Var;
            ((HashMap) mo2Var.c).clear();
            ((HashMap) mo2Var.d).clear();
        }
    }

    public static y57 e(Class cls, u37 u37Var) {
        try {
            return (y57) cls.getConstructor(aa3.class).newInstance(u37Var);
        } catch (Exception e) {
            jja.l(e);
            return null;
        }
    }

    @Override // y57
    public final y57 a() {
        mo2 mo2Var = this.a;
        synchronized (((zd3) mo2Var.b)) {
        }
        Iterator it = ((HashMap) mo2Var.d).values().iterator();
        while (it.hasNext()) {
            ((y57) it.next()).a();
        }
        return this;
    }

    @Override // y57
    public final y57 b() {
        synchronized (((zd3) this.a.b)) {
        }
        return this;
    }

    @Override // y57
    public final y57 c(utf utfVar) {
        this.c = utfVar;
        mo2 mo2Var = this.a;
        mo2Var.f = utfVar;
        zd3 zd3Var = (zd3) mo2Var.b;
        synchronized (zd3Var) {
            zd3Var.b = utfVar;
        }
        Iterator it = ((HashMap) mo2Var.d).values().iterator();
        while (it.hasNext()) {
            ((y57) it.next()).c(utfVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y57
    public final bi0 d(kz6 kz6Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        wy6 wy6Var;
        String str2;
        bz6 bz6Var;
        kz6 kz6Var2 = kz6Var;
        kz6Var2.b.getClass();
        String scheme = kz6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(kz6Var2.b.b, "application/x-image-uri");
        fz6 fz6Var = kz6Var2.b;
        if (equals) {
            long j2 = fz6Var.h;
            String str3 = nmc.a;
            throw null;
        }
        int M = nmc.M(fz6Var.a, fz6Var.b);
        if (kz6Var2.b.h != -9223372036854775807L) {
            zd3 zd3Var = (zd3) this.a.b;
            synchronized (zd3Var) {
                zd3Var.c = true;
            }
            this.a.G();
        }
        try {
            mo2 mo2Var = this.a;
            HashMap hashMap = (HashMap) mo2Var.d;
            y57 y57Var = (y57) hashMap.get(Integer.valueOf(M));
            if (y57Var == null) {
                y57Var = (y57) mo2Var.s(M).get();
                y57Var.c((utf) mo2Var.f);
                y57Var.a();
                y57Var.b();
                hashMap.put(Integer.valueOf(M), y57Var);
            }
            dz6 a = kz6Var2.c.a();
            ez6 ez6Var = kz6Var2.c;
            if (ez6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (ez6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (ez6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (ez6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (ez6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            ez6 ez6Var2 = new ez6(a);
            if (ez6Var2.equals(kz6Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                bz6 bz6Var2 = new bz6();
                List list = Collections.EMPTY_LIST;
                wu5 wu5Var = yu5.b;
                yu5 yu5Var = ii9.e;
                gz6 gz6Var = gz6.d;
                yy6 a2 = kz6Var2.e.a();
                String str4 = kz6Var2.a;
                sz6 sz6Var = kz6Var2.d;
                kz6Var2.c.a();
                gz6 gz6Var2 = kz6Var2.f;
                fz6 fz6Var2 = kz6Var2.b;
                if (fz6Var2 != null) {
                    String str5 = fz6Var2.f;
                    String str6 = fz6Var2.b;
                    Uri uri3 = fz6Var2.a;
                    list = fz6Var2.e;
                    yu5Var = fz6Var2.g;
                    uri = null;
                    cz6 cz6Var = fz6Var2.c;
                    if (cz6Var != null) {
                        i = 0;
                        bz6 bz6Var3 = new bz6();
                        z = true;
                        bz6Var3.a = cz6Var.a;
                        bz6Var3.b = cz6Var.b;
                        bz6Var3.c = cz6Var.c;
                        bz6Var3.d = cz6Var.d;
                        bz6Var3.e = cz6Var.e;
                        bz6Var3.f = cz6Var.f;
                        bz6Var3.g = cz6Var.g;
                        bz6Var3.h = cz6Var.h;
                        bz6Var = bz6Var3;
                    } else {
                        z = true;
                        i = 0;
                        bz6Var = new bz6();
                    }
                    wy6 wy6Var2 = fz6Var2.d;
                    j = fz6Var2.h;
                    bz6Var2 = bz6Var;
                    wy6Var = wy6Var2;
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
                    wy6Var = null;
                    str2 = null;
                }
                List list2 = list;
                yu5 yu5Var2 = yu5Var;
                dz6 a3 = ez6Var2.a();
                k7f.p((bz6Var2.b == null || bz6Var2.a != null) ? z : i);
                fz6 fz6Var3 = uri2 != null ? new fz6(uri2, str, bz6Var2.a != null ? new cz6(bz6Var2) : uri, wy6Var, list2, str2, yu5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                az6 az6Var = new az6(a2);
                ez6 ez6Var3 = new ez6(a3);
                if (sz6Var == null) {
                    sz6Var = sz6.M;
                }
                kz6Var2 = new kz6(str7, az6Var, fz6Var3, ez6Var3, sz6Var, gz6Var2);
            }
            bi0 d = y57Var.d(kz6Var2);
            yu5 yu5Var3 = kz6Var2.b.g;
            if (!yu5Var3.isEmpty()) {
                bi0[] bi0VarArr = new bi0[yu5Var3.size() + 1];
                bi0VarArr[i] = d;
                for (int i2 = i; i2 < yu5Var3.size(); i2++) {
                    gs4 gs4Var = new gs4();
                    gs4Var.s = tm7.n(((jz6) yu5Var3.get(i2)).b);
                    gs4Var.d = ((jz6) yu5Var3.get(i2)).c;
                    gs4Var.e = ((jz6) yu5Var3.get(i2)).d;
                    gs4Var.f = ((jz6) yu5Var3.get(i2)).e;
                    gs4Var.b = ((jz6) yu5Var3.get(i2)).f;
                    gs4Var.a = ((jz6) yu5Var3.get(i2)).g;
                    hs4 hs4Var = new hs4(gs4Var);
                    l92 l92Var = new l92((Object) this, (Object) hs4Var, (byte) 22);
                    u37 u37Var = this.b;
                    x78 x78Var = new x78(l92Var, (byte) 21);
                    v37 v37Var = new v37();
                    yhf yhfVar = new yhf((byte) 17);
                    if (this.c.g(hs4Var)) {
                        gs4 a4 = hs4Var.a();
                        a4.s = tm7.n("application/x-media3-cues");
                        a4.k = hs4Var.t;
                        a4.T = this.c.y(hs4Var);
                        hs4Var = new hs4(a4);
                    }
                    hs4 hs4Var2 = hs4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((jz6) yu5Var3.get(i2)).a.toString();
                    yy6 yy6Var = new yy6();
                    bz6 bz6Var4 = new bz6();
                    List list3 = Collections.EMPTY_LIST;
                    wu5 wu5Var2 = yu5.b;
                    ii9 ii9Var = ii9.e;
                    dz6 dz6Var = new dz6();
                    gz6 gz6Var3 = gz6.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    k7f.p((bz6Var4.b == null || bz6Var4.a != null) ? z : i);
                    kz6 kz6Var3 = new kz6("", new az6(yy6Var), parse != null ? new fz6(parse, null, bz6Var4.a != null ? new cz6(bz6Var4) : uri, null, list3, null, ii9Var, -9223372036854775807L) : uri, new ez6(dz6Var), sz6.M, gz6Var3);
                    kz6Var3.b.getClass();
                    bi0VarArr[i3] = new j59(kz6Var3, u37Var, x78Var, v37Var.G(kz6Var3), yhfVar, TLObject.FLAG_20, hs4Var2);
                }
                d = new n97(bi0VarArr);
            }
            az6 az6Var2 = kz6Var2.e;
            if (az6Var2.b != 0 || az6Var2.d != Long.MIN_VALUE || az6Var2.f) {
                oy oyVar = new oy(d);
                az6 az6Var3 = kz6Var2.e;
                k7f.p(!oyVar.b);
                oyVar.d = az6Var3.a();
                k7f.p(!oyVar.b);
                oyVar.b = z;
                d = new yl2(oyVar);
            }
            kz6Var2.b.getClass();
            if (kz6Var2.b.d == null) {
                return d;
            }
            jqd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            jja.l(e);
            return null;
        }
    }
}
