// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hia extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new hia());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((iia) view).set(rfcVar.A);
    }

    @Override // qfc
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.A == rfcVar2.A;
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new iia(context, hvbVar);
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.d == rfcVar2.d;
    }
}
