// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class kl8 extends orb {
    public final /* synthetic */ gvb L;
    public final /* synthetic */ fm8 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl8(fm8 fm8Var, Context context, ml8 ml8Var, ta3 ta3Var, gvb gvbVar) {
        super(context, ml8Var, ta3Var);
        this.M = fm8Var;
        this.L = gvbVar;
    }

    @Override // orb
    public final void b(boolean z) {
        bm8 bm8Var = this.M.u1;
        if (bm8Var != null) {
            gvb gvbVar = ((xub) bm8Var).d;
            gvbVar.l1 = z;
            gvbVar.U();
        }
    }

    @Override // orb
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
