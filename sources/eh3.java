// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class eh3 implements zt5 {
    public final /* synthetic */ hh3 a;

    public eh3(hh3 hh3Var) {
        this.a = hh3Var;
    }

    @Override // zt5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // zt5
    public final boolean c(Uri uri, re reVar, boolean z) {
        hh3 hh3Var = this.a;
        HashMap hashMap = hh3Var.d;
        if (hh3Var.M == null) {
            ft5 ft5Var = hh3Var.y;
            boolean z2 = ft5Var != null && ft5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            gh3 gh3Var = (gh3) hashMap.get(uri);
            gh3Var.getClass();
            bu5 bu5Var = gh3Var.a;
            int size = bu5Var.b.size();
            fvc it = n16.q(bu5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (hh3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = hh3Var.H.size();
            bw4 listIterator = hh3Var.H.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                bu5 bu5Var2 = (bu5) listIterator.next();
                if (z2 ? hh3Var.e(elapsedRealtime, bu5Var2.b()) : hh3Var.f(bu5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            on6 on6Var = new on6(z2, size, i, size2, i2);
            hh3Var.c.getClass();
            pn6 d = sye.d(on6Var, reVar);
            if (d != null) {
                long j = d.b;
                if (z2 && d.a == 1) {
                    ft5 ft5Var2 = hh3Var.y;
                    ft5Var2.getClass();
                    return ft5Var2.a(j);
                }
                gh3 gh3Var2 = (gh3) hashMap.get(uri);
                if (gh3Var2 != null) {
                    return gh3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
