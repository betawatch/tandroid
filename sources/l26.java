// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l26 extends yf9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ jh8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l26(jh8 jh8Var, Context context, l28 l28Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, l28Var, bitmap, null, null);
        this.G = jh8Var;
        this.F = bitmap2;
    }

    @Override // yf9
    public final void g(t11 t11Var) {
        int indexOf = t11.a.indexOf(t11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        jh8 jh8Var = this.G;
        jh8Var.n1.b(indexOf);
        jh8Var.s(t11Var);
    }
}
