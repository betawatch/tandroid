// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class k0a extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new k0a());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((l0a) view).h((jn0) lceVar.H, (j0a) lceVar.I);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new l0a(i, krdVar, context);
    }

    @Override // kce
    public final boolean f() {
        return false;
    }
}
