// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class co2 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new co2());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        view.requestLayout();
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        do2 do2Var = new do2(context, aybVar, (byte) 0);
        do2Var.setIsSingleCell(true);
        do2Var.setViewType(35);
        return do2Var;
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
