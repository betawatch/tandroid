// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class pd3 implements x27 {
    public final dn2 a;
    public final t07 b;
    public mof c;

    public pd3(Context context, jc3 jc3Var) {
        t07 t07Var = new t07(context, (byte) 20);
        mof mofVar = new mof((byte) 17);
        this.b = t07Var;
        this.c = mofVar;
        dn2 dn2Var = new dn2(jc3Var, mofVar);
        this.a = dn2Var;
        if (t07Var != ((t07) dn2Var.e)) {
            dn2Var.e = t07Var;
            ((HashMap) dn2Var.c).clear();
            ((HashMap) dn2Var.d).clear();
        }
    }

    public static x27 e(Class cls, t07 t07Var) {
        try {
            return (x27) cls.getConstructor(l83.class).newInstance(t07Var);
        } catch (Exception e) {
            wka.k(e);
            return null;
        }
    }

    @Override // x27
    public final x27 a() {
        dn2 dn2Var = this.a;
        synchronized (((jc3) dn2Var.b)) {
        }
        Iterator it = ((HashMap) dn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((x27) it.next()).a();
        }
        return this;
    }

    @Override // x27
    public final x27 b() {
        synchronized (((jc3) this.a.b)) {
        }
        return this;
    }

    @Override // x27
    public final x27 c(mof mofVar) {
        this.c = mofVar;
        dn2 dn2Var = this.a;
        dn2Var.f = mofVar;
        jc3 jc3Var = (jc3) dn2Var.b;
        synchronized (jc3Var) {
            jc3Var.b = mofVar;
        }
        Iterator it = ((HashMap) dn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((x27) it.next()).c(mofVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x27
    public final ch0 d(iw6 iw6Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        uv6 uv6Var;
        String str2;
        zv6 zv6Var;
        iw6 iw6Var2 = iw6Var;
        iw6Var2.b.getClass();
        String scheme = iw6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(iw6Var2.b.b, "application/x-image-uri");
        dw6 dw6Var = iw6Var2.b;
        if (equals) {
            long j2 = dw6Var.h;
            String str3 = mhc.a;
            throw null;
        }
        int M = mhc.M(dw6Var.a, dw6Var.b);
        if (iw6Var2.b.h != -9223372036854775807L) {
            jc3 jc3Var = (jc3) this.a.b;
            synchronized (jc3Var) {
                jc3Var.c = true;
            }
            this.a.G();
        }
        try {
            dn2 dn2Var = this.a;
            HashMap hashMap = (HashMap) dn2Var.d;
            x27 x27Var = (x27) hashMap.get(Integer.valueOf(M));
            if (x27Var == null) {
                x27Var = (x27) dn2Var.p(M).get();
                x27Var.c((mof) dn2Var.f);
                x27Var.a();
                x27Var.b();
                hashMap.put(Integer.valueOf(M), x27Var);
            }
            bw6 a = iw6Var2.c.a();
            cw6 cw6Var = iw6Var2.c;
            if (cw6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (cw6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (cw6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (cw6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (cw6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            cw6 cw6Var2 = new cw6(a);
            if (cw6Var2.equals(iw6Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                zv6 zv6Var2 = new zv6();
                List list = Collections.EMPTY_LIST;
                mr5 mr5Var = or5.b;
                or5 or5Var = de9.e;
                ew6 ew6Var = ew6.d;
                wv6 a2 = iw6Var2.e.a();
                String str4 = iw6Var2.a;
                qw6 qw6Var = iw6Var2.d;
                iw6Var2.c.a();
                ew6 ew6Var2 = iw6Var2.f;
                dw6 dw6Var2 = iw6Var2.b;
                if (dw6Var2 != null) {
                    String str5 = dw6Var2.f;
                    String str6 = dw6Var2.b;
                    Uri uri3 = dw6Var2.a;
                    list = dw6Var2.e;
                    or5Var = dw6Var2.g;
                    uri = null;
                    aw6 aw6Var = dw6Var2.c;
                    if (aw6Var != null) {
                        i = 0;
                        zv6 zv6Var3 = new zv6();
                        z = true;
                        zv6Var3.a = aw6Var.a;
                        zv6Var3.b = aw6Var.b;
                        zv6Var3.c = aw6Var.c;
                        zv6Var3.d = aw6Var.d;
                        zv6Var3.e = aw6Var.e;
                        zv6Var3.f = aw6Var.f;
                        zv6Var3.g = aw6Var.g;
                        zv6Var3.h = aw6Var.h;
                        zv6Var = zv6Var3;
                    } else {
                        z = true;
                        i = 0;
                        zv6Var = new zv6();
                    }
                    uv6 uv6Var2 = dw6Var2.d;
                    j = dw6Var2.h;
                    zv6Var2 = zv6Var;
                    uv6Var = uv6Var2;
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
                    uv6Var = null;
                    str2 = null;
                }
                List list2 = list;
                or5 or5Var2 = or5Var;
                bw6 a3 = cw6Var2.a();
                y1f.p((zv6Var2.b == null || zv6Var2.a != null) ? z : i);
                dw6 dw6Var3 = uri2 != null ? new dw6(uri2, str, zv6Var2.a != null ? new aw6(zv6Var2) : uri, uv6Var, list2, str2, or5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                yv6 yv6Var = new yv6(a2);
                cw6 cw6Var3 = new cw6(a3);
                if (qw6Var == null) {
                    qw6Var = qw6.M;
                }
                iw6Var2 = new iw6(str7, yv6Var, dw6Var3, cw6Var3, qw6Var, ew6Var2);
            }
            ch0 d = x27Var.d(iw6Var2);
            or5 or5Var3 = iw6Var2.b.g;
            if (!or5Var3.isEmpty()) {
                ch0[] ch0VarArr = new ch0[or5Var3.size() + 1];
                ch0VarArr[i] = d;
                for (int i2 = i; i2 < or5Var3.size(); i2++) {
                    iq4 iq4Var = new iq4();
                    iq4Var.s = pj7.n(((hw6) or5Var3.get(i2)).b);
                    iq4Var.d = ((hw6) or5Var3.get(i2)).c;
                    iq4Var.e = ((hw6) or5Var3.get(i2)).d;
                    iq4Var.f = ((hw6) or5Var3.get(i2)).e;
                    iq4Var.b = ((hw6) or5Var3.get(i2)).f;
                    iq4Var.a = ((hw6) or5Var3.get(i2)).g;
                    jq4 jq4Var = new jq4(iq4Var);
                    r82 r82Var = new r82((Object) this, (Object) jq4Var, (byte) 22);
                    t07 t07Var = this.b;
                    s38 s38Var = new s38(r82Var, (byte) 21);
                    u07 u07Var = new u07();
                    rcf rcfVar = new rcf((byte) 17);
                    if (this.c.i(jq4Var)) {
                        iq4 a4 = jq4Var.a();
                        a4.s = pj7.n("application/x-media3-cues");
                        a4.k = jq4Var.t;
                        a4.T = this.c.B(jq4Var);
                        jq4Var = new jq4(a4);
                    }
                    jq4 jq4Var2 = jq4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((hw6) or5Var3.get(i2)).a.toString();
                    wv6 wv6Var = new wv6();
                    zv6 zv6Var4 = new zv6();
                    List list3 = Collections.EMPTY_LIST;
                    mr5 mr5Var2 = or5.b;
                    de9 de9Var = de9.e;
                    bw6 bw6Var = new bw6();
                    ew6 ew6Var3 = ew6.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    y1f.p((zv6Var4.b == null || zv6Var4.a != null) ? z : i);
                    iw6 iw6Var3 = new iw6("", new yv6(wv6Var), parse != null ? new dw6(parse, null, zv6Var4.a != null ? new aw6(zv6Var4) : uri, null, list3, null, de9Var, -9223372036854775807L) : uri, new cw6(bw6Var), qw6.M, ew6Var3);
                    iw6Var3.b.getClass();
                    ch0VarArr[i3] = new x09(iw6Var3, t07Var, s38Var, u07Var.H(iw6Var3), rcfVar, TLObject.FLAG_20, jq4Var2);
                }
                d = new m67(ch0VarArr);
            }
            yv6 yv6Var2 = iw6Var2.e;
            if (yv6Var2.b != 0 || yv6Var2.d != Long.MIN_VALUE || yv6Var2.f) {
                px pxVar = new px(d);
                yv6 yv6Var3 = iw6Var2.e;
                y1f.p(!pxVar.b);
                pxVar.d = yv6Var3.a();
                y1f.p(!pxVar.b);
                pxVar.b = z;
                d = new qk2(pxVar);
            }
            iw6Var2.b.getClass();
            if (iw6Var2.b.d == null) {
                return d;
            }
            bld.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            wka.k(e);
            return null;
        }
    }
}
