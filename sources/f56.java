// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f56 extends rj9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ bl8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f56(bl8 bl8Var, Context context, e68 e68Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, e68Var, bitmap, null, null);
        this.G = bl8Var;
        this.F = bitmap2;
    }

    @Override // rj9
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        bl8 bl8Var = this.G;
        bl8Var.U0.b(indexOf);
        bl8Var.s(e21Var);
    }
}
