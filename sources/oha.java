// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class oha extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new oha());
    }

    public static ebc i(cq6 cq6Var, sfc sfcVar) {
        ebc K = ebc.K(oha.class);
        K.H = cq6Var;
        K.I = sfcVar;
        return K;
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        pha phaVar = (pha) view;
        Object obj = ebcVar.H;
        if (obj instanceof s67) {
            phaVar.f((s67) obj, z);
        } else if (obj instanceof cq6) {
            cq6 cq6Var = (cq6) obj;
            phaVar.setTag(cq6Var);
            phaVar.f(cq6Var.e, z);
        }
        Object obj2 = ebcVar.I;
        if (obj2 instanceof sfc) {
            phaVar.setNeedPlayMessageListener((sfc) obj2);
        }
        phaVar.e(ebcVar.e, false);
    }

    @Override // dbc
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.d == ebcVar2.d && ebcVar.H == ebcVar2.H;
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        pha phaVar = new pha(0, wqbVar, context);
        phaVar.setCheckForButtonPress(true);
        return phaVar;
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.d == ebcVar2.d && ebcVar.H == ebcVar2.H;
    }
}
