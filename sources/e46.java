// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class e46 extends ji9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ vj8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e46(vj8 vj8Var, Context context, x48 x48Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, x48Var, bitmap, null, null);
        this.G = vj8Var;
        this.F = bitmap2;
    }

    @Override // ji9
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        vj8 vj8Var = this.G;
        vj8Var.T0.b(indexOf);
        vj8Var.s(e21Var);
    }
}
