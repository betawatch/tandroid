// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b52 extends kce {
    static {
        kce.h(new b52());
    }

    public static lce i(CharSequence charSequence, String str) {
        lce M = lce.M(b52.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        c52 c52Var = (c52) view;
        CharSequence charSequence = lceVar.m;
        CharSequence charSequence2 = lceVar.n;
        c52Var.b.setText(charSequence);
        c52Var.c.setText(charSequence2);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new c52(context, krdVar);
    }

    @Override // kce
    public final boolean f() {
        return false;
    }
}
