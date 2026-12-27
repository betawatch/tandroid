// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class gxe extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new gxe());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((hxe) view).a(lceVar.k, lceVar.m, lceVar.n);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new hxe(context, krdVar);
    }

    @Override // kce
    public final boolean f() {
        return false;
    }

    @Override // kce
    public final boolean g() {
        return true;
    }
}
