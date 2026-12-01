// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class pc3 implements ok5 {
    public final /* synthetic */ sc3 a;

    public pc3(sc3 sc3Var) {
        this.a = sc3Var;
    }

    @Override // ok5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // ok5
    public final boolean b(Uri uri, dd ddVar, boolean z) {
        sc3 sc3Var = this.a;
        HashMap hashMap = sc3Var.d;
        if (sc3Var.J == null) {
            uj5 uj5Var = sc3Var.y;
            boolean z2 = uj5Var != null && uj5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            rc3 rc3Var = (rc3) hashMap.get(uri);
            rc3Var.getClass();
            qk5 qk5Var = rc3Var.a;
            int size = qk5Var.b.size();
            afc it = as5.q(qk5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (sc3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = sc3Var.E.size();
            mr5 listIterator = sc3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                qk5 qk5Var2 = (qk5) listIterator.next();
                if (z2 ? sc3Var.e(elapsedRealtime, qk5Var2.b()) : sc3Var.f(qk5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            ld6 ld6Var = new ld6(z2, size, i, size2, i2);
            sc3Var.c.getClass();
            md6 u3 = rcf.u3(ld6Var, ddVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    uj5 uj5Var2 = sc3Var.y;
                    uj5Var2.getClass();
                    return uj5Var2.a(j);
                }
                rc3 rc3Var2 = (rc3) hashMap.get(uri);
                if (rc3Var2 != null) {
                    return rc3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
