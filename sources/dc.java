// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class dc extends kce {
    static {
        kce.h(new dc());
    }

    public static lce i(int i, String str, String str2) {
        lce M = lce.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((ec) view).a(lceVar.k, lceVar.m, lceVar.n);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new ec(krdVar, context, false);
    }

    @Override // kce
    public final boolean f() {
        return false;
    }
}
