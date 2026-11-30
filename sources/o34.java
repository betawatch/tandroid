// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o34 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new o34());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        p34 p34Var = (p34) view;
        p34Var.n = (gfc) tacVar.H;
        p34Var.r = tacVar;
        p34Var.b(tacVar.A, false);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new p34(context, kqbVar);
    }
}
