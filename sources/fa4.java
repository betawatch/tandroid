// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fa4 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new fa4());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ga4 ga4Var = (ga4) view;
        ga4Var.a((TLRPC.StickerSetCovered) ebcVar.H, z, ebcVar.u, false);
        ga4Var.f.a(ebcVar.u, false);
        ga4Var.setAddOnClickListener(ebcVar.E);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ga4(context, wqbVar);
    }
}
