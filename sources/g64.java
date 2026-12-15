// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g64 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new g64());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        h64 h64Var = (h64) view;
        h64Var.n = (zmc) iicVar.H;
        h64Var.r = iicVar;
        h64Var.b(iicVar.A, false);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new h64(context, aybVar);
    }
}
