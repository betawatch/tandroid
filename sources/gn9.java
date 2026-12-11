// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class gn9 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new gn9());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        hn9 hn9Var = (hn9) view;
        wl0 wl0Var = (wl0) ggcVar.H;
        zo9 zo9Var = (zo9) ggcVar.I;
        hn9Var.a = wl0Var;
        hn9Var.w = zo9Var;
        hn9Var.x = jh6.a0;
        hn9Var.c(wl0Var);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new hn9(context, ewbVar);
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
