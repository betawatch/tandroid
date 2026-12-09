// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class md8 extends hhb {
    public final /* synthetic */ zkb I;
    public final /* synthetic */ ie8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md8(ie8 ie8Var, Context context, od8 od8Var, g83 g83Var, zkb zkbVar) {
        super(context, od8Var, g83Var);
        this.J = ie8Var;
        this.I = zkbVar;
    }

    @Override // hhb
    public final void b(boolean z) {
        ee8 ee8Var = this.J.q1;
        if (ee8Var != null) {
            zkb zkbVar = ((qkb) ee8Var).d;
            zkbVar.i1 = z;
            zkbVar.U();
        }
    }

    @Override // hhb
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
