// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class l88 extends k6b {
    public final /* synthetic */ v9b L;
    public final /* synthetic */ f98 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l88(f98 f98Var, Context context, m88 m88Var, e53 e53Var, v9b v9bVar) {
        super(context, m88Var, e53Var);
        this.M = f98Var;
        this.L = v9bVar;
    }

    @Override // k6b
    public final void b(boolean z) {
        b98 b98Var = this.M.u1;
        if (b98Var != null) {
            v9b v9bVar = ((n9b) b98Var).d;
            v9bVar.l1 = z;
            v9bVar.U();
        }
    }

    @Override // k6b
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
