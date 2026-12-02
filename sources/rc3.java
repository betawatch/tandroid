// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class rc3 {
    public final qk5 a;
    public final HashMap b;
    public final boolean c;
    public final /* synthetic */ sc3 d;

    public rc3(sc3 sc3Var, qk5 qk5Var, boolean z) {
        this.d = sc3Var;
        this.a = qk5Var;
        HashMap hashMap = new HashMap();
        afc it = qk5Var.a().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Uri uri = (Uri) qk5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new qc3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        y1f.p(hashMap.containsKey(uri));
        qc3 qc3Var = (qc3) hashMap.get(uri);
        qc3Var.getClass();
        qc3Var.r = SystemClock.elapsedRealtime() + j;
        sc3 sc3Var = this.d;
        uj5 uj5Var = sc3Var.y;
        if ((!(uj5Var != null && uj5Var.k && str == null) && f(str, false)) || !((uri2 = sc3Var.I) == null || uri.equals(uri2))) {
            return true;
        }
        or5 or5Var = sc3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < or5Var.size(); i++) {
            Uri b = ((qk5) or5Var.get(i)).b();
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

    public final fk5 b(Uri uri) {
        HashMap hashMap = this.b;
        y1f.p(hashMap.containsKey(uri));
        qc3 qc3Var = (qc3) hashMap.get(uri);
        qc3Var.getClass();
        return qc3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        y1f.p(hashMap.containsKey(uri));
        qc3 qc3Var = (qc3) hashMap.get(uri);
        qc3Var.getClass();
        return j <= qc3Var.r;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        y1f.p(hashMap.containsKey(uri));
        qc3 qc3Var = (qc3) hashMap.get(uri);
        qc3Var.getClass();
        qc3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        HashMap hashMap = this.b;
        y1f.p(hashMap.containsKey(uri));
        qc3 qc3Var = (qc3) hashMap.get(uri);
        qc3Var.getClass();
        qc3Var.c(z ? qc3Var.a() : qc3Var.a);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        qk5 qk5Var = this.a;
        HashMap hashMap = this.b;
        if (str == null) {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                qc3 qc3Var = (qc3) it.next();
                if (!qc3Var.b.contains(qk5Var.d) && elapsedRealtime > qc3Var.r) {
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
        Uri b = qk5Var.b();
        y1f.p(qk5Var.b.containsKey(str));
        qk5Var.d = str;
        Uri b2 = qk5Var.b();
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
