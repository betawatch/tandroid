// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ag3 implements ss5 {
    public final /* synthetic */ dg3 a;

    public ag3(dg3 dg3Var) {
        this.a = dg3Var;
    }

    @Override // ss5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // ss5
    public final boolean b(Uri uri, rd rdVar, boolean z) {
        dg3 dg3Var = this.a;
        HashMap hashMap = dg3Var.d;
        if (dg3Var.M == null) {
            yr5 yr5Var = dg3Var.y;
            boolean z2 = yr5Var != null && yr5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            cg3 cg3Var = (cg3) hashMap.get(uri);
            cg3Var.getClass();
            us5 us5Var = cg3Var.a;
            int size = us5Var.b.size();
            xsc it = g06.q(us5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (dg3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = dg3Var.H.size();
            xu4 listIterator = dg3Var.H.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                us5 us5Var2 = (us5) listIterator.next();
                if (z2 ? dg3Var.e(elapsedRealtime, us5Var2.b()) : dg3Var.f(us5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            fm6 fm6Var = new fm6(z2, size, i, size2, i2);
            dg3Var.c.getClass();
            gm6 e = ewe.e(fm6Var, rdVar);
            if (e != null) {
                long j = e.b;
                if (z2 && e.a == 1) {
                    yr5 yr5Var2 = dg3Var.y;
                    yr5Var2.getClass();
                    return yr5Var2.a(j);
                }
                cg3 cg3Var2 = (cg3) hashMap.get(uri);
                if (cg3Var2 != null) {
                    return cg3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
