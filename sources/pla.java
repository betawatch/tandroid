// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pla extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new pla());
    }

    public static rfc i(ns6 ns6Var, gkc gkcVar) {
        rfc L = rfc.L(pla.class);
        L.H = ns6Var;
        L.I = gkcVar;
        return L;
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        qla qlaVar = (qla) view;
        Object obj = rfcVar.H;
        if (obj instanceof e97) {
            qlaVar.f((e97) obj, z);
        } else if (obj instanceof ns6) {
            ns6 ns6Var = (ns6) obj;
            qlaVar.setTag(ns6Var);
            qlaVar.f(ns6Var.e, z);
        }
        Object obj2 = rfcVar.I;
        if (obj2 instanceof gkc) {
            qlaVar.setNeedPlayMessageListener((gkc) obj2);
        }
        qlaVar.e(rfcVar.e, false);
    }

    @Override // qfc
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.d == rfcVar2.d && rfcVar.H == rfcVar2.H;
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        qla qlaVar = new qla(0, hvbVar, context);
        qlaVar.setCheckForButtonPress(true);
        return qlaVar;
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.d == rfcVar2.d && rfcVar.H == rfcVar2.H;
    }
}
