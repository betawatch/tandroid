// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class ok9 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new ok9());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        pk9 pk9Var = (pk9) view;
        xk0 xk0Var = (xk0) hdcVar.H;
        gm9 gm9Var = (gm9) hdcVar.I;
        pk9Var.a = xk0Var;
        pk9Var.w = gm9Var;
        pk9Var.x = ue6.a0;
        pk9Var.c(xk0Var);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new pk9(context, atbVar);
    }

    @Override // gdc
    public final boolean f() {
        return false;
    }
}
