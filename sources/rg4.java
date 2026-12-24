// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rg4 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new rg4());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        sg4 sg4Var = (sg4) view;
        sg4Var.a((TLRPC.StickerSetCovered) htcVar.H, z, htcVar.u, false);
        sg4Var.f.a(htcVar.u, false);
        sg4Var.setAddOnClickListener(htcVar.E);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new sg4(context, h8cVar);
    }
}
