// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class nl9 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new nl9());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((ol9) view).h((kl0) rfcVar.H, (xo9) rfcVar.I);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        ol9 ol9Var = new ol9(i, hvbVar, context);
        ol9Var.setBackground(new kn9(lvb.v0(lvb.d6, hvbVar)));
        return ol9Var;
    }

    @Override // qfc
    public final boolean f() {
        return false;
    }
}
