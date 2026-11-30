// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ef9 extends sac {
    static {
        sac.h(new ef9());
    }

    public static tac i(String str) {
        tac K = tac.K(ef9.class);
        K.m = str;
        return K;
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ((ff9) view).set(tacVar.m);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new ff9(context, kqbVar);
    }
}
