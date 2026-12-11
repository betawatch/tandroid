// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class rm9 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new rm9());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        sm9 sm9Var = (sm9) view;
        wl0 wl0Var = (wl0) ggcVar.H;
        qm9 qm9Var = (qm9) ggcVar.I;
        sm9Var.a = wl0Var;
        sm9Var.F = qm9Var;
        sm9Var.c(wl0Var);
        sm9Var.i();
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        sm9 sm9Var = new sm9(i, ewbVar, context);
        sm9Var.setBackground(new ho9(jwb.w0(jwb.d6, ewbVar)));
        return sm9Var;
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
