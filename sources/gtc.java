// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class gtc extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new gtc());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ((htc) view).a(tacVar.k, tacVar.m, tacVar.n);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new htc(context, kqbVar);
    }

    @Override // sac
    public final boolean f() {
        return false;
    }

    @Override // sac
    public final boolean g() {
        return true;
    }
}
