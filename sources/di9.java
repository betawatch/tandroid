// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class di9 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new di9());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ei9 ei9Var = (ei9) view;
        mk0 mk0Var = (mk0) tacVar.H;
        vj9 vj9Var = (vj9) tacVar.I;
        ei9Var.a = mk0Var;
        ei9Var.w = vj9Var;
        ei9Var.x = sc6.a0;
        ei9Var.c(mk0Var);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new ei9(context, kqbVar);
    }

    @Override // sac
    public final boolean f() {
        return false;
    }
}
