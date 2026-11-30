// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s74 extends sac {
    static {
        sac.h(new s74());
    }

    public static tac i(String str, CharSequence charSequence, int i) {
        tac K = tac.K(s74.class);
        K.b = false;
        K.A = i;
        K.m = str;
        K.n = charSequence;
        return K;
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ((t74) view).a(tacVar.A, tacVar.m, tacVar.n);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new t74(0, kqbVar, context);
    }
}
