// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class s16 extends if9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ tg8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s16(tg8 tg8Var, Context context, v18 v18Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, v18Var, bitmap, null, null);
        this.G = tg8Var;
        this.F = bitmap2;
    }

    @Override // if9
    public final void g(h11 h11Var) {
        int indexOf = h11.a.indexOf(h11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        tg8 tg8Var = this.G;
        tg8Var.j1.b(indexOf);
        tg8Var.s(h11Var);
    }
}
