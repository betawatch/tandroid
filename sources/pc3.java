// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pc3 implements pk5 {
    public final /* synthetic */ sc3 a;

    public pc3(sc3 sc3Var) {
        this.a = sc3Var;
    }

    @Override // pk5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // pk5
    public final boolean b(Uri uri, dd ddVar, boolean z) {
        sc3 sc3Var = this.a;
        HashMap hashMap = sc3Var.d;
        if (sc3Var.J == null) {
            vj5 vj5Var = sc3Var.y;
            boolean z2 = vj5Var != null && vj5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            rc3 rc3Var = (rc3) hashMap.get(uri);
            rc3Var.getClass();
            rk5 rk5Var = rc3Var.a;
            int size = rk5Var.b.size();
            yec it = bs5.q(rk5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (sc3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = sc3Var.E.size();
            nr5 listIterator = sc3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                rk5 rk5Var2 = (rk5) listIterator.next();
                if (z2 ? sc3Var.e(elapsedRealtime, rk5Var2.b()) : sc3Var.f(rk5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            md6 md6Var = new md6(z2, size, i, size2, i2);
            sc3Var.c.getClass();
            nd6 u3 = qcf.u3(md6Var, ddVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    vj5 vj5Var2 = sc3Var.y;
                    vj5Var2.getClass();
                    return vj5Var2.a(j);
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
