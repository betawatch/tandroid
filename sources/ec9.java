// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ec9 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new ec9());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        na7 na7Var = (na7) view;
        na7Var.a((TLObject) rfcVar.H, rfcVar.A, true);
        na7Var.setOnClickListener(rfcVar.E);
    }

    @Override // qfc
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.C == rfcVar2.C;
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        na7 na7Var = new na7(context);
        na7Var.setBackground(lvb.L0(false));
        return na7Var;
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.C == rfcVar2.C;
    }
}
