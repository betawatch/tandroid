// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jh4 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new jh4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        qh4 qh4Var = (qh4) view;
        qh4Var.f0 = z;
        qh4Var.setHost(ceeVar instanceof mh4 ? (mh4) ceeVar : null);
        if (qh4Var.N0 != 0.0f) {
            qh4Var.N0 = 0.0f;
            qh4Var.invalidate();
        }
        qh4Var.setScrimHidden(false);
        qh4Var.x((vh7) lceVar.H, (ArrayList) lceVar.I);
        qh4Var.invalidate();
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        return lceVar.H == lceVar2.H && Objects.equals(lceVar.I, lceVar2.I) && lceVar.j == lceVar2.j;
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new qh4(i, krdVar, context);
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.d == lceVar2.d && lceVar.C == lceVar2.C;
    }
}
