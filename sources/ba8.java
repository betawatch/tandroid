// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
