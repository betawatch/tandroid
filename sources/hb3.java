// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hb3 implements bj5 {
    public final /* synthetic */ kb3 a;

    public hb3(kb3 kb3Var) {
        this.a = kb3Var;
    }

    @Override // bj5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // bj5
    public final boolean c(Uri uri, pe peVar, boolean z) {
        kb3 kb3Var = this.a;
        HashMap hashMap = kb3Var.d;
        if (kb3Var.M == null) {
            hi5 hi5Var = kb3Var.y;
            boolean z2 = hi5Var != null && hi5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            jb3 jb3Var = (jb3) hashMap.get(uri);
            jb3Var.getClass();
            dj5 dj5Var = jb3Var.a;
            int size = dj5Var.b.size();
            ugf it = jq5.q(dj5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (kb3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = kb3Var.H.size();
            sn4 listIterator = kb3Var.H.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                dj5 dj5Var2 = (dj5) listIterator.next();
                if (z2 ? kb3Var.e(elapsedRealtime, dj5Var2.b()) : kb3Var.f(dj5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            pb6 pb6Var = new pb6(z2, size, i, size2, i2);
            kb3Var.c.getClass();
            qb6 d = kfi.d(pb6Var, peVar);
            if (d != null) {
                long j = d.b;
                if (z2 && d.a == 1) {
                    hi5 hi5Var2 = kb3Var.y;
                    hi5Var2.getClass();
                    return hi5Var2.a(j);
                }
                jb3 jb3Var2 = (jb3) hashMap.get(uri);
                if (jb3Var2 != null) {
                    return jb3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
