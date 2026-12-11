// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class j32 extends fgc {
    static {
        fgc.h(new j32());
    }

    public static ggc i(CharSequence charSequence, String str) {
        ggc L = ggc.L(j32.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        k32 k32Var = (k32) view;
        CharSequence charSequence = ggcVar.m;
        CharSequence charSequence2 = ggcVar.n;
        k32Var.b.setText(charSequence);
        k32Var.c.setText(charSequence2);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new k32(context, ewbVar);
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
