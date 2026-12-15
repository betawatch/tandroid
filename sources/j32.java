// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class j32 extends hic {
    static {
        hic.h(new j32());
    }

    public static iic i(CharSequence charSequence, String str) {
        iic M = iic.M(j32.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        k32 k32Var = (k32) view;
        CharSequence charSequence = iicVar.m;
        CharSequence charSequence2 = iicVar.n;
        k32Var.b.setText(charSequence);
        k32Var.c.setText(charSequence2);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new k32(context, aybVar);
    }

    @Override // hic
    public final boolean f() {
        return false;
    }
}
