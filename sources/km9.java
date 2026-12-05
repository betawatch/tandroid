// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class km9 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new km9());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        lm9 lm9Var = (lm9) view;
        kl0 kl0Var = (kl0) rfcVar.H;
        co9 co9Var = (co9) rfcVar.I;
        lm9Var.a = kl0Var;
        lm9Var.w = co9Var;
        lm9Var.x = ag6.a0;
        lm9Var.c(kl0Var);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new lm9(context, hvbVar);
    }

    @Override // qfc
    public final boolean f() {
        return false;
    }
}
