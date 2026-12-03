// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class je3 implements s37 {
    public final sn2 a;
    public final o17 b;
    public lpf c;

    public je3(Context context, dd3 dd3Var) {
        o17 o17Var = new o17(context, (byte) 20);
        lpf lpfVar = new lpf((byte) 17);
        this.b = o17Var;
        this.c = lpfVar;
        sn2 sn2Var = new sn2(dd3Var, lpfVar);
        this.a = sn2Var;
        if (o17Var != ((o17) sn2Var.e)) {
            sn2Var.e = o17Var;
            ((HashMap) sn2Var.c).clear();
            ((HashMap) sn2Var.d).clear();
        }
    }

    public static s37 e(Class cls, o17 o17Var) {
        try {
            return (s37) cls.getConstructor(f93.class).newInstance(o17Var);
        } catch (Exception e) {
            cqa.k(e);
            return null;
        }
    }

    @Override // s37
    public final s37 a() {
        sn2 sn2Var = this.a;
        synchronized (((dd3) sn2Var.b)) {
        }
        Iterator it = ((HashMap) sn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((s37) it.next()).a();
        }
        return this;
    }

    @Override // s37
    public final s37 b() {
        synchronized (((dd3) this.a.b)) {
        }
        return this;
    }

    @Override // s37
    public final s37 c(lpf lpfVar) {
        this.c = lpfVar;
        sn2 sn2Var = this.a;
        sn2Var.f = lpfVar;
        dd3 dd3Var = (dd3) sn2Var.b;
        synchronized (dd3Var) {
            dd3Var.b = lpfVar;
        }
        Iterator it = ((HashMap) sn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((s37) it.next()).c(lpfVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // s37
    public final qh0 d(dx6 dx6Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        pw6 pw6Var;
        String str2;
        uw6 uw6Var;
        dx6 dx6Var2 = dx6Var;
        dx6Var2.b.getClass();
        String scheme = dx6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(dx6Var2.b.b, "application/x-image-uri");
        yw6 yw6Var = dx6Var2.b;
        if (equals) {
            long j2 = yw6Var.h;
            String str3 = hic.a;
            throw null;
        }
        int M = hic.M(yw6Var.a, yw6Var.b);
        if (dx6Var2.b.h != -9223372036854775807L) {
            dd3 dd3Var = (dd3) this.a.b;
            synchronized (dd3Var) {
                dd3Var.c = true;
            }
            this.a.F();
        }
        try {
            sn2 sn2Var = this.a;
            HashMap hashMap = (HashMap) sn2Var.d;
            s37 s37Var = (s37) hashMap.get(Integer.valueOf(M));
            if (s37Var == null) {
                s37Var = (s37) sn2Var.s(M).get();
                s37Var.c((lpf) sn2Var.f);
                s37Var.a();
                s37Var.b();
                hashMap.put(Integer.valueOf(M), s37Var);
            }
            ww6 a = dx6Var2.c.a();
            xw6 xw6Var = dx6Var2.c;
            if (xw6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (xw6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (xw6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (xw6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (xw6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            xw6 xw6Var2 = new xw6(a);
            if (xw6Var2.equals(dx6Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                uw6 uw6Var2 = new uw6();
                List list = Collections.EMPTY_LIST;
                is5 is5Var = ks5.b;
                ks5 ks5Var = te9.e;
                zw6 zw6Var = zw6.d;
                rw6 a2 = dx6Var2.e.a();
                String str4 = dx6Var2.a;
                lx6 lx6Var = dx6Var2.d;
                dx6Var2.c.a();
                zw6 zw6Var2 = dx6Var2.f;
                yw6 yw6Var2 = dx6Var2.b;
                if (yw6Var2 != null) {
                    String str5 = yw6Var2.f;
                    String str6 = yw6Var2.b;
                    Uri uri3 = yw6Var2.a;
                    list = yw6Var2.e;
                    ks5Var = yw6Var2.g;
                    uri = null;
                    vw6 vw6Var = yw6Var2.c;
                    if (vw6Var != null) {
                        i = 0;
                        uw6 uw6Var3 = new uw6();
                        z = true;
                        uw6Var3.a = vw6Var.a;
                        uw6Var3.b = vw6Var.b;
                        uw6Var3.c = vw6Var.c;
                        uw6Var3.d = vw6Var.d;
                        uw6Var3.e = vw6Var.e;
                        uw6Var3.f = vw6Var.f;
                        uw6Var3.g = vw6Var.g;
                        uw6Var3.h = vw6Var.h;
                        uw6Var = uw6Var3;
                    } else {
                        z = true;
                        i = 0;
                        uw6Var = new uw6();
                    }
                    pw6 pw6Var2 = yw6Var2.d;
                    j = yw6Var2.h;
                    uw6Var2 = uw6Var;
                    pw6Var = pw6Var2;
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
                    pw6Var = null;
                    str2 = null;
                }
                List list2 = list;
                ks5 ks5Var2 = ks5Var;
                ww6 a3 = xw6Var2.a();
                v2f.p((uw6Var2.b == null || uw6Var2.a != null) ? z : i);
                yw6 yw6Var3 = uri2 != null ? new yw6(uri2, str, uw6Var2.a != null ? new vw6(uw6Var2) : uri, pw6Var, list2, str2, ks5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                tw6 tw6Var = new tw6(a2);
                xw6 xw6Var3 = new xw6(a3);
                if (lx6Var == null) {
                    lx6Var = lx6.M;
                }
                dx6Var2 = new dx6(str7, tw6Var, yw6Var3, xw6Var3, lx6Var, zw6Var2);
            }
            qh0 d = s37Var.d(dx6Var2);
            ks5 ks5Var3 = dx6Var2.b.g;
            if (!ks5Var3.isEmpty()) {
                qh0[] qh0VarArr = new qh0[ks5Var3.size() + 1];
                qh0VarArr[i] = d;
                for (int i2 = i; i2 < ks5Var3.size(); i2++) {
                    dr4 dr4Var = new dr4();
                    dr4Var.s = jk7.n(((cx6) ks5Var3.get(i2)).b);
                    dr4Var.d = ((cx6) ks5Var3.get(i2)).c;
                    dr4Var.e = ((cx6) ks5Var3.get(i2)).d;
                    dr4Var.f = ((cx6) ks5Var3.get(i2)).e;
                    dr4Var.b = ((cx6) ks5Var3.get(i2)).f;
                    dr4Var.a = ((cx6) ks5Var3.get(i2)).g;
                    er4 er4Var = new er4(dr4Var);
                    f92 f92Var = new f92((Object) this, (Object) er4Var, (byte) 22);
                    o17 o17Var = this.b;
                    i48 i48Var = new i48(f92Var, (byte) 21);
                    p17 p17Var = new p17();
                    qdf qdfVar = new qdf((byte) 17);
                    if (this.c.k(er4Var)) {
                        dr4 a4 = er4Var.a();
                        a4.s = jk7.n("application/x-media3-cues");
                        a4.k = er4Var.t;
                        a4.T = this.c.B(er4Var);
                        er4Var = new er4(a4);
                    }
                    er4 er4Var2 = er4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((cx6) ks5Var3.get(i2)).a.toString();
                    rw6 rw6Var = new rw6();
                    uw6 uw6Var4 = new uw6();
                    List list3 = Collections.EMPTY_LIST;
                    is5 is5Var2 = ks5.b;
                    te9 te9Var = te9.e;
                    ww6 ww6Var = new ww6();
                    zw6 zw6Var3 = zw6.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    v2f.p((uw6Var4.b == null || uw6Var4.a != null) ? z : i);
                    dx6 dx6Var3 = new dx6("", new tw6(rw6Var), parse != null ? new yw6(parse, null, uw6Var4.a != null ? new vw6(uw6Var4) : uri, null, list3, null, te9Var, -9223372036854775807L) : uri, new xw6(ww6Var), lx6.M, zw6Var3);
                    dx6Var3.b.getClass();
                    qh0VarArr[i3] = new o19(dx6Var3, o17Var, i48Var, p17Var.H(dx6Var3), qdfVar, TLObject.FLAG_20, er4Var2);
                }
                d = new h77(qh0VarArr);
            }
            tw6 tw6Var2 = dx6Var2.e;
            if (tw6Var2.b != 0 || tw6Var2.d != Long.MIN_VALUE || tw6Var2.f) {
                ey eyVar = new ey(d);
                tw6 tw6Var3 = dx6Var2.e;
                v2f.p(!eyVar.b);
                eyVar.d = tw6Var3.a();
                v2f.p(!eyVar.b);
                eyVar.b = z;
                d = new el2(eyVar);
            }
            dx6Var2.b.getClass();
            if (dx6Var2.b.d == null) {
                return d;
            }
            amd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            cqa.k(e);
            return null;
        }
    }
}
