// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class qs0 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new qs0());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        rs0 rs0Var = (rs0) view;
        zcc zccVar = (zcc) ggcVar.H;
        rs0Var.a.setText(zccVar.b);
        rs0Var.b.setText(zccVar.c);
        if (rs0Var.c != z) {
            rs0Var.invalidate();
        }
        rs0Var.c = z;
        rs0Var.setWillNotDraw(!z);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new rs0(context);
    }
}
