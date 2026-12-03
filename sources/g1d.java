// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class g1d extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new g1d());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        h1d h1dVar = (h1d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) cecVar.H;
        h1dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                h1dVar.b.q(er5.p(b4d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            h1dVar.c.setText(tonconnectsession.manifest.name);
            h1dVar.d.setText(pl.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new h1d(context, stbVar);
    }
}
