// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ib6 extends ar9 {
    public final /* synthetic */ Bitmap I;
    public final /* synthetic */ bs8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib6(bs8 bs8Var, Context context, cd8 cd8Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, cd8Var, bitmap, null, null);
        this.J = bs8Var;
        this.I = bitmap2;
    }

    @Override // ar9
    public final void g(o31 o31Var) {
        int indexOf = o31.a.indexOf(o31Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        bs8 bs8Var = this.J;
        bs8Var.X0.b(indexOf);
        bs8Var.s(o31Var);
    }
}
