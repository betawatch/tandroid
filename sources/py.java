// default package

import android.os.Build;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class py extends b8d {
    public final /* synthetic */ wy g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py(wy wyVar, ty tyVar) {
        super(tyVar);
        this.g = wyVar;
    }

    @Override // b8d
    public final void b(o8d o8dVar) {
        if ((o8dVar.a.c() & 8) != 0) {
            wy wyVar = this.g;
            wyVar.U = false;
            wyVar.b.removeCallbacks(wyVar.V);
        }
        super.b(o8dVar);
    }

    @Override // b8d
    public final void c(o8d o8dVar) {
        wy wyVar = this.g;
        ny nyVar = wyVar.V;
        ty tyVar = wyVar.b;
        if (Build.VERSION.SDK_INT < 30 || (o8dVar.a.c() & 8) == 0) {
            return;
        }
        wyVar.U = true;
        tyVar.removeCallbacks(nyVar);
        tyVar.postDelayed(nyVar, 150L);
    }

    @Override // b8d
    public final ipb e(o8d o8dVar, ipb ipbVar) {
        if ((o8dVar.a.c() & 8) != 0) {
            wy wyVar = this.g;
            wyVar.U = false;
            wyVar.b.removeCallbacks(wyVar.V);
        }
        super.e(o8dVar, ipbVar);
        return ipbVar;
    }
}
