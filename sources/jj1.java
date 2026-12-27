// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class jj1 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new jj1());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        kj1 kj1Var = (kj1) view;
        CharSequence charSequence = lceVar.m;
        CharSequence charSequence2 = lceVar.n;
        kj1Var.setText(charSequence);
        kj1Var.r.setText(charSequence2);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new kj1(context, krdVar);
    }

    @Override // kce
    public final boolean f() {
        return false;
    }
}
