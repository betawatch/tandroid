// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hc4 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new hc4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        oc4 oc4Var = (oc4) view;
        oc4Var.b0 = z;
        oc4Var.setHost(whcVar instanceof kc4 ? (kc4) whcVar : null);
        if (oc4Var.J0 != 0.0f) {
            oc4Var.J0 = 0.0f;
            oc4Var.invalidate();
        }
        oc4Var.setScrimHidden(false);
        oc4Var.x((ca7) ggcVar.H, (ArrayList) ggcVar.I);
        oc4Var.invalidate();
    }

    @Override // fgc
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.H == ggcVar2.H && Objects.equals(ggcVar.I, ggcVar2.I) && ggcVar.j == ggcVar2.j;
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new oc4(i, ewbVar, context);
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.d == ggcVar2.d && ggcVar.C == ggcVar2.C;
    }
}
