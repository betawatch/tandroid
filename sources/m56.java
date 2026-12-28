// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class m56 extends ui9 {
    public final /* synthetic */ Bitmap I;
    public final /* synthetic */ rk8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m56(rk8 rk8Var, Context context, i68 i68Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, i68Var, bitmap, null, null);
        this.J = rk8Var;
        this.I = bitmap2;
    }

    @Override // ui9
    public final void g(n21 n21Var) {
        int indexOf = n21.a.indexOf(n21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        rk8 rk8Var = this.J;
        rk8Var.X0.b(indexOf);
        rk8Var.s(n21Var);
    }
}
