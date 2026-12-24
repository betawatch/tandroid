// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class bf3 implements e77 {
    public final ko2 a;
    public final vj2 b;
    public gxf c;

    public bf3(Context context, td3 td3Var) {
        vj2 vj2Var = new vj2(context);
        gxf gxfVar = new gxf((byte) 17);
        this.b = vj2Var;
        this.c = gxfVar;
        ko2 ko2Var = new ko2(td3Var, gxfVar);
        this.a = ko2Var;
        if (vj2Var != ((vj2) ko2Var.e)) {
            ko2Var.e = vj2Var;
            ((HashMap) ko2Var.c).clear();
            ((HashMap) ko2Var.d).clear();
        }
    }

    public static e77 e(Class cls, vj2 vj2Var) {
        try {
            return (e77) cls.getConstructor(v93.class).newInstance(vj2Var);
        } catch (Exception e) {
            ila.m(e);
            return null;
        }
    }

    @Override // e77
    public final e77 a() {
        ko2 ko2Var = this.a;
        synchronized (((td3) ko2Var.b)) {
        }
        Iterator it = ((HashMap) ko2Var.d).values().iterator();
        while (it.hasNext()) {
            ((e77) it.next()).a();
        }
        return this;
    }

    @Override // e77
    public final e77 b() {
        synchronized (((td3) this.a.b)) {
        }
        return this;
    }

    @Override // e77
    public final e77 c(gxf gxfVar) {
        this.c = gxfVar;
        ko2 ko2Var = this.a;
        ko2Var.f = gxfVar;
        td3 td3Var = (td3) ko2Var.b;
        synchronized (td3Var) {
            td3Var.b = gxfVar;
        }
        Iterator it = ((HashMap) ko2Var.d).values().iterator();
        while (it.hasNext()) {
            ((e77) it.next()).c(gxfVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e77
    public final bi0 d(p07 p07Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        b07 b07Var;
        String str2;
        g07 g07Var;
        p07 p07Var2 = p07Var;
        p07Var2.b.getClass();
        String scheme = p07Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(p07Var2.b.b, "application/x-image-uri");
        k07 k07Var = p07Var2.b;
        if (equals) {
            long j2 = k07Var.h;
            String str3 = spc.a;
            throw null;
        }
        int M = spc.M(k07Var.a, k07Var.b);
        if (p07Var2.b.h != -9223372036854775807L) {
            td3 td3Var = (td3) this.a.b;
            synchronized (td3Var) {
                td3Var.c = true;
            }
            this.a.E();
        }
        try {
            ko2 ko2Var = this.a;
            HashMap hashMap = (HashMap) ko2Var.d;
            e77 e77Var = (e77) hashMap.get(Integer.valueOf(M));
            if (e77Var == null) {
                e77Var = (e77) ko2Var.s(M).get();
                e77Var.c((gxf) ko2Var.f);
                e77Var.a();
                e77Var.b();
                hashMap.put(Integer.valueOf(M), e77Var);
            }
            i07 a = p07Var2.c.a();
            j07 j07Var = p07Var2.c;
            if (j07Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (j07Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (j07Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (j07Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (j07Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            j07 j07Var2 = new j07(a);
            if (j07Var2.equals(p07Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                g07 g07Var2 = new g07();
                List list = Collections.EMPTY_LIST;
                jv5 jv5Var = lv5.b;
                lv5 lv5Var = gk9.e;
                l07 l07Var = l07.d;
                d07 a2 = p07Var2.e.a();
                String str4 = p07Var2.a;
                x07 x07Var = p07Var2.d;
                p07Var2.c.a();
                l07 l07Var2 = p07Var2.f;
                k07 k07Var2 = p07Var2.b;
                if (k07Var2 != null) {
                    String str5 = k07Var2.f;
                    String str6 = k07Var2.b;
                    Uri uri3 = k07Var2.a;
                    list = k07Var2.e;
                    lv5Var = k07Var2.g;
                    uri = null;
                    h07 h07Var = k07Var2.c;
                    if (h07Var != null) {
                        i = 0;
                        g07 g07Var3 = new g07();
                        z = true;
                        g07Var3.a = h07Var.a;
                        g07Var3.b = h07Var.b;
                        g07Var3.c = h07Var.c;
                        g07Var3.d = h07Var.d;
                        g07Var3.e = h07Var.e;
                        g07Var3.f = h07Var.f;
                        g07Var3.g = h07Var.g;
                        g07Var3.h = h07Var.h;
                        g07Var = g07Var3;
                    } else {
                        z = true;
                        i = 0;
                        g07Var = new g07();
                    }
                    b07 b07Var2 = k07Var2.d;
                    j = k07Var2.h;
                    g07Var2 = g07Var;
                    b07Var = b07Var2;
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
                    b07Var = null;
                    str2 = null;
                }
                List list2 = list;
                lv5 lv5Var2 = lv5Var;
                i07 a3 = j07Var2.a();
                vaf.p((g07Var2.b == null || g07Var2.a != null) ? z : i);
                k07 k07Var3 = uri2 != null ? new k07(uri2, str, g07Var2.a != null ? new h07(g07Var2) : uri, b07Var, list2, str2, lv5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                f07 f07Var = new f07(a2);
                j07 j07Var3 = new j07(a3);
                if (x07Var == null) {
                    x07Var = x07.M;
                }
                p07Var2 = new p07(str7, f07Var, k07Var3, j07Var3, x07Var, l07Var2);
            }
            bi0 d = e77Var.d(p07Var2);
            lv5 lv5Var3 = p07Var2.b.g;
            if (!lv5Var3.isEmpty()) {
                bi0[] bi0VarArr = new bi0[lv5Var3.size() + 1];
                bi0VarArr[i] = d;
                for (int i2 = i; i2 < lv5Var3.size(); i2++) {
                    hs4 hs4Var = new hs4();
                    hs4Var.s = yn7.n(((o07) lv5Var3.get(i2)).b);
                    hs4Var.d = ((o07) lv5Var3.get(i2)).c;
                    hs4Var.e = ((o07) lv5Var3.get(i2)).d;
                    hs4Var.f = ((o07) lv5Var3.get(i2)).e;
                    hs4Var.b = ((o07) lv5Var3.get(i2)).f;
                    hs4Var.a = ((o07) lv5Var3.get(i2)).g;
                    is4 is4Var = new is4(hs4Var);
                    g92 g92Var = new g92((Object) this, (Object) is4Var, (byte) 22);
                    vj2 vj2Var = this.b;
                    e78 e78Var = new e78(g92Var, (byte) 24);
                    b57 b57Var = new b57();
                    llf llfVar = new llf((byte) 17);
                    if (this.c.g(is4Var)) {
                        hs4 a4 = is4Var.a();
                        a4.s = yn7.n("application/x-media3-cues");
                        a4.k = is4Var.t;
                        a4.T = this.c.y(is4Var);
                        is4Var = new is4(a4);
                    }
                    is4 is4Var2 = is4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((o07) lv5Var3.get(i2)).a.toString();
                    d07 d07Var = new d07();
                    g07 g07Var4 = new g07();
                    List list3 = Collections.EMPTY_LIST;
                    jv5 jv5Var2 = lv5.b;
                    gk9 gk9Var = gk9.e;
                    i07 i07Var = new i07();
                    l07 l07Var3 = l07.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    vaf.p((g07Var4.b == null || g07Var4.a != null) ? z : i);
                    p07 p07Var3 = new p07("", new f07(d07Var), parse != null ? new k07(parse, null, g07Var4.a != null ? new h07(g07Var4) : uri, null, list3, null, gk9Var, -9223372036854775807L) : uri, new j07(i07Var), x07.M, l07Var3);
                    p07Var3.b.getClass();
                    bi0VarArr[i3] = new g79(p07Var3, vj2Var, e78Var, b57Var.G(p07Var3), llfVar, TLObject.FLAG_20, is4Var2);
                }
                d = new sa7(bi0VarArr);
            }
            f07 f07Var2 = p07Var2.e;
            if (f07Var2.b != 0 || f07Var2.d != Long.MIN_VALUE || f07Var2.f) {
                oy oyVar = new oy(d);
                f07 f07Var3 = p07Var2.e;
                vaf.p(!oyVar.b);
                oyVar.d = f07Var3.a();
                vaf.p(!oyVar.b);
                oyVar.b = z;
                d = new yl2(oyVar);
            }
            p07Var2.b.getClass();
            if (p07Var2.b.d == null) {
                return d;
            }
            rtd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            ila.m(e);
            return null;
        }
    }
}
