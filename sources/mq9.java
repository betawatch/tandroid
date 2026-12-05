// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mq9 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new mq9());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        nq9 nq9Var = (nq9) view;
        nq9Var.set((TL_iv.RichMessage) rfcVar.H);
        nq9Var.setTranslationLoading(rfcVar.e);
    }

    @Override // qfc
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.d == rfcVar2.d && rfcVar.H == rfcVar2.H && rfcVar.e == rfcVar2.e;
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        nq9 nq9Var = new nq9(i, hvbVar, context);
        nq9Var.setPadding(pl.M(20.0f), 0, pl.M(20.0f), pl.M(16.0f));
        return nq9Var;
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.d == rfcVar2.d;
    }
}
