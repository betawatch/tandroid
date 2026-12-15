// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class je8 extends yib {
    public final /* synthetic */ qmb I;
    public final /* synthetic */ ff8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je8(ff8 ff8Var, Context context, le8 le8Var, s83 s83Var, qmb qmbVar) {
        super(context, le8Var, s83Var);
        this.J = ff8Var;
        this.I = qmbVar;
    }

    @Override // yib
    public final void b(boolean z) {
        bf8 bf8Var = this.J.r1;
        if (bf8Var != null) {
            qmb qmbVar = ((hmb) bf8Var).d;
            qmbVar.i1 = z;
            qmbVar.U();
        }
    }

    @Override // yib
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
