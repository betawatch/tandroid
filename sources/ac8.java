// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ac8 extends dgb {
    public final /* synthetic */ ujb I;
    public final /* synthetic */ wc8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac8(wc8 wc8Var, Context context, dc8 dc8Var, w73 w73Var, ujb ujbVar) {
        super(context, dc8Var, w73Var);
        this.J = wc8Var;
        this.I = ujbVar;
    }

    @Override // dgb
    public final void b(boolean z) {
        sc8 sc8Var = this.J.K1;
        if (sc8Var != null) {
            ujb ujbVar = ((ljb) sc8Var).d;
            ujbVar.i1 = z;
            ujbVar.U();
        }
    }

    @Override // dgb
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
