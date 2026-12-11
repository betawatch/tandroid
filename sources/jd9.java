// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jd9 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new jd9());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        mb7 mb7Var = (mb7) view;
        mb7Var.a((TLObject) ggcVar.H, ggcVar.A, true);
        mb7Var.setOnClickListener(ggcVar.E);
    }

    @Override // fgc
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.C == ggcVar2.C;
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        mb7 mb7Var = new mb7(context);
        mb7Var.setBackground(jwb.M0(false));
        return mb7Var;
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.C == ggcVar2.C;
    }
}
