// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class q5d extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new q5d());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        r5d r5dVar = (r5d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) gicVar.H;
        r5dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                r5dVar.b.q(st5.p(k8d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            r5dVar.c.setText(tonconnectsession.manifest.name);
            r5dVar.d.setText(bm.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new r5d(context, yxbVar);
    }
}
