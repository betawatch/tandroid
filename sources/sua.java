// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sua extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new sua());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        Object obj = lceVar.H;
        if (obj instanceof l99) {
            l99 l99Var = (l99) obj;
            ((uua) view).b(lceVar.m, l99Var.d, l99Var.e, z);
        } else if (obj instanceof xp7) {
            ((uua) view).a(lceVar.m, ((xp7) obj).b, true, z);
        }
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new uua(context);
    }
}
