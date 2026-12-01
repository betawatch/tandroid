// default package

import android.os.Build;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class cy extends d7d {
    public final /* synthetic */ jy g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy(jy jyVar, gy gyVar) {
        super(gyVar);
        this.g = jyVar;
    }

    @Override // d7d
    public final void b(q7d q7dVar) {
        if ((q7dVar.a.c() & 8) != 0) {
            jy jyVar = this.g;
            jyVar.U = false;
            jyVar.b.removeCallbacks(jyVar.V);
        }
        super.b(q7dVar);
    }

    @Override // d7d
    public final void c(q7d q7dVar) {
        jy jyVar = this.g;
        zx zxVar = jyVar.V;
        gy gyVar = jyVar.b;
        if (Build.VERSION.SDK_INT < 30 || (q7dVar.a.c() & 8) == 0) {
            return;
        }
        jyVar.U = true;
        gyVar.removeCallbacks(zxVar);
        gyVar.postDelayed(zxVar, 150L);
    }

    @Override // d7d
    public final xhb e(q7d q7dVar, xhb xhbVar) {
        if ((q7dVar.a.c() & 8) != 0) {
            jy jyVar = this.g;
            jyVar.U = false;
            jyVar.b.removeCallbacks(jyVar.V);
        }
        super.e(q7dVar, xhbVar);
        return xhbVar;
    }
}
