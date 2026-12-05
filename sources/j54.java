// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class j54 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new j54());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        k54 k54Var = (k54) view;
        k54Var.n = (fkc) rfcVar.H;
        k54Var.r = rfcVar;
        k54Var.b(rfcVar.A, false);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new k54(context, hvbVar);
    }
}
