// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dc extends hic {
    static {
        hic.h(new dc());
    }

    public static iic i(int i, String str, String str2) {
        iic M = iic.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ((ec) view).a(iicVar.k, iicVar.m, iicVar.n);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new ec(aybVar, context, false);
    }

    @Override // hic
    public final boolean f() {
        return false;
    }
}
