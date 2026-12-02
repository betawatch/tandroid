// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class tm2 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new tm2());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        view.requestLayout();
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        um2 um2Var = new um2(context, atbVar, (byte) 0);
        um2Var.setIsSingleCell(true);
        um2Var.setViewType(35);
        return um2Var;
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.d == hdcVar2.d;
    }

    @Override // gdc
    public final boolean f() {
        return false;
    }
}
