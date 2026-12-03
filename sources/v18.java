// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class v18 extends yf9 {
    public final /* synthetic */ rgb F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v18(rgb rgbVar, Context context, l28 l28Var, Bitmap bitmap, Bitmap bitmap2, qm0 qm0Var) {
        super(context, l28Var, bitmap, bitmap2, qm0Var);
        this.F = rgbVar;
    }

    @Override // yf9
    public final void g(t11 t11Var) {
        int indexOf = t11.a.indexOf(t11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        rgb rgbVar = this.F;
        rgbVar.e1.b(indexOf);
        rgbVar.s(t11Var);
    }
}
