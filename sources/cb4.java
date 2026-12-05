// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cb4 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new cb4());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        db4 db4Var = (db4) view;
        db4Var.a((TLRPC.StickerSetCovered) rfcVar.H, z, rfcVar.u, false);
        db4Var.f.a(rfcVar.u, false);
        db4Var.setAddOnClickListener(rfcVar.E);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new db4(context, hvbVar);
    }
}
