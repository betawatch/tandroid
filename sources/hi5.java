// default package

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hi5 {
    public final cd1 a;
    public final pk6 b;
    public final aa3 c;
    public final xp5 d;
    public final xp5 e;
    public final xp5 f;
    public final xp5 g;
    public final HashSet h;
    public final HashSet i;
    public final reb j;
    public boolean k;
    public String l;
    public xp5 m;

    public hi5(o53 o53Var, kb3 kb3Var, pk6 pk6Var, aa3 aa3Var) {
        this.a = new cd1(new ix4((Object) o53Var, (byte) 15));
        this.b = pk6Var;
        this.c = aa3Var;
        xp5 c = kb3Var.c(0);
        c.getClass();
        this.d = c;
        xp5 c2 = kb3Var.c(1);
        c2.getClass();
        this.e = c2;
        xp5 c3 = kb3Var.c(2);
        c3.getClass();
        this.f = c3;
        xp5 c4 = kb3Var.c(3);
        c4.getClass();
        this.g = c4;
        d7i.q(!c.isEmpty());
        dj5 dj5Var = (dj5) c.get(0);
        dj5Var.getClass();
        this.h = new HashSet(dj5Var.a());
        this.i = new HashSet();
        this.j = new reb(new Handler(ojf.B(), null));
        this.l = ((dj5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, b0b b0bVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = b0bVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(b0bVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(a0b a0bVar, List list, vp5 vp5Var, vp5 vp5Var2) {
        Uri build;
        b0b b0bVar = a0bVar.c;
        bq5 bq5Var = b0bVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dj5 dj5Var = (dj5) it.next();
            Uri uri = (Uri) dj5Var.b.get(a0bVar.a);
            String str = dj5Var.a.b;
            uri.getClass();
            if (bq5Var.containsKey(str)) {
                build = (Uri) bq5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, b0bVar).build();
            }
            if (build != null) {
                vp5Var.c(build);
                vp5Var2.c(uri);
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
        this.j.g(new f65(this, str, (byte) 13), j);
        return true;
    }

    public final void c(long j) {
        String str = this.l;
        kb3 kb3Var = (kb3) this.b.b;
        boolean z = j == -9223372036854775807L && kb3Var.M == null;
        for (jb3 jb3Var : kb3Var.d.values()) {
            Uri b = j != -9223372036854775807L ? jb3Var.a.b() : null;
            if (b == null) {
                jb3Var.f(str, z);
            } else {
                jb3Var.a(j, b, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        sn4 listIterator = this.m.listIterator(0);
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
        cd1 cd1Var = this.a;
        yy6 yy6Var = (yy6) cd1Var.j;
        if (yy6Var != null) {
            yy6Var.h0(null);
            cd1Var.j = null;
        }
        reb rebVar = (reb) cd1Var.i;
        if (rebVar != null) {
            rebVar.h();
            cd1Var.i = null;
        }
        cd1Var.f = null;
        cd1Var.h = null;
        cd1Var.g = null;
        cd1Var.b = false;
        this.j.h();
        this.k = false;
    }
}
