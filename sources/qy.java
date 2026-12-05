// default package

import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qy extends r9d {
    public final /* synthetic */ xy g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy(xy xyVar, uy uyVar) {
        super(uyVar);
        this.g = xyVar;
    }

    @Override // r9d
    public final void b(ead eadVar) {
        if ((eadVar.a.c() & 8) != 0) {
            xy xyVar = this.g;
            xyVar.U = false;
            xyVar.b.removeCallbacks(xyVar.V);
        }
        super.b(eadVar);
    }

    @Override // r9d
    public final void c(ead eadVar) {
        xy xyVar = this.g;
        oy oyVar = xyVar.V;
        uy uyVar = xyVar.b;
        if (Build.VERSION.SDK_INT < 30 || (eadVar.a.c() & 8) == 0) {
            return;
        }
        xyVar.U = true;
        uyVar.removeCallbacks(oyVar);
        uyVar.postDelayed(oyVar, 150L);
    }

    @Override // r9d
    public final wqb e(ead eadVar, wqb wqbVar) {
        if ((eadVar.a.c() & 8) != 0) {
            xy xyVar = this.g;
            xyVar.U = false;
            xyVar.b.removeCallbacks(xyVar.V);
        }
        super.e(eadVar, wqbVar);
        return wqbVar;
    }
}
