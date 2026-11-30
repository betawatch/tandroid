// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class hzc extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new hzc());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        izc izcVar = (izc) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) accVar.H;
        izcVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                izcVar.b.q(mp5.p(y1d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            izcVar.c.setText(tonconnectsession.manifest.name);
            izcVar.d.setText(hl.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new izc(context, trbVar);
    }
}
