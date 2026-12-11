// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class r94 extends fgc {
    static {
        fgc.h(new r94());
    }

    public static ggc i(String str, CharSequence charSequence, int i) {
        ggc L = ggc.L(r94.class);
        L.b = false;
        L.A = i;
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((s94) view).a(ggcVar.A, ggcVar.m, ggcVar.n);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new s94(0, ewbVar, context);
    }
}
