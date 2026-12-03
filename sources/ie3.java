// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ie3 implements q37 {
    public final rn2 a;
    public final m17 b;
    public lpf c;

    public ie3(Context context, cd3 cd3Var) {
        m17 m17Var = new m17(context, (byte) 20);
        lpf lpfVar = new lpf((byte) 17);
        this.b = m17Var;
        this.c = lpfVar;
        rn2 rn2Var = new rn2(cd3Var, lpfVar);
        this.a = rn2Var;
        if (m17Var != ((m17) rn2Var.e)) {
            rn2Var.e = m17Var;
            ((HashMap) rn2Var.c).clear();
            ((HashMap) rn2Var.d).clear();
        }
    }

    public static q37 e(Class cls, m17 m17Var) {
        try {
            return (q37) cls.getConstructor(e93.class).newInstance(m17Var);
        } catch (Exception e) {
            bqa.k(e);
            return null;
        }
    }

    @Override // q37
    public final q37 a() {
        rn2 rn2Var = this.a;
        synchronized (((cd3) rn2Var.b)) {
        }
        Iterator it = ((HashMap) rn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((q37) it.next()).a();
        }
        return this;
    }

    @Override // q37
    public final q37 b() {
        synchronized (((cd3) this.a.b)) {
        }
        return this;
    }

    @Override // q37
    public final q37 c(lpf lpfVar) {
        this.c = lpfVar;
        rn2 rn2Var = this.a;
        rn2Var.f = lpfVar;
        cd3 cd3Var = (cd3) rn2Var.b;
        synchronized (cd3Var) {
            cd3Var.b = lpfVar;
        }
        Iterator it = ((HashMap) rn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((q37) it.next()).c(lpfVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q37
    public final ph0 d(bx6 bx6Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        nw6 nw6Var;
        String str2;
        sw6 sw6Var;
        bx6 bx6Var2 = bx6Var;
        bx6Var2.b.getClass();
        String scheme = bx6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(bx6Var2.b.b, "application/x-image-uri");
        ww6 ww6Var = bx6Var2.b;
        if (equals) {
            long j2 = ww6Var.h;
            String str3 = gic.a;
            throw null;
        }
        int M = gic.M(ww6Var.a, ww6Var.b);
        if (bx6Var2.b.h != -9223372036854775807L) {
            cd3 cd3Var = (cd3) this.a.b;
            synchronized (cd3Var) {
                cd3Var.c = true;
            }
            this.a.F();
        }
        try {
            rn2 rn2Var = this.a;
            HashMap hashMap = (HashMap) rn2Var.d;
            q37 q37Var = (q37) hashMap.get(Integer.valueOf(M));
            if (q37Var == null) {
                q37Var = (q37) rn2Var.s(M).get();
                q37Var.c((lpf) rn2Var.f);
                q37Var.a();
                q37Var.b();
                hashMap.put(Integer.valueOf(M), q37Var);
            }
            uw6 a = bx6Var2.c.a();
            vw6 vw6Var = bx6Var2.c;
            if (vw6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (vw6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (vw6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (vw6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (vw6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            vw6 vw6Var2 = new vw6(a);
            if (vw6Var2.equals(bx6Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                sw6 sw6Var2 = new sw6();
                List list = Collections.EMPTY_LIST;
                gs5 gs5Var = is5.b;
                is5 is5Var = se9.e;
                xw6 xw6Var = xw6.d;
                pw6 a2 = bx6Var2.e.a();
                String str4 = bx6Var2.a;
                jx6 jx6Var = bx6Var2.d;
                bx6Var2.c.a();
                xw6 xw6Var2 = bx6Var2.f;
                ww6 ww6Var2 = bx6Var2.b;
                if (ww6Var2 != null) {
                    String str5 = ww6Var2.f;
                    String str6 = ww6Var2.b;
                    Uri uri3 = ww6Var2.a;
                    list = ww6Var2.e;
                    is5Var = ww6Var2.g;
                    uri = null;
                    tw6 tw6Var = ww6Var2.c;
                    if (tw6Var != null) {
                        i = 0;
                        sw6 sw6Var3 = new sw6();
                        z = true;
                        sw6Var3.a = tw6Var.a;
                        sw6Var3.b = tw6Var.b;
                        sw6Var3.c = tw6Var.c;
                        sw6Var3.d = tw6Var.d;
                        sw6Var3.e = tw6Var.e;
                        sw6Var3.f = tw6Var.f;
                        sw6Var3.g = tw6Var.g;
                        sw6Var3.h = tw6Var.h;
                        sw6Var = sw6Var3;
                    } else {
                        z = true;
                        i = 0;
                        sw6Var = new sw6();
                    }
                    nw6 nw6Var2 = ww6Var2.d;
                    j = ww6Var2.h;
                    sw6Var2 = sw6Var;
                    nw6Var = nw6Var2;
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
                    nw6Var = null;
                    str2 = null;
                }
                List list2 = list;
                is5 is5Var2 = is5Var;
                uw6 a3 = vw6Var2.a();
                v2f.p((sw6Var2.b == null || sw6Var2.a != null) ? z : i);
                ww6 ww6Var3 = uri2 != null ? new ww6(uri2, str, sw6Var2.a != null ? new tw6(sw6Var2) : uri, nw6Var, list2, str2, is5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                rw6 rw6Var = new rw6(a2);
                vw6 vw6Var3 = new vw6(a3);
                if (jx6Var == null) {
                    jx6Var = jx6.M;
                }
                bx6Var2 = new bx6(str7, rw6Var, ww6Var3, vw6Var3, jx6Var, xw6Var2);
            }
            ph0 d = q37Var.d(bx6Var2);
            is5 is5Var3 = bx6Var2.b.g;
            if (!is5Var3.isEmpty()) {
                ph0[] ph0VarArr = new ph0[is5Var3.size() + 1];
                ph0VarArr[i] = d;
                for (int i2 = i; i2 < is5Var3.size(); i2++) {
                    br4 br4Var = new br4();
                    br4Var.s = ik7.n(((ax6) is5Var3.get(i2)).b);
                    br4Var.d = ((ax6) is5Var3.get(i2)).c;
                    br4Var.e = ((ax6) is5Var3.get(i2)).d;
                    br4Var.f = ((ax6) is5Var3.get(i2)).e;
                    br4Var.b = ((ax6) is5Var3.get(i2)).f;
                    br4Var.a = ((ax6) is5Var3.get(i2)).g;
                    cr4 cr4Var = new cr4(br4Var);
                    e92 e92Var = new e92((Object) this, (Object) cr4Var, (byte) 22);
                    m17 m17Var = this.b;
                    h48 h48Var = new h48(e92Var, (byte) 21);
                    n17 n17Var = new n17();
                    qdf qdfVar = new qdf((byte) 17);
                    if (this.c.k(cr4Var)) {
                        br4 a4 = cr4Var.a();
                        a4.s = ik7.n("application/x-media3-cues");
                        a4.k = cr4Var.t;
                        a4.T = this.c.B(cr4Var);
                        cr4Var = new cr4(a4);
                    }
                    cr4 cr4Var2 = cr4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((ax6) is5Var3.get(i2)).a.toString();
                    pw6 pw6Var = new pw6();
                    sw6 sw6Var4 = new sw6();
                    List list3 = Collections.EMPTY_LIST;
                    gs5 gs5Var2 = is5.b;
                    se9 se9Var = se9.e;
                    uw6 uw6Var = new uw6();
                    xw6 xw6Var3 = xw6.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    v2f.p((sw6Var4.b == null || sw6Var4.a != null) ? z : i);
                    bx6 bx6Var3 = new bx6("", new rw6(pw6Var), parse != null ? new ww6(parse, null, sw6Var4.a != null ? new tw6(sw6Var4) : uri, null, list3, null, se9Var, -9223372036854775807L) : uri, new vw6(uw6Var), jx6.M, xw6Var3);
                    bx6Var3.b.getClass();
                    ph0VarArr[i3] = new n19(bx6Var3, m17Var, h48Var, n17Var.H(bx6Var3), qdfVar, TLObject.FLAG_20, cr4Var2);
                }
                d = new f77(ph0VarArr);
            }
            rw6 rw6Var2 = bx6Var2.e;
            if (rw6Var2.b != 0 || rw6Var2.d != Long.MIN_VALUE || rw6Var2.f) {
                dy dyVar = new dy(d);
                rw6 rw6Var3 = bx6Var2.e;
                v2f.p(!dyVar.b);
                dyVar.d = rw6Var3.a();
                v2f.p(!dyVar.b);
                dyVar.b = z;
                d = new dl2(dyVar);
            }
            bx6Var2.b.getClass();
            if (bx6Var2.b.d == null) {
                return d;
            }
            amd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            bqa.k(e);
            return null;
        }
    }
}
