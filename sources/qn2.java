// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class qn2 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new qn2());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        view.requestLayout();
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        rn2 rn2Var = new rn2(context, ewbVar, (byte) 0);
        rn2Var.setIsSingleCell(true);
        rn2Var.setViewType(35);
        return rn2Var;
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.d == ggcVar2.d;
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
