// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gd extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new gd());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ((hd) view).a((TL_agent.agentProvider) zaeVar.H, null, false, zaeVar.e, zaeVar.A == 1, z);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new hd(i, bqdVar, context);
    }
}
