// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class an9 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new an9());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ej7 ej7Var = (ej7) view;
        ej7Var.a((TLObject) lceVar.H, lceVar.A, true);
        ej7Var.setOnClickListener(lceVar.E);
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        return lceVar.C == lceVar2.C;
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        ej7 ej7Var = new ej7(context);
        ej7Var.setBackground(ord.L0(false));
        return ej7Var;
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.C == lceVar2.C;
    }
}
