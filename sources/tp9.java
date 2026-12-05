// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class tp9 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new tp9());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((up9) view).g((kl0) rfcVar.H, (sp9) rfcVar.I);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new up9(i, hvbVar, context);
    }

    @Override // qfc
    public final boolean f() {
        return false;
    }
}
