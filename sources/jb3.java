// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jb3 {
    public final dj5 a;
    public final HashMap b;
    public final boolean c;
    public final /* synthetic */ kb3 d;

    public jb3(kb3 kb3Var, dj5 dj5Var, boolean z) {
        this.d = kb3Var;
        this.a = dj5Var;
        HashMap hashMap = new HashMap();
        ugf it = dj5Var.a().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Uri uri = (Uri) dj5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new ib3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        d7i.q(hashMap.containsKey(uri));
        ib3 ib3Var = (ib3) hashMap.get(uri);
        ib3Var.getClass();
        ib3Var.r = SystemClock.elapsedRealtime() + j;
        kb3 kb3Var = this.d;
        hi5 hi5Var = kb3Var.y;
        if ((!(hi5Var != null && hi5Var.k && str == null) && f(str, false)) || !((uri2 = kb3Var.L) == null || uri.equals(uri2))) {
            return true;
        }
        xp5 xp5Var = kb3Var.H;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < xp5Var.size(); i++) {
            Uri b = ((dj5) xp5Var.get(i)).b();
            jb3 jb3Var = (jb3) kb3Var.d.get(b);
            jb3Var.getClass();
            if (!jb3Var.c(elapsedRealtime, b)) {
                kb3Var.L = b;
                jb3Var.d(b, kb3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final si5 b(Uri uri) {
        HashMap hashMap = this.b;
        d7i.q(hashMap.containsKey(uri));
        ib3 ib3Var = (ib3) hashMap.get(uri);
        ib3Var.getClass();
        return ib3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        d7i.q(hashMap.containsKey(uri));
        ib3 ib3Var = (ib3) hashMap.get(uri);
        ib3Var.getClass();
        return j <= ib3Var.r;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        d7i.q(hashMap.containsKey(uri));
        ib3 ib3Var = (ib3) hashMap.get(uri);
        ib3Var.getClass();
        ib3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        HashMap hashMap = this.b;
        d7i.q(hashMap.containsKey(uri));
        ib3 ib3Var = (ib3) hashMap.get(uri);
        ib3Var.getClass();
        ib3Var.c(z ? ib3Var.a() : ib3Var.a);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        dj5 dj5Var = this.a;
        HashMap hashMap = this.b;
        if (str == null) {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                ib3 ib3Var = (ib3) it.next();
                if (!ib3Var.b.contains(dj5Var.d) && elapsedRealtime > ib3Var.r) {
                    str = (String) ib3Var.b.iterator().next();
                    break;
                }
            }
        } else {
            for (ib3 ib3Var2 : hashMap.values()) {
                if (ib3Var2.b.contains(str)) {
                    ib3Var2.r = 0L;
                }
            }
        }
        if (str == null) {
            return false;
        }
        Uri b = dj5Var.b();
        d7i.q(dj5Var.b.containsKey(str));
        dj5Var.d = str;
        Uri b2 = dj5Var.b();
        kb3 kb3Var = this.d;
        if (b.equals(kb3Var.L)) {
            kb3Var.h(b2, z);
        }
        ib3 ib3Var3 = (ib3) hashMap.get(b);
        ib3Var3.getClass();
        ib3 ib3Var4 = (ib3) hashMap.get(b2);
        ib3Var4.getClass();
        ib3Var4.x = ib3Var3.x;
        ib3Var3.x = false;
        return true;
    }
}
