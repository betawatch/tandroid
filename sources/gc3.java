// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gc3 implements b17 {
    public final ll2 a;
    public final yg2 b;
    public cri c;
    public boolean d;

    public gc3(Context context, bb3 bb3Var) {
        yg2 yg2Var = new yg2(context);
        cri criVar = new cri((byte) 18);
        this.b = yg2Var;
        this.c = criVar;
        ll2 ll2Var = new ll2(bb3Var, criVar);
        this.a = ll2Var;
        if (yg2Var != ((yg2) ll2Var.e)) {
            ll2Var.e = yg2Var;
            ((HashMap) ll2Var.c).clear();
            ((HashMap) ll2Var.d).clear();
        }
    }

    public static b17 e(Class cls, yg2 yg2Var) {
        try {
            return (b17) cls.getConstructor(n63.class).newInstance(yg2Var);
        } catch (Exception e) {
            d7a.q(e);
            return null;
        }
    }

    @Override // b17
    public final b17 a() {
        ll2 ll2Var = this.a;
        synchronized (((bb3) ll2Var.b)) {
        }
        Iterator it = ((HashMap) ll2Var.d).values().iterator();
        while (it.hasNext()) {
            ((b17) it.next()).a();
        }
        return this;
    }

    @Override // b17
    public final b17 b() {
        synchronized (((bb3) this.a.b)) {
        }
        return this;
    }

    @Override // b17
    public final b17 c(cri criVar) {
        this.c = criVar;
        ll2 ll2Var = this.a;
        ll2Var.f = criVar;
        bb3 bb3Var = (bb3) ll2Var.b;
        synchronized (bb3Var) {
            bb3Var.b = criVar;
        }
        Iterator it = ((HashMap) ll2Var.d).values().iterator();
        while (it.hasNext()) {
            ((b17) it.next()).c(criVar);
        }
        return this;
    }

    @Override // b17
    public final ki0 d(pu6 pu6Var) {
        gu6 gu6Var;
        pu6 pu6Var2 = pu6Var;
        pu6Var2.b.getClass();
        String scheme = pu6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(pu6Var2.b.b, "application/x-image-uri");
        ku6 ku6Var = pu6Var2.b;
        if (equals) {
            long j = ku6Var.h;
            String str = ojf.a;
            throw null;
        }
        int O = ojf.O(ku6Var.a, ku6Var.b);
        byte b = 1;
        if (pu6Var2.b.h != -9223372036854775807L) {
            bb3 bb3Var = (bb3) this.a.b;
            synchronized (bb3Var) {
                bb3Var.c = true;
            }
            this.a.J();
        }
        try {
            ll2 ll2Var = this.a;
            HashMap hashMap = (HashMap) ll2Var.d;
            b17 b17Var = (b17) hashMap.get(Integer.valueOf(O));
            if (b17Var == null) {
                b17Var = (b17) ll2Var.t(O).get();
                b17Var.c((cri) ll2Var.f);
                b17Var.a();
                b17Var.b();
                hashMap.put(Integer.valueOf(O), b17Var);
            }
            iu6 a = pu6Var2.c.a();
            ju6 ju6Var = pu6Var2.c;
            if (ju6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (ju6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (ju6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (ju6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (ju6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            ju6 ju6Var2 = new ju6(a);
            if (!ju6Var2.equals(pu6Var2.c)) {
                cu6 cu6Var = new cu6();
                cu6Var.f = pu6Var2.e.a();
                cu6Var.b = pu6Var2.a;
                cu6Var.k = pu6Var2.d;
                cu6Var.l = pu6Var2.c.a();
                cu6Var.m = pu6Var2.f;
                ku6 ku6Var2 = pu6Var2.b;
                if (ku6Var2 != null) {
                    cu6Var.d = ku6Var2.f;
                    cu6Var.c = ku6Var2.b;
                    cu6Var.e = ku6Var2.a;
                    cu6Var.h = ku6Var2.e;
                    cu6Var.i = ku6Var2.g;
                    hu6 hu6Var = ku6Var2.c;
                    if (hu6Var != null) {
                        gu6Var = new gu6();
                        gu6Var.a = hu6Var.a;
                        gu6Var.b = hu6Var.b;
                        gu6Var.c = hu6Var.c;
                        gu6Var.d = hu6Var.d;
                        gu6Var.e = hu6Var.e;
                        gu6Var.f = hu6Var.f;
                        gu6Var.g = hu6Var.g;
                        gu6Var.h = hu6Var.h;
                    } else {
                        gu6Var = new gu6();
                    }
                    cu6Var.g = gu6Var;
                    cu6Var.j = ku6Var2.d;
                    cu6Var.a = ku6Var2.h;
                }
                cu6Var.l = ju6Var2.a();
                pu6Var2 = cu6Var.a();
            }
            ki0 d = b17Var.d(pu6Var2);
            xp5 xp5Var = pu6Var2.b.g;
            if (!xp5Var.isEmpty()) {
                ki0[] ki0VarArr = new ki0[xp5Var.size() + 1];
                ki0VarArr[0] = d;
                for (int i = 0; i < xp5Var.size(); i++) {
                    vo4 vo4Var = new vo4();
                    vo4Var.s = ch7.n(((ou6) xp5Var.get(i)).b);
                    vo4Var.d = ((ou6) xp5Var.get(i)).c;
                    vo4Var.e = ((ou6) xp5Var.get(i)).d;
                    vo4Var.f = ((ou6) xp5Var.get(i)).e;
                    vo4Var.b = ((ou6) xp5Var.get(i)).f;
                    vo4Var.a = ((ou6) xp5Var.get(i)).g;
                    wo4 wo4Var = new wo4(vo4Var);
                    i72 i72Var = new i72((Object) this, (Object) wo4Var, (byte) 23);
                    yg2 yg2Var = this.b;
                    jx8 jx8Var = new jx8(i72Var, b);
                    qg2 qg2Var = new qg2((byte) 9);
                    kfi kfiVar = new kfi();
                    if (this.c.i(wo4Var)) {
                        vo4 a2 = wo4Var.a();
                        a2.s = ch7.n("application/x-media3-cues");
                        a2.k = wo4Var.t;
                        a2.T = this.c.w(wo4Var);
                        wo4Var = new wo4(a2);
                    }
                    wo4 wo4Var2 = wo4Var;
                    int i2 = i + 1;
                    String uri = ((ou6) xp5Var.get(i)).a.toString();
                    du6 du6Var = new du6();
                    gu6 gu6Var2 = new gu6();
                    List list = Collections.EMPTY_LIST;
                    sn4 sn4Var = xp5.b;
                    da9 da9Var = da9.e;
                    iu6 iu6Var = new iu6();
                    mu6 mu6Var = mu6.d;
                    Uri parse = uri == null ? null : Uri.parse(uri);
                    d7i.q(gu6Var2.b == null || gu6Var2.a != null);
                    pu6 pu6Var3 = new pu6("", new fu6(du6Var), parse != null ? new ku6(parse, null, gu6Var2.a != null ? new hu6(gu6Var2) : null, null, list, null, da9Var, -9223372036854775807L) : null, new ju6(iu6Var), xu6.M, mu6Var);
                    pu6Var3.b.getClass();
                    ki0VarArr[i2] = new xx8(pu6Var3, yg2Var, jx8Var, qg2Var.r(pu6Var3), kfiVar, TLObject.FLAG_20, wo4Var2);
                }
                d = new i47(ki0VarArr);
            }
            boolean z = this.d;
            fu6 fu6Var = pu6Var2.e;
            if (fu6Var.b != 0 || fu6Var.d != Long.MIN_VALUE || fu6Var.f) {
                s24 s24Var = new s24(d);
                fu6 fu6Var2 = pu6Var2.e;
                d7i.q(!s24Var.c);
                s24Var.e = fu6Var2.a();
                d7i.q(!s24Var.c);
                s24Var.b = z;
                s24Var.c = true;
                d = new zi2(s24Var);
            }
            pu6Var2.b.getClass();
            if (pu6Var2.b.d == null) {
                return d;
            }
            dog.g("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            d7a.q(e);
            return null;
        }
    }
}
