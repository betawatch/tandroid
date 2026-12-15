// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ff3 implements v57 {
    public final mo2 a;
    public final r37 b;
    public ktf c;

    public ff3(Context context, zd3 zd3Var) {
        r37 r37Var = new r37(context, (byte) 19);
        ktf ktfVar = new ktf((byte) 17);
        this.b = r37Var;
        this.c = ktfVar;
        mo2 mo2Var = new mo2(zd3Var, ktfVar);
        this.a = mo2Var;
        if (r37Var != ((r37) mo2Var.e)) {
            mo2Var.e = r37Var;
            ((HashMap) mo2Var.c).clear();
            ((HashMap) mo2Var.d).clear();
        }
    }

    public static v57 e(Class cls, r37 r37Var) {
        try {
            return (v57) cls.getConstructor(aa3.class).newInstance(r37Var);
        } catch (Exception e) {
            gja.l(e);
            return null;
        }
    }

    @Override // v57
    public final v57 a() {
        mo2 mo2Var = this.a;
        synchronized (((zd3) mo2Var.b)) {
        }
        Iterator it = ((HashMap) mo2Var.d).values().iterator();
        while (it.hasNext()) {
            ((v57) it.next()).a();
        }
        return this;
    }

    @Override // v57
    public final v57 b() {
        synchronized (((zd3) this.a.b)) {
        }
        return this;
    }

    @Override // v57
    public final v57 c(ktf ktfVar) {
        this.c = ktfVar;
        mo2 mo2Var = this.a;
        mo2Var.f = ktfVar;
        zd3 zd3Var = (zd3) mo2Var.b;
        synchronized (zd3Var) {
            zd3Var.b = ktfVar;
        }
        Iterator it = ((HashMap) mo2Var.d).values().iterator();
        while (it.hasNext()) {
            ((v57) it.next()).c(ktfVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v57
    public final bi0 d(hz6 hz6Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        ty6 ty6Var;
        String str2;
        yy6 yy6Var;
        hz6 hz6Var2 = hz6Var;
        hz6Var2.b.getClass();
        String scheme = hz6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(hz6Var2.b.b, "application/x-image-uri");
        cz6 cz6Var = hz6Var2.b;
        if (equals) {
            long j2 = cz6Var.h;
            String str3 = gmc.a;
            throw null;
        }
        int M = gmc.M(cz6Var.a, cz6Var.b);
        if (hz6Var2.b.h != -9223372036854775807L) {
            zd3 zd3Var = (zd3) this.a.b;
            synchronized (zd3Var) {
                zd3Var.c = true;
            }
            this.a.G();
        }
        try {
            mo2 mo2Var = this.a;
            HashMap hashMap = (HashMap) mo2Var.d;
            v57 v57Var = (v57) hashMap.get(Integer.valueOf(M));
            if (v57Var == null) {
                v57Var = (v57) mo2Var.s(M).get();
                v57Var.c((ktf) mo2Var.f);
                v57Var.a();
                v57Var.b();
                hashMap.put(Integer.valueOf(M), v57Var);
            }
            az6 a = hz6Var2.c.a();
            bz6 bz6Var = hz6Var2.c;
            if (bz6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (bz6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (bz6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (bz6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (bz6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            bz6 bz6Var2 = new bz6(a);
            if (bz6Var2.equals(hz6Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                yy6 yy6Var2 = new yy6();
                List list = Collections.EMPTY_LIST;
                uu5 uu5Var = wu5.b;
                wu5 wu5Var = fi9.e;
                dz6 dz6Var = dz6.d;
                vy6 a2 = hz6Var2.e.a();
                String str4 = hz6Var2.a;
                pz6 pz6Var = hz6Var2.d;
                hz6Var2.c.a();
                dz6 dz6Var2 = hz6Var2.f;
                cz6 cz6Var2 = hz6Var2.b;
                if (cz6Var2 != null) {
                    String str5 = cz6Var2.f;
                    String str6 = cz6Var2.b;
                    Uri uri3 = cz6Var2.a;
                    list = cz6Var2.e;
                    wu5Var = cz6Var2.g;
                    uri = null;
                    zy6 zy6Var = cz6Var2.c;
                    if (zy6Var != null) {
                        i = 0;
                        yy6 yy6Var3 = new yy6();
                        z = true;
                        yy6Var3.a = zy6Var.a;
                        yy6Var3.b = zy6Var.b;
                        yy6Var3.c = zy6Var.c;
                        yy6Var3.d = zy6Var.d;
                        yy6Var3.e = zy6Var.e;
                        yy6Var3.f = zy6Var.f;
                        yy6Var3.g = zy6Var.g;
                        yy6Var3.h = zy6Var.h;
                        yy6Var = yy6Var3;
                    } else {
                        z = true;
                        i = 0;
                        yy6Var = new yy6();
                    }
                    ty6 ty6Var2 = cz6Var2.d;
                    j = cz6Var2.h;
                    yy6Var2 = yy6Var;
                    ty6Var = ty6Var2;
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
                    ty6Var = null;
                    str2 = null;
                }
                List list2 = list;
                wu5 wu5Var2 = wu5Var;
                az6 a3 = bz6Var2.a();
                a7f.p((yy6Var2.b == null || yy6Var2.a != null) ? z : i);
                cz6 cz6Var3 = uri2 != null ? new cz6(uri2, str, yy6Var2.a != null ? new zy6(yy6Var2) : uri, ty6Var, list2, str2, wu5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                xy6 xy6Var = new xy6(a2);
                bz6 bz6Var3 = new bz6(a3);
                if (pz6Var == null) {
                    pz6Var = pz6.M;
                }
                hz6Var2 = new hz6(str7, xy6Var, cz6Var3, bz6Var3, pz6Var, dz6Var2);
            }
            bi0 d = v57Var.d(hz6Var2);
            wu5 wu5Var3 = hz6Var2.b.g;
            if (!wu5Var3.isEmpty()) {
                bi0[] bi0VarArr = new bi0[wu5Var3.size() + 1];
                bi0VarArr[i] = d;
                for (int i2 = i; i2 < wu5Var3.size(); i2++) {
                    es4 es4Var = new es4();
                    es4Var.s = qm7.n(((gz6) wu5Var3.get(i2)).b);
                    es4Var.d = ((gz6) wu5Var3.get(i2)).c;
                    es4Var.e = ((gz6) wu5Var3.get(i2)).d;
                    es4Var.f = ((gz6) wu5Var3.get(i2)).e;
                    es4Var.b = ((gz6) wu5Var3.get(i2)).f;
                    es4Var.a = ((gz6) wu5Var3.get(i2)).g;
                    fs4 fs4Var = new fs4(es4Var);
                    l92 l92Var = new l92((Object) this, (Object) fs4Var, (byte) 22);
                    r37 r37Var = this.b;
                    u78 u78Var = new u78(l92Var, (byte) 21);
                    s37 s37Var = new s37();
                    ohf ohfVar = new ohf((byte) 17);
                    if (this.c.g(fs4Var)) {
                        es4 a4 = fs4Var.a();
                        a4.s = qm7.n("application/x-media3-cues");
                        a4.k = fs4Var.t;
                        a4.T = this.c.y(fs4Var);
                        fs4Var = new fs4(a4);
                    }
                    fs4 fs4Var2 = fs4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((gz6) wu5Var3.get(i2)).a.toString();
                    vy6 vy6Var = new vy6();
                    yy6 yy6Var4 = new yy6();
                    List list3 = Collections.EMPTY_LIST;
                    uu5 uu5Var2 = wu5.b;
                    fi9 fi9Var = fi9.e;
                    az6 az6Var = new az6();
                    dz6 dz6Var3 = dz6.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    a7f.p((yy6Var4.b == null || yy6Var4.a != null) ? z : i);
                    hz6 hz6Var3 = new hz6("", new xy6(vy6Var), parse != null ? new cz6(parse, null, yy6Var4.a != null ? new zy6(yy6Var4) : uri, null, list3, null, fi9Var, -9223372036854775807L) : uri, new bz6(az6Var), pz6.M, dz6Var3);
                    hz6Var3.b.getClass();
                    bi0VarArr[i3] = new g59(hz6Var3, r37Var, u78Var, s37Var.G(hz6Var3), ohfVar, TLObject.FLAG_20, fs4Var2);
                }
                d = new k97(bi0VarArr);
            }
            xy6 xy6Var2 = hz6Var2.e;
            if (xy6Var2.b != 0 || xy6Var2.d != Long.MIN_VALUE || xy6Var2.f) {
                oy oyVar = new oy(d);
                xy6 xy6Var3 = hz6Var2.e;
                a7f.p(!oyVar.b);
                oyVar.d = xy6Var3.a();
                a7f.p(!oyVar.b);
                oyVar.b = z;
                d = new yl2(oyVar);
            }
            hz6Var2.b.getClass();
            if (hz6Var2.b.d == null) {
                return d;
            }
            zpd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            gja.l(e);
            return null;
        }
    }
}
