// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class le4 extends kce {
    static {
        kce.h(new le4());
    }

    public static lce i(String str, CharSequence charSequence, int i) {
        lce M = lce.M(le4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((me4) view).a(lceVar.A, lceVar.m, lceVar.n);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new me4(0, krdVar, context);
    }
}
