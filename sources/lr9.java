// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lr9 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new lr9());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        mr9 mr9Var = (mr9) view;
        mr9Var.set((TL_iv.RichMessage) ggcVar.H);
        mr9Var.setTranslationLoading(ggcVar.e);
    }

    @Override // fgc
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.d == ggcVar2.d && ggcVar.H == ggcVar2.H && ggcVar.e == ggcVar2.e;
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        mr9 mr9Var = new mr9(i, ewbVar, context);
        mr9Var.setPadding(am.M(20.0f), 0, am.M(20.0f), am.M(16.0f));
        return mr9Var;
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.d == ggcVar2.d;
    }
}
