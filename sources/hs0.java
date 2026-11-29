// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class hs0 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new hs0());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        is0 is0Var = (is0) view;
        u7c u7cVar = (u7c) ebcVar.H;
        is0Var.a.setText(u7cVar.b);
        is0Var.b.setText(u7cVar.c);
        if (is0Var.c != z) {
            is0Var.invalidate();
        }
        is0Var.c = z;
        is0Var.setWillNotDraw(!z);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new is0(context);
    }
}
