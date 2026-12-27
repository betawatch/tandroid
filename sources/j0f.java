// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class j0f extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new j0f());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        k0f k0fVar = (k0f) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) zaeVar.H;
        k0fVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                k0fVar.b.q(mz5.p(b3f.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            k0fVar.c.setText(tonconnectsession.manifest.name);
            k0fVar.d.setText(an.L0(tonconnectsession.manifest.url, false));
        }
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new k0f(context, bqdVar);
    }
}
