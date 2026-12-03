// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class id3 implements il5 {
    public final /* synthetic */ ld3 a;

    public id3(ld3 ld3Var) {
        this.a = ld3Var;
    }

    @Override // il5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // il5
    public final boolean b(Uri uri, ld ldVar, boolean z) {
        ld3 ld3Var = this.a;
        HashMap hashMap = ld3Var.d;
        if (ld3Var.J == null) {
            ok5 ok5Var = ld3Var.y;
            boolean z2 = ok5Var != null && ok5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            kd3 kd3Var = (kd3) hashMap.get(uri);
            kd3Var.getClass();
            kl5 kl5Var = kd3Var.a;
            int size = kl5Var.b.size();
            ufc it = us5.q(kl5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (ld3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = ld3Var.E.size();
            gs5 listIterator = ld3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                kl5 kl5Var2 = (kl5) listIterator.next();
                if (z2 ? ld3Var.e(elapsedRealtime, kl5Var2.b()) : ld3Var.f(kl5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            fe6 fe6Var = new fe6(z2, size, i, size2, i2);
            ld3Var.c.getClass();
            ge6 u3 = qdf.u3(fe6Var, ldVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    ok5 ok5Var2 = ld3Var.y;
                    ok5Var2.getClass();
                    return ok5Var2.a(j);
                }
                kd3 kd3Var2 = (kd3) hashMap.get(uri);
                if (kd3Var2 != null) {
                    return kd3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
