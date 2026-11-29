// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ry4 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new ry4());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        w5a w5aVar = (w5a) view;
        go2 go2Var = ebcVar.l;
        CharSequence charSequence = ebcVar.m;
        CharSequence charSequence2 = ebcVar.n;
        w5aVar.x.setVisibility(8);
        w5aVar.I = null;
        w5aVar.J = null;
        df0 df0Var = w5aVar.c;
        df0Var.setRoundRadius(hm.L(20.0f));
        df0Var.setImageDrawable(go2Var);
        fg0 fg0Var = w5aVar.d;
        fg0Var.k(charSequence);
        boolean[] zArr = w5aVar.s;
        zArr[0] = false;
        w5aVar.setSubtitle(charSequence2);
        asb.W(w5aVar.e, zArr[0] ? brb.n5 : brb.r5, w5aVar.a);
        vh2 vh2Var = w5aVar.w;
        if (vh2Var != null) {
            vh2Var.setAlpha(1.0f);
        }
        fg0Var.i(null);
        w5aVar.setDivider(z);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        w5a w5aVar = new w5a(context, false, false, wqbVar, false);
        w5aVar.setCellBackgroundVisible(false);
        return w5aVar;
    }
}
