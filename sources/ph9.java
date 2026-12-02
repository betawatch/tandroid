// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ph9 extends gdc {
    static {
        gdc.h(new ph9());
    }

    public static hdc i(String str) {
        hdc L = hdc.L(ph9.class);
        L.m = str;
        return L;
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((qh9) view).set(hdcVar.m);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new qh9(context, atbVar);
    }
}
