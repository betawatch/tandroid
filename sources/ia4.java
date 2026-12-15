// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ia4 extends hic {
    static {
        hic.h(new ia4());
    }

    public static iic i(String str, CharSequence charSequence, int i) {
        iic M = iic.M(ia4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ((ja4) view).a(iicVar.A, iicVar.m, iicVar.n);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new ja4(0, aybVar, context);
    }
}
