// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g46 extends si9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ ek8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g46(ek8 ek8Var, Context context, i58 i58Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, i58Var, bitmap, null, null);
        this.G = ek8Var;
        this.F = bitmap2;
    }

    @Override // si9
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        ek8 ek8Var = this.G;
        ek8Var.T0.b(indexOf);
        ek8Var.s(e21Var);
    }
}
