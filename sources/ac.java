// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ac extends dbc {
    static {
        dbc.h(new ac());
    }

    public static ebc i(int i, String str, String str2) {
        ebc K = ebc.K(ac.class);
        K.k = i;
        K.m = str;
        K.n = str2;
        return K;
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((bc) view).a(ebcVar.k, ebcVar.m, ebcVar.n);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new bc(wqbVar, context, false);
    }

    @Override // dbc
    public final boolean f() {
        return false;
    }
}
