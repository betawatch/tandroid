// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class krb extends kce {
    public static final /* synthetic */ int c = 0;
    public iv2 b;

    static {
        kce.h(new krb());
    }

    @Override // kce
    public final void a(oo9 oo9Var, View view, lce lceVar) {
        ((v1b) view).l(lceVar != null && lceVar.h, false);
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        v1b v1bVar = (v1b) view;
        v1bVar.k(lceVar.w, (vh7) lceVar.H, false);
        v1bVar.j(lceVar.e, false);
        v1bVar.l(lceVar.h, false);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        if (this.b == null) {
            this.b = new iv2(context, krdVar);
        }
        v1b v1bVar = new v1b(context, this.b, i);
        v1bVar.A0 = true;
        v1bVar.h0 = true;
        return v1bVar;
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.r == lceVar2.r && lceVar.e == lceVar2.e && lceVar.C == lceVar2.C;
    }
}
