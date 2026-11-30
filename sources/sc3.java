// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sc3 implements y07 {
    public final jm2 a;
    public final th2 b;
    public rlf c;

    public sc3(Context context, mb3 mb3Var) {
        th2 th2Var = new th2(context);
        rlf rlfVar = new rlf((byte) 17);
        this.b = th2Var;
        this.c = rlfVar;
        jm2 jm2Var = new jm2(mb3Var, rlfVar);
        this.a = jm2Var;
        if (th2Var != ((th2) jm2Var.e)) {
            jm2Var.e = th2Var;
            ((HashMap) jm2Var.c).clear();
            ((HashMap) jm2Var.d).clear();
        }
    }

    public static y07 e(Class cls, th2 th2Var) {
        try {
            return (y07) cls.getConstructor(o73.class).newInstance(th2Var);
        } catch (Exception e) {
            eu9.l(e);
            return null;
        }
    }

    @Override // y07
    public final y07 a() {
        jm2 jm2Var = this.a;
        synchronized (((mb3) jm2Var.b)) {
        }
        Iterator it = ((HashMap) jm2Var.d).values().iterator();
        while (it.hasNext()) {
            ((y07) it.next()).a();
        }
        return this;
    }

    @Override // y07
    public final y07 b() {
        synchronized (((mb3) this.a.b)) {
        }
        return this;
    }

    @Override // y07
    public final y07 c(rlf rlfVar) {
        this.c = rlfVar;
        jm2 jm2Var = this.a;
        jm2Var.f = rlfVar;
        mb3 mb3Var = (mb3) jm2Var.b;
        synchronized (mb3Var) {
            mb3Var.b = rlfVar;
        }
        Iterator it = ((HashMap) jm2Var.d).values().iterator();
        while (it.hasNext()) {
            ((y07) it.next()).c(rlfVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y07
    public final rg0 d(ju6 ju6Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        vt6 vt6Var;
        String str2;
        au6 au6Var;
        ju6 ju6Var2 = ju6Var;
        ju6Var2.b.getClass();
        String scheme = ju6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(ju6Var2.b.b, "application/x-image-uri");
        eu6 eu6Var = ju6Var2.b;
        if (equals) {
            long j2 = eu6Var.h;
            String str3 = xec.a;
            throw null;
        }
        int M = xec.M(eu6Var.a, eu6Var.b);
        if (ju6Var2.b.h != -9223372036854775807L) {
            mb3 mb3Var = (mb3) this.a.b;
            synchronized (mb3Var) {
                mb3Var.c = true;
            }
            this.a.F();
        }
        try {
            jm2 jm2Var = this.a;
            HashMap hashMap = (HashMap) jm2Var.d;
            y07 y07Var = (y07) hashMap.get(Integer.valueOf(M));
            if (y07Var == null) {
                y07Var = (y07) jm2Var.s(M).get();
                y07Var.c((rlf) jm2Var.f);
                y07Var.a();
                y07Var.b();
                hashMap.put(Integer.valueOf(M), y07Var);
            }
            cu6 a = ju6Var2.c.a();
            du6 du6Var = ju6Var2.c;
            if (du6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (du6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (du6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (du6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (du6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            du6 du6Var2 = new du6(a);
            if (du6Var2.equals(ju6Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                au6 au6Var2 = new au6();
                List list = Collections.EMPTY_LIST;
                mp5 mp5Var = op5.b;
                op5 op5Var = rb9.e;
                fu6 fu6Var = fu6.d;
                xt6 a2 = ju6Var2.e.a();
                String str4 = ju6Var2.a;
                ru6 ru6Var = ju6Var2.d;
                ju6Var2.c.a();
                fu6 fu6Var2 = ju6Var2.f;
                eu6 eu6Var2 = ju6Var2.b;
                if (eu6Var2 != null) {
                    String str5 = eu6Var2.f;
                    String str6 = eu6Var2.b;
                    Uri uri3 = eu6Var2.a;
                    list = eu6Var2.e;
                    op5Var = eu6Var2.g;
                    uri = null;
                    bu6 bu6Var = eu6Var2.c;
                    if (bu6Var != null) {
                        i = 0;
                        au6 au6Var3 = new au6();
                        z = true;
                        au6Var3.a = bu6Var.a;
                        au6Var3.b = bu6Var.b;
                        au6Var3.c = bu6Var.c;
                        au6Var3.d = bu6Var.d;
                        au6Var3.e = bu6Var.e;
                        au6Var3.f = bu6Var.f;
                        au6Var3.g = bu6Var.g;
                        au6Var3.h = bu6Var.h;
                        au6Var = au6Var3;
                    } else {
                        z = true;
                        i = 0;
                        au6Var = new au6();
                    }
                    vt6 vt6Var2 = eu6Var2.d;
                    j = eu6Var2.h;
                    au6Var2 = au6Var;
                    vt6Var = vt6Var2;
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
                    vt6Var = null;
                    str2 = null;
                }
                List list2 = list;
                op5 op5Var2 = op5Var;
                cu6 a3 = du6Var2.a();
                yye.p((au6Var2.b == null || au6Var2.a != null) ? z : i);
                eu6 eu6Var3 = uri2 != null ? new eu6(uri2, str, au6Var2.a != null ? new bu6(au6Var2) : uri, vt6Var, list2, str2, op5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                zt6 zt6Var = new zt6(a2);
                du6 du6Var3 = new du6(a3);
                if (ru6Var == null) {
                    ru6Var = ru6.M;
                }
                ju6Var2 = new ju6(str7, zt6Var, eu6Var3, du6Var3, ru6Var, fu6Var2);
            }
            rg0 d = y07Var.d(ju6Var2);
            op5 op5Var3 = ju6Var2.b.g;
            if (!op5Var3.isEmpty()) {
                rg0[] rg0VarArr = new rg0[op5Var3.size() + 1];
                rg0VarArr[i] = d;
                for (int i2 = i; i2 < op5Var3.size(); i2++) {
                    hp4 hp4Var = new hp4();
                    hp4Var.s = lh7.n(((iu6) op5Var3.get(i2)).b);
                    hp4Var.d = ((iu6) op5Var3.get(i2)).c;
                    hp4Var.e = ((iu6) op5Var3.get(i2)).d;
                    hp4Var.f = ((iu6) op5Var3.get(i2)).e;
                    hp4Var.b = ((iu6) op5Var3.get(i2)).f;
                    hp4Var.a = ((iu6) op5Var3.get(i2)).g;
                    ip4 ip4Var = new ip4(hp4Var);
                    w72 w72Var = new w72((Object) this, (Object) ip4Var, (byte) 22);
                    th2 th2Var = this.b;
                    t08 t08Var = new t08(w72Var, (byte) 22);
                    vy6 vy6Var = new vy6();
                    w9f w9fVar = new w9f((byte) 17);
                    if (this.c.j(ip4Var)) {
                        hp4 a4 = ip4Var.a();
                        a4.s = lh7.n("application/x-media3-cues");
                        a4.k = ip4Var.t;
                        a4.T = this.c.y(ip4Var);
                        ip4Var = new ip4(a4);
                    }
                    ip4 ip4Var2 = ip4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((iu6) op5Var3.get(i2)).a.toString();
                    xt6 xt6Var = new xt6();
                    au6 au6Var4 = new au6();
                    List list3 = Collections.EMPTY_LIST;
                    mp5 mp5Var2 = op5.b;
                    rb9 rb9Var = rb9.e;
                    cu6 cu6Var = new cu6();
                    fu6 fu6Var3 = fu6.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    yye.p((au6Var4.b == null || au6Var4.a != null) ? z : i);
                    ju6 ju6Var3 = new ju6("", new zt6(xt6Var), parse != null ? new eu6(parse, null, au6Var4.a != null ? new bu6(au6Var4) : uri, null, list3, null, rb9Var, -9223372036854775807L) : uri, new du6(cu6Var), ru6.M, fu6Var3);
                    ju6Var3.b.getClass();
                    rg0VarArr[i3] = new ky8(ju6Var3, th2Var, t08Var, vy6Var.G(ju6Var3), w9fVar, TLObject.FLAG_20, ip4Var2);
                }
                d = new m47(rg0VarArr);
            }
            zt6 zt6Var2 = ju6Var2.e;
            if (zt6Var2.b != 0 || zt6Var2.d != Long.MIN_VALUE || zt6Var2.f) {
                qx qxVar = new qx(d);
                zt6 zt6Var3 = ju6Var2.e;
                yye.p(!qxVar.b);
                qxVar.d = zt6Var3.a();
                yye.p(!qxVar.b);
                qxVar.b = z;
                d = new wj2(qxVar);
            }
            ju6Var2.b.getClass();
            if (ju6Var2.b.d == null) {
                return d;
            }
            bid.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            eu9.l(e);
            return null;
        }
    }
}
