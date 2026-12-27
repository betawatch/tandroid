// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class aa4 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new aa4());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ba4 ba4Var = (ba4) view;
        ba4Var.n = (qhe) lceVar.H;
        ba4Var.r = lceVar;
        ba4Var.b(lceVar.A, false);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new ba4(context, krdVar);
    }
}
