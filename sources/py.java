// default package

import android.os.Build;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class py extends c8d {
    public final /* synthetic */ wy g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py(wy wyVar, ty tyVar) {
        super(tyVar);
        this.g = wyVar;
    }

    @Override // c8d
    public final void b(p8d p8dVar) {
        if ((p8dVar.a.c() & 8) != 0) {
            wy wyVar = this.g;
            wyVar.U = false;
            wyVar.b.removeCallbacks(wyVar.V);
        }
        super.b(p8dVar);
    }

    @Override // c8d
    public final void c(p8d p8dVar) {
        wy wyVar = this.g;
        ny nyVar = wyVar.V;
        ty tyVar = wyVar.b;
        if (Build.VERSION.SDK_INT < 30 || (p8dVar.a.c() & 8) == 0) {
            return;
        }
        wyVar.U = true;
        tyVar.removeCallbacks(nyVar);
        tyVar.postDelayed(nyVar, 150L);
    }

    @Override // c8d
    public final jpb e(p8d p8dVar, jpb jpbVar) {
        if ((p8dVar.a.c() & 8) != 0) {
            wy wyVar = this.g;
            wyVar.U = false;
            wyVar.b.removeCallbacks(wyVar.V);
        }
        super.e(p8dVar, jpbVar);
        return jpbVar;
    }
}
