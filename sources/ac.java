// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ac extends qfc {
    static {
        qfc.h(new ac());
    }

    public static rfc i(int i, String str, String str2) {
        rfc L = rfc.L(ac.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((bc) view).a(rfcVar.k, rfcVar.m, rfcVar.n);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new bc(hvbVar, context, false);
    }

    @Override // qfc
    public final boolean f() {
        return false;
    }
}
