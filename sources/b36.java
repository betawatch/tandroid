// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class b36 extends ph9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ zi8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b36(zi8 zi8Var, Context context, a48 a48Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, a48Var, bitmap, null, null);
        this.G = zi8Var;
        this.F = bitmap2;
    }

    @Override // ph9
    public final void g(z11 z11Var) {
        int indexOf = z11.a.indexOf(z11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        zi8 zi8Var = this.G;
        zi8Var.T0.b(indexOf);
        zi8Var.s(z11Var);
    }
}
