// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rc3 {
    public final rk5 a;
    public final HashMap b;
    public final boolean c;
    public final /* synthetic */ sc3 d;

    public rc3(sc3 sc3Var, rk5 rk5Var, boolean z) {
        this.d = sc3Var;
        this.a = rk5Var;
        HashMap hashMap = new HashMap();
        yec it = rk5Var.a().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Uri uri = (Uri) rk5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new qc3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        x1f.p(hashMap.containsKey(uri));
        qc3 qc3Var = (qc3) hashMap.get(uri);
        qc3Var.getClass();
        qc3Var.r = SystemClock.elapsedRealtime() + j;
        sc3 sc3Var = this.d;
        vj5 vj5Var = sc3Var.y;
        if ((!(vj5Var != null && vj5Var.k && str == null) && f(str, false)) || !((uri2 = sc3Var.I) == null || uri.equals(uri2))) {
            return true;
        }
        pr5 pr5Var = sc3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < pr5Var.size(); i++) {
            Uri b = ((rk5) pr5Var.get(i)).b();
            rc3 rc3Var = (rc3) sc3Var.d.get(b);
            rc3Var.getClass();
            if (!rc3Var.c(elapsedRealtime, b)) {
                sc3Var.I = b;
                rc3Var.d(b, sc3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final gk5 b(Uri uri) {
        HashMap hashMap = this.b;
        x1f.p(hashMap.containsKey(uri));
        qc3 qc3Var = (qc3) hashMap.get(uri);
        qc3Var.getClass();
        return qc3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        x1f.p(hashMap.containsKey(uri));
        qc3 qc3Var = (qc3) hashMap.get(uri);
        qc3Var.getClass();
        return j <= qc3Var.r;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        x1f.p(hashMap.containsKey(uri));
        qc3 qc3Var = (qc3) hashMap.get(uri);
        qc3Var.getClass();
        qc3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        HashMap hashMap = this.b;
        x1f.p(hashMap.containsKey(uri));
        qc3 qc3Var = (qc3) hashMap.get(uri);
        qc3Var.getClass();
        qc3Var.c(z ? qc3Var.a() : qc3Var.a);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        rk5 rk5Var = this.a;
        HashMap hashMap = this.b;
        if (str == null) {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                qc3 qc3Var = (qc3) it.next();
                if (!qc3Var.b.contains(rk5Var.d) && elapsedRealtime > qc3Var.r) {
                    str = (String) qc3Var.b.iterator().next();
                    break;
                }
            }
        } else {
            for (qc3 qc3Var2 : hashMap.values()) {
                if (qc3Var2.b.contains(str)) {
                    qc3Var2.r = 0L;
                }
            }
        }
        if (str == null) {
            return false;
        }
        Uri b = rk5Var.b();
        x1f.p(rk5Var.b.containsKey(str));
        rk5Var.d = str;
        Uri b2 = rk5Var.b();
        sc3 sc3Var = this.d;
        if (b.equals(sc3Var.I)) {
            sc3Var.h(b2, z);
        }
        qc3 qc3Var3 = (qc3) hashMap.get(b);
        qc3Var3.getClass();
        qc3 qc3Var4 = (qc3) hashMap.get(b2);
        qc3Var4.getClass();
        qc3Var4.x = qc3Var3.x;
        qc3Var3.x = false;
        return true;
    }
}
