// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class gb6 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new gb6());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((hb6) view).set((mb6) ebcVar.H);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        hb6 hb6Var = new hb6(i, context, false);
        hb6Var.setLayoutParams(new ja9(-2, -2));
        return hb6Var;
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.H == ebcVar2.H;
    }
}
