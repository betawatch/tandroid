// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c56 extends oj9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ yk8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c56(yk8 yk8Var, Context context, b68 b68Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, b68Var, bitmap, null, null);
        this.G = yk8Var;
        this.F = bitmap2;
    }

    @Override // oj9
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        yk8 yk8Var = this.G;
        yk8Var.U0.b(indexOf);
        yk8Var.s(e21Var);
    }
}
