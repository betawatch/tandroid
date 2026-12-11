// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p54 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new p54());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        q54 q54Var = (q54) view;
        q54Var.n = (xkc) ggcVar.H;
        q54Var.r = ggcVar;
        q54Var.b(ggcVar.A, false);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new q54(context, ewbVar);
    }
}
