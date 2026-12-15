// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class le8 extends ajb {
    public final /* synthetic */ smb I;
    public final /* synthetic */ hf8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le8(hf8 hf8Var, Context context, ne8 ne8Var, s83 s83Var, smb smbVar) {
        super(context, ne8Var, s83Var);
        this.J = hf8Var;
        this.I = smbVar;
    }

    @Override // ajb
    public final void b(boolean z) {
        df8 df8Var = this.J.r1;
        if (df8Var != null) {
            smb smbVar = ((jmb) df8Var).d;
            smbVar.i1 = z;
            smbVar.U();
        }
    }

    @Override // ajb
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
