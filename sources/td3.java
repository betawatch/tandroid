// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class td3 implements bn5 {
    public final /* synthetic */ wd3 a;

    public td3(wd3 wd3Var) {
        this.a = wd3Var;
    }

    @Override // bn5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // bn5
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        wd3 wd3Var = this.a;
        HashMap hashMap = wd3Var.d;
        if (wd3Var.J == null) {
            hm5 hm5Var = wd3Var.y;
            boolean z2 = hm5Var != null && hm5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            vd3 vd3Var = (vd3) hashMap.get(uri);
            vd3Var.getClass();
            dn5 dn5Var = vd3Var.a;
            int size = dn5Var.b.size();
            lic it = ou5.q(dn5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (wd3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = wd3Var.E.size();
            au5 listIterator = wd3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                dn5 dn5Var2 = (dn5) listIterator.next();
                if (z2 ? wd3Var.e(elapsedRealtime, dn5Var2.b()) : wd3Var.f(dn5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            bg6 bg6Var = new bg6(z2, size, i, size2, i2);
            wd3Var.c.getClass();
            cg6 t3 = egf.t3(bg6Var, qdVar);
            if (t3 != null) {
                long j = t3.b;
                if (z2 && t3.a == 1) {
                    hm5 hm5Var2 = wd3Var.y;
                    hm5Var2.getClass();
                    return hm5Var2.a(j);
                }
                vd3 vd3Var2 = (vd3) hashMap.get(uri);
                if (vd3Var2 != null) {
                    return vd3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
