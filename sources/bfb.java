// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bfb extends qfc {
    public static final /* synthetic */ int c = 0;
    public os2 b;

    static {
        qfc.h(new bfb());
    }

    @Override // qfc
    public final void a(td9 td9Var, View view, rfc rfcVar) {
        ((fqa) view).l(rfcVar != null && rfcVar.h, false);
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        fqa fqaVar = (fqa) view;
        fqaVar.k(rfcVar.w, (e97) rfcVar.H, false);
        fqaVar.i(rfcVar.e, false);
        fqaVar.l(rfcVar.h, false);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        if (this.b == null) {
            this.b = new os2(context, hvbVar);
        }
        fqa fqaVar = new fqa(context, this.b, i);
        fqaVar.x0 = true;
        fqaVar.e0 = true;
        return fqaVar;
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.r == rfcVar2.r && rfcVar.e == rfcVar2.e && rfcVar.C == rfcVar2.C;
    }
}
