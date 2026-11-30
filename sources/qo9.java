// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class qo9 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new qo9());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ((so9) view).d((mk0) tacVar.H, (po9) tacVar.I, tacVar.s);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        so9 so9Var = new so9(context, kqbVar);
        so9Var.setBackground(new dj9(pqb.v0(pqb.d6, kqbVar)));
        return so9Var;
    }

    @Override // sac
    public final boolean f() {
        return false;
    }
}
