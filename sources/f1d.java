// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class f1d extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new f1d());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        g1d g1dVar = (g1d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) becVar.H;
        g1dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                g1dVar.b.q(cr5.p(a4d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            g1dVar.c.setText(tonconnectsession.manifest.name);
            g1dVar.d.setText(ol.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new g1d(context, rtbVar);
    }
}
