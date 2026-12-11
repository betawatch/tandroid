// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cc extends fgc {
    static {
        fgc.h(new cc());
    }

    public static ggc i(int i, String str, String str2) {
        ggc L = ggc.L(cc.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((dc) view).a(ggcVar.k, ggcVar.m, ggcVar.n);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new dc(ewbVar, context, false);
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
