// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class s5d extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new s5d());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        t5d t5dVar = (t5d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) iicVar.H;
        t5dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                t5dVar.b.q(tt5.p(n8d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            t5dVar.c.setText(tonconnectsession.manifest.name);
            t5dVar.d.setText(bm.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new t5d(context, aybVar);
    }
}
