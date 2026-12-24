// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ae3 implements lo5 {
    public final /* synthetic */ de3 a;

    public ae3(de3 de3Var) {
        this.a = de3Var;
    }

    @Override // lo5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // lo5
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        de3 de3Var = this.a;
        HashMap hashMap = de3Var.d;
        if (de3Var.J == null) {
            rn5 rn5Var = de3Var.y;
            boolean z2 = rn5Var != null && rn5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ce3 ce3Var = (ce3) hashMap.get(uri);
            ce3Var.getClass();
            no5 no5Var = ce3Var.a;
            int size = no5Var.b.size();
            xmc it = xv5.q(no5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (de3Var.f(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = de3Var.E.size();
            jv5 listIterator = de3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                no5 no5Var2 = (no5) listIterator.next();
                if (z2 ? de3Var.f(elapsedRealtime, no5Var2.b()) : de3Var.g(no5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            nh6 nh6Var = new nh6(z2, size, i, size2, i2);
            de3Var.c.getClass();
            oh6 u3 = klf.u3(nh6Var, qdVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    rn5 rn5Var2 = de3Var.y;
                    rn5Var2.getClass();
                    return rn5Var2.a(j);
                }
                ce3 ce3Var2 = (ce3) hashMap.get(uri);
                if (ce3Var2 != null) {
                    return ce3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
