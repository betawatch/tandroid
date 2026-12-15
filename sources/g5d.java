// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class g5d extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new g5d());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        h5d h5dVar = (h5d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) zhcVar.H;
        h5dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                h5dVar.b.q(qt5.p(b8d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            h5dVar.c.setText(tonconnectsession.manifest.name);
            h5dVar.d.setText(bm.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new h5d(context, rxbVar);
    }
}
