// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lj9 extends qfc {
    static {
        qfc.h(new lj9());
    }

    public static rfc i(String str) {
        rfc L = rfc.L(lj9.class);
        L.m = str;
        return L;
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((mj9) view).set(rfcVar.m);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new mj9(context, hvbVar);
    }
}
