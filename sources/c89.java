// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c89 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new c89());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        a87 a87Var = (a87) view;
        a87Var.a((TLObject) ebcVar.H, ebcVar.A, true);
        a87Var.setOnClickListener(ebcVar.E);
    }

    @Override // dbc
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.C == ebcVar2.C;
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        a87 a87Var = new a87(context);
        a87Var.setBackground(brb.L0(false));
        return a87Var;
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.C == ebcVar2.C;
    }
}
