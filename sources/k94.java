// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k94 extends qfc {
    static {
        qfc.h(new k94());
    }

    public static rfc i(String str, CharSequence charSequence, int i) {
        rfc L = rfc.L(k94.class);
        L.b = false;
        L.A = i;
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((l94) view).a(rfcVar.A, rfcVar.m, rfcVar.n);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new l94(0, hvbVar, context);
    }
}
