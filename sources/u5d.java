// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class u5d extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new u5d());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        v5d v5dVar = (v5d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) kicVar.H;
        v5dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                v5dVar.b.q(vt5.p(p8d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            v5dVar.c.setText(tonconnectsession.manifest.name);
            v5dVar.d.setText(bm.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new v5d(context, cybVar);
    }
}
