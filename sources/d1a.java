// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d1a extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new d1a());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        e1a e1aVar = (e1a) view;
        e1aVar.set((r7c) lceVar.H);
        e1aVar.setTranslationLoading(lceVar.e);
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        return lceVar.d == lceVar2.d && lceVar.H == lceVar2.H && lceVar.e == lceVar2.e;
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        e1a e1aVar = new e1a(i, krdVar, context);
        e1aVar.setPadding(an.M(20.0f), 0, an.M(20.0f), an.M(16.0f));
        return e1aVar;
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.d == lceVar2.d;
    }
}
