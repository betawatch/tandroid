// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class aq2 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new aq2());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        long j = rfcVar.C;
        ((bq2) view).a((int) j, (int) (j >>> 32), rfcVar.k, rfcVar.m, rfcVar.o, rfcVar.r);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new bq2(hvbVar, context, false);
    }
}
