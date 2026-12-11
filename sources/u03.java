// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class u03 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new u03());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        laa laaVar = (laa) view;
        laaVar.w = (TLRPC.TL_help_country) ggcVar.H;
        laaVar.f();
        laaVar.setDivider(z);
        laaVar.c(ggcVar.e, false);
    }

    @Override // fgc
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.J(ggcVar2);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        laa laaVar = new laa(context, ewbVar);
        laaVar.setBackground(null);
        return laaVar;
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.K(ggcVar2);
    }
}
