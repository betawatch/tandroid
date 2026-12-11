// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rd3 implements an5 {
    public final /* synthetic */ ud3 a;

    public rd3(ud3 ud3Var) {
        this.a = ud3Var;
    }

    @Override // an5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // an5
    public final boolean b(Uri uri, pd pdVar, boolean z) {
        ud3 ud3Var = this.a;
        HashMap hashMap = ud3Var.d;
        if (ud3Var.J == null) {
            gm5 gm5Var = ud3Var.y;
            boolean z2 = gm5Var != null && gm5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            td3 td3Var = (td3) hashMap.get(uri);
            td3Var.getClass();
            cn5 cn5Var = td3Var.a;
            int size = cn5Var.b.size();
            bic it = nu5.q(cn5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (ud3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = ud3Var.E.size();
            zt5 listIterator = ud3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                cn5 cn5Var2 = (cn5) listIterator.next();
                if (z2 ? ud3Var.e(elapsedRealtime, cn5Var2.b()) : ud3Var.f(cn5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            ag6 ag6Var = new ag6(z2, size, i, size2, i2);
            ud3Var.c.getClass();
            bg6 u3 = wff.u3(ag6Var, pdVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    gm5 gm5Var2 = ud3Var.y;
                    gm5Var2.getClass();
                    return gm5Var2.a(j);
                }
                td3 td3Var2 = (td3) hashMap.get(uri);
                if (td3Var2 != null) {
                    return td3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
