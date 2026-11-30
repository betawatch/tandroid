// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class so2 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new so2());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        long j = tacVar.C;
        ((to2) view).a((int) j, (int) (j >>> 32), tacVar.k, tacVar.m, tacVar.o, tacVar.r);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new to2(kqbVar, context, false);
    }
}
