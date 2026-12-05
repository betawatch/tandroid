// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class id3 implements rl5 {
    public final /* synthetic */ ld3 a;

    public id3(ld3 ld3Var) {
        this.a = ld3Var;
    }

    @Override // rl5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // rl5
    public final boolean b(Uri uri, md mdVar, boolean z) {
        ld3 ld3Var = this.a;
        HashMap hashMap = ld3Var.d;
        if (ld3Var.J == null) {
            xk5 xk5Var = ld3Var.y;
            boolean z2 = xk5Var != null && xk5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            kd3 kd3Var = (kd3) hashMap.get(uri);
            kd3Var.getClass();
            tl5 tl5Var = kd3Var.a;
            int size = tl5Var.b.size();
            khc it = dt5.q(tl5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (ld3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = ld3Var.E.size();
            ps5 listIterator = ld3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                tl5 tl5Var2 = (tl5) listIterator.next();
                if (z2 ? ld3Var.e(elapsedRealtime, tl5Var2.b()) : ld3Var.f(tl5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            re6 re6Var = new re6(z2, size, i, size2, i2);
            ld3Var.c.getClass();
            se6 u3 = fff.u3(re6Var, mdVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    xk5 xk5Var2 = ld3Var.y;
                    xk5Var2.getClass();
                    return xk5Var2.a(j);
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
