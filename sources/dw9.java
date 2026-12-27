// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class dw9 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new dw9());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((ew9) view).j((jn0) lceVar.H, (oz9) lceVar.I);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        ew9 ew9Var = new ew9(i, krdVar, context);
        ew9Var.setBackground(new by9(ord.u0(ord.X5, krdVar)));
        return ew9Var;
    }

    @Override // kce
    public final boolean f() {
        return false;
    }
}
