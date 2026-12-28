// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class de3 {
    public final do5 a;
    public final HashMap b;
    public final boolean c;
    public final /* synthetic */ ee3 d;

    public de3(ee3 ee3Var, do5 do5Var, boolean z) {
        this.d = ee3Var;
        this.a = do5Var;
        HashMap hashMap = new HashMap();
        b5f it = do5Var.a().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Uri uri = (Uri) do5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new ce3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        evh.q(hashMap.containsKey(uri));
        ce3 ce3Var = (ce3) hashMap.get(uri);
        ce3Var.getClass();
        ce3Var.r = SystemClock.elapsedRealtime() + j;
        ee3 ee3Var = this.d;
        hn5 hn5Var = ee3Var.y;
        if ((!(hn5Var != null && hn5Var.k && str == null) && f(str, false)) || !((uri2 = ee3Var.L) == null || uri.equals(uri2))) {
            return true;
        }
        dv5 dv5Var = ee3Var.H;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < dv5Var.size(); i++) {
            Uri b = ((do5) dv5Var.get(i)).b();
            de3 de3Var = (de3) ee3Var.d.get(b);
            de3Var.getClass();
            if (!de3Var.c(elapsedRealtime, b)) {
                ee3Var.L = b;
                de3Var.d(b, ee3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final sn5 b(Uri uri) {
        HashMap hashMap = this.b;
        evh.q(hashMap.containsKey(uri));
        ce3 ce3Var = (ce3) hashMap.get(uri);
        ce3Var.getClass();
        return ce3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        evh.q(hashMap.containsKey(uri));
        ce3 ce3Var = (ce3) hashMap.get(uri);
        ce3Var.getClass();
        return j <= ce3Var.r;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        evh.q(hashMap.containsKey(uri));
        ce3 ce3Var = (ce3) hashMap.get(uri);
        ce3Var.getClass();
        ce3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        HashMap hashMap = this.b;
        evh.q(hashMap.containsKey(uri));
        ce3 ce3Var = (ce3) hashMap.get(uri);
        ce3Var.getClass();
        ce3Var.c(z ? ce3Var.a() : ce3Var.a);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        do5 do5Var = this.a;
        HashMap hashMap = this.b;
        if (str == null) {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                ce3 ce3Var = (ce3) it.next();
                if (!ce3Var.b.contains(do5Var.d) && elapsedRealtime > ce3Var.r) {
                    str = (String) ce3Var.b.iterator().next();
                    break;
                }
            }
        } else {
            for (ce3 ce3Var2 : hashMap.values()) {
                if (ce3Var2.b.contains(str)) {
                    ce3Var2.r = 0L;
                }
            }
        }
        if (str == null) {
            return false;
        }
        Uri b = do5Var.b();
        evh.q(do5Var.b.containsKey(str));
        do5Var.d = str;
        Uri b2 = do5Var.b();
        ee3 ee3Var = this.d;
        if (b.equals(ee3Var.L)) {
            ee3Var.h(b2, z);
        }
        ce3 ce3Var3 = (ce3) hashMap.get(b);
        ce3Var3.getClass();
        ce3 ce3Var4 = (ce3) hashMap.get(b2);
        ce3Var4.getClass();
        ce3Var4.x = ce3Var3.x;
        ce3Var3.x = false;
        return true;
    }
}
