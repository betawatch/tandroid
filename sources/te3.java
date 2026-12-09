// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class te3 implements m57 {
    public final ao2 a;
    public final i37 b;
    public zrf c;

    public te3(Context context, nd3 nd3Var) {
        i37 i37Var = new i37(context, (byte) 19);
        zrf zrfVar = new zrf((byte) 17);
        this.b = i37Var;
        this.c = zrfVar;
        ao2 ao2Var = new ao2(nd3Var, zrfVar);
        this.a = ao2Var;
        if (i37Var != ((i37) ao2Var.e)) {
            ao2Var.e = i37Var;
            ((HashMap) ao2Var.c).clear();
            ((HashMap) ao2Var.d).clear();
        }
    }

    public static m57 e(Class cls, i37 i37Var) {
        try {
            return (m57) cls.getConstructor(o93.class).newInstance(i37Var);
        } catch (Exception e) {
            zma.k(e);
            return null;
        }
    }

    @Override // m57
    public final m57 a() {
        ao2 ao2Var = this.a;
        synchronized (((nd3) ao2Var.b)) {
        }
        Iterator it = ((HashMap) ao2Var.d).values().iterator();
        while (it.hasNext()) {
            ((m57) it.next()).a();
        }
        return this;
    }

    @Override // m57
    public final m57 b() {
        synchronized (((nd3) this.a.b)) {
        }
        return this;
    }

    @Override // m57
    public final m57 c(zrf zrfVar) {
        this.c = zrfVar;
        ao2 ao2Var = this.a;
        ao2Var.f = zrfVar;
        nd3 nd3Var = (nd3) ao2Var.b;
        synchronized (nd3Var) {
            nd3Var.b = zrfVar;
        }
        Iterator it = ((HashMap) ao2Var.d).values().iterator();
        while (it.hasNext()) {
            ((m57) it.next()).c(zrfVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m57
    public final ai0 d(yy6 yy6Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        ky6 ky6Var;
        String str2;
        py6 py6Var;
        yy6 yy6Var2 = yy6Var;
        yy6Var2.b.getClass();
        String scheme = yy6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(yy6Var2.b.b, "application/x-image-uri");
        ty6 ty6Var = yy6Var2.b;
        if (equals) {
            long j2 = ty6Var.h;
            String str3 = wkc.a;
            throw null;
        }
        int M = wkc.M(ty6Var.a, ty6Var.b);
        if (yy6Var2.b.h != -9223372036854775807L) {
            nd3 nd3Var = (nd3) this.a.b;
            synchronized (nd3Var) {
                nd3Var.c = true;
            }
            this.a.G();
        }
        try {
            ao2 ao2Var = this.a;
            HashMap hashMap = (HashMap) ao2Var.d;
            m57 m57Var = (m57) hashMap.get(Integer.valueOf(M));
            if (m57Var == null) {
                m57Var = (m57) ao2Var.s(M).get();
                m57Var.c((zrf) ao2Var.f);
                m57Var.a();
                m57Var.b();
                hashMap.put(Integer.valueOf(M), m57Var);
            }
            ry6 a = yy6Var2.c.a();
            sy6 sy6Var = yy6Var2.c;
            if (sy6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (sy6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (sy6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (sy6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (sy6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            sy6 sy6Var2 = new sy6(a);
            if (sy6Var2.equals(yy6Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                py6 py6Var2 = new py6();
                List list = Collections.EMPTY_LIST;
                au5 au5Var = cu5.b;
                cu5 cu5Var = mh9.e;
                uy6 uy6Var = uy6.d;
                my6 a2 = yy6Var2.e.a();
                String str4 = yy6Var2.a;
                gz6 gz6Var = yy6Var2.d;
                yy6Var2.c.a();
                uy6 uy6Var2 = yy6Var2.f;
                ty6 ty6Var2 = yy6Var2.b;
                if (ty6Var2 != null) {
                    String str5 = ty6Var2.f;
                    String str6 = ty6Var2.b;
                    Uri uri3 = ty6Var2.a;
                    list = ty6Var2.e;
                    cu5Var = ty6Var2.g;
                    uri = null;
                    qy6 qy6Var = ty6Var2.c;
                    if (qy6Var != null) {
                        i = 0;
                        py6 py6Var3 = new py6();
                        z = true;
                        py6Var3.a = qy6Var.a;
                        py6Var3.b = qy6Var.b;
                        py6Var3.c = qy6Var.c;
                        py6Var3.d = qy6Var.d;
                        py6Var3.e = qy6Var.e;
                        py6Var3.f = qy6Var.f;
                        py6Var3.g = qy6Var.g;
                        py6Var3.h = qy6Var.h;
                        py6Var = py6Var3;
                    } else {
                        z = true;
                        i = 0;
                        py6Var = new py6();
                    }
                    ky6 ky6Var2 = ty6Var2.d;
                    j = ty6Var2.h;
                    py6Var2 = py6Var;
                    ky6Var = ky6Var2;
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
                    ky6Var = null;
                    str2 = null;
                }
                List list2 = list;
                cu5 cu5Var2 = cu5Var;
                ry6 a3 = sy6Var2.a();
                p5f.p((py6Var2.b == null || py6Var2.a != null) ? z : i);
                ty6 ty6Var3 = uri2 != null ? new ty6(uri2, str, py6Var2.a != null ? new qy6(py6Var2) : uri, ky6Var, list2, str2, cu5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                oy6 oy6Var = new oy6(a2);
                sy6 sy6Var3 = new sy6(a3);
                if (gz6Var == null) {
                    gz6Var = gz6.M;
                }
                yy6Var2 = new yy6(str7, oy6Var, ty6Var3, sy6Var3, gz6Var, uy6Var2);
            }
            ai0 d = m57Var.d(yy6Var2);
            cu5 cu5Var3 = yy6Var2.b.g;
            if (!cu5Var3.isEmpty()) {
                ai0[] ai0VarArr = new ai0[cu5Var3.size() + 1];
                ai0VarArr[i] = d;
                for (int i2 = i; i2 < cu5Var3.size(); i2++) {
                    tr4 tr4Var = new tr4();
                    tr4Var.s = gm7.n(((xy6) cu5Var3.get(i2)).b);
                    tr4Var.d = ((xy6) cu5Var3.get(i2)).c;
                    tr4Var.e = ((xy6) cu5Var3.get(i2)).d;
                    tr4Var.f = ((xy6) cu5Var3.get(i2)).e;
                    tr4Var.b = ((xy6) cu5Var3.get(i2)).f;
                    tr4Var.a = ((xy6) cu5Var3.get(i2)).g;
                    ur4 ur4Var = new ur4(tr4Var);
                    n92 n92Var = new n92((Object) this, (Object) ur4Var, (byte) 22);
                    i37 i37Var = this.b;
                    p68 p68Var = new p68(n92Var, (byte) 22);
                    j37 j37Var = new j37();
                    egf egfVar = new egf((byte) 17);
                    if (this.c.j(ur4Var)) {
                        tr4 a4 = ur4Var.a();
                        a4.s = gm7.n("application/x-media3-cues");
                        a4.k = ur4Var.t;
                        a4.T = this.c.A(ur4Var);
                        ur4Var = new ur4(a4);
                    }
                    ur4 ur4Var2 = ur4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((xy6) cu5Var3.get(i2)).a.toString();
                    my6 my6Var = new my6();
                    py6 py6Var4 = new py6();
                    List list3 = Collections.EMPTY_LIST;
                    au5 au5Var2 = cu5.b;
                    mh9 mh9Var = mh9.e;
                    ry6 ry6Var = new ry6();
                    uy6 uy6Var3 = uy6.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    p5f.p((py6Var4.b == null || py6Var4.a != null) ? z : i);
                    yy6 yy6Var3 = new yy6("", new oy6(my6Var), parse != null ? new ty6(parse, null, py6Var4.a != null ? new qy6(py6Var4) : uri, null, list3, null, mh9Var, -9223372036854775807L) : uri, new sy6(ry6Var), gz6.M, uy6Var3);
                    yy6Var3.b.getClass();
                    ai0VarArr[i3] = new p49(yy6Var3, i37Var, p68Var, j37Var.J(yy6Var3), egfVar, TLObject.FLAG_20, ur4Var2);
                }
                d = new b97(ai0VarArr);
            }
            oy6 oy6Var2 = yy6Var2.e;
            if (oy6Var2.b != 0 || oy6Var2.d != Long.MIN_VALUE || oy6Var2.f) {
                oy oyVar = new oy(d);
                oy6 oy6Var3 = yy6Var2.e;
                p5f.p(!oyVar.b);
                oyVar.d = oy6Var3.a();
                p5f.p(!oyVar.b);
                oyVar.b = z;
                d = new ml2(oyVar);
            }
            yy6Var2.b.getClass();
            if (yy6Var2.b.d == null) {
                return d;
            }
            ood.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            zma.k(e);
            return null;
        }
    }
}
