// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class cb8 extends tbb {
    public final /* synthetic */ efb L;
    public final /* synthetic */ xb8 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb8(xb8 xb8Var, Context context, eb8 eb8Var, j63 j63Var, efb efbVar) {
        super(context, eb8Var, j63Var);
        this.M = xb8Var;
        this.L = efbVar;
    }

    @Override // tbb
    public final void b(boolean z) {
        tb8 tb8Var = this.M.u1;
        if (tb8Var != null) {
            efb efbVar = ((web) tb8Var).d;
            efbVar.l1 = z;
            efbVar.U();
        }
    }

    @Override // tbb
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
