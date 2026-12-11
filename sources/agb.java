// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class agb extends fgc {
    public static final /* synthetic */ int c = 0;
    public ws2 b;

    static {
        fgc.h(new agb());
    }

    @Override // fgc
    public final void a(ye9 ye9Var, View view, ggc ggcVar) {
        ((hra) view).l(ggcVar != null && ggcVar.h, false);
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        hra hraVar = (hra) view;
        hraVar.k(ggcVar.w, (ca7) ggcVar.H, false);
        hraVar.i(ggcVar.e, false);
        hraVar.l(ggcVar.h, false);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        if (this.b == null) {
            this.b = new ws2(context, ewbVar);
        }
        hra hraVar = new hra(context, this.b, i);
        hraVar.x0 = true;
        hraVar.e0 = true;
        return hraVar;
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.r == ggcVar2.r && ggcVar.e == ggcVar2.e && ggcVar.C == ggcVar2.C;
    }
}
