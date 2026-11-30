// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ka6 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new ka6());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ((la6) view).set((qa6) tacVar.H);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        la6 la6Var = new la6(i, context, false);
        la6Var.setLayoutParams(new z99(-2, -2));
        return la6Var;
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        return tacVar.H == tacVar2.H;
    }
}
