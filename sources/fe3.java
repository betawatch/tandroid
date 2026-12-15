// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fe3 implements vn5 {
    public final /* synthetic */ ie3 a;

    public fe3(ie3 ie3Var) {
        this.a = ie3Var;
    }

    @Override // vn5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // vn5
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        ie3 ie3Var = this.a;
        HashMap hashMap = ie3Var.d;
        if (ie3Var.J == null) {
            bn5 bn5Var = ie3Var.y;
            boolean z2 = bn5Var != null && bn5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            he3 he3Var = (he3) hashMap.get(uri);
            he3Var.getClass();
            xn5 xn5Var = he3Var.a;
            int size = xn5Var.b.size();
            ujc it = iv5.q(xn5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (ie3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = ie3Var.E.size();
            uu5 listIterator = ie3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                xn5 xn5Var2 = (xn5) listIterator.next();
                if (z2 ? ie3Var.e(elapsedRealtime, xn5Var2.b()) : ie3Var.f(xn5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            wg6 wg6Var = new wg6(z2, size, i, size2, i2);
            ie3Var.c.getClass();
            xg6 u3 = ohf.u3(wg6Var, qdVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    bn5 bn5Var2 = ie3Var.y;
                    bn5Var2.getClass();
                    return bn5Var2.a(j);
                }
                he3 he3Var2 = (he3) hashMap.get(uri);
                if (he3Var2 != null) {
                    return he3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
