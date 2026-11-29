// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m84 extends dbc {
    static {
        dbc.h(new m84());
    }

    public static ebc i(String str, CharSequence charSequence, int i) {
        ebc K = ebc.K(m84.class);
        K.b = false;
        K.A = i;
        K.m = str;
        K.n = charSequence;
        return K;
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((n84) view).a(ebcVar.A, ebcVar.m, ebcVar.n);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new n84(0, wqbVar, context);
    }
}
