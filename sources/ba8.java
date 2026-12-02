// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class ba8 extends wdb {
    public final /* synthetic */ ohb I;
    public final /* synthetic */ ya8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba8(ya8 ya8Var, Context context, da8 da8Var, d73 d73Var, ohb ohbVar) {
        super(context, da8Var, d73Var);
        this.J = ya8Var;
        this.I = ohbVar;
    }

    @Override // wdb
    public final void b(boolean z) {
        ta8 ta8Var = this.J.G1;
        if (ta8Var != null) {
            ohb ohbVar = ((fhb) ta8Var).d;
            ohbVar.i1 = z;
            ohbVar.U();
        }
    }

    @Override // wdb
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
