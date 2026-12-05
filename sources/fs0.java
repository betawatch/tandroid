// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class fs0 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new fs0());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        gs0 gs0Var = (gs0) view;
        fcc fccVar = (fcc) rfcVar.H;
        gs0Var.a.setText(fccVar.b);
        gs0Var.b.setText(fccVar.c);
        if (gs0Var.c != z) {
            gs0Var.invalidate();
        }
        gs0Var.c = z;
        gs0Var.setWillNotDraw(!z);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new gs0(context);
    }
}
