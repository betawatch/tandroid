// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class sd6 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new sd6());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((td6) view).set((yd6) rfcVar.H);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        td6 td6Var = new td6(i, context, false);
        td6Var.setLayoutParams(new ge9(-2, -2));
        return td6Var;
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.H == rfcVar2.H;
    }
}
