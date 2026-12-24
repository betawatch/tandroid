// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class om8 extends tsb {
    public final /* synthetic */ lwb L;
    public final /* synthetic */ jn8 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om8(jn8 jn8Var, Context context, qm8 qm8Var, cb3 cb3Var, lwb lwbVar) {
        super(context, qm8Var, cb3Var);
        this.M = jn8Var;
        this.L = lwbVar;
    }

    @Override // tsb
    public final void b(boolean z) {
        fn8 fn8Var = this.M.u1;
        if (fn8Var != null) {
            lwb lwbVar = ((cwb) fn8Var).d;
            lwbVar.l1 = z;
            lwbVar.U();
        }
    }

    @Override // tsb
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
