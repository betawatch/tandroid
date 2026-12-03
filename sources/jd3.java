// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class jd3 implements kl5 {
    public final /* synthetic */ md3 a;

    public jd3(md3 md3Var) {
        this.a = md3Var;
    }

    @Override // kl5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // kl5
    public final boolean b(Uri uri, md mdVar, boolean z) {
        md3 md3Var = this.a;
        HashMap hashMap = md3Var.d;
        if (md3Var.J == null) {
            qk5 qk5Var = md3Var.y;
            boolean z2 = qk5Var != null && qk5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ld3 ld3Var = (ld3) hashMap.get(uri);
            ld3Var.getClass();
            ml5 ml5Var = ld3Var.a;
            int size = ml5Var.b.size();
            vfc it = ws5.q(ml5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (md3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = md3Var.E.size();
            is5 listIterator = md3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                ml5 ml5Var2 = (ml5) listIterator.next();
                if (z2 ? md3Var.e(elapsedRealtime, ml5Var2.b()) : md3Var.f(ml5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            he6 he6Var = new he6(z2, size, i, size2, i2);
            md3Var.c.getClass();
            ie6 u3 = qdf.u3(he6Var, mdVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    qk5 qk5Var2 = md3Var.y;
                    qk5Var2.getClass();
                    return qk5Var2.a(j);
                }
                ld3 ld3Var2 = (ld3) hashMap.get(uri);
                if (ld3Var2 != null) {
                    return ld3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
