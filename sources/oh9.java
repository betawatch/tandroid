// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class oh9 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new oh9());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ph9 ph9Var = (ph9) view;
        mk0 mk0Var = (mk0) tacVar.H;
        nh9 nh9Var = (nh9) tacVar.I;
        ph9Var.a = mk0Var;
        ph9Var.F = nh9Var;
        ph9Var.c(mk0Var);
        ph9Var.h();
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        ph9 ph9Var = new ph9(i, kqbVar, context);
        ph9Var.setBackground(new dj9(pqb.v0(pqb.d6, kqbVar)));
        return ph9Var;
    }

    @Override // sac
    public final boolean f() {
        return false;
    }
}
