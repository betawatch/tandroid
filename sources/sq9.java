// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class sq9 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new sq9());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((tq9) view).g((wl0) ggcVar.H, (rq9) ggcVar.I);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new tq9(i, ewbVar, context);
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
