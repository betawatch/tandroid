// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class pxc extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new pxc());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        qxc qxcVar = (qxc) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) tacVar.H;
        qxcVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                qxcVar.b.q(io5.p(g0d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            qxcVar.c.setText(tonconnectsession.manifest.name);
            qxcVar.d.setText(gl.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new qxc(context, kqbVar);
    }
}
