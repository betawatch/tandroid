// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qma extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new qma());
    }

    public static ggc i(mt6 mt6Var, ykc ykcVar) {
        ggc L = ggc.L(qma.class);
        L.H = mt6Var;
        L.I = ykcVar;
        return L;
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        rma rmaVar = (rma) view;
        Object obj = ggcVar.H;
        if (obj instanceof ca7) {
            rmaVar.f((ca7) obj, z);
        } else if (obj instanceof mt6) {
            mt6 mt6Var = (mt6) obj;
            rmaVar.setTag(mt6Var);
            rmaVar.f(mt6Var.e, z);
        }
        Object obj2 = ggcVar.I;
        if (obj2 instanceof ykc) {
            rmaVar.setNeedPlayMessageListener((ykc) obj2);
        }
        rmaVar.e(ggcVar.e, false);
    }

    @Override // fgc
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.d == ggcVar2.d && ggcVar.H == ggcVar2.H;
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        rma rmaVar = new rma(0, ewbVar, context);
        rmaVar.setCheckForButtonPress(true);
        return rmaVar;
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.d == ggcVar2.d && ggcVar.H == ggcVar2.H;
    }
}
