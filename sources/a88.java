// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class a88 extends sbb {
    public final /* synthetic */ lfb I;
    public final /* synthetic */ x88 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a88(x88 x88Var, Context context, c88 c88Var, f73 f73Var, lfb lfbVar) {
        super(context, c88Var, f73Var);
        this.J = x88Var;
        this.I = lfbVar;
    }

    @Override // sbb
    public final void b(boolean z) {
        s88 s88Var = this.J.G1;
        if (s88Var != null) {
            lfb lfbVar = ((cfb) s88Var).d;
            lfbVar.i1 = z;
            lfbVar.U();
        }
    }

    @Override // sbb
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
