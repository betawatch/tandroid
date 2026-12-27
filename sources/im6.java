// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class im6 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new im6());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((jm6) view).set((om6) lceVar.H);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        jm6 jm6Var = new jm6(i, context, false);
        jm6Var.setLayoutParams(new bp9(-2, -2));
        return jm6Var;
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.H == lceVar2.H;
    }
}
