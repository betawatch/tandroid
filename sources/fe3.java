// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fe3 implements ao5 {
    public final /* synthetic */ ie3 a;

    public fe3(ie3 ie3Var) {
        this.a = ie3Var;
    }

    @Override // ao5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // ao5
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        ie3 ie3Var = this.a;
        HashMap hashMap = ie3Var.d;
        if (ie3Var.J == null) {
            gn5 gn5Var = ie3Var.y;
            boolean z2 = gn5Var != null && gn5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            he3 he3Var = (he3) hashMap.get(uri);
            he3Var.getClass();
            co5 co5Var = he3Var.a;
            int size = co5Var.b.size();
            fkc it = nv5.q(co5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (ie3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = ie3Var.E.size();
            zu5 listIterator = ie3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                co5 co5Var2 = (co5) listIterator.next();
                if (z2 ? ie3Var.e(elapsedRealtime, co5Var2.b()) : ie3Var.f(co5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            bh6 bh6Var = new bh6(z2, size, i, size2, i2);
            ie3Var.c.getClass();
            ch6 u3 = cif.u3(bh6Var, qdVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    gn5 gn5Var2 = ie3Var.y;
                    gn5Var2.getClass();
                    return gn5Var2.a(j);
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
