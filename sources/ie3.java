// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ie3 implements r37 {
    public final rn2 a;
    public final n17 b;
    public mpf c;

    public ie3(Context context, cd3 cd3Var) {
        n17 n17Var = new n17(context, (byte) 20);
        mpf mpfVar = new mpf((byte) 17);
        this.b = n17Var;
        this.c = mpfVar;
        rn2 rn2Var = new rn2(cd3Var, mpfVar);
        this.a = rn2Var;
        if (n17Var != ((n17) rn2Var.e)) {
            rn2Var.e = n17Var;
            ((HashMap) rn2Var.c).clear();
            ((HashMap) rn2Var.d).clear();
        }
    }

    public static r37 e(Class cls, n17 n17Var) {
        try {
            return (r37) cls.getConstructor(e93.class).newInstance(n17Var);
        } catch (Exception e) {
            cqa.k(e);
            return null;
        }
    }

    @Override // r37
    public final r37 a() {
        rn2 rn2Var = this.a;
        synchronized (((cd3) rn2Var.b)) {
        }
        Iterator it = ((HashMap) rn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((r37) it.next()).a();
        }
        return this;
    }

    @Override // r37
    public final r37 b() {
        synchronized (((cd3) this.a.b)) {
        }
        return this;
    }

    @Override // r37
    public final r37 c(mpf mpfVar) {
        this.c = mpfVar;
        rn2 rn2Var = this.a;
        rn2Var.f = mpfVar;
        cd3 cd3Var = (cd3) rn2Var.b;
        synchronized (cd3Var) {
            cd3Var.b = mpfVar;
        }
        Iterator it = ((HashMap) rn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((r37) it.next()).c(mpfVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r37
    public final ph0 d(cx6 cx6Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        ow6 ow6Var;
        String str2;
        tw6 tw6Var;
        cx6 cx6Var2 = cx6Var;
        cx6Var2.b.getClass();
        String scheme = cx6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(cx6Var2.b.b, "application/x-image-uri");
        xw6 xw6Var = cx6Var2.b;
        if (equals) {
            long j2 = xw6Var.h;
            String str3 = hic.a;
            throw null;
        }
        int M = hic.M(xw6Var.a, xw6Var.b);
        if (cx6Var2.b.h != -9223372036854775807L) {
            cd3 cd3Var = (cd3) this.a.b;
            synchronized (cd3Var) {
                cd3Var.c = true;
            }
            this.a.F();
        }
        try {
            rn2 rn2Var = this.a;
            HashMap hashMap = (HashMap) rn2Var.d;
            r37 r37Var = (r37) hashMap.get(Integer.valueOf(M));
            if (r37Var == null) {
                r37Var = (r37) rn2Var.s(M).get();
                r37Var.c((mpf) rn2Var.f);
                r37Var.a();
                r37Var.b();
                hashMap.put(Integer.valueOf(M), r37Var);
            }
            vw6 a = cx6Var2.c.a();
            ww6 ww6Var = cx6Var2.c;
            if (ww6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (ww6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (ww6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (ww6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (ww6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            ww6 ww6Var2 = new ww6(a);
            if (ww6Var2.equals(cx6Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                tw6 tw6Var2 = new tw6();
                List list = Collections.EMPTY_LIST;
                hs5 hs5Var = js5.b;
                js5 js5Var = te9.e;
                yw6 yw6Var = yw6.d;
                qw6 a2 = cx6Var2.e.a();
                String str4 = cx6Var2.a;
                kx6 kx6Var = cx6Var2.d;
                cx6Var2.c.a();
                yw6 yw6Var2 = cx6Var2.f;
                xw6 xw6Var2 = cx6Var2.b;
                if (xw6Var2 != null) {
                    String str5 = xw6Var2.f;
                    String str6 = xw6Var2.b;
                    Uri uri3 = xw6Var2.a;
                    list = xw6Var2.e;
                    js5Var = xw6Var2.g;
                    uri = null;
                    uw6 uw6Var = xw6Var2.c;
                    if (uw6Var != null) {
                        i = 0;
                        tw6 tw6Var3 = new tw6();
                        z = true;
                        tw6Var3.a = uw6Var.a;
                        tw6Var3.b = uw6Var.b;
                        tw6Var3.c = uw6Var.c;
                        tw6Var3.d = uw6Var.d;
                        tw6Var3.e = uw6Var.e;
                        tw6Var3.f = uw6Var.f;
                        tw6Var3.g = uw6Var.g;
                        tw6Var3.h = uw6Var.h;
                        tw6Var = tw6Var3;
                    } else {
                        z = true;
                        i = 0;
                        tw6Var = new tw6();
                    }
                    ow6 ow6Var2 = xw6Var2.d;
                    j = xw6Var2.h;
                    tw6Var2 = tw6Var;
                    ow6Var = ow6Var2;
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
                    ow6Var = null;
                    str2 = null;
                }
                List list2 = list;
                js5 js5Var2 = js5Var;
                vw6 a3 = ww6Var2.a();
                w2f.p((tw6Var2.b == null || tw6Var2.a != null) ? z : i);
                xw6 xw6Var3 = uri2 != null ? new xw6(uri2, str, tw6Var2.a != null ? new uw6(tw6Var2) : uri, ow6Var, list2, str2, js5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                sw6 sw6Var = new sw6(a2);
                ww6 ww6Var3 = new ww6(a3);
                if (kx6Var == null) {
                    kx6Var = kx6.M;
                }
                cx6Var2 = new cx6(str7, sw6Var, xw6Var3, ww6Var3, kx6Var, yw6Var2);
            }
            ph0 d = r37Var.d(cx6Var2);
            js5 js5Var3 = cx6Var2.b.g;
            if (!js5Var3.isEmpty()) {
                ph0[] ph0VarArr = new ph0[js5Var3.size() + 1];
                ph0VarArr[i] = d;
                for (int i2 = i; i2 < js5Var3.size(); i2++) {
                    cr4 cr4Var = new cr4();
                    cr4Var.s = jk7.n(((bx6) js5Var3.get(i2)).b);
                    cr4Var.d = ((bx6) js5Var3.get(i2)).c;
                    cr4Var.e = ((bx6) js5Var3.get(i2)).d;
                    cr4Var.f = ((bx6) js5Var3.get(i2)).e;
                    cr4Var.b = ((bx6) js5Var3.get(i2)).f;
                    cr4Var.a = ((bx6) js5Var3.get(i2)).g;
                    dr4 dr4Var = new dr4(cr4Var);
                    e92 e92Var = new e92((Object) this, (Object) dr4Var, (byte) 22);
                    n17 n17Var = this.b;
                    i48 i48Var = new i48(e92Var, (byte) 21);
                    o17 o17Var = new o17();
                    rdf rdfVar = new rdf((byte) 17);
                    if (this.c.k(dr4Var)) {
                        cr4 a4 = dr4Var.a();
                        a4.s = jk7.n("application/x-media3-cues");
                        a4.k = dr4Var.t;
                        a4.T = this.c.B(dr4Var);
                        dr4Var = new dr4(a4);
                    }
                    dr4 dr4Var2 = dr4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((bx6) js5Var3.get(i2)).a.toString();
                    qw6 qw6Var = new qw6();
                    tw6 tw6Var4 = new tw6();
                    List list3 = Collections.EMPTY_LIST;
                    hs5 hs5Var2 = js5.b;
                    te9 te9Var = te9.e;
                    vw6 vw6Var = new vw6();
                    yw6 yw6Var3 = yw6.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    w2f.p((tw6Var4.b == null || tw6Var4.a != null) ? z : i);
                    cx6 cx6Var3 = new cx6("", new sw6(qw6Var), parse != null ? new xw6(parse, null, tw6Var4.a != null ? new uw6(tw6Var4) : uri, null, list3, null, te9Var, -9223372036854775807L) : uri, new ww6(vw6Var), kx6.M, yw6Var3);
                    cx6Var3.b.getClass();
                    ph0VarArr[i3] = new o19(cx6Var3, n17Var, i48Var, o17Var.H(cx6Var3), rdfVar, TLObject.FLAG_20, dr4Var2);
                }
                d = new g77(ph0VarArr);
            }
            sw6 sw6Var2 = cx6Var2.e;
            if (sw6Var2.b != 0 || sw6Var2.d != Long.MIN_VALUE || sw6Var2.f) {
                dy dyVar = new dy(d);
                sw6 sw6Var3 = cx6Var2.e;
                w2f.p(!dyVar.b);
                dyVar.d = sw6Var3.a();
                w2f.p(!dyVar.b);
                dyVar.b = z;
                d = new dl2(dyVar);
            }
            cx6Var2.b.getClass();
            if (cx6Var2.b.d == null) {
                return d;
            }
            bmd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            cqa.k(e);
            return null;
        }
    }
}
