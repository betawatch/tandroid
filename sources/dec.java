// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dec extends hic {
    static {
        hic.h(new dec());
    }

    public static iic i(int i, String str, String str2, String str3, bec becVar) {
        return j(i, str, str2, str3, becVar, false, null, null);
    }

    public static iic j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        iic M = iic.M(dec.class);
        M.d = i;
        M.m = str;
        M.n = str2;
        M.o = str3;
        M.E = onClickListener;
        M.e = z;
        M.F = onClickListener2;
        M.H = b0Var;
        return M;
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        eec eecVar = (eec) view;
        CharSequence charSequence = iicVar.m;
        CharSequence charSequence2 = iicVar.n;
        CharSequence charSequence3 = iicVar.o;
        View.OnClickListener onClickListener = iicVar.E;
        boolean z2 = iicVar.e;
        View.OnClickListener onClickListener2 = iicVar.F;
        Object obj = iicVar.H;
        eecVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // hic
    public final boolean c(iic iicVar, iic iicVar2) {
        return TextUtils.equals(iicVar.m, iicVar2.m) && TextUtils.equals(iicVar.n, iicVar2.n) && TextUtils.equals(iicVar.o, iicVar2.o) && iicVar.F == iicVar2.F;
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new eec(context, aybVar);
    }

    @Override // hic
    public final boolean e(iic iicVar, iic iicVar2) {
        return iicVar.d == iicVar2.d;
    }

    @Override // hic
    public final boolean f() {
        return false;
    }
}
