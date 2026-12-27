// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gd extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new gd());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((hd) view).a((TL_agent.agentProvider) lceVar.H, null, false, lceVar.e, lceVar.A == 1, z);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new hd(i, krdVar, context);
    }
}
