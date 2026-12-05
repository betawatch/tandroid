// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n03 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new n03());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        n9a n9aVar = (n9a) view;
        n9aVar.w = (TLRPC.TL_help_country) rfcVar.H;
        n9aVar.f();
        n9aVar.setDivider(z);
        n9aVar.c(rfcVar.e, false);
    }

    @Override // qfc
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.J(rfcVar2);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        n9a n9aVar = new n9a(context, hvbVar);
        n9aVar.setBackground(null);
        return n9aVar;
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.K(rfcVar2);
    }
}
