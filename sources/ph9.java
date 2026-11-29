// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ph9 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new ph9());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((qh9) view).i((ml0) ebcVar.H, (bl9) ebcVar.I);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        qh9 qh9Var = new qh9(i, wqbVar, context);
        qh9Var.setBackground(new nj9(brb.v0(brb.d6, wqbVar)));
        return qh9Var;
    }

    @Override // dbc
    public final boolean f() {
        return false;
    }
}
