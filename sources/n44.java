// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class n44 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new n44());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        o44 o44Var = (o44) view;
        o44Var.n = (vhc) hdcVar.H;
        o44Var.r = hdcVar;
        o44Var.b(hdcVar.A, false);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new o44(context, atbVar);
    }
}
