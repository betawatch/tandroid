// default package

import android.os.Build;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qy extends b8d {
    public final /* synthetic */ xy g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy(xy xyVar, uy uyVar) {
        super(uyVar);
        this.g = xyVar;
    }

    @Override // b8d
    public final void b(o8d o8dVar) {
        if ((o8dVar.a.c() & 8) != 0) {
            xy xyVar = this.g;
            xyVar.U = false;
            xyVar.b.removeCallbacks(xyVar.V);
        }
        super.b(o8dVar);
    }

    @Override // b8d
    public final void c(o8d o8dVar) {
        xy xyVar = this.g;
        oy oyVar = xyVar.V;
        uy uyVar = xyVar.b;
        if (Build.VERSION.SDK_INT < 30 || (o8dVar.a.c() & 8) == 0) {
            return;
        }
        xyVar.U = true;
        uyVar.removeCallbacks(oyVar);
        uyVar.postDelayed(oyVar, 150L);
    }

    @Override // b8d
    public final jpb e(o8d o8dVar, jpb jpbVar) {
        if ((o8dVar.a.c() & 8) != 0) {
            xy xyVar = this.g;
            xyVar.U = false;
            xyVar.b.removeCallbacks(xyVar.V);
        }
        super.e(o8dVar, jpbVar);
        return jpbVar;
    }
}
