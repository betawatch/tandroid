// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ee3 {
    public final fo5 a;
    public final HashMap b;
    public final boolean c;
    public final /* synthetic */ fe3 d;

    public ee3(fe3 fe3Var, fo5 fo5Var, boolean z) {
        this.d = fe3Var;
        this.a = fo5Var;
        HashMap hashMap = new HashMap();
        s8f it = fo5Var.a().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Uri uri = (Uri) fo5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new de3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        wyh.q(hashMap.containsKey(uri));
        de3 de3Var = (de3) hashMap.get(uri);
        de3Var.getClass();
        de3Var.r = SystemClock.elapsedRealtime() + j;
        fe3 fe3Var = this.d;
        jn5 jn5Var = fe3Var.y;
        if ((!(jn5Var != null && jn5Var.k && str == null) && f(str, false)) || !((uri2 = fe3Var.L) == null || uri.equals(uri2))) {
            return true;
        }
        fv5 fv5Var = fe3Var.H;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < fv5Var.size(); i++) {
            Uri b = ((fo5) fv5Var.get(i)).b();
            ee3 ee3Var = (ee3) fe3Var.d.get(b);
            ee3Var.getClass();
            if (!ee3Var.c(elapsedRealtime, b)) {
                fe3Var.L = b;
                ee3Var.d(b, fe3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final un5 b(Uri uri) {
        HashMap hashMap = this.b;
        wyh.q(hashMap.containsKey(uri));
        de3 de3Var = (de3) hashMap.get(uri);
        de3Var.getClass();
        return de3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        wyh.q(hashMap.containsKey(uri));
        de3 de3Var = (de3) hashMap.get(uri);
        de3Var.getClass();
        return j <= de3Var.r;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        wyh.q(hashMap.containsKey(uri));
        de3 de3Var = (de3) hashMap.get(uri);
        de3Var.getClass();
        de3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        HashMap hashMap = this.b;
        wyh.q(hashMap.containsKey(uri));
        de3 de3Var = (de3) hashMap.get(uri);
        de3Var.getClass();
        de3Var.c(z ? de3Var.a() : de3Var.a);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        fo5 fo5Var = this.a;
        HashMap hashMap = this.b;
        if (str == null) {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                de3 de3Var = (de3) it.next();
                if (!de3Var.b.contains(fo5Var.d) && elapsedRealtime > de3Var.r) {
                    str = (String) de3Var.b.iterator().next();
                    break;
                }
            }
        } else {
            for (de3 de3Var2 : hashMap.values()) {
                if (de3Var2.b.contains(str)) {
                    de3Var2.r = 0L;
                }
            }
        }
        if (str == null) {
            return false;
        }
        Uri b = fo5Var.b();
        wyh.q(fo5Var.b.containsKey(str));
        fo5Var.d = str;
        Uri b2 = fo5Var.b();
        fe3 fe3Var = this.d;
        if (b.equals(fe3Var.L)) {
            fe3Var.h(b2, z);
        }
        de3 de3Var3 = (de3) hashMap.get(b);
        de3Var3.getClass();
        de3 de3Var4 = (de3) hashMap.get(b2);
        de3Var4.getClass();
        de3Var4.x = de3Var3.x;
        de3Var3.x = false;
        return true;
    }
}
