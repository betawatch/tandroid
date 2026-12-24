// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ce3 {
    public final no5 a;
    public final HashMap b;
    public final boolean c;
    public final /* synthetic */ de3 d;

    public ce3(de3 de3Var, no5 no5Var, boolean z) {
        this.d = de3Var;
        this.a = no5Var;
        HashMap hashMap = new HashMap();
        xmc it = no5Var.a().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Uri uri = (Uri) no5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new be3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        vaf.p(hashMap.containsKey(uri));
        be3 be3Var = (be3) hashMap.get(uri);
        be3Var.getClass();
        be3Var.r = SystemClock.elapsedRealtime() + j;
        de3 de3Var = this.d;
        rn5 rn5Var = de3Var.y;
        if ((!(rn5Var != null && rn5Var.k && str == null) && f(str, false)) || !((uri2 = de3Var.I) == null || uri.equals(uri2))) {
            return true;
        }
        lv5 lv5Var = de3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < lv5Var.size(); i++) {
            Uri b = ((no5) lv5Var.get(i)).b();
            ce3 ce3Var = (ce3) de3Var.d.get(b);
            ce3Var.getClass();
            if (!ce3Var.c(elapsedRealtime, b)) {
                de3Var.I = b;
                ce3Var.d(b, de3Var.e(b));
                return true;
            }
        }
        return false;
    }

    public final co5 b(Uri uri) {
        HashMap hashMap = this.b;
        vaf.p(hashMap.containsKey(uri));
        be3 be3Var = (be3) hashMap.get(uri);
        be3Var.getClass();
        return be3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        vaf.p(hashMap.containsKey(uri));
        be3 be3Var = (be3) hashMap.get(uri);
        be3Var.getClass();
        return j <= be3Var.r;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        vaf.p(hashMap.containsKey(uri));
        be3 be3Var = (be3) hashMap.get(uri);
        be3Var.getClass();
        be3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        HashMap hashMap = this.b;
        vaf.p(hashMap.containsKey(uri));
        be3 be3Var = (be3) hashMap.get(uri);
        be3Var.getClass();
        be3Var.c(z ? be3Var.a() : be3Var.a);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        no5 no5Var = this.a;
        HashMap hashMap = this.b;
        if (str == null) {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                be3 be3Var = (be3) it.next();
                if (!be3Var.b.contains(no5Var.d) && elapsedRealtime > be3Var.r) {
                    str = (String) be3Var.b.iterator().next();
                    break;
                }
            }
        } else {
            for (be3 be3Var2 : hashMap.values()) {
                if (be3Var2.b.contains(str)) {
                    be3Var2.r = 0L;
                }
            }
        }
        if (str == null) {
            return false;
        }
        Uri b = no5Var.b();
        vaf.p(no5Var.b.containsKey(str));
        no5Var.d = str;
        Uri b2 = no5Var.b();
        de3 de3Var = this.d;
        if (b.equals(de3Var.I)) {
            de3Var.i(b2, z);
        }
        be3 be3Var3 = (be3) hashMap.get(b);
        be3Var3.getClass();
        be3 be3Var4 = (be3) hashMap.get(b2);
        be3Var4.getClass();
        be3Var4.x = be3Var3.x;
        be3Var3.x = false;
        return true;
    }
}
