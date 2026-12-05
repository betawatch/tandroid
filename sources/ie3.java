// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ie3 implements c47 {
    public final rn2 a;
    public final y17 b;
    public arf c;

    public ie3(Context context, cd3 cd3Var) {
        y17 y17Var = new y17(context, (byte) 20);
        arf arfVar = new arf((byte) 17);
        this.b = y17Var;
        this.c = arfVar;
        rn2 rn2Var = new rn2(cd3Var, arfVar);
        this.a = rn2Var;
        if (y17Var != ((y17) rn2Var.e)) {
            rn2Var.e = y17Var;
            ((HashMap) rn2Var.c).clear();
            ((HashMap) rn2Var.d).clear();
        }
    }

    public static c47 e(Class cls, y17 y17Var) {
        try {
            return (c47) cls.getConstructor(e93.class).newInstance(y17Var);
        } catch (Exception e) {
            rla.l(e);
            return null;
        }
    }

    @Override // c47
    public final c47 a() {
        rn2 rn2Var = this.a;
        synchronized (((cd3) rn2Var.b)) {
        }
        Iterator it = ((HashMap) rn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((c47) it.next()).a();
        }
        return this;
    }

    @Override // c47
    public final c47 b() {
        synchronized (((cd3) this.a.b)) {
        }
        return this;
    }

    @Override // c47
    public final c47 c(arf arfVar) {
        this.c = arfVar;
        rn2 rn2Var = this.a;
        rn2Var.f = arfVar;
        cd3 cd3Var = (cd3) rn2Var.b;
        synchronized (cd3Var) {
            cd3Var.b = arfVar;
        }
        Iterator it = ((HashMap) rn2Var.d).values().iterator();
        while (it.hasNext()) {
            ((c47) it.next()).c(arfVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c47
    public final qh0 d(nx6 nx6Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        zw6 zw6Var;
        String str2;
        ex6 ex6Var;
        nx6 nx6Var2 = nx6Var;
        nx6Var2.b.getClass();
        String scheme = nx6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(nx6Var2.b.b, "application/x-image-uri");
        ix6 ix6Var = nx6Var2.b;
        if (equals) {
            long j2 = ix6Var.h;
            String str3 = wjc.a;
            throw null;
        }
        int M = wjc.M(ix6Var.a, ix6Var.b);
        if (nx6Var2.b.h != -9223372036854775807L) {
            cd3 cd3Var = (cd3) this.a.b;
            synchronized (cd3Var) {
                cd3Var.c = true;
            }
            this.a.F();
        }
        try {
            rn2 rn2Var = this.a;
            HashMap hashMap = (HashMap) rn2Var.d;
            c47 c47Var = (c47) hashMap.get(Integer.valueOf(M));
            if (c47Var == null) {
                c47Var = (c47) rn2Var.r(M).get();
                c47Var.c((arf) rn2Var.f);
                c47Var.a();
                c47Var.b();
                hashMap.put(Integer.valueOf(M), c47Var);
            }
            gx6 a = nx6Var2.c.a();
            hx6 hx6Var = nx6Var2.c;
            if (hx6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (hx6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (hx6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (hx6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (hx6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            hx6 hx6Var2 = new hx6(a);
            if (hx6Var2.equals(nx6Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                ex6 ex6Var2 = new ex6();
                List list = Collections.EMPTY_LIST;
                ps5 ps5Var = rs5.b;
                rs5 rs5Var = yf9.e;
                jx6 jx6Var = jx6.d;
                bx6 a2 = nx6Var2.e.a();
                String str4 = nx6Var2.a;
                vx6 vx6Var = nx6Var2.d;
                nx6Var2.c.a();
                jx6 jx6Var2 = nx6Var2.f;
                ix6 ix6Var2 = nx6Var2.b;
                if (ix6Var2 != null) {
                    String str5 = ix6Var2.f;
                    String str6 = ix6Var2.b;
                    Uri uri3 = ix6Var2.a;
                    list = ix6Var2.e;
                    rs5Var = ix6Var2.g;
                    uri = null;
                    fx6 fx6Var = ix6Var2.c;
                    if (fx6Var != null) {
                        i = 0;
                        ex6 ex6Var3 = new ex6();
                        z = true;
                        ex6Var3.a = fx6Var.a;
                        ex6Var3.b = fx6Var.b;
                        ex6Var3.c = fx6Var.c;
                        ex6Var3.d = fx6Var.d;
                        ex6Var3.e = fx6Var.e;
                        ex6Var3.f = fx6Var.f;
                        ex6Var3.g = fx6Var.g;
                        ex6Var3.h = fx6Var.h;
                        ex6Var = ex6Var3;
                    } else {
                        z = true;
                        i = 0;
                        ex6Var = new ex6();
                    }
                    zw6 zw6Var2 = ix6Var2.d;
                    j = ix6Var2.h;
                    ex6Var2 = ex6Var;
                    zw6Var = zw6Var2;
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
                    zw6Var = null;
                    str2 = null;
                }
                List list2 = list;
                rs5 rs5Var2 = rs5Var;
                gx6 a3 = hx6Var2.a();
                q4f.p((ex6Var2.b == null || ex6Var2.a != null) ? z : i);
                ix6 ix6Var3 = uri2 != null ? new ix6(uri2, str, ex6Var2.a != null ? new fx6(ex6Var2) : uri, zw6Var, list2, str2, rs5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                dx6 dx6Var = new dx6(a2);
                hx6 hx6Var3 = new hx6(a3);
                if (vx6Var == null) {
                    vx6Var = vx6.M;
                }
                nx6Var2 = new nx6(str7, dx6Var, ix6Var3, hx6Var3, vx6Var, jx6Var2);
            }
            qh0 d = c47Var.d(nx6Var2);
            rs5 rs5Var3 = nx6Var2.b.g;
            if (!rs5Var3.isEmpty()) {
                qh0[] qh0VarArr = new qh0[rs5Var3.size() + 1];
                qh0VarArr[i] = d;
                for (int i2 = i; i2 < rs5Var3.size(); i2++) {
                    lr4 lr4Var = new lr4();
                    lr4Var.s = uk7.n(((mx6) rs5Var3.get(i2)).b);
                    lr4Var.d = ((mx6) rs5Var3.get(i2)).c;
                    lr4Var.e = ((mx6) rs5Var3.get(i2)).d;
                    lr4Var.f = ((mx6) rs5Var3.get(i2)).e;
                    lr4Var.b = ((mx6) rs5Var3.get(i2)).f;
                    lr4Var.a = ((mx6) rs5Var3.get(i2)).g;
                    mr4 mr4Var = new mr4(lr4Var);
                    e92 e92Var = new e92((Object) this, (Object) mr4Var, (byte) 22);
                    y17 y17Var = this.b;
                    r58 r58Var = new r58(e92Var, (byte) 21);
                    z17 z17Var = new z17();
                    fff fffVar = new fff((byte) 17);
                    if (this.c.i(mr4Var)) {
                        lr4 a4 = mr4Var.a();
                        a4.s = uk7.n("application/x-media3-cues");
                        a4.k = mr4Var.t;
                        a4.T = this.c.I(mr4Var);
                        mr4Var = new mr4(a4);
                    }
                    mr4 mr4Var2 = mr4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((mx6) rs5Var3.get(i2)).a.toString();
                    bx6 bx6Var = new bx6();
                    ex6 ex6Var4 = new ex6();
                    List list3 = Collections.EMPTY_LIST;
                    ps5 ps5Var2 = rs5.b;
                    yf9 yf9Var = yf9.e;
                    gx6 gx6Var = new gx6();
                    jx6 jx6Var3 = jx6.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    q4f.p((ex6Var4.b == null || ex6Var4.a != null) ? z : i);
                    nx6 nx6Var3 = new nx6("", new dx6(bx6Var), parse != null ? new ix6(parse, null, ex6Var4.a != null ? new fx6(ex6Var4) : uri, null, list3, null, yf9Var, -9223372036854775807L) : uri, new hx6(gx6Var), vx6.M, jx6Var3);
                    nx6Var3.b.getClass();
                    qh0VarArr[i3] = new v29(nx6Var3, y17Var, r58Var, z17Var.H(nx6Var3), fffVar, TLObject.FLAG_20, mr4Var2);
                }
                d = new r77(qh0VarArr);
            }
            dx6 dx6Var2 = nx6Var2.e;
            if (dx6Var2.b != 0 || dx6Var2.d != Long.MIN_VALUE || dx6Var2.f) {
                ey eyVar = new ey(d);
                dx6 dx6Var3 = nx6Var2.e;
                q4f.p(!eyVar.b);
                eyVar.d = dx6Var3.a();
                q4f.p(!eyVar.b);
                eyVar.b = z;
                d = new dl2(eyVar);
            }
            nx6Var2.b.getClass();
            if (nx6Var2.b.d == null) {
                return d;
            }
            qnd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            rla.l(e);
            return null;
        }
    }
}
