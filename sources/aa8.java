// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class aa8 extends vdb {
    public final /* synthetic */ nhb I;
    public final /* synthetic */ xa8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa8(xa8 xa8Var, Context context, ca8 ca8Var, d73 d73Var, nhb nhbVar) {
        super(context, ca8Var, d73Var);
        this.J = xa8Var;
        this.I = nhbVar;
    }

    @Override // vdb
    public final void b(boolean z) {
        sa8 sa8Var = this.J.G1;
        if (sa8Var != null) {
            nhb nhbVar = ((ehb) sa8Var).d;
            nhbVar.i1 = z;
            nhbVar.U();
        }
    }

    @Override // vdb
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
