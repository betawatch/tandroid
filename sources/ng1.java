// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ng1 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new ng1());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        og1 og1Var = (og1) view;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        og1Var.setText(charSequence);
        og1Var.r.setText(charSequence2);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new og1(context, kqbVar);
    }

    @Override // sac
    public final boolean f() {
        return false;
    }
}
