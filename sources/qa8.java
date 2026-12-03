// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class qa8 extends oeb {
    public final /* synthetic */ gib I;
    public final /* synthetic */ nb8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa8(nb8 nb8Var, Context context, sa8 sa8Var, w73 w73Var, gib gibVar) {
        super(context, sa8Var, w73Var);
        this.J = nb8Var;
        this.I = gibVar;
    }

    @Override // oeb
    public final void b(boolean z) {
        ib8 ib8Var = this.J.K1;
        if (ib8Var != null) {
            gib gibVar = ((xhb) ib8Var).d;
            gibVar.i1 = z;
            gibVar.U();
        }
    }

    @Override // oeb
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
