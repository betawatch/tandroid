// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qm9 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new qm9());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        rm9 rm9Var = (rm9) view;
        rm9Var.set((TL_iv.RichMessage) ebcVar.H);
        rm9Var.setTranslationLoading(ebcVar.e);
    }

    @Override // dbc
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.d == ebcVar2.d && ebcVar.H == ebcVar2.H && ebcVar.e == ebcVar2.e;
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        rm9 rm9Var = new rm9(i, wqbVar, context);
        rm9Var.setPadding(hm.L(20.0f), 0, hm.L(20.0f), hm.L(16.0f));
        return rm9Var;
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.d == ebcVar2.d;
    }
}
