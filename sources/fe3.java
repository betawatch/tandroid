// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fe3 implements yn5 {
    public final /* synthetic */ ie3 a;

    public fe3(ie3 ie3Var) {
        this.a = ie3Var;
    }

    @Override // yn5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // yn5
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        ie3 ie3Var = this.a;
        HashMap hashMap = ie3Var.d;
        if (ie3Var.J == null) {
            en5 en5Var = ie3Var.y;
            boolean z2 = en5Var != null && en5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            he3 he3Var = (he3) hashMap.get(uri);
            he3Var.getClass();
            ao5 ao5Var = he3Var.a;
            int size = ao5Var.b.size();
            dkc it = lv5.q(ao5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (ie3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = ie3Var.E.size();
            xu5 listIterator = ie3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                ao5 ao5Var2 = (ao5) listIterator.next();
                if (z2 ? ie3Var.e(elapsedRealtime, ao5Var2.b()) : ie3Var.f(ao5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            zg6 zg6Var = new zg6(z2, size, i, size2, i2);
            ie3Var.c.getClass();
            ah6 u3 = aif.u3(zg6Var, qdVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    en5 en5Var2 = ie3Var.y;
                    en5Var2.getClass();
                    return en5Var2.a(j);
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
