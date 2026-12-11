// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class n3d extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new n3d());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        o3d o3dVar = (o3d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) ggcVar.H;
        o3dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                o3dVar.b.q(vs5.p(g6d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            o3dVar.c.setText(tonconnectsession.manifest.name);
            o3dVar.d.setText(am.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new o3d(context, ewbVar);
    }
}
