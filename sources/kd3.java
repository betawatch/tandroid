// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class kd3 {
    public final ll5 a;
    public final HashMap b;
    public final boolean c;
    public final /* synthetic */ ld3 d;

    public kd3(ld3 ld3Var, ll5 ll5Var, boolean z) {
        this.d = ld3Var;
        this.a = ll5Var;
        HashMap hashMap = new HashMap();
        vfc it = ll5Var.a().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Uri uri = (Uri) ll5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new jd3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        w2f.p(hashMap.containsKey(uri));
        jd3 jd3Var = (jd3) hashMap.get(uri);
        jd3Var.getClass();
        jd3Var.r = SystemClock.elapsedRealtime() + j;
        ld3 ld3Var = this.d;
        pk5 pk5Var = ld3Var.y;
        if ((!(pk5Var != null && pk5Var.k && str == null) && f(str, false)) || !((uri2 = ld3Var.I) == null || uri.equals(uri2))) {
            return true;
        }
        js5 js5Var = ld3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < js5Var.size(); i++) {
            Uri b = ((ll5) js5Var.get(i)).b();
            kd3 kd3Var = (kd3) ld3Var.d.get(b);
            kd3Var.getClass();
            if (!kd3Var.c(elapsedRealtime, b)) {
                ld3Var.I = b;
                kd3Var.d(b, ld3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final al5 b(Uri uri) {
        HashMap hashMap = this.b;
        w2f.p(hashMap.containsKey(uri));
        jd3 jd3Var = (jd3) hashMap.get(uri);
        jd3Var.getClass();
        return jd3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        w2f.p(hashMap.containsKey(uri));
        jd3 jd3Var = (jd3) hashMap.get(uri);
        jd3Var.getClass();
        return j <= jd3Var.r;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        w2f.p(hashMap.containsKey(uri));
        jd3 jd3Var = (jd3) hashMap.get(uri);
        jd3Var.getClass();
        jd3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        HashMap hashMap = this.b;
        w2f.p(hashMap.containsKey(uri));
        jd3 jd3Var = (jd3) hashMap.get(uri);
        jd3Var.getClass();
        jd3Var.c(z ? jd3Var.a() : jd3Var.a);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ll5 ll5Var = this.a;
        HashMap hashMap = this.b;
        if (str == null) {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                jd3 jd3Var = (jd3) it.next();
                if (!jd3Var.b.contains(ll5Var.d) && elapsedRealtime > jd3Var.r) {
                    str = (String) jd3Var.b.iterator().next();
                    break;
                }
            }
        } else {
            for (jd3 jd3Var2 : hashMap.values()) {
                if (jd3Var2.b.contains(str)) {
                    jd3Var2.r = 0L;
                }
            }
        }
        if (str == null) {
            return false;
        }
        Uri b = ll5Var.b();
        w2f.p(ll5Var.b.containsKey(str));
        ll5Var.d = str;
        Uri b2 = ll5Var.b();
        ld3 ld3Var = this.d;
        if (b.equals(ld3Var.I)) {
            ld3Var.h(b2, z);
        }
        jd3 jd3Var3 = (jd3) hashMap.get(b);
        jd3Var3.getClass();
        jd3 jd3Var4 = (jd3) hashMap.get(b2);
        jd3Var4.getClass();
        jd3Var4.x = jd3Var3.x;
        jd3Var3.x = false;
        return true;
    }
}
