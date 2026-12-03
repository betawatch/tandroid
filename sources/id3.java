// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class id3 implements jl5 {
    public final /* synthetic */ ld3 a;

    public id3(ld3 ld3Var) {
        this.a = ld3Var;
    }

    @Override // jl5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // jl5
    public final boolean b(Uri uri, ld ldVar, boolean z) {
        ld3 ld3Var = this.a;
        HashMap hashMap = ld3Var.d;
        if (ld3Var.J == null) {
            pk5 pk5Var = ld3Var.y;
            boolean z2 = pk5Var != null && pk5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            kd3 kd3Var = (kd3) hashMap.get(uri);
            kd3Var.getClass();
            ll5 ll5Var = kd3Var.a;
            int size = ll5Var.b.size();
            vfc it = vs5.q(ll5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (ld3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = ld3Var.E.size();
            hs5 listIterator = ld3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                ll5 ll5Var2 = (ll5) listIterator.next();
                if (z2 ? ld3Var.e(elapsedRealtime, ll5Var2.b()) : ld3Var.f(ll5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            ge6 ge6Var = new ge6(z2, size, i, size2, i2);
            ld3Var.c.getClass();
            he6 u3 = rdf.u3(ge6Var, ldVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    pk5 pk5Var2 = ld3Var.y;
                    pk5Var2.getClass();
                    return pk5Var2.a(j);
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
