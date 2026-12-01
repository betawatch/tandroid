// default package

import android.os.Build;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cy extends c7d {
    public final /* synthetic */ jy g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy(jy jyVar, gy gyVar) {
        super(gyVar);
        this.g = jyVar;
    }

    @Override // c7d
    public final void b(p7d p7dVar) {
        if ((p7dVar.a.c() & 8) != 0) {
            jy jyVar = this.g;
            jyVar.U = false;
            jyVar.b.removeCallbacks(jyVar.V);
        }
        super.b(p7dVar);
    }

    @Override // c7d
    public final void c(p7d p7dVar) {
        jy jyVar = this.g;
        zx zxVar = jyVar.V;
        gy gyVar = jyVar.b;
        if (Build.VERSION.SDK_INT < 30 || (p7dVar.a.c() & 8) == 0) {
            return;
        }
        jyVar.U = true;
        gyVar.removeCallbacks(zxVar);
        gyVar.postDelayed(zxVar, 150L);
    }

    @Override // c7d
    public final whb e(p7d p7dVar, whb whbVar) {
        if ((p7dVar.a.c() & 8) != 0) {
            jy jyVar = this.g;
            jyVar.U = false;
            jyVar.b.removeCallbacks(jyVar.V);
        }
        super.e(p7dVar, whbVar);
        return whbVar;
    }
}
