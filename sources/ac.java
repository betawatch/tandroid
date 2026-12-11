// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ac extends fgc {
    static {
        fgc.h(new ac());
    }

    public static ggc i(int i, int i2, CharSequence charSequence, String str) {
        ggc L = ggc.L(ac.class);
        L.d = i;
        L.A = i2;
        L.k = R.drawable.filled_earn_stars;
        L.m = charSequence;
        L.n = str;
        return L;
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((bc) view).a(ggcVar.A, ggcVar.k, ggcVar.m, ggcVar.n);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new bc(context, ewbVar);
    }
}
