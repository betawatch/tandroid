// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gd extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new gd());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((hd) view).a((TL_agent.agentProvider) htcVar.H, null, false, htcVar.e, htcVar.A == 1, z);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new hd(i, h8cVar, context);
    }
}
