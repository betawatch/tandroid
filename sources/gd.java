// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gd extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new gd());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((hd) view).a((TL_agent.agentProvider) yrcVar.H, null, false, yrcVar.e, yrcVar.A == 1, z);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new hd(i, z6cVar, context);
    }
}
