// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class re3 implements a57 {
    public final ao2 a;
    public final w27 b;
    public rrf c;

    public re3(Context context, ld3 ld3Var) {
        w27 w27Var = new w27(context, (byte) 19);
        rrf rrfVar = new rrf((byte) 17);
        this.b = w27Var;
        this.c = rrfVar;
        ao2 ao2Var = new ao2(ld3Var, rrfVar);
        this.a = ao2Var;
        if (w27Var != ((w27) ao2Var.e)) {
            ao2Var.e = w27Var;
            ((HashMap) ao2Var.c).clear();
            ((HashMap) ao2Var.d).clear();
        }
    }

    public static a57 e(Class cls, w27 w27Var) {
        try {
            return (a57) cls.getConstructor(m93.class).newInstance(w27Var);
        } catch (Exception e) {
            sma.l(e);
            return null;
        }
    }

    @Override // a57
    public final a57 a() {
        ao2 ao2Var = this.a;
        synchronized (((ld3) ao2Var.b)) {
        }
        Iterator it = ((HashMap) ao2Var.d).values().iterator();
        while (it.hasNext()) {
            ((a57) it.next()).a();
        }
        return this;
    }

    @Override // a57
    public final a57 b() {
        synchronized (((ld3) this.a.b)) {
        }
        return this;
    }

    @Override // a57
    public final a57 c(rrf rrfVar) {
        this.c = rrfVar;
        ao2 ao2Var = this.a;
        ao2Var.f = rrfVar;
        ld3 ld3Var = (ld3) ao2Var.b;
        synchronized (ld3Var) {
            ld3Var.b = rrfVar;
        }
        Iterator it = ((HashMap) ao2Var.d).values().iterator();
        while (it.hasNext()) {
            ((a57) it.next()).c(rrfVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a57
    public final bi0 d(my6 my6Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        yx6 yx6Var;
        String str2;
        dy6 dy6Var;
        my6 my6Var2 = my6Var;
        my6Var2.b.getClass();
        String scheme = my6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(my6Var2.b.b, "application/x-image-uri");
        hy6 hy6Var = my6Var2.b;
        if (equals) {
            long j2 = hy6Var.h;
            String str3 = nkc.a;
            throw null;
        }
        int M = nkc.M(hy6Var.a, hy6Var.b);
        if (my6Var2.b.h != -9223372036854775807L) {
            ld3 ld3Var = (ld3) this.a.b;
            synchronized (ld3Var) {
                ld3Var.c = true;
            }
            this.a.F();
        }
        try {
            ao2 ao2Var = this.a;
            HashMap hashMap = (HashMap) ao2Var.d;
            a57 a57Var = (a57) hashMap.get(Integer.valueOf(M));
            if (a57Var == null) {
                a57Var = (a57) ao2Var.t(M).get();
                a57Var.c((rrf) ao2Var.f);
                a57Var.a();
                a57Var.b();
                hashMap.put(Integer.valueOf(M), a57Var);
            }
            fy6 a = my6Var2.c.a();
            gy6 gy6Var = my6Var2.c;
            if (gy6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (gy6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (gy6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (gy6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (gy6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            gy6 gy6Var2 = new gy6(a);
            if (gy6Var2.equals(my6Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                dy6 dy6Var2 = new dy6();
                List list = Collections.EMPTY_LIST;
                zt5 zt5Var = bu5.b;
                bu5 bu5Var = dh9.e;
                iy6 iy6Var = iy6.d;
                ay6 a2 = my6Var2.e.a();
                String str4 = my6Var2.a;
                uy6 uy6Var = my6Var2.d;
                my6Var2.c.a();
                iy6 iy6Var2 = my6Var2.f;
                hy6 hy6Var2 = my6Var2.b;
                if (hy6Var2 != null) {
                    String str5 = hy6Var2.f;
                    String str6 = hy6Var2.b;
                    Uri uri3 = hy6Var2.a;
                    list = hy6Var2.e;
                    bu5Var = hy6Var2.g;
                    uri = null;
                    ey6 ey6Var = hy6Var2.c;
                    if (ey6Var != null) {
                        i = 0;
                        dy6 dy6Var3 = new dy6();
                        z = true;
                        dy6Var3.a = ey6Var.a;
                        dy6Var3.b = ey6Var.b;
                        dy6Var3.c = ey6Var.c;
                        dy6Var3.d = ey6Var.d;
                        dy6Var3.e = ey6Var.e;
                        dy6Var3.f = ey6Var.f;
                        dy6Var3.g = ey6Var.g;
                        dy6Var3.h = ey6Var.h;
                        dy6Var = dy6Var3;
                    } else {
                        z = true;
                        i = 0;
                        dy6Var = new dy6();
                    }
                    yx6 yx6Var2 = hy6Var2.d;
                    j = hy6Var2.h;
                    dy6Var2 = dy6Var;
                    yx6Var = yx6Var2;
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
                    yx6Var = null;
                    str2 = null;
                }
                List list2 = list;
                bu5 bu5Var2 = bu5Var;
                fy6 a3 = gy6Var2.a();
                g5f.p((dy6Var2.b == null || dy6Var2.a != null) ? z : i);
                hy6 hy6Var3 = uri2 != null ? new hy6(uri2, str, dy6Var2.a != null ? new ey6(dy6Var2) : uri, yx6Var, list2, str2, bu5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                cy6 cy6Var = new cy6(a2);
                gy6 gy6Var3 = new gy6(a3);
                if (uy6Var == null) {
                    uy6Var = uy6.M;
                }
                my6Var2 = new my6(str7, cy6Var, hy6Var3, gy6Var3, uy6Var, iy6Var2);
            }
            bi0 d = a57Var.d(my6Var2);
            bu5 bu5Var3 = my6Var2.b.g;
            if (!bu5Var3.isEmpty()) {
                bi0[] bi0VarArr = new bi0[bu5Var3.size() + 1];
                bi0VarArr[i] = d;
                for (int i2 = i; i2 < bu5Var3.size(); i2++) {
                    rr4 rr4Var = new rr4();
                    rr4Var.s = tl7.n(((ly6) bu5Var3.get(i2)).b);
                    rr4Var.d = ((ly6) bu5Var3.get(i2)).c;
                    rr4Var.e = ((ly6) bu5Var3.get(i2)).d;
                    rr4Var.f = ((ly6) bu5Var3.get(i2)).e;
                    rr4Var.b = ((ly6) bu5Var3.get(i2)).f;
                    rr4Var.a = ((ly6) bu5Var3.get(i2)).g;
                    sr4 sr4Var = new sr4(rr4Var);
                    l92 l92Var = new l92((Object) this, (Object) sr4Var, (byte) 22);
                    w27 w27Var = this.b;
                    e68 e68Var = new e68(l92Var, (byte) 22);
                    x27 x27Var = new x27();
                    wff wffVar = new wff((byte) 17);
                    if (this.c.j(sr4Var)) {
                        rr4 a4 = sr4Var.a();
                        a4.s = tl7.n("application/x-media3-cues");
                        a4.k = sr4Var.t;
                        a4.T = this.c.A(sr4Var);
                        sr4Var = new sr4(a4);
                    }
                    sr4 sr4Var2 = sr4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((ly6) bu5Var3.get(i2)).a.toString();
                    ay6 ay6Var = new ay6();
                    dy6 dy6Var4 = new dy6();
                    List list3 = Collections.EMPTY_LIST;
                    zt5 zt5Var2 = bu5.b;
                    dh9 dh9Var = dh9.e;
                    fy6 fy6Var = new fy6();
                    iy6 iy6Var3 = iy6.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    g5f.p((dy6Var4.b == null || dy6Var4.a != null) ? z : i);
                    my6 my6Var3 = new my6("", new cy6(ay6Var), parse != null ? new hy6(parse, null, dy6Var4.a != null ? new ey6(dy6Var4) : uri, null, list3, null, dh9Var, -9223372036854775807L) : uri, new gy6(fy6Var), uy6.M, iy6Var3);
                    my6Var3.b.getClass();
                    bi0VarArr[i3] = new e49(my6Var3, w27Var, e68Var, x27Var.H(my6Var3), wffVar, TLObject.FLAG_20, sr4Var2);
                }
                d = new p87(bi0VarArr);
            }
            cy6 cy6Var2 = my6Var2.e;
            if (cy6Var2.b != 0 || cy6Var2.d != Long.MIN_VALUE || cy6Var2.f) {
                ny nyVar = new ny(d);
                cy6 cy6Var3 = my6Var2.e;
                g5f.p(!nyVar.b);
                nyVar.d = cy6Var3.a();
                g5f.p(!nyVar.b);
                nyVar.b = z;
                d = new ml2(nyVar);
            }
            my6Var2.b.getClass();
            if (my6Var2.b.d == null) {
                return d;
            }
            hod.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            sma.l(e);
            return null;
        }
    }
}
