// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class eh3 {
    public final xt5 a;
    public final HashMap b;
    public final boolean c;
    public final /* synthetic */ fh3 d;

    public eh3(fh3 fh3Var, xt5 xt5Var, boolean z) {
        this.d = fh3Var;
        this.a = xt5Var;
        HashMap hashMap = new HashMap();
        wtc it = xt5Var.a().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Uri uri = (Uri) xt5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new dh3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        tjf.q(hashMap.containsKey(uri));
        dh3 dh3Var = (dh3) hashMap.get(uri);
        dh3Var.getClass();
        dh3Var.r = SystemClock.elapsedRealtime() + j;
        fh3 fh3Var = this.d;
        bt5 bt5Var = fh3Var.y;
        if ((!(bt5Var != null && bt5Var.k && str == null) && f(str, false)) || !((uri2 = fh3Var.L) == null || uri.equals(uri2))) {
            return true;
        }
        x06 x06Var = fh3Var.H;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < x06Var.size(); i++) {
            Uri b = ((xt5) x06Var.get(i)).b();
            eh3 eh3Var = (eh3) fh3Var.d.get(b);
            eh3Var.getClass();
            if (!eh3Var.c(elapsedRealtime, b)) {
                fh3Var.L = b;
                eh3Var.d(b, fh3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final mt5 b(Uri uri) {
        HashMap hashMap = this.b;
        tjf.q(hashMap.containsKey(uri));
        dh3 dh3Var = (dh3) hashMap.get(uri);
        dh3Var.getClass();
        return dh3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        tjf.q(hashMap.containsKey(uri));
        dh3 dh3Var = (dh3) hashMap.get(uri);
        dh3Var.getClass();
        return j <= dh3Var.r;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        tjf.q(hashMap.containsKey(uri));
        dh3 dh3Var = (dh3) hashMap.get(uri);
        dh3Var.getClass();
        dh3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        HashMap hashMap = this.b;
        tjf.q(hashMap.containsKey(uri));
        dh3 dh3Var = (dh3) hashMap.get(uri);
        dh3Var.getClass();
        dh3Var.c(z ? dh3Var.a() : dh3Var.a);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        xt5 xt5Var = this.a;
        HashMap hashMap = this.b;
        if (str == null) {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                dh3 dh3Var = (dh3) it.next();
                if (!dh3Var.b.contains(xt5Var.d) && elapsedRealtime > dh3Var.r) {
                    str = (String) dh3Var.b.iterator().next();
                    break;
                }
            }
        } else {
            for (dh3 dh3Var2 : hashMap.values()) {
                if (dh3Var2.b.contains(str)) {
                    dh3Var2.r = 0L;
                }
            }
        }
        if (str == null) {
            return false;
        }
        Uri b = xt5Var.b();
        tjf.q(xt5Var.b.containsKey(str));
        xt5Var.d = str;
        Uri b2 = xt5Var.b();
        fh3 fh3Var = this.d;
        if (b.equals(fh3Var.L)) {
            fh3Var.h(b2, z);
        }
        dh3 dh3Var3 = (dh3) hashMap.get(b);
        dh3Var3.getClass();
        dh3 dh3Var4 = (dh3) hashMap.get(b2);
        dh3Var4.getClass();
        dh3Var4.x = dh3Var3.x;
        dh3Var3.x = false;
        return true;
    }
}
