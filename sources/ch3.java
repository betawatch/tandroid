// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ch3 implements vt5 {
    public final /* synthetic */ fh3 a;

    public ch3(fh3 fh3Var) {
        this.a = fh3Var;
    }

    @Override // vt5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // vt5
    public final boolean c(Uri uri, re reVar, boolean z) {
        fh3 fh3Var = this.a;
        HashMap hashMap = fh3Var.d;
        if (fh3Var.M == null) {
            bt5 bt5Var = fh3Var.y;
            boolean z2 = bt5Var != null && bt5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            eh3 eh3Var = (eh3) hashMap.get(uri);
            eh3Var.getClass();
            xt5 xt5Var = eh3Var.a;
            int size = xt5Var.b.size();
            wtc it = j16.q(xt5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (fh3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = fh3Var.H.size();
            zv4 listIterator = fh3Var.H.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                xt5 xt5Var2 = (xt5) listIterator.next();
                if (z2 ? fh3Var.e(elapsedRealtime, xt5Var2.b()) : fh3Var.f(xt5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            ln6 ln6Var = new ln6(z2, size, i, size2, i2);
            fh3Var.c.getClass();
            mn6 e = jxe.e(ln6Var, reVar);
            if (e != null) {
                long j = e.b;
                if (z2 && e.a == 1) {
                    bt5 bt5Var2 = fh3Var.y;
                    bt5Var2.getClass();
                    return bt5Var2.a(j);
                }
                eh3 eh3Var2 = (eh3) hashMap.get(uri);
                if (eh3Var2 != null) {
                    return eh3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
