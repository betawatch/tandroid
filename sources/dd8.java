// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class dd8 extends chb {
    public final /* synthetic */ ukb I;
    public final /* synthetic */ zd8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd8(zd8 zd8Var, Context context, fd8 fd8Var, e83 e83Var, ukb ukbVar) {
        super(context, fd8Var, e83Var);
        this.J = zd8Var;
        this.I = ukbVar;
    }

    @Override // chb
    public final void b(boolean z) {
        vd8 vd8Var = this.J.q1;
        if (vd8Var != null) {
            ukb ukbVar = ((lkb) vd8Var).d;
            ukbVar.i1 = z;
            ukbVar.U();
        }
    }

    @Override // chb
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
