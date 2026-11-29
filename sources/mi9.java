// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class mi9 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new mi9());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ni9 ni9Var = (ni9) view;
        ml0 ml0Var = (ml0) ebcVar.H;
        fk9 fk9Var = (fk9) ebcVar.I;
        ni9Var.a = ml0Var;
        ni9Var.w = fk9Var;
        ni9Var.x = nd6.a0;
        ni9Var.c(ml0Var);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ni9(context, wqbVar);
    }

    @Override // dbc
    public final boolean f() {
        return false;
    }
}
