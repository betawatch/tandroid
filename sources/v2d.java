// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class v2d extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new v2d());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        w2d w2dVar = (w2d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) rfcVar.H;
        w2dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                w2dVar.b.q(lr5.p(q5d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            w2dVar.c.setText(tonconnectsession.manifest.name);
            w2dVar.d.setText(pl.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new w2d(context, hvbVar);
    }
}
