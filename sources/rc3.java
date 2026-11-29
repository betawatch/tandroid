// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rc3 implements ij5 {
    public final /* synthetic */ uc3 a;

    public rc3(uc3 uc3Var) {
        this.a = uc3Var;
    }

    @Override // ij5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // ij5
    public final boolean b(Uri uri, ee eeVar, boolean z) {
        uc3 uc3Var = this.a;
        HashMap hashMap = uc3Var.d;
        if (uc3Var.J == null) {
            oi5 oi5Var = uc3Var.y;
            boolean z2 = oi5Var != null && oi5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            tc3 tc3Var = (tc3) hashMap.get(uri);
            tc3Var.getClass();
            kj5 kj5Var = tc3Var.a;
            int size = kj5Var.b.size();
            xcc it = wq5.q(kj5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (uc3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = uc3Var.E.size();
            iq5 listIterator = uc3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                kj5 kj5Var2 = (kj5) listIterator.next();
                if (z2 ? uc3Var.e(elapsedRealtime, kj5Var2.b()) : uc3Var.f(kj5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            fc6 fc6Var = new fc6(z2, size, i, size2, i2);
            uc3Var.c.getClass();
            gc6 u3 = iaf.u3(fc6Var, eeVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    oi5 oi5Var2 = uc3Var.y;
                    oi5Var2.getClass();
                    return oi5Var2.a(j);
                }
                tc3 tc3Var2 = (tc3) hashMap.get(uri);
                if (tc3Var2 != null) {
                    return tc3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
