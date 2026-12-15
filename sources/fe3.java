// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fe3 implements xn5 {
    public final /* synthetic */ ie3 a;

    public fe3(ie3 ie3Var) {
        this.a = ie3Var;
    }

    @Override // xn5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // xn5
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        ie3 ie3Var = this.a;
        HashMap hashMap = ie3Var.d;
        if (ie3Var.J == null) {
            dn5 dn5Var = ie3Var.y;
            boolean z2 = dn5Var != null && dn5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            he3 he3Var = (he3) hashMap.get(uri);
            he3Var.getClass();
            zn5 zn5Var = he3Var.a;
            int size = zn5Var.b.size();
            bkc it = kv5.q(zn5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (ie3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = ie3Var.E.size();
            wu5 listIterator = ie3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                zn5 zn5Var2 = (zn5) listIterator.next();
                if (z2 ? ie3Var.e(elapsedRealtime, zn5Var2.b()) : ie3Var.f(zn5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            yg6 yg6Var = new yg6(z2, size, i, size2, i2);
            ie3Var.c.getClass();
            zg6 u3 = yhf.u3(yg6Var, qdVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    dn5 dn5Var2 = ie3Var.y;
                    dn5Var2.getClass();
                    return dn5Var2.a(j);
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
