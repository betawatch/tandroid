// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class lh1 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new lh1());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        mh1 mh1Var = (mh1) view;
        CharSequence charSequence = ebcVar.m;
        CharSequence charSequence2 = ebcVar.n;
        mh1Var.setText(charSequence);
        mh1Var.r.setText(charSequence2);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new mh1(context, wqbVar);
    }

    @Override // dbc
    public final boolean f() {
        return false;
    }
}
