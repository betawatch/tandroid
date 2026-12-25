// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ea4 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new ea4());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        fa4 fa4Var = (fa4) view;
        fa4Var.n = (cxc) yrcVar.H;
        fa4Var.r = yrcVar;
        fa4Var.b(yrcVar.A, false);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new fa4(context, z6cVar);
    }
}
