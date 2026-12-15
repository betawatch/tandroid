// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bc extends hic {
    static {
        hic.h(new bc());
    }

    public static iic i(int i, int i2, CharSequence charSequence, String str) {
        iic M = iic.M(bc.class);
        M.d = i;
        M.A = i2;
        M.k = R.drawable.filled_earn_stars;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ((cc) view).a(iicVar.A, iicVar.k, iicVar.m, iicVar.n);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new cc(context, aybVar);
    }
}
