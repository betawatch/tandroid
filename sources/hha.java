// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hha extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new hha());
    }

    public static tac i(ip6 ip6Var, hfc hfcVar) {
        tac K = tac.K(hha.class);
        K.H = ip6Var;
        K.I = hfcVar;
        return K;
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        iha ihaVar = (iha) view;
        Object obj = tacVar.H;
        if (obj instanceof y57) {
            ihaVar.f((y57) obj, z);
        } else if (obj instanceof ip6) {
            ip6 ip6Var = (ip6) obj;
            ihaVar.setTag(ip6Var);
            ihaVar.f(ip6Var.e, z);
        }
        Object obj2 = tacVar.I;
        if (obj2 instanceof hfc) {
            ihaVar.setNeedPlayMessageListener((hfc) obj2);
        }
        ihaVar.e(tacVar.e, false);
    }

    @Override // sac
    public final boolean c(tac tacVar, tac tacVar2) {
        return tacVar.d == tacVar2.d && tacVar.H == tacVar2.H;
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        iha ihaVar = new iha(0, kqbVar, context);
        ihaVar.setCheckForButtonPress(true);
        return ihaVar;
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        return tacVar.d == tacVar2.d && tacVar.H == tacVar2.H;
    }
}
