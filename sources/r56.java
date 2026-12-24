// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class r56 extends ml9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ sm8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r56(sm8 sm8Var, Context context, v78 v78Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, v78Var, bitmap, null, null);
        this.G = sm8Var;
        this.F = bitmap2;
    }

    @Override // ml9
    public final void g(b21 b21Var) {
        int indexOf = b21.a.indexOf(b21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        sm8 sm8Var = this.G;
        sm8Var.U0.b(indexOf);
        sm8Var.s(b21Var);
    }
}
