// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class uq9 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new uq9());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((vq9) view).g((wl0) ggcVar.H, (hp9) ggcVar.I);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new vq9(context, ewbVar);
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
