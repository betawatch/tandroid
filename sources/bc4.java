// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bc4 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new bc4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ic4 ic4Var = (ic4) view;
        ic4Var.b0 = z;
        ic4Var.setHost(fhcVar instanceof ec4 ? (ec4) fhcVar : null);
        if (ic4Var.J0 != 0.0f) {
            ic4Var.J0 = 0.0f;
            ic4Var.invalidate();
        }
        ic4Var.setScrimHidden(false);
        ic4Var.x((e97) rfcVar.H, (ArrayList) rfcVar.I);
        ic4Var.invalidate();
    }

    @Override // qfc
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.H == rfcVar2.H && Objects.equals(rfcVar.I, rfcVar2.I) && rfcVar.j == rfcVar2.j;
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new ic4(i, hvbVar, context);
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.d == rfcVar2.d && rfcVar.C == rfcVar2.C;
    }
}
