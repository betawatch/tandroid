// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ge8 extends chb {
    public final /* synthetic */ qkb L;
    public final /* synthetic */ bf8 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge8(bf8 bf8Var, Context context, ie8 ie8Var, x73 x73Var, qkb qkbVar) {
        super(context, ie8Var, x73Var);
        this.M = bf8Var;
        this.L = qkbVar;
    }

    @Override // chb
    public final void b(boolean z) {
        xe8 xe8Var = this.M.u1;
        if (xe8Var != null) {
            qkb qkbVar = ((hkb) xe8Var).d;
            qkbVar.l1 = z;
            qkbVar.U();
        }
    }

    @Override // chb
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
