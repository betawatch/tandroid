// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class km8 extends nsb {
    public final /* synthetic */ ewb L;
    public final /* synthetic */ fn8 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km8(fn8 fn8Var, Context context, mm8 mm8Var, ua3 ua3Var, ewb ewbVar) {
        super(context, mm8Var, ua3Var);
        this.M = fn8Var;
        this.L = ewbVar;
    }

    @Override // nsb
    public final void b(boolean z) {
        bn8 bn8Var = this.M.u1;
        if (bn8Var != null) {
            ewb ewbVar = ((vvb) bn8Var).d;
            ewbVar.l1 = z;
            ewbVar.U();
        }
    }

    @Override // nsb
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
