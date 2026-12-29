// default package

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jn5 {
    public final xd1 a;
    public final be3 b;
    public final uc3 c;
    public final fv5 d;
    public final fv5 e;
    public final fv5 f;
    public final fv5 g;
    public final HashSet h;
    public final HashSet i;
    public final krb j;
    public boolean k;
    public String l;
    public fv5 m;

    public jn5(zd3 zd3Var, fe3 fe3Var, be3 be3Var, uc3 uc3Var) {
        this.a = new xd1(new t15((Object) zd3Var, (byte) 15));
        this.b = be3Var;
        this.c = uc3Var;
        fv5 c = fe3Var.c(0);
        c.getClass();
        this.d = c;
        fv5 c2 = fe3Var.c(1);
        c2.getClass();
        this.e = c2;
        fv5 c3 = fe3Var.c(2);
        c3.getClass();
        this.f = c3;
        fv5 c4 = fe3Var.c(3);
        c4.getClass();
        this.g = c4;
        wyh.q(!c.isEmpty());
        fo5 fo5Var = (fo5) c.get(0);
        fo5Var.getClass();
        this.h = new HashSet(fo5Var.a());
        this.i = new HashSet();
        this.j = new krb(new Handler(lbf.B(), null));
        this.l = ((fo5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, bcb bcbVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = bcbVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(bcbVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(acb acbVar, List list, dv5 dv5Var, dv5 dv5Var2) {
        Uri build;
        bcb bcbVar = acbVar.c;
        jv5 jv5Var = bcbVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fo5 fo5Var = (fo5) it.next();
            Uri uri = (Uri) fo5Var.b.get(acbVar.a);
            String str = fo5Var.a.b;
            uri.getClass();
            if (jv5Var.containsKey(str)) {
                build = (Uri) jv5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, bcbVar).build();
            }
            if (build != null) {
                dv5Var.c(build);
                dv5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (!this.k || this.m == null) {
            return false;
        }
        String str = this.l;
        e(j);
        if (this.l.equals(str)) {
            return false;
        }
        this.i.add(str);
        this.j.g(new va5(this, str, (byte) 13), j);
        return true;
    }

    public final void c(long j) {
        String str = this.l;
        fe3 fe3Var = (fe3) this.b.b;
        boolean z = j == -9223372036854775807L && fe3Var.M == null;
        for (ee3 ee3Var : fe3Var.d.values()) {
            Uri b = j != -9223372036854775807L ? ee3Var.a.b() : null;
            if (b == null) {
                ee3Var.f(str, z);
            } else {
                ee3Var.a(j, b, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        yr4 listIterator = this.m.listIterator(0);
        while (true) {
            if (!listIterator.hasNext()) {
                break;
            }
            String str2 = (String) listIterator.next();
            if (j == -9223372036854775807L || !str2.equals(str)) {
                if (this.h.contains(str2) && !this.i.contains(str2)) {
                    this.l = str2;
                    break;
                }
            }
        }
        if (this.l.equals(str)) {
            return;
        }
        c(j);
    }

    public final void f() {
        xd1 xd1Var = this.a;
        d57 d57Var = (d57) xd1Var.j;
        if (d57Var != null) {
            d57Var.Y(null);
            xd1Var.j = null;
        }
        krb krbVar = (krb) xd1Var.i;
        if (krbVar != null) {
            krbVar.h();
            xd1Var.i = null;
        }
        xd1Var.f = null;
        xd1Var.h = null;
        xd1Var.g = null;
        xd1Var.b = false;
        this.j.h();
        this.k = false;
    }
}
