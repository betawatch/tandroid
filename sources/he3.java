// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class he3 {
    public final ao5 a;
    public final HashMap b;
    public final boolean c;
    public final /* synthetic */ ie3 d;

    public he3(ie3 ie3Var, ao5 ao5Var, boolean z) {
        this.d = ie3Var;
        this.a = ao5Var;
        HashMap hashMap = new HashMap();
        dkc it = ao5Var.a().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Uri uri = (Uri) ao5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new ge3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        m7f.p(hashMap.containsKey(uri));
        ge3 ge3Var = (ge3) hashMap.get(uri);
        ge3Var.getClass();
        ge3Var.r = SystemClock.elapsedRealtime() + j;
        ie3 ie3Var = this.d;
        en5 en5Var = ie3Var.y;
        if ((!(en5Var != null && en5Var.k && str == null) && f(str, false)) || !((uri2 = ie3Var.I) == null || uri.equals(uri2))) {
            return true;
        }
        zu5 zu5Var = ie3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < zu5Var.size(); i++) {
            Uri b = ((ao5) zu5Var.get(i)).b();
            he3 he3Var = (he3) ie3Var.d.get(b);
            he3Var.getClass();
            if (!he3Var.c(elapsedRealtime, b)) {
                ie3Var.I = b;
                he3Var.d(b, ie3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final pn5 b(Uri uri) {
        HashMap hashMap = this.b;
        m7f.p(hashMap.containsKey(uri));
        ge3 ge3Var = (ge3) hashMap.get(uri);
        ge3Var.getClass();
        return ge3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        m7f.p(hashMap.containsKey(uri));
        ge3 ge3Var = (ge3) hashMap.get(uri);
        ge3Var.getClass();
        return j <= ge3Var.r;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        m7f.p(hashMap.containsKey(uri));
        ge3 ge3Var = (ge3) hashMap.get(uri);
        ge3Var.getClass();
        ge3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        HashMap hashMap = this.b;
        m7f.p(hashMap.containsKey(uri));
        ge3 ge3Var = (ge3) hashMap.get(uri);
        ge3Var.getClass();
        ge3Var.c(z ? ge3Var.a() : ge3Var.a);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ao5 ao5Var = this.a;
        HashMap hashMap = this.b;
        if (str == null) {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                ge3 ge3Var = (ge3) it.next();
                if (!ge3Var.b.contains(ao5Var.d) && elapsedRealtime > ge3Var.r) {
                    str = (String) ge3Var.b.iterator().next();
                    break;
                }
            }
        } else {
            for (ge3 ge3Var2 : hashMap.values()) {
                if (ge3Var2.b.contains(str)) {
                    ge3Var2.r = 0L;
                }
            }
        }
        if (str == null) {
            return false;
        }
        Uri b = ao5Var.b();
        m7f.p(ao5Var.b.containsKey(str));
        ao5Var.d = str;
        Uri b2 = ao5Var.b();
        ie3 ie3Var = this.d;
        if (b.equals(ie3Var.I)) {
            ie3Var.h(b2, z);
        }
        ge3 ge3Var3 = (ge3) hashMap.get(b);
        ge3Var3.getClass();
        ge3 ge3Var4 = (ge3) hashMap.get(b2);
        ge3Var4.getClass();
        ge3Var4.x = ge3Var3.x;
        ge3Var3.x = false;
        return true;
    }
}
