// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ol8 extends vrb {
    public final /* synthetic */ nvb L;
    public final /* synthetic */ jm8 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol8(jm8 jm8Var, Context context, ql8 ql8Var, ab3 ab3Var, nvb nvbVar) {
        super(context, ql8Var, ab3Var);
        this.M = jm8Var;
        this.L = nvbVar;
    }

    @Override // vrb
    public final void b(boolean z) {
        fm8 fm8Var = this.M.u1;
        if (fm8Var != null) {
            nvb nvbVar = ((evb) fm8Var).d;
            nvbVar.l1 = z;
            nvbVar.U();
        }
    }

    @Override // vrb
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
