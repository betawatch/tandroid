// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class pl7 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new pl7());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ql7 ql7Var = (ql7) view;
        ql7Var.a(ebcVar.d, ebcVar.A, (zab) ebcVar.H);
        ql7Var.b(ebcVar.e, false);
        boolean z2 = ebcVar.f;
        if (ql7Var.h != z2) {
            ql7Var.h = z2;
            ql7Var.G.a(z2);
            ql7Var.invalidate();
        }
        ql7Var.setOnCheckboxClick(ebcVar.E);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ql7(context, wqbVar);
    }
}
