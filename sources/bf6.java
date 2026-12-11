// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class bf6 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new bf6());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((cf6) view).set((hf6) ggcVar.H);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        cf6 cf6Var = new cf6(i, context, false);
        cf6Var.setLayoutParams(new lf9(-2, -2));
        return cf6Var;
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.H == ggcVar2.H;
    }
}
