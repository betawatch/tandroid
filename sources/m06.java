// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m06 extends hd9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ re8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m06(re8 re8Var, Context context, wz7 wz7Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, wz7Var, bitmap, null, null);
        this.G = re8Var;
        this.F = bitmap2;
    }

    @Override // hd9
    public final void g(v11 v11Var) {
        int indexOf = v11.a.indexOf(v11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        re8 re8Var = this.G;
        re8Var.j1.b(indexOf);
        re8Var.s(v11Var);
    }
}
