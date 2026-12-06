// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class c3d extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new c3d());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        d3d d3dVar = (d3d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) yfcVar.H;
        d3dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                d3dVar.b.q(sr5.p(x5d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            d3dVar.c.setText(tonconnectsession.manifest.name);
            d3dVar.d.setText(ul.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new d3d(context, nvbVar);
    }
}
