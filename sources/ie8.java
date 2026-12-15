// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class ie8 extends vib {
    public final /* synthetic */ nmb I;
    public final /* synthetic */ ef8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie8(ef8 ef8Var, Context context, ke8 ke8Var, s83 s83Var, nmb nmbVar) {
        super(context, ke8Var, s83Var);
        this.J = ef8Var;
        this.I = nmbVar;
    }

    @Override // vib
    public final void b(boolean z) {
        af8 af8Var = this.J.r1;
        if (af8Var != null) {
            nmb nmbVar = ((emb) af8Var).d;
            nmbVar.i1 = z;
            nmbVar.U();
        }
    }

    @Override // vib
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
