// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class of9 extends dbc {
    static {
        dbc.h(new of9());
    }

    public static ebc i(String str) {
        ebc K = ebc.K(of9.class);
        K.m = str;
        return K;
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((pf9) view).set(ebcVar.m);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new pf9(context, wqbVar);
    }
}
