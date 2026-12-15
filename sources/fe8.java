// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class fe8 extends oib {
    public final /* synthetic */ gmb I;
    public final /* synthetic */ bf8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe8(bf8 bf8Var, Context context, he8 he8Var, s83 s83Var, gmb gmbVar) {
        super(context, he8Var, s83Var);
        this.J = bf8Var;
        this.I = gmbVar;
    }

    @Override // oib
    public final void b(boolean z) {
        xe8 xe8Var = this.J.r1;
        if (xe8Var != null) {
            gmb gmbVar = ((xlb) xe8Var).d;
            gmbVar.i1 = z;
            gmbVar.U();
        }
    }

    @Override // oib
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
