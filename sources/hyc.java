// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class hyc extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new hyc());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((iyc) view).a(rfcVar.k, rfcVar.m, rfcVar.n);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new iyc(context, hvbVar);
    }

    @Override // qfc
    public final boolean f() {
        return false;
    }

    @Override // qfc
    public final boolean g() {
        return true;
    }
}
