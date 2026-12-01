// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pd3 implements y27 {
    public final dn2 a;
    public final u07 b;
    public lof c;

    public pd3(Context context, jc3 jc3Var) {
        u07 u07Var = new u07(context, (byte) 20);
        lof lofVar = new lof((byte) 17);
        this.b = u07Var;
        this.c = lofVar;
        dn2 dn2Var = new dn2(jc3Var, lofVar);
        this.a = dn2Var;
        if (u07Var != ((u07) dn2Var.e)) {
            dn2Var.e = u07Var;
            ((HashMap) dn2Var.c).clear();
            ((HashMap) dn2Var.d).clear();
        }
    }

    public static y27 e(Class cls, u07 u07Var) {
        try {
            return (y27) cls.getConstructor(l83.class).newInstance(u07Var);
        } catch (Exception e) {
            vka.k(e);
            return null;
        }
    }

    @Override // y27
    public final y27 a() {
        dn2 dn2Var = this.a;
        synchronized (((jc3) dn2Var.b)) {
        }
        Iterator it = ((HashMap) dn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((y27) it.next()).a();
        }
        return this;
    }

    @Override // y27
    public final y27 b() {
        synchronized (((jc3) this.a.b)) {
        }
        return this;
    }

    @Override // y27
    public final y27 c(lof lofVar) {
        this.c = lofVar;
        dn2 dn2Var = this.a;
        dn2Var.f = lofVar;
        jc3 jc3Var = (jc3) dn2Var.b;
        synchronized (jc3Var) {
            jc3Var.b = lofVar;
        }
        Iterator it = ((HashMap) dn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((y27) it.next()).c(lofVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y27
    public final ch0 d(jw6 jw6Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        vv6 vv6Var;
        String str2;
        aw6 aw6Var;
        jw6 jw6Var2 = jw6Var;
        jw6Var2.b.getClass();
        String scheme = jw6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(jw6Var2.b.b, "application/x-image-uri");
        ew6 ew6Var = jw6Var2.b;
        if (equals) {
            long j2 = ew6Var.h;
            String str3 = jhc.a;
            throw null;
        }
        int M = jhc.M(ew6Var.a, ew6Var.b);
        if (jw6Var2.b.h != -9223372036854775807L) {
            jc3 jc3Var = (jc3) this.a.b;
            synchronized (jc3Var) {
                jc3Var.c = true;
            }
            this.a.G();
        }
        try {
            dn2 dn2Var = this.a;
            HashMap hashMap = (HashMap) dn2Var.d;
            y27 y27Var = (y27) hashMap.get(Integer.valueOf(M));
            if (y27Var == null) {
                y27Var = (y27) dn2Var.p(M).get();
                y27Var.c((lof) dn2Var.f);
                y27Var.a();
                y27Var.b();
                hashMap.put(Integer.valueOf(M), y27Var);
            }
            cw6 a = jw6Var2.c.a();
            dw6 dw6Var = jw6Var2.c;
            if (dw6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (dw6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (dw6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (dw6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (dw6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            dw6 dw6Var2 = new dw6(a);
            if (dw6Var2.equals(jw6Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                aw6 aw6Var2 = new aw6();
                List list = Collections.EMPTY_LIST;
                nr5 nr5Var = pr5.b;
                pr5 pr5Var = ce9.e;
                fw6 fw6Var = fw6.d;
                xv6 a2 = jw6Var2.e.a();
                String str4 = jw6Var2.a;
                rw6 rw6Var = jw6Var2.d;
                jw6Var2.c.a();
                fw6 fw6Var2 = jw6Var2.f;
                ew6 ew6Var2 = jw6Var2.b;
                if (ew6Var2 != null) {
                    String str5 = ew6Var2.f;
                    String str6 = ew6Var2.b;
                    Uri uri3 = ew6Var2.a;
                    list = ew6Var2.e;
                    pr5Var = ew6Var2.g;
                    uri = null;
                    bw6 bw6Var = ew6Var2.c;
                    if (bw6Var != null) {
                        i = 0;
                        aw6 aw6Var3 = new aw6();
                        z = true;
                        aw6Var3.a = bw6Var.a;
                        aw6Var3.b = bw6Var.b;
                        aw6Var3.c = bw6Var.c;
                        aw6Var3.d = bw6Var.d;
                        aw6Var3.e = bw6Var.e;
                        aw6Var3.f = bw6Var.f;
                        aw6Var3.g = bw6Var.g;
                        aw6Var3.h = bw6Var.h;
                        aw6Var = aw6Var3;
                    } else {
                        z = true;
                        i = 0;
                        aw6Var = new aw6();
                    }
                    vv6 vv6Var2 = ew6Var2.d;
                    j = ew6Var2.h;
                    aw6Var2 = aw6Var;
                    vv6Var = vv6Var2;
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
                    vv6Var = null;
                    str2 = null;
                }
                List list2 = list;
                pr5 pr5Var2 = pr5Var;
                cw6 a3 = dw6Var2.a();
                x1f.p((aw6Var2.b == null || aw6Var2.a != null) ? z : i);
                ew6 ew6Var3 = uri2 != null ? new ew6(uri2, str, aw6Var2.a != null ? new bw6(aw6Var2) : uri, vv6Var, list2, str2, pr5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                zv6 zv6Var = new zv6(a2);
                dw6 dw6Var3 = new dw6(a3);
                if (rw6Var == null) {
                    rw6Var = rw6.M;
                }
                jw6Var2 = new jw6(str7, zv6Var, ew6Var3, dw6Var3, rw6Var, fw6Var2);
            }
            ch0 d = y27Var.d(jw6Var2);
            pr5 pr5Var3 = jw6Var2.b.g;
            if (!pr5Var3.isEmpty()) {
                ch0[] ch0VarArr = new ch0[pr5Var3.size() + 1];
                ch0VarArr[i] = d;
                for (int i2 = i; i2 < pr5Var3.size(); i2++) {
                    jq4 jq4Var = new jq4();
                    jq4Var.s = pj7.n(((iw6) pr5Var3.get(i2)).b);
                    jq4Var.d = ((iw6) pr5Var3.get(i2)).c;
                    jq4Var.e = ((iw6) pr5Var3.get(i2)).d;
                    jq4Var.f = ((iw6) pr5Var3.get(i2)).e;
                    jq4Var.b = ((iw6) pr5Var3.get(i2)).f;
                    jq4Var.a = ((iw6) pr5Var3.get(i2)).g;
                    kq4 kq4Var = new kq4(jq4Var);
                    r82 r82Var = new r82((Object) this, (Object) kq4Var, (byte) 22);
                    u07 u07Var = this.b;
                    d38 d38Var = new d38(r82Var, (byte) 22);
                    v07 v07Var = new v07();
                    qcf qcfVar = new qcf((byte) 17);
                    if (this.c.i(kq4Var)) {
                        jq4 a4 = kq4Var.a();
                        a4.s = pj7.n("application/x-media3-cues");
                        a4.k = kq4Var.t;
                        a4.T = this.c.B(kq4Var);
                        kq4Var = new kq4(a4);
                    }
                    kq4 kq4Var2 = kq4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((iw6) pr5Var3.get(i2)).a.toString();
                    xv6 xv6Var = new xv6();
                    aw6 aw6Var4 = new aw6();
                    List list3 = Collections.EMPTY_LIST;
                    nr5 nr5Var2 = pr5.b;
                    ce9 ce9Var = ce9.e;
                    cw6 cw6Var = new cw6();
                    fw6 fw6Var3 = fw6.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    x1f.p((aw6Var4.b == null || aw6Var4.a != null) ? z : i);
                    jw6 jw6Var3 = new jw6("", new zv6(xv6Var), parse != null ? new ew6(parse, null, aw6Var4.a != null ? new bw6(aw6Var4) : uri, null, list3, null, ce9Var, -9223372036854775807L) : uri, new dw6(cw6Var), rw6.M, fw6Var3);
                    jw6Var3.b.getClass();
                    ch0VarArr[i3] = new w09(jw6Var3, u07Var, d38Var, v07Var.H(jw6Var3), qcfVar, TLObject.FLAG_20, kq4Var2);
                }
                d = new n67(ch0VarArr);
            }
            zv6 zv6Var2 = jw6Var2.e;
            if (zv6Var2.b != 0 || zv6Var2.d != Long.MIN_VALUE || zv6Var2.f) {
                px pxVar = new px(d);
                zv6 zv6Var3 = jw6Var2.e;
                x1f.p(!pxVar.b);
                pxVar.d = zv6Var3.a();
                x1f.p(!pxVar.b);
                pxVar.b = z;
                d = new qk2(pxVar);
            }
            jw6Var2.b.getClass();
            if (jw6Var2.b.d == null) {
                return d;
            }
            ald.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            vka.k(e);
            return null;
        }
    }
}
