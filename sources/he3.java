// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class he3 {
    public final xn5 a;
    public final HashMap b;
    public final boolean c;
    public final /* synthetic */ ie3 d;

    public he3(ie3 ie3Var, xn5 xn5Var, boolean z) {
        this.d = ie3Var;
        this.a = xn5Var;
        HashMap hashMap = new HashMap();
        ujc it = xn5Var.a().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Uri uri = (Uri) xn5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new ge3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        a7f.p(hashMap.containsKey(uri));
        ge3 ge3Var = (ge3) hashMap.get(uri);
        ge3Var.getClass();
        ge3Var.r = SystemClock.elapsedRealtime() + j;
        ie3 ie3Var = this.d;
        bn5 bn5Var = ie3Var.y;
        if ((!(bn5Var != null && bn5Var.k && str == null) && f(str, false)) || !((uri2 = ie3Var.I) == null || uri.equals(uri2))) {
            return true;
        }
        wu5 wu5Var = ie3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < wu5Var.size(); i++) {
            Uri b = ((xn5) wu5Var.get(i)).b();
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

    public final mn5 b(Uri uri) {
        HashMap hashMap = this.b;
        a7f.p(hashMap.containsKey(uri));
        ge3 ge3Var = (ge3) hashMap.get(uri);
        ge3Var.getClass();
        return ge3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        a7f.p(hashMap.containsKey(uri));
        ge3 ge3Var = (ge3) hashMap.get(uri);
        ge3Var.getClass();
        return j <= ge3Var.r;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        a7f.p(hashMap.containsKey(uri));
        ge3 ge3Var = (ge3) hashMap.get(uri);
        ge3Var.getClass();
        ge3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        HashMap hashMap = this.b;
        a7f.p(hashMap.containsKey(uri));
        ge3 ge3Var = (ge3) hashMap.get(uri);
        ge3Var.getClass();
        ge3Var.c(z ? ge3Var.a() : ge3Var.a);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        xn5 xn5Var = this.a;
        HashMap hashMap = this.b;
        if (str == null) {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                ge3 ge3Var = (ge3) it.next();
                if (!ge3Var.b.contains(xn5Var.d) && elapsedRealtime > ge3Var.r) {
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
        Uri b = xn5Var.b();
        a7f.p(xn5Var.b.containsKey(str));
        xn5Var.d = str;
        Uri b2 = xn5Var.b();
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
