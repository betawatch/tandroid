// default package

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class pk5 {
    public final e8b a;
    public final if9 b;
    public final kc3 c;
    public final js5 d;
    public final js5 e;
    public final js5 f;
    public final js5 g;
    public final HashSet h;
    public final HashSet i;
    public final tmb j;
    public boolean k;
    public String l;
    public js5 m;

    public pk5(uu2 uu2Var, ld3 ld3Var, if9 if9Var, kc3 kc3Var) {
        this.a = new e8b(new o35((Object) uu2Var, (byte) 11));
        this.b = if9Var;
        this.c = kc3Var;
        js5 c = ld3Var.c(0);
        c.getClass();
        this.d = c;
        js5 c2 = ld3Var.c(1);
        c2.getClass();
        this.e = c2;
        js5 c3 = ld3Var.c(2);
        c3.getClass();
        this.f = c3;
        js5 c4 = ld3Var.c(3);
        c4.getClass();
        this.g = c4;
        w2f.p(!c.isEmpty());
        ll5 ll5Var = (ll5) c.get(0);
        ll5Var.getClass();
        this.h = new HashSet(ll5Var.a());
        this.i = new HashSet();
        this.j = new tmb(new Handler(hic.z(), null));
        this.l = ((ll5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, b8b b8bVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = b8bVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(b8bVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(a8b a8bVar, List list, gs5 gs5Var, gs5 gs5Var2) {
        Uri build;
        b8b b8bVar = a8bVar.c;
        ns5 ns5Var = b8bVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ll5 ll5Var = (ll5) it.next();
            Uri uri = (Uri) ll5Var.b.get(a8bVar.a);
            String str = ll5Var.a.b;
            uri.getClass();
            if (ns5Var.containsKey(str)) {
                build = (Uri) ns5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, b8bVar).build();
            }
            if (build != null) {
                gs5Var.c(build);
                gs5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        byte b = 0;
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.a.postDelayed(new ok5(this, str, b), j);
                return true;
            }
        }
        return false;
    }

    public final void c(long j) {
        String str = this.l;
        ld3 ld3Var = (ld3) this.b.b;
        boolean z = j == -9223372036854775807L && ld3Var.J == null;
        for (kd3 kd3Var : ld3Var.d.values()) {
            Uri b = j != -9223372036854775807L ? kd3Var.a.b() : null;
            if (b == null) {
                kd3Var.f(str, z);
            } else {
                kd3Var.a(j, b, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        hs5 listIterator = this.m.listIterator(0);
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
        e8b e8bVar = this.a;
        o17 o17Var = e8bVar.i;
        if (o17Var != null) {
            o17Var.h0(null);
            e8bVar.i = null;
        }
        tmb tmbVar = e8bVar.h;
        if (tmbVar != null) {
            tmbVar.f();
            e8bVar.h = null;
        }
        e8bVar.e = null;
        e8bVar.g = null;
        e8bVar.f = null;
        e8bVar.j = false;
        this.j.f();
        this.k = false;
    }
}
