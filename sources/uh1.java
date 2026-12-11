// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class uh1 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new uh1());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        vh1 vh1Var = (vh1) view;
        CharSequence charSequence = ggcVar.m;
        CharSequence charSequence2 = ggcVar.n;
        vh1Var.setText(charSequence);
        vh1Var.r.setText(charSequence2);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new vh1(context, ewbVar);
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
