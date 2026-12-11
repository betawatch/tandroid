// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class iq2 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new iq2());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        long j = ggcVar.C;
        ((jq2) view).a((int) j, (int) (j >>> 32), ggcVar.k, ggcVar.m, ggcVar.o, ggcVar.r);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new jq2(ewbVar, context, false);
    }
}
