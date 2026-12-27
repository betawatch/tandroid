// default package

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class us5 {
    public final q26 a;
    public final xef b;
    public final pf3 c;
    public final r06 d;
    public final r06 e;
    public final r06 f;
    public final r06 g;
    public final HashSet h;
    public final HashSet i;
    public final tzb j;
    public boolean k;
    public String l;
    public r06 m;

    public us5(vv6 vv6Var, yg3 yg3Var, xef xefVar, pf3 pf3Var) {
        this.a = new q26(new s55((Object) vv6Var, (byte) 15));
        this.b = xefVar;
        this.c = pf3Var;
        r06 c = yg3Var.c(0);
        c.getClass();
        this.d = c;
        r06 c2 = yg3Var.c(1);
        c2.getClass();
        this.e = c2;
        r06 c3 = yg3Var.c(2);
        c3.getClass();
        this.f = c3;
        r06 c4 = yg3Var.c(3);
        c4.getClass();
        this.g = c4;
        v2h.q(!c.isEmpty());
        qt5 qt5Var = (qt5) c.get(0);
        qt5Var.getClass();
        this.h = new HashSet(qt5Var.a());
        this.i = new HashSet();
        this.j = new tzb(new Handler(ufe.B(), null));
        this.l = ((qt5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, rkb rkbVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = rkbVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(rkbVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(qkb qkbVar, List list, p06 p06Var, p06 p06Var2) {
        Uri build;
        rkb rkbVar = qkbVar.c;
        v06 v06Var = rkbVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qt5 qt5Var = (qt5) it.next();
            Uri uri = (Uri) qt5Var.b.get(qkbVar.a);
            String str = qt5Var.a.b;
            uri.getClass();
            if (v06Var.containsKey(str)) {
                build = (Uri) v06Var.get(str);
                build.getClass();
            } else {
                build = b(uri, rkbVar).build();
            }
            if (build != null) {
                p06Var.c(build);
                p06Var2.c(uri);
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
        this.j.g(new xe5(this, str, (byte) 13), j);
        return true;
    }

    public final void c(long j) {
        String str = this.l;
        yg3 yg3Var = (yg3) this.b.b;
        boolean z = j == -9223372036854775807L && yg3Var.M == null;
        for (xg3 xg3Var : yg3Var.d.values()) {
            Uri b = j != -9223372036854775807L ? xg3Var.a.b() : null;
            if (b == null) {
                xg3Var.f(str, z);
            } else {
                xg3Var.a(j, b, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        uv4 listIterator = this.m.listIterator(0);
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
        q26 q26Var = this.a;
        fa7 fa7Var = (fa7) q26Var.j;
        if (fa7Var != null) {
            fa7Var.i0(null);
            q26Var.j = null;
        }
        tzb tzbVar = (tzb) q26Var.i;
        if (tzbVar != null) {
            tzbVar.h();
            q26Var.i = null;
        }
        q26Var.f = null;
        q26Var.h = null;
        q26Var.g = null;
        q26Var.a = false;
        this.j.h();
        this.k = false;
    }
}
